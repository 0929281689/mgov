package com.tist.service.impl;

import java.io.InputStream;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;

import javax.annotation.Resource;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.tist.bean.Notification;
import com.tist.domain.QuartzConfig;
import com.tist.domain.ReportConfig;
import com.tist.repository.spec.AppHelpSpecification;
import com.tist.service.AppHelpService;
import com.tist.service.NotificationService;
import com.tist.service.ReportConfigService;
import com.tist.service.ReportRobotService;
import com.tist.util.ControllerUtils;
import com.tist.web.admin.DistrictReportController;

@Service("com.tist.service.impl.ReportRobotServiceImpl")
public class ReportRobotServiceImpl implements ReportRobotService {

    private static final Logger LOGGER = LoggerFactory
        .getLogger(ReportRobotServiceImpl.class);
    @Resource
    private ReportConfigService reportConfigService;

    @Resource
    private AppHelpService appHelpService;

    @Resource
    private NotificationService notificationService;

    @Scheduled(cron = "0 0 22 * * ?")
    @Override
    public void sendReport() {
        LOGGER.debug("sendReport start!");

        ReportConfig reportConfig = reportConfigService.findOne(
            "name",
            ControllerUtils.getLowerHyphen(DistrictReportController.class));
        sendReport(reportConfig);
        LOGGER.info("sendReport complete");
    }

    /**
     * 判斷系統日期是不是觸發日
     * 
     * @param eventDay
     *            觸發日，最後一天為last其餘為正常數字
     * @return
     */
    private boolean isTodayIsEventDay(String eventDay) {
        if (StringUtils.isEmpty(eventDay)) {
            return false;
        }
        int realEventDay = 0;
        if (StringUtils.equals("last", eventDay)) {
            realEventDay = LocalDate
                .now()
                .with(TemporalAdjusters.lastDayOfMonth())
                .getDayOfMonth();
        } else {
            realEventDay = Integer.parseInt(eventDay, 10);
        }
        return realEventDay == LocalDate.now().getDayOfMonth();
    }

    private LocalDate getStartDate(QuartzConfig quartzConfig) {
        LocalDate date = LocalDate.now();
        if (!StringUtils.equals("same", quartzConfig.getStartMonth())) {
            date = date.withMonth(Integer.parseInt(quartzConfig.getStartMonth(), 10));
        }
        int day = Integer.parseInt(quartzConfig.getStartDay(), 10);
        return date.withDayOfMonth(day);
    }

    @Override
    public void sendReport(ReportConfig reportConfig) {
        if (null == reportConfig || Boolean.TRUE.equals(reportConfig.getDisabled())) {
            LOGGER.debug("sendReport disabled");
            return;
        }

        for (QuartzConfig qcfg : reportConfig.getQuartzConfigs()) {
            if (!isTodayIsEventDay(qcfg.getEventDay())) {
                continue;
            }
            AppHelpSpecification.Condition condition = new AppHelpSpecification.Condition();
            condition.setAppStart(getStartDate(qcfg));
            condition.setAppStop(LocalDate.now());
            try (InputStream excelTemplate = ReportRobotServiceImpl.class
                .getResourceAsStream("/templates/report/district-report.xlsx")) {
                byte[] reportContent = appHelpService
                    .createReport(condition, excelTemplate);

                for (String email : reportConfig.getReceivers()) {
                    Notification notification = new Notification();
                    notification.setSubject("案件量化統計表");
                    notification.setToName(email);
                    notification.setToEmail(email);
                    notification.setTemplate("default/email/report.ftl");
                    notification.getAttachs().put("案件量化統計表.xlsx", reportContent);
                    notificationService.sendMail(notification);
                }
            } catch (Exception e) {
                LOGGER.error(e.getLocalizedMessage(), e);
            }
        }
    }
}
