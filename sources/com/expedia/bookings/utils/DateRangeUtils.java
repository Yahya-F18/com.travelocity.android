package com.expedia.bookings.utils;

import android.content.Context;
import android.content.res.Resources;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.utils.time.JodaUtils;
import com.expedia.bookings.utils.time.LocaleBasedDateFormatUtils;
import com.expedia.creditcard.utils.CreditCardTimerFormatter;
import java.util.Locale;
import jr3.C37921a;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import org.joda.time.LocalTime;
import org.joda.time.Minutes;
import org.joda.time.ReadableInstant;
import org.joda.time.ReadablePartial;

/* compiled from: DateRangeUtils.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0007J\"\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\nH\u0007J,\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u0016J\u0018\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0007J\u0018\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J \u0010\u001c\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001bH\u0003J\u0018\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0005H\u0007J\u0016\u0010%\u001a\u00020\n2\u0006\u0010&\u001a\u00020\f2\u0006\u0010$\u001a\u00020\u0005J\u001a\u0010'\u001a\u0004\u0018\u00010\n2\u0006\u0010(\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\fH\u0007J\u0016\u0010'\u001a\u00020\n2\u0006\u0010&\u001a\u00020\f2\u0006\u0010(\u001a\u00020\u0005J\u0018\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020+H\u0007J\u0018\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020-2\u0006\u0010,\u001a\u00020-H\u0007J\u0010\u0010.\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J(\u0010/\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u00100\u001a\u00020\u0005H\u0002R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087D¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u00061"}, m122960d2 = {"Lcom/expedia/bookings/utils/DateRangeUtils;", "", "<init>", "()V", "FLAGS_TIME_FORMAT", "", "getFLAGS_TIME_FORMAT$annotations", "getFLAGS_TIME_FORMAT", "()I", "formatPackageDateRangeContDesc", "", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "checkinDate", "checkoutDate", "formatPackageDateRange", "formatDateRange", "", "start", "Lorg/joda/time/LocalDate;", "end", "showSameMonths", "", "formatTime", "context", "Landroid/content/Context;", "time", "Lorg/joda/time/LocalTime;", "formatTimeInterval", "timeInterval", "Lcom/expedia/bookings/utils/LocalTimeInterval;", "startTime", "endTime", "formatDuration", "r", "Landroid/content/res/Resources;", "durationMins", "formatDurationDaysHoursMinutes", "stringProvider", "getDurationContDescDaysHoursMins", "durationMinutes", "getMinutesBetween", "cal1", "Lorg/joda/time/ReadableInstant;", "cal2", "Lorg/joda/time/ReadablePartial;", "getDateString", "formatPackageDateRangeTemplate", "stringResID", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DateRangeUtils {
    public static final int $stable = 0;

    @NotNull
    public static final DateRangeUtils INSTANCE = new DateRangeUtils();
    private static final int FLAGS_TIME_FORMAT = 1;

    private DateRangeUtils() {
    }

    public static /* synthetic */ CharSequence formatDateRange$default(DateRangeUtils dateRangeUtils, StringSource stringSource, LocalDate localDate, LocalDate localDate2, boolean z14, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            localDate2 = null;
        }
        if ((i14 & 8) != 0) {
            z14 = false;
        }
        return dateRangeUtils.formatDateRange(stringSource, localDate, localDate2, z14);
    }

    @JvmStatic
    @NotNull
    public static final String formatDuration(@NotNull Resources r14, int durationMins) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(r14, "r");
        int iAbs = Math.abs(durationMins % 60);
        int iAbs2 = Math.abs(durationMins / 60);
        if (iAbs2 > 0 && iAbs > 0) {
            String string = r14.getString(C10001R.string.hours_minutes_template, Integer.valueOf(iAbs2), Integer.valueOf(iAbs));
            Intrinsics.m123812g(string);
            return string;
        }
        if (iAbs2 > 0) {
            String string2 = r14.getString(C10001R.string.hours_template, Integer.valueOf(iAbs2));
            Intrinsics.m123812g(string2);
            return string2;
        }
        if (iAbs < 0) {
            return "";
        }
        String string3 = r14.getString(C10001R.string.minutes_template, Integer.valueOf(iAbs));
        Intrinsics.m123812g(string3);
        return string3;
    }

    @JvmStatic
    @NotNull
    public static final String formatPackageDateRange(@NotNull StringSource stringSource, @NotNull String checkinDate, String checkoutDate) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(checkinDate, "checkinDate");
        return checkoutDate == null ? "" : INSTANCE.formatPackageDateRangeTemplate(stringSource, checkinDate, checkoutDate, C10001R.string.start_dash_end_date_range_TEMPLATE);
    }

    @JvmStatic
    @NotNull
    public static final String formatPackageDateRangeContDesc(@NotNull StringSource stringSource, @NotNull String checkinDate, @NotNull String checkoutDate) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(checkinDate, "checkinDate");
        Intrinsics.checkNotNullParameter(checkoutDate, "checkoutDate");
        return INSTANCE.formatPackageDateRangeTemplate(stringSource, checkinDate, checkoutDate, C10001R.string.start_to_end_date_range_cont_desc_TEMPLATE);
    }

    private final String formatPackageDateRangeTemplate(StringSource stringSource, String checkinDate, String checkoutDate, int stringResID) {
        LocalDate localDateYyyyMMddToLocalDate = ApiDateUtils.yyyyMMddToLocalDate(checkinDate);
        Intrinsics.checkNotNullExpressionValue(localDateYyyyMMddToLocalDate, "yyyyMMddToLocalDate(...)");
        String strDateTimeToEEEMMMdyyyy = LocaleBasedDateFormatUtils.dateTimeToEEEMMMdyyyy(localDateYyyyMMddToLocalDate);
        LocalDate localDateYyyyMMddToLocalDate2 = ApiDateUtils.yyyyMMddToLocalDate(checkoutDate);
        Intrinsics.checkNotNullExpressionValue(localDateYyyyMMddToLocalDate2, "yyyyMMddToLocalDate(...)");
        return stringSource.template(stringResID).put("startdate", strDateTimeToEEEMMMdyyyy).put("enddate", LocaleBasedDateFormatUtils.dateTimeToEEEMMMdyyyy(localDateYyyyMMddToLocalDate2)).format().toString();
    }

    @JvmStatic
    @NotNull
    public static final String formatTime(@NotNull Context context, @NotNull LocalTime time) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(time, "time");
        String str = JodaUtils.format(time, LocaleBasedDateFormatUtils.getDeviceTimeFormat(context));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @JvmStatic
    @NotNull
    public static final String formatTimeInterval(@NotNull Context context, @NotNull LocalTimeInterval timeInterval) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(timeInterval, "timeInterval");
        return formatTimeInterval(context, timeInterval.getStartTime(), timeInterval.getEndTime());
    }

    private final String getDateString(LocalDate start) {
        return LocaleBasedDateFormatUtils.localDateToMMMd(start);
    }

    @JvmStatic
    public static final String getDurationContDescDaysHoursMins(int durationMinutes, @NotNull StringSource stringProvider) {
        Intrinsics.checkNotNullParameter(stringProvider, "stringProvider");
        if (durationMinutes <= 0) {
            return null;
        }
        int iAbs = Math.abs(durationMinutes % 60);
        int iAbs2 = Math.abs((durationMinutes / 60) % 24);
        int iAbs3 = Math.abs((durationMinutes / 24) / 60);
        if (iAbs3 > 0 && iAbs2 > 0 && iAbs > 0) {
            return stringProvider.template(C10001R.string.flight_duration_days_hours_minutes_cont_desc_TEMPLATE).put("days", stringProvider.template(C10001R.plurals.flight_duration_days_cont_desc_TEMPLATE, iAbs3).put("days", iAbs3).format().toString()).put("hours", stringProvider.template(C10001R.plurals.flight_duration_hours_cont_desc_TEMPLATE, iAbs2).put("hours", iAbs2).format().toString()).put(CreditCardTimerFormatter.MINUTES_KEY, stringProvider.template(C10001R.plurals.flight_duration_minutes_cont_desc_TEMPLATE, iAbs).put(CreditCardTimerFormatter.MINUTES_KEY, iAbs).format().toString()).format().toString();
        }
        if (iAbs3 > 0 && iAbs2 > 0) {
            return stringProvider.template(C10001R.string.flight_duration_days_hours_cont_desc_TEMPLATE).put("days", stringProvider.template(C10001R.plurals.flight_duration_days_cont_desc_TEMPLATE, iAbs3).put("days", iAbs3).format().toString()).put("hours", stringProvider.template(C10001R.plurals.flight_duration_hours_cont_desc_TEMPLATE, iAbs2).put("hours", iAbs2).format().toString()).format().toString();
        }
        if (iAbs3 > 0 && iAbs > 0) {
            return stringProvider.template(C10001R.string.flight_duration_days_minutes_cont_desc_TEMPLATE).put("days", stringProvider.template(C10001R.plurals.flight_duration_days_cont_desc_TEMPLATE, iAbs3).put("days", iAbs3).format().toString()).put(CreditCardTimerFormatter.MINUTES_KEY, stringProvider.template(C10001R.plurals.flight_duration_minutes_cont_desc_TEMPLATE, iAbs).put(CreditCardTimerFormatter.MINUTES_KEY, iAbs).format().toString()).format().toString();
        }
        if (iAbs3 > 0) {
            return stringProvider.template(C10001R.plurals.flight_duration_days_cont_desc_TEMPLATE, iAbs3).put("days", iAbs3).format().toString();
        }
        if (iAbs2 <= 0 || iAbs <= 0) {
            return iAbs2 > 0 ? stringProvider.template(C10001R.plurals.flight_duration_hours_cont_desc_TEMPLATE, iAbs2).put("hours", iAbs2).format().toString() : iAbs > 0 ? stringProvider.template(C10001R.plurals.flight_duration_minutes_cont_desc_TEMPLATE, iAbs).put(CreditCardTimerFormatter.MINUTES_KEY, iAbs).format().toString() : "";
        }
        return stringProvider.template(C10001R.string.flight_duration_hours_minutes_cont_desc_TEMPLATE).put("hours", stringProvider.template(C10001R.plurals.flight_duration_hours_cont_desc_TEMPLATE, iAbs2).put("hours", iAbs2).format().toString()).put(CreditCardTimerFormatter.MINUTES_KEY, stringProvider.template(C10001R.plurals.flight_duration_minutes_cont_desc_TEMPLATE, iAbs).put(CreditCardTimerFormatter.MINUTES_KEY, iAbs).format().toString()).format().toString();
    }

    public static final int getFLAGS_TIME_FORMAT() {
        return FLAGS_TIME_FORMAT;
    }

    @JvmStatic
    public static final int getMinutesBetween(@NotNull ReadableInstant cal1, @NotNull ReadableInstant cal2) {
        Intrinsics.checkNotNullParameter(cal1, "cal1");
        Intrinsics.checkNotNullParameter(cal2, "cal2");
        return Minutes.minutesBetween(cal1, cal2).getMinutes();
    }

    @NotNull
    public final CharSequence formatDateRange(@NotNull StringSource stringSource, @NotNull LocalDate start, LocalDate end, boolean showSameMonths) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(start, "start");
        String dateString = getDateString(start);
        if (end == null || Intrinsics.m123810e(start, end)) {
            return dateString;
        }
        return stringSource.template(C10001R.string.start_dash_end_date_range_TEMPLATE).put("startdate", dateString).put("enddate", (showSameMonths || start.getMonthOfYear() != end.getMonthOfYear()) ? getDateString(end) : LocaleBasedDateFormatUtils.localDateToDayOfTheMonth(end)).format();
    }

    @NotNull
    public final String formatDurationDaysHoursMinutes(@NotNull StringSource stringProvider, int durationMins) {
        Intrinsics.checkNotNullParameter(stringProvider, "stringProvider");
        if (durationMins < 0) {
            return "";
        }
        int iAbs = Math.abs(durationMins % 60);
        int iAbs2 = Math.abs((durationMins / 60) % 24);
        int iAbs3 = Math.abs((durationMins / 24) / 60);
        return (iAbs3 <= 0 || iAbs2 <= 0 || iAbs <= 0) ? (iAbs3 <= 0 || iAbs2 <= 0) ? (iAbs3 <= 0 || iAbs <= 0) ? iAbs3 > 0 ? stringProvider.fetchWithPhrase(C10001R.string.flight_duration_days_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("days", String.valueOf(iAbs3)))) : (iAbs2 <= 0 || iAbs <= 0) ? iAbs2 > 0 ? stringProvider.fetchWithPhrase(C10001R.string.flight_duration_hours_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("hours", String.valueOf(iAbs2)))) : iAbs > 0 ? stringProvider.fetchWithPhrase(C10001R.string.flight_duration_minutes_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a(CreditCardTimerFormatter.MINUTES_KEY, String.valueOf(iAbs)))) : "" : stringProvider.fetchWithPhrase(C10001R.string.flight_duration_hours_minutes_TEMPLATE, C41077t.m123594n(TuplesKt.m122991a("hours", String.valueOf(iAbs2)), TuplesKt.m122991a(CreditCardTimerFormatter.MINUTES_KEY, String.valueOf(iAbs)))) : stringProvider.fetchWithPhrase(C10001R.string.flight_duration_days_minutes_TEMPLATE, C41077t.m123594n(TuplesKt.m122991a("days", String.valueOf(iAbs3)), TuplesKt.m122991a(CreditCardTimerFormatter.MINUTES_KEY, String.valueOf(iAbs)))) : stringProvider.fetchWithPhrase(C10001R.string.flight_duration_days_hours_TEMPLATE, C41077t.m123594n(TuplesKt.m122991a("days", String.valueOf(iAbs3)), TuplesKt.m122991a("hours", String.valueOf(iAbs2)))) : stringProvider.fetchWithPhrase(C10001R.string.flight_duration_days_hours_minutes_TEMPLATE, C41077t.m123594n(TuplesKt.m122991a("days", String.valueOf(iAbs3)), TuplesKt.m122991a("hours", String.valueOf(iAbs2)), TuplesKt.m122991a(CreditCardTimerFormatter.MINUTES_KEY, String.valueOf(iAbs))));
    }

    @JvmStatic
    private static final String formatTimeInterval(Context context, LocalTime startTime, LocalTime endTime) {
        String time = formatTime(context, startTime);
        return C37921a.m113651c(context, C10001R.string.date_time_range_TEMPLATE).m113662l("from_date_time", time).m113662l("to_date_time", formatTime(context, endTime)).m113657b().toString();
    }

    @JvmStatic
    public static final int getMinutesBetween(@NotNull ReadablePartial cal1, @NotNull ReadablePartial cal2) {
        Intrinsics.checkNotNullParameter(cal1, "cal1");
        Intrinsics.checkNotNullParameter(cal2, "cal2");
        return Minutes.minutesBetween(cal1, cal2).getMinutes();
    }

    @JvmStatic
    public static /* synthetic */ void getFLAGS_TIME_FORMAT$annotations() {
    }

    @NotNull
    public final String getDurationContDescDaysHoursMins(@NotNull StringSource stringProvider, int durationMinutes) {
        Intrinsics.checkNotNullParameter(stringProvider, "stringProvider");
        if (durationMinutes <= 0) {
            return "";
        }
        int iAbs = Math.abs(durationMinutes % 60);
        int iAbs2 = Math.abs((durationMinutes / 60) % 24);
        int iAbs3 = Math.abs((durationMinutes / 24) / 60);
        if (iAbs3 > 0 && iAbs2 > 0 && iAbs > 0) {
            String string = stringProvider.template(C10001R.plurals.flight_duration_days_cont_desc_TEMPLATE, iAbs3).put("days", iAbs3).format().toString();
            String string2 = stringProvider.template(C10001R.plurals.flight_duration_hours_cont_desc_TEMPLATE, iAbs2).put("hours", iAbs2).format().toString();
            return stringProvider.template(C10001R.string.flight_duration_days_hours_minutes_cont_desc_TEMPLATE).put("days", string).put("hours", string2).put(CreditCardTimerFormatter.MINUTES_KEY, stringProvider.template(C10001R.plurals.flight_duration_minutes_cont_desc_TEMPLATE, iAbs).put(CreditCardTimerFormatter.MINUTES_KEY, iAbs).format().toString()).format().toString();
        }
        if (iAbs3 > 0 && iAbs2 > 0) {
            String string3 = stringProvider.template(C10001R.plurals.flight_duration_days_cont_desc_TEMPLATE, iAbs3).put("days", iAbs3).format().toString();
            return stringProvider.template(C10001R.string.flight_duration_days_hours_cont_desc_TEMPLATE).put("days", string3).put("hours", stringProvider.template(C10001R.plurals.flight_duration_hours_cont_desc_TEMPLATE, iAbs2).put("hours", iAbs2).format().toString()).format().toString();
        }
        if (iAbs3 > 0 && iAbs > 0) {
            String string4 = stringProvider.template(C10001R.plurals.flight_duration_days_cont_desc_TEMPLATE, iAbs3).put("days", iAbs3).format().toString();
            return stringProvider.template(C10001R.string.flight_duration_days_minutes_cont_desc_TEMPLATE).put("days", string4).put(CreditCardTimerFormatter.MINUTES_KEY, stringProvider.template(C10001R.plurals.flight_duration_minutes_cont_desc_TEMPLATE, iAbs).put(CreditCardTimerFormatter.MINUTES_KEY, iAbs).format().toString()).format().toString();
        }
        if (iAbs3 > 0) {
            return stringProvider.template(C10001R.plurals.flight_duration_days_cont_desc_TEMPLATE, iAbs3).put("days", iAbs3).format().toString();
        }
        if (iAbs2 > 0 && iAbs > 0) {
            String string5 = stringProvider.template(C10001R.plurals.flight_duration_hours_cont_desc_TEMPLATE, iAbs2).put("hours", iAbs2).format().toString();
            return stringProvider.template(C10001R.string.flight_duration_hours_minutes_cont_desc_TEMPLATE).put("hours", string5).put(CreditCardTimerFormatter.MINUTES_KEY, stringProvider.template(C10001R.plurals.flight_duration_minutes_cont_desc_TEMPLATE, iAbs).put(CreditCardTimerFormatter.MINUTES_KEY, iAbs).format().toString()).format().toString();
        }
        if (iAbs2 > 0) {
            return stringProvider.template(C10001R.plurals.flight_duration_hours_cont_desc_TEMPLATE, iAbs2).put("hours", iAbs2).format().toString();
        }
        if (iAbs <= 0) {
            return "";
        }
        return stringProvider.template(C10001R.plurals.flight_duration_minutes_cont_desc_TEMPLATE, iAbs).put(CreditCardTimerFormatter.MINUTES_KEY, iAbs).format().toString();
    }
}
