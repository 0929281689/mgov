package com.tist.service.impl;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.transaction.Transactional;

import org.apache.commons.lang.RandomStringUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.tist.bean.Notification;
import com.tist.config.MgovConfig;
import com.tist.constant.Code;
import com.tist.domain.CountryCode;
import com.tist.domain.PublicServant;
import com.tist.domain.User;
import com.tist.repository.PublicServantRepository;
import com.tist.service.CountryCodeService;
import com.tist.service.CrudServiceImpl;
import com.tist.service.DepartmentService;
import com.tist.service.DeputyService;
import com.tist.service.NotificationService;
import com.tist.service.PublicServantService;
import com.tist.service.RoleService;
import com.tist.service.UserService;
import com.tist.util.BeanTool;
import com.tist.util.PermitHelper;

@Transactional
@Service("com.tist.service.impl.PublicServantServiceImpl")
public class PublicServantServiceImpl extends CrudServiceImpl<PublicServant, String>
    implements PublicServantService {

    @Resource
    private PublicServantRepository repository;

    @Resource
    private DepartmentService departmentService;

    @Resource
    private RoleService roleService;

    @Resource
    private CountryCodeService countryCodeService;

    @Resource
    private DeputyService deputyService;

    @Resource
    private NotificationService notificationService;

    @Resource
    private UserService userService;

    @Resource
    private MgovConfig mgovConfig;

    /**
     * 不複製的屬性
     */
    private static final String[] EXCLUDE_PROPERTIES = new String[] {
        "id",
        "createUserId",
        "createTime",
        "password",
        "passwordConfirm",
        "otp",
        "otpCreateTime" };

    @PostConstruct
    public void init() {
        super.setRepository(repository);
    }

    @Override
    public PublicServant fetchAndUpdateBy(PublicServant source) {
        if (null == source) {
            return null;
        }

        if (!BeanTool.isEmpty(source, "department.id")) {
            source
                .setDepartment(departmentService.findOne(source.getDepartment().getId()));
        }
        if (source.getRoleIds() != null && !source.getRoleIds().isEmpty()) {
            source.setRoles(
                roleService
                    .findAll(source.getRoleIds())
                    .stream()
                    .collect(Collectors.toSet()));

        } else {
            source.setRoles(
                new HashSet<>(roleService.fetchAndUpdateBy(
                    source.getRoles().stream().collect(Collectors.toList()))));
        }
        source
            .getAdminAreas()
            .addAll(countryCodeService.findAll(source.getAdminAreaIds()));

        if (StringUtils.isEmpty(source.getId())) {
            source.setId(null);
            return source;
        }

        PublicServant target = repository.findOne(source.getId());
        BeanUtils.copyProperties(source, target, EXCLUDE_PROPERTIES);
        if (!StringUtils.isEmpty(source.getPassword())
            && StringUtils.equals(source.getPassword(), source.getPasswordConfirm())) {
            target.setPassword(source.getPassword());
        }
        return target;
    }

    @Cacheable(cacheNames = "permitHelper", key = "#user.id", sync = true)
    @Override
    public PermitHelper findPermitHelperByUser(User user) {
        User completeUser = findByUserId(user.getUserId());
        if (null == completeUser) {
            completeUser = userService.findByUserId(user.getUserId());
        }

        return new PermitHelper(completeUser,
            deputyService.findCurrentBusyUsersByDeputyUser(completeUser));
    }

    @Override
    public PublicServant createOtp(PublicServant publicServant) {
        publicServant
            .setOtp(StringUtils.upperCase(RandomStringUtils.random(4, true, true)));
        publicServant.setOtpCreateTime(LocalDateTime.now());
        PublicServant target = repository.save(publicServant);

        Notification notification = new Notification();
        notification.setSubject("在地行動服務平台通行碼");
        notification.setToName(target.getName());
        notification.setToEmail(target.getEmail());
        notification.getModel().put("user", publicServant);
        notification.setTemplate("default/email/otp.ftl");
        notificationService.sendMail(notification);
        return target;
    }

    @Override
    public PublicServant findRecommendFirstOfficer(
        CountryCode town,
        CountryCode village) {
        List<PublicServant> takers = repository.findAllByAdminVillage(village);
        if (!takers.isEmpty()) {
            return takers.get(ThreadLocalRandom.current().nextInt(0, takers.size()));
        }

        takers = repository.findAllByAdminTown(town);
        if (!takers.isEmpty()) {
            return takers.get(ThreadLocalRandom.current().nextInt(0, takers.size()));
        }

        return null;
    }

    @Override
    public int verifyOtp(PublicServant publicServant, String otp) {
        if (!StringUtils.equals(publicServant.getOtp(), otp)) {
            return Code.OTP_INVALID;
        }

        if (publicServant.getOtpCreateTime() == null) {
            return Code.OTP_EXPIRED;
        }

        LocalDateTime expiredTime = publicServant
            .getOtpCreateTime()
            .plusHours(mgovConfig.getOtpLifeHour());

        if (LocalDateTime.now().isAfter(expiredTime)) {
            return Code.OTP_EXPIRED;
        }

        return Code.OK;
    }

    @Override
    public PublicServant findByUserId(String userId) {
        return repository.findByUserId(userId);
    }

}
