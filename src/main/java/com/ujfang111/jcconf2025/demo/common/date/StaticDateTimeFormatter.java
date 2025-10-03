package com.ujfang111.jcconf2025.demo.common.date;

import lombok.experimental.UtilityClass;

import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;

import static java.time.temporal.ChronoField.*;

@UtilityClass
public class StaticDateTimeFormatter {
  public static final DateTimeFormatter YYYYMMDD_WITH_DASH =
    DateTimeFormatter.ofPattern("yyyy-MM-dd");

  public static final DateTimeFormatter YYYYMMDDHHMMSS_WITH_DASH =
    DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

  public static final DateTimeFormatter YYYYMMDD = DateTimeFormatter.ofPattern("yyyyMMdd");
  public static final DateTimeFormatter DDMMYYYY = DateTimeFormatter.ofPattern("ddMMyyyy");
  public static final DateTimeFormatter YYYMMDD = DateTimeFormatter.ofPattern("yyyMMdd");
  public static final DateTimeFormatter YYYYMM = DateTimeFormatter.ofPattern("yyyyMM");
  public static final DateTimeFormatter MMDDYYYY_WITH_SLASH =
    DateTimeFormatter.ofPattern("MM/dd/yyyy");
  public static final DateTimeFormatter YYYYMMDD_WITH_SLASH =
    DateTimeFormatter.ofPattern("yyyy/MM/dd");
  public static final DateTimeFormatter YYYYMMDDHHMMSS =
    DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
  public static final DateTimeFormatter YYYYMMDD_WITH_DEFAULT_TIME = new DateTimeFormatterBuilder()
    .append(YYYYMMDD_WITH_DASH).parseDefaulting(HOUR_OF_DAY, 0).parseDefaulting(MINUTE_OF_HOUR, 0)
    .parseDefaulting(SECOND_OF_MINUTE, 0).toFormatter();
  public static final DateTimeFormatter SOLAR_API_DATE_FORMAT =
    DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.S");
  public static final DateTimeFormatter ISO_LOCAL_DATE_TIME = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");
  public static final DateTimeFormatter ISO_LOCAL_DATE_TIME_ZONE = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
  public static final DateTimeFormatter ISO_8601 = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSXXX");
  public static final DateTimeFormatter SIMPLE_LOCAL_DATE_TIME = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
  public static final DateTimeFormatter DEFAULT_ISO_LOCAL_DATE_TIME = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
}

