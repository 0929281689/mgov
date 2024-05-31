package com.tist.util;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;

import com.tist.config.MgovConfig;
import com.tist.domain.AppHelp;
import com.tist.domain.CountryCode;
import com.tist.domain.CountryType;
import com.tist.domain.PublicServant;
import com.tist.domain.Reservation;
import com.tist.domain.User;
import com.tist.security.SecurityContext;

/**
 * 宜蘭權限小幫手
 * 
 * @author Franky
 */
public class PermitHelper extends AuthorityHelper {

    private static final long serialVersionUID = 4817916753741171870L;

    /** 使用者 */
    private User user;

    /** 使用者代理了哪些人 */
    private List<User> busyUsers;

    public PermitHelper(User user, List<User> busyUsers) {
        super(user);
        this.user = user;
        this.busyUsers = busyUsers;
    }

    @Override
    public boolean isManager(User user) {
        boolean result;
        if (user instanceof PublicServant) {
            PublicServant ps = (PublicServant) user;
            result = super.isManager(user) || ps.getAdminAreas().isEmpty();
        } else {
            result = super.isManager(user);
        }
        return result;
    }

    /**
     * 判斷是否代理到管理者
     * 
     * @return
     */
    private boolean isBusyUsersIsManager() {
        return busyUsers.stream().filter(this::isManager).count() > 0L;
    }

    /**
     * 取出使用者負責的鄉鎮資料
     * 
     * @param user
     * @return
     */
    private List<CountryCode> extractTowns(User user) {
        List<CountryCode> towns = new ArrayList<>();
        if (user instanceof PublicServant) {
            PublicServant ps = (PublicServant) user;
            towns = ps
                .getAdminAreas()
                .stream()
                .filter(area -> area.getType() == CountryType.鄉鎮區)
                .collect(Collectors.toList());
        }
        return towns;
    }

    /** 取得允許查詢的鄉鎮 */
    public List<CountryCode> getAvaibleTowns() {
        List<CountryCode> towns = new ArrayList<>();
        if (!isManager() && !isBusyUsersIsManager()) {
            towns.addAll(extractTowns(user));
            towns.addAll(
                busyUsers.stream().flatMap(user -> extractTowns(user).stream()).collect(
                    Collectors.toList()));
        }
        return towns.stream().distinct().collect(Collectors.toList());
    }

    /**
     * 判斷是否有權限修改此申請單，如果是管理者一律有權限，其他使用者則判斷負責的鄉鎮是否包含案件所屬鄉鎮
     * 
     * @param appHelp
     * @return
     */
    public boolean isGrantedModifyPermissionFor(AppHelp appHelp) {
        if (StringUtils.isEmpty(appHelp.getId())) {
            return true;
        }
        if (isManager() || isBusyUsersIsManager()) {
            return true;
        }

        if (getAvaibleTowns().contains(appHelp.getCaseTown())) {
            return true;
        }

        return false;
    }

    /**
     * 是否有村里幹事身份
     * 
     * @return
     */
    public boolean isFirstOfficer() {
        MgovConfig config = SpringUtils.getBean(MgovConfig.class);
        return user
            .getRoles()
            .stream()
            .filter(
                role -> StringUtils
                    .contains(role.getName(), config.getVillageOfficerRole()))
            .count() > 0L;
    }

    /**
     * 是否有公所承辦身份
     * 
     * @return
     */
    public boolean isMiddleOfficer() {
        MgovConfig config = SpringUtils.getBean(MgovConfig.class);
        return user
            .getRoles()
            .stream()
            .filter(
                role -> StringUtils.contains(role.getName(), config.getTownOfficerRole()))
            .count() > 0L;
    }

    /**
     * 是否為代理案件，就是非案件承辦人，但是代理的人員是該案的承辦人
     * 
     * @param reserve
     * @return
     */
    public boolean isDeputyCase(Reservation reserve) {
        if (SecurityContext.getUser().equals(reserve.getUnderTaker())) {
            return false;
        }

        if (null == busyUsers) {
            return false;
        }

        for (User busyUser : busyUsers) {
            if (busyUser.equals(reserve.getUnderTaker())) {
                return true;
            }
        }
        return false;
    }
}
