package com.tist.util;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.chrono.MinguoChronology;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;

/**
 * 日期工具
 * 
 * @author Franky
 */
public class DateUtils {

    /**
     * 支援的格式
     */
    private static final Map<String, DateTimeFormatter> FORMATS = new HashMap<>();

    /**
     * yyy年mm月dd日
     */
    public static final String EEEMMDD_SAY = "\\d{3}年\\d{2}月\\d{2}日";

    /**
     * yyy年MM月dd日 kk時mm分
     */
    public static final String EEEMMDD_KKMM_SAY = "\\d{3}年\\d{2}月\\d{2}日 \\d{2}時\\d{2}分";

    /**
     * 民國年/月/日_時:分:秒 格式(_表示半形空白)
     */
    public static final String EEEMMDD_KKMMSS_LONG = "\\d{3}/\\d{2}/\\d{2} \\d{2}:\\d{2}:\\d{2}";

    /**
     * 民國年/月/日時:分:秒 格式
     */
    public static final String EEEMMDDKKMMSS_LONG = "\\d{3}/\\d{2}/\\d{2}\\d{2}:\\d{2}:\\d{2}";

    /**
     * 民國年年/月/日_時:分 格式(_表示半形空白)
     */
    public static final String EEEMMDD_KKMM_LONG = "\\d{3}/\\d{2}/\\d{2} \\d{2}:\\d{2}";

    /**
     * 民國年年/月/日時:分 格式
     */
    public static final String EEEMMDDKKMM_LONG = "\\d{3}/\\d{2}/\\d{2}\\d{2}:\\d{2}";

    /**
     * 西元年/月/日 格式
     */
    public static final String YYYYMMDD_LONG = "\\d{4}/\\d{2}/\\d{2}";

    /**
     * 民國年/月/日 格式
     */
    public static final String EEEMMDD_LONG = "\\d{3}/\\d{2}/\\d{2}";

    /**
     * 民國年月日時:分:秒 格式
     */
    public static final String EEEMMDDKKMMSS_COLON = "\\d{9}:\\d{2}:\\d{2}";

    /**
     * 民國年月日時:分 格式
     */
    public static final String EEEMMDDKKMM_COLON = "\\d{9}:\\d{2}";

    /**
     * 西元年月日時分秒 格式
     */
    public static final String YYYYMMDDKKMMSS = "\\d{14}";

    /**
     * 民國年月日時分秒 格式
     */
    public static final String EEEMMDDKKMMSS = "\\d{13}";

    /**
     * 民國年月日時分 格式
     */
    public static final String EEEMMDDKKMM = "\\d{11}";

    /**
     * 西元年月日 格式
     */
    public static final String YYYYMMDD = "\\d{8}";

    /**
     * 民國年月日 格式
     */
    public static final String EEEMMDD = "\\d{7}";

    /**
     * 時分 格式
     */
    public static final String KKMM = "\\d{4}";

    /**
     * 時:分 格式
     */
    public static final String KKMM_COLON = "\\d{2}:\\d{2}";

    /** 民國年 格式 */
    public static final String EEE = "\\d{3}";

    private DateUtils() {

    }

    private static DateTimeFormatter createMinguoFormatter(String pattern) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern, Locale.TAIWAN);
        return formatter.withChronology(MinguoChronology.INSTANCE);
    }

    private static DateTimeFormatter createFormatter(String pattern) {
        return DateTimeFormatter.ofPattern(pattern, Locale.TAIWAN);
    }

    static {
        FORMATS.put(EEEMMDD_SAY, createMinguoFormatter("yyy年MM月dd日"));
        FORMATS.put(EEEMMDD_KKMM_SAY, createMinguoFormatter("yyy年MM月dd日 kk時mm分"));
        FORMATS.put(EEEMMDD_KKMMSS_LONG, createMinguoFormatter("yyy/MM/dd kk:mm:ss"));
        FORMATS.put(EEEMMDDKKMMSS_LONG, createMinguoFormatter("yyy/MM/ddkk:mm:ss"));
        FORMATS.put(EEEMMDD_KKMM_LONG, createMinguoFormatter("yyy/MM/dd kk:mm"));
        FORMATS.put(EEEMMDDKKMM_LONG, createMinguoFormatter("yyy/MM/ddkk:mm"));
        FORMATS.put(YYYYMMDD_LONG, createFormatter("yyyy/MM/dd"));
        FORMATS.put(EEEMMDD_LONG, createMinguoFormatter("yyy/MM/dd"));
        FORMATS.put(EEEMMDDKKMMSS_COLON, createMinguoFormatter("yyyMMddkk:mm:ss"));
        FORMATS.put(EEEMMDDKKMM_COLON, createMinguoFormatter("yyyMMddkk:mm"));
        FORMATS.put(YYYYMMDDKKMMSS, createFormatter("yyyyMMddkkmmss"));
        FORMATS.put(EEEMMDDKKMMSS, createMinguoFormatter("yyyMMddkkmmss"));
        FORMATS.put(EEEMMDDKKMM, createMinguoFormatter("yyyMMddkkmm"));
        FORMATS.put(YYYYMMDD, createFormatter("yyyyMMdd"));
        FORMATS.put(EEEMMDD, createMinguoFormatter("yyyMMdd"));
        FORMATS.put(EEE, createMinguoFormatter("yyy"));
    }

    /**
     * 解析日期字串
     * 
     * @param dateString
     *            日期字串
     * @return
     */
    public static LocalDate parseLocalDate(String dateString) {
        LocalDate date = null;

        if (StringUtils.isEmpty(dateString)) {
            return date;
        }

        for (String regexp : FORMATS.keySet()) {
            if (dateString.matches(regexp)) {
                date = parseLocalDate(dateString, regexp);
                break;
            }
        }
        return date;
    }

    /**
     * 解析日期字串
     * 
     * @param dateString
     *            日期字串
     * @return
     */
    public static LocalDateTime parseLocalDateTime(String dateString) {
        LocalDateTime dateTime = null;

        if (StringUtils.isEmpty(dateString)) {
            return dateTime;
        }

        for (String regexp : FORMATS.keySet()) {
            if (dateString.matches(regexp)) {
                dateTime = parseLocalDateTime(dateString, regexp);
                break;
            }
        }
        return dateTime;
    }

    /**
     * 解析日期字串
     * 
     * @param dateString
     *            日期字串
     * @param format
     *            格式
     * @return
     */
    public static LocalDate parseLocalDate(String dateString, String format) {
        return LocalDate.parse(dateString, FORMATS.get(format));
    }

    /**
     * 解析日期
     * 
     * @param dateString
     * @param format
     * @return
     */
    public static LocalDateTime parseLocalDateTime(String dateString, String format) {
        return LocalDateTime.parse(dateString, FORMATS.get(format));
    }

    /**
     * 格式化
     * 
     * @param date
     * @param format
     * @return
     */
    public static String format(Object date, String format) {
        String result = "";
        if (date instanceof LocalDate) {
            result = format((LocalDate) date, format);
        } else if (date instanceof LocalDateTime) {
            result = format((LocalDateTime) date, format);
        }
        return result;
    }

    /**
     * 格式化
     * 
     * @param date
     * @param format
     * @return
     */
    public static String format(LocalDate date, String format) {
        DateTimeFormatter formatter = FORMATS.get(format);
        return formatter.format(date);
    }

    /**
     * 取得formatter
     * 
     * @param format
     * @return
     */
    public static DateTimeFormatter getFormatter(String format) {
        return FORMATS.get(format);
    }

    /**
     * 格式化
     * 
     * @param date
     * @return
     */
    public static String format(LocalDate date) {
        return format(date, EEEMMDD_LONG);
    }

    /**
     * 格式化
     * 
     * @param date
     * @param format
     * @return
     */
    public static String format(LocalDateTime date, String format) {
        DateTimeFormatter formatter = FORMATS.get(format);
        return formatter.format(date);
    }

    /**
     * 格式化
     * 
     * @param dateTime
     * @return
     */
    public static String format(LocalDateTime dateTime) {
        return format(dateTime, EEEMMDD_KKMMSS_LONG);
    }

    /**
     * 將LocalDate轉換成Date
     * 
     * @param localDate
     * @return
     */
    public static Date asDate(LocalDate localDate) {
        return Date
            .from(localDate.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant());
    }

    /**
     * 將LocalDateTime轉換成Date
     * 
     * @param localDateTime
     * @return
     */
    public static Date asDate(LocalDateTime localDateTime) {
        return Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant());
    }

    /**
     * 將Date轉換成LocalDate
     * 
     * @param date
     * @return
     */
    public static LocalDate asLocalDate(Date date) {
        return Instant
            .ofEpochMilli(date.getTime())
            .atZone(ZoneId.systemDefault())
            .toLocalDate();
    }

    /**
     * 將Date轉換成LocalDateTime
     * 
     * @param date
     * @return
     */
    public static LocalDateTime asLocalDateTime(Date date) {
        return Instant
            .ofEpochMilli(date.getTime())
            .atZone(ZoneId.systemDefault())
            .toLocalDateTime();
    }
}
