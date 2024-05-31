package com.tist.util;

import java.time.LocalDate;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;

import org.springframework.stereotype.Component;

import com.tist.domain.Reservation;
import com.tist.domain.ReservationReminder;
import com.tist.domain.ReservationStatusType;
import com.tist.domain.SysConfig;
import com.tist.service.ReservationReminderService;

/**
 * 預約案件稽催小幫手
 * 
 * @author Franky
 */
@Component("com.tist.util.ReservationHelper")
public class ReservationHelper {

    private Map<SysConfig, ReservationReminder> reminders;

    @Resource
    private ReservationReminderService reservationReminderService;

    @PostConstruct
    public void init() {
        reminders = reservationReminderService.findAll().stream().collect(
            Collectors.toMap(ReservationReminder::getAppType, r -> r));
    }

    public ReservationReminder getReminder(Reservation reservation) {
        return reminders.get(reservation.getAppType());
    }

    /**
     * 該預約案件是否已達必須回覆給申請人的期限
     * 
     * @param reservation
     * @return
     */
    public boolean isMustResponse(Reservation reservation) {
        LocalDate mustResponseDate = getMustResponseDate(reservation);
        return mustResponseDate != null
            && mustResponseDate.isBefore(LocalDate.now())
            && reservation.getStatus() == ReservationStatusType.提出申請;
    }

    /**
     * 該預約案件是否幾近逾期
     * 
     * @param reservation
     * @return
     */
    public boolean isAlmostExpire(Reservation reservation) {
        LocalDate mustPreNotifyDate = getMustPreNotifyDate(reservation);
        return mustPreNotifyDate != null
            && mustPreNotifyDate.isEqual(LocalDate.now())
            && reservation.getStatus() != ReservationStatusType.結案;
    }

    /**
     * 該預約案件是否已逾期
     * 
     * @param reservation
     * @return
     */
    public boolean isExpired(Reservation reservation) {
        LocalDate mustCompleteDate = getMustCompleteDate(reservation);
        return mustCompleteDate != null && mustCompleteDate.isBefore(LocalDate.now());
    }

    /**
     * 取得該預約案件的處理日期的期限
     * 
     * @param reservation
     * @return
     */
    public LocalDate getMustResponseDate(Reservation reservation) {
        Objects.requireNonNull(reservation);
        ReservationReminder reminder = reminders.get(reservation.getAppType());
        Objects.requireNonNull(reminder);
        LocalDate mustResponseDate = LocalDate.now();
        if (reminder.getMaxResponseDays() != null && reminder.getMaxResponseDays() > 0) {
            mustResponseDate = reservation
                .getAppDate()
                .plusDays(reminder.getMaxResponseDays());
        }
        return mustResponseDate;
    }

    /**
     * 取得逾期前通知的日期
     * 
     * @param reservation
     * @return
     */
    public LocalDate getMustPreNotifyDate(Reservation reservation) {
        Objects.requireNonNull(reservation);
        ReservationReminder reminder = reminders.get(reservation.getAppType());
        Objects.requireNonNull(reminder);
        LocalDate mustPreNotifyDate = null;
        if (reminder.getPreNotifyDays() != null
            && Boolean.TRUE.equals(reminder.getEnableNotify())) {
            mustPreNotifyDate = getMustCompleteDate(reservation)
                .minusDays(reminder.getPreNotifyDays());
        }
        return mustPreNotifyDate;
    }

    /**
     * 取得處理期限
     * 
     * @param reservation
     * @return
     */
    public LocalDate getMustCompleteDate(Reservation reservation) {
        Objects.requireNonNull(reservation);
        ReservationReminder reminder = reminders.get(reservation.getAppType());
        Objects.requireNonNull(reminder);
        LocalDate mustCompleteDate = LocalDate.now();
        if (reminder.getMaxResponseDays() != null && reminder.getMaxResponseDays() > 0) {
            mustCompleteDate = reservation.getAppDate().plusDays(
                reminder.getMaxResponseDays() + reminder.getMaxApplyDays());
        }
        return mustCompleteDate;
    }
}
