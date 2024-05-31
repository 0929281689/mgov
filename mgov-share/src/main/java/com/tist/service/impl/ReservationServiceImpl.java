package com.tist.service.impl;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

import javax.annotation.Resource;
import javax.transaction.Transactional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.tist.bean.Notification;
import com.tist.config.TistAdminConfig;
import com.tist.domain.AppType;
import com.tist.domain.Reservation;
import com.tist.domain.ReservationReminder;
import com.tist.domain.ReservationStatusType;
import com.tist.repository.ReservationRepository;
import com.tist.service.CountryCodeService;
import com.tist.service.CrudServiceImpl;
import com.tist.service.NotificationService;
import com.tist.service.PublicServantService;
import com.tist.service.ReservationService;
import com.tist.service.SysConfigService;
import com.tist.service.UserService;
import com.tist.util.BeanTool;
import com.tist.util.DateUtils;
import com.tist.util.ReservationHelper;

/**
 * 
 * @author Lory
 *
 */
@Transactional
@Service("reservationService")
public class ReservationServiceImpl extends CrudServiceImpl<Reservation, String>
    implements ReservationService {

    /**
     * 不複製的屬性
     */
    private static final String[] EXCLUDE_PROPERTIES = new String[] {
        "id",
        "createUserId",
        "createTime",
        "no",
        "status",
        "closeDate" };

    @Resource
    private TistAdminConfig config;

    @Resource
    private SysConfigService sysConfigService;

    @Resource
    private CountryCodeService contryCodeService;

    @Resource
    private UserService userService;

    private ReservationRepository repository;

    @Resource
    private PublicServantService publicServantService;

    @Resource
    private NotificationService notificationService;

    @Resource
    private ReservationHelper reservationHelper;

    @Resource
    public void setRepository(ReservationRepository repository) {
        super.setRepository(repository);
        this.repository = repository;
    }

    @Override
    public Reservation save(Reservation source) {
        Reservation target = super.save(source);

        ReservationReminder reminder = reservationHelper.getReminder(target);
        Notification notification = new Notification();
        notification.setSubject("預約申請通知");
        notification.setToName(target.getUnderTaker().getName());
        notification.setToEmail(target.getUnderTaker().getEmail());
        notification.getModel().put("main", target);
        notification.getModel().put("reminder", reminder);
        notification.setTemplate("default/email/reservation-new.ftl");
        notificationService.sendMail(notification);
        return target;
    }

    @Override
    public Reservation fetchAndUpdateBy(Reservation source) {
        if (source == null) {
            return null;
        }

        if (null == source.getAppDate()) {
            source.setAppDate(LocalDate.now());
        }

        BeanTool.mergeEntityTypeFields(source, sysConfigService, "appType");
        BeanTool.mergeEntityTypeFields(
            source,
            contryCodeService,
            "zapCity",
            "zapTown",
            "zapVillage",
            "conCity",
            "conTown",
            "conVillage");
        BeanTool.mergeEntityTypeFields(source, userService, "underTaker");

        // 如果沒指定村里幹事，則由系統決定
        if (null == source.getUnderTaker()) {
            source.setUnderTaker(
                publicServantService.findRecommendFirstOfficer(
                    source.getZapTown(),
                    source.getZapVillage()));
        }

        if (StringUtils.isEmpty(source.getId())) {
            source.setId(null);
            source.setNo(getNextNo());
            return source;
        }

        Reservation target = repository.findOne(source.getId());
        BeanUtils.copyProperties(source, target, EXCLUDE_PROPERTIES);
        return target;
    }

    @Override
    public String getNextNo() {
        String year = DateUtils.format(LocalDate.now(), DateUtils.EEE);
        String prefix = String.format("%s%s", year, AppType.預約案件.getCode());
        String lastNo = repository.findLastNoByPrefix(prefix);
        int nextNo = 1;
        if (!StringUtils.isEmpty(lastNo)) {
            nextNo = Integer.parseInt(StringUtils.substring(lastNo, 5), 10) + 1;
        }
        return String.format("%s%05d", prefix, nextNo);
    }

    @Override
    public List<Reservation> findAllByUnderTakerIdAndStatus(
        String id,
        ReservationStatusType status) {
        return repository.findAllByUnderTakerIdAndStatus(id, status);
    }

    @Override
    public Reservation takeCaseById(String id) {
        Reservation target = findOne(id);
        Objects.requireNonNull(target);
        if (target.getStatus() == ReservationStatusType.提出申請) {
            target.setStatus(ReservationStatusType.案件接收);
            target = repository.save(target);
        }
        return target;
    }

    @Override
    public Reservation closeCaseById(String id) {
        Reservation target = findOne(id);
        Objects.requireNonNull(target);
        if (target.getStatus() != ReservationStatusType.結案) {
            target.setStatus(ReservationStatusType.結案);
            target.setCloseDate(LocalDate.now());
            target = repository.save(target);
        }
        return target;
    }

}
