package com.ujfang111.jcconf2025.demo.common.date;

import lombok.NonNull;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.math.NumberUtils;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.Objects;
import java.util.function.Predicate;

import static com.ujfang111.jcconf2025.demo.common.date.StaticDateTimeFormatter.YYYMMDD;
import static com.ujfang111.jcconf2025.demo.common.date.StaticDateTimeFormatter.YYYYMMDD;
import static java.math.RoundingMode.HALF_UP;
import static java.time.ZoneId.systemDefault;
import static java.util.Date.from;
import static org.springframework.util.Assert.isTrue;
import static org.springframework.util.Assert.notNull;

public class DateUtils {
  private DateUtils() {
    throw new UnsupportedOperationException();
  }

  public static final Comparator<LocalDate> LOCALDATE_COMPARATOR = LocalDate::compareTo;


  public enum TenorCalType {
    BY_DATE {
      @Override
      public BigDecimal calculate(LocalDate tradeDate, LocalDate maturityDate) {
        return new BigDecimal(ChronoUnit.DAYS.between(tradeDate, maturityDate));
      }
    }, BY_MONTH {
      @Override
      public BigDecimal calculate(LocalDate tradeDate, LocalDate maturityDate) {
        return BigDecimal.valueOf(((double) ChronoUnit.DAYS.between(tradeDate, maturityDate)) / 31)
            .setScale(1, HALF_UP);
      }
    };

    public abstract BigDecimal calculate(LocalDate tradeDate, LocalDate maturityDate);
  }

  public static LocalDate asLocalDate(Date date) {
    if (date instanceof java.sql.Date exactDate)
      return exactDate.toLocalDate();

    Instant instant = date.toInstant();
    ZonedDateTime zdt = instant.atZone(systemDefault());
    return zdt.toLocalDate();
  }

  public static Date asDate(LocalDate localDate) {
    if (localDate == null) {
      return null;
    }

    return from(localDate.atStartOfDay(systemDefault()).toInstant());
  }

  public static Date asDateTime(LocalDateTime localDateTime) {
    if (localDateTime == null) {
      return null;
    }

    return from(localDateTime.atZone(systemDefault()).toInstant());
  }

  public static LocalDate asLocalDate(String source, DateTimeFormatter... formatters) {
    if (StringUtils.isEmpty(source))
      return null;
    DateTimeParseException currentException = null;
    for (DateTimeFormatter formatter : formatters) {
      try {
        return LocalDate.parse(source, formatter);
      } catch (DateTimeParseException e) {
        currentException = e;
      }
    }

    throw currentException != null ?
        currentException :
        new RuntimeException(String.format("Text '%s' could not be parsed.", source));
  }

  public static LocalDateTime asLocalDateTime(String source, DateTimeFormatter... formatters) {
    DateTimeParseException currentException = null;
    for (DateTimeFormatter formatter : formatters) {
      try {
        return LocalDateTime.parse(source, formatter);
      } catch (DateTimeParseException e) {
        currentException = e;
      }
    }

    throw currentException != null ?
        currentException :
        new RuntimeException(String.format("Text '%s' could not be parsed.", source));
  }

  public static LocalDate min(LocalDate... dates) {
    return min(it -> true, dates);
  }

  public static LocalDate min(Predicate<LocalDate> filter, LocalDate... dates) {
    notNull(filter, "'filter' cannot be null");

    return Arrays.stream(dates).filter(Objects::nonNull).filter(filter).min(LOCALDATE_COMPARATOR)
        .orElse(null);
  }

  public static LocalDate convertRocDateYm(String yyymm) {
    isTrue(StringUtils.length(yyymm) == 5, "Roc Date should be YYYMM");
    return convertRocDate(StringUtils.join(yyymm, "01"));
  }

  public static LocalDate convertRocDate(String yyymmdd) {
    isTrue(StringUtils.length(yyymmdd) == 7, "Roc Date should be YYYMMDD");
    String year = String.valueOf(NumberUtils.createInteger(StringUtils.left(yyymmdd, 3)) + 1911);
    return LocalDate.parse(StringUtils.join(year, StringUtils.right(yyymmdd, 4)),
        DateTimeFormatter.ofPattern("yyyyMMdd"));
  }

  public static String asRocDateYm(LocalDate localDate) {
    if (Objects.isNull(localDate) || localDate.isBefore(LocalDate.of(1912, 1, 1))) {
      return StringUtils.EMPTY;
    }

    return StringUtils.join(StringUtils.leftPad(String.valueOf(localDate.getYear() - 1911), 3, "0"),
        StringUtils.leftPad(String.valueOf(localDate.getMonthValue()), 2, "0"));
  }

  public static String asRocDateYmd(LocalDate localDate) {
    if (Objects.isNull(localDate) || localDate.isBefore(LocalDate.of(1912, 1, 1))) {
      return StringUtils.EMPTY;
    }
    return localDate.plusYears(-1911).format(YYYMMDD);
  }

  public static String asDateYmd(LocalDate localDate) {
    if (Objects.isNull(localDate)) {
      return StringUtils.EMPTY;
    }
    return localDate.format(YYYMMDD);
  }

  public static LocalDate ifNull(LocalDate source, LocalDate def) {
    return source == null ? def : source;
  }

  public static LocalDate maxIfNull(LocalDate source) {
    return ifNull(source, LocalDate.MAX);
  }

  public static LocalDate minIfNull(LocalDate source) {
    return ifNull(source, LocalDate.MIN);
  }

  public static Long to8DigitsNumber(@NonNull LocalDate localDate) {
    return Long.valueOf(YYYYMMDD.format(localDate));
  }

}
