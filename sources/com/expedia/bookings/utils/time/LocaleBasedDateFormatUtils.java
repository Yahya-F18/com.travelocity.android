package com.expedia.bookings.utils.time;

import android.content.Context;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.expedia.packages.data.PackagesConstants;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;
import jr3.C37921a;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import org.joda.time.LocalDate;
import org.joda.time.format.DateTimeFormat;

/* compiled from: LocaleBasedDateFormatUtils.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000fH\u0007J\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u0011\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u0014\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u0016\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u0017\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u0018\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000fH\u0007J\u0010\u0010\u0019\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000fH\u0007J\u0010\u0010\u001a\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000fH\u0007J\u0010\u0010\u001b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000fH\u0007J\u0010\u0010\u001c\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000fH\u0007J\u0010\u0010\u001d\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000fH\u0007J\u0010\u0010\u001e\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000fH\u0007J\u0010\u0010\u001f\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000fH\u0007J\u0010\u0010 \u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000fH\u0007J\u0010\u0010!\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\"\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010#\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000fH\u0007J\u0010\u0010$\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010%\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000fH\u0007J\u0010\u0010!\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000fH\u0007J\u0010\u0010&\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000fH\u0007J\u0010\u0010'\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000fH\u0007J\u0010\u0010(\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000fH\u0007J\u0010\u0010)\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000fH\u0007J\u0012\u0010*\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u0007J \u0010+\u001a\u00020\u00052\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020-H\u0007J\u0010\u00100\u001a\u00020\u00052\u0006\u00101\u001a\u000202H\u0007J\u0018\u00103\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u000f2\u0006\u00105\u001a\u00020\u0005H\u0007J\u0018\u00106\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u00105\u001a\u00020\u0005H\u0002J\u0010\u00107\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u0005H\u0002J \u00108\u001a\u00020\u00052\u0006\u00101\u001a\u0002022\u0006\u0010.\u001a\u00020-2\u0006\u0010,\u001a\u00020-H\u0007J\u0018\u00109\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\r2\u0006\u00105\u001a\u00020\u0005H\u0016R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087D¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006;"}, m122960d2 = {"Lcom/expedia/bookings/utils/time/LocaleBasedDateFormatUtils;", "Lcom/expedia/bookings/utils/time/LocaleBasedDateFormatter;", "<init>", "()V", "FLIGHT_STATS_FORMAT", "", "getFLIGHT_STATS_FORMAT$annotations", "getFLIGHT_STATS_FORMAT", "()Ljava/lang/String;", "STANDALONE_DAY_OF_WEEK", "getSTANDALONE_DAY_OF_WEEK", "localDateToEEEMMMd", "date", "Lorg/joda/time/LocalDate;", "dateTimeToEEEMMMd", "Lorg/joda/time/DateTime;", "localDateToMMyyyy", "localDateToMMMd", "localeBasedDateWithMonthAndDay", "formatLocalDateToMMMd", "formatLocalDateTodMMM", "localDateTodMMM", "localDateToMMMMd", "localDateToDayOfTheMonth", "dateTimeToMMMd", "dateTimeToEEEdMMMM", "dateTimeToMMMddyyyy", "dateTimeToMMMdhmma", "dateTimeToMMMMdhmma", "dateTimeToEEEMMMdhmma", "dateTimeTohmma", "dateTimeTohmmSpaceA", "dateTimeToEEEEMMMd", "dateTimeToEEEMMMdyyyy", "localDateToMMMdyyyy", "dateTimeToMMMdyyyy", "dateTimeToMddyyyy", "dateTimeToEEEMMMddyyyy", "dateTimeToEEECommaMMMdyyyy", "dateTimeToEEEMMMdd", "dateTimeToEEEddMMM", "dateTimeToddMMM", "yyyyMMddStringToEEEMMMddyyyy", "formatBirthDate", "year", "", "month", "day", "getDeviceTimeFormat", "context", "Landroid/content/Context;", "formatDateTimeBasedOnLocale", "dateTime", "pattern", "formatLocalDateBasedOnLocale", "getLocaleBasedPattern", "getFormattedCalendarMonth", "localTimeToPattern", "localDate", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LocaleBasedDateFormatUtils implements LocaleBasedDateFormatter {
    public static final int $stable = 0;

    @NotNull
    public static final LocaleBasedDateFormatUtils INSTANCE = new LocaleBasedDateFormatUtils();

    @NotNull
    private static final String FLIGHT_STATS_FORMAT = "yyyy-MM-dd'T'HH:mm";

    @NotNull
    private static final String STANDALONE_DAY_OF_WEEK = "ccc";

    private LocaleBasedDateFormatUtils() {
    }

    @JvmStatic
    @NotNull
    public static final String dateTimeToEEECommaMMMdyyyy(@NotNull DateTime date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return formatDateTimeBasedOnLocale(date, "EEE, MMM d, yyyy");
    }

    @JvmStatic
    @NotNull
    public static final String dateTimeToEEEEMMMd(@NotNull DateTime date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return formatDateTimeBasedOnLocale(date, "EEEE, MMM d");
    }

    @JvmStatic
    @NotNull
    public static final String dateTimeToEEEMMMd(@NotNull DateTime date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return formatDateTimeBasedOnLocale(date, "EEE, MMM d");
    }

    @JvmStatic
    @NotNull
    public static final String dateTimeToEEEMMMdd(@NotNull DateTime date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return formatDateTimeBasedOnLocale(date, "EEE MMM dd");
    }

    @JvmStatic
    @NotNull
    public static final String dateTimeToEEEMMMddyyyy(@NotNull DateTime date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return formatDateTimeBasedOnLocale(date, "EEE MMM dd, yyyy");
    }

    @JvmStatic
    @NotNull
    public static final String dateTimeToEEEMMMdhmma(@NotNull DateTime date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return formatDateTimeBasedOnLocale(date, "EEE, MMM d - h:mm a");
    }

    @JvmStatic
    @NotNull
    public static final String dateTimeToEEEMMMdyyyy(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return INSTANCE.formatLocalDateBasedOnLocale(date, "EEE MMM d, yyyy");
    }

    @JvmStatic
    @NotNull
    public static final String dateTimeToEEEdMMMM(@NotNull DateTime date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return formatDateTimeBasedOnLocale(date, "EEE, d MMMM");
    }

    @JvmStatic
    @NotNull
    public static final String dateTimeToEEEddMMM(@NotNull DateTime date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return formatDateTimeBasedOnLocale(date, "EEE dd MMM");
    }

    @JvmStatic
    @NotNull
    public static final String dateTimeToMMMMdhmma(@NotNull DateTime date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return formatDateTimeBasedOnLocale(date, "MMMM d, h:mm a");
    }

    @JvmStatic
    @NotNull
    public static final String dateTimeToMMMd(@NotNull DateTime date) {
        Intrinsics.checkNotNullParameter(date, "date");
        LocalDate localDate = date.toLocalDate();
        Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
        return localDateToMMMd(localDate);
    }

    @JvmStatic
    @NotNull
    public static final String dateTimeToMMMddyyyy(@NotNull DateTime date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return formatDateTimeBasedOnLocale(date, "MMM d yyyy");
    }

    @JvmStatic
    @NotNull
    public static final String dateTimeToMMMdhmma(@NotNull DateTime date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return formatDateTimeBasedOnLocale(date, "MMM d, h:mm a");
    }

    @JvmStatic
    @NotNull
    public static final String dateTimeToMMMdyyyy(@NotNull DateTime date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return formatDateTimeBasedOnLocale(date, "MMM d, yyyy");
    }

    @JvmStatic
    @NotNull
    public static final String dateTimeToMddyyyy(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return INSTANCE.formatLocalDateBasedOnLocale(date, CarResultsDeepLinkParserKt.CAR_DEFAULT_DATE_FORMAT);
    }

    @JvmStatic
    @NotNull
    public static final String dateTimeToddMMM(@NotNull DateTime date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return formatDateTimeBasedOnLocale(date, "dd MMM");
    }

    @JvmStatic
    @NotNull
    public static final String dateTimeTohmmSpaceA(@NotNull DateTime date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return formatDateTimeBasedOnLocale(date, "h:mm a");
    }

    @JvmStatic
    @NotNull
    public static final String dateTimeTohmma(@NotNull DateTime date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return formatDateTimeBasedOnLocale(date, PackagesConstants.PACKAGES_CSR_TOOLBAR_TIME_FORMATTER);
    }

    @JvmStatic
    @NotNull
    public static final String formatBirthDate(int year, int month, int day) {
        return INSTANCE.formatLocalDateBasedOnLocale(new LocalDate(year, month, day), "MMM d, yyyy");
    }

    @JvmStatic
    @NotNull
    public static final String formatDateTimeBasedOnLocale(@NotNull DateTime dateTime, @NotNull String pattern) {
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        try {
            return dateTime.toString(INSTANCE.getLocaleBasedPattern(pattern));
        } catch (Exception unused) {
            return dateTime.toString(pattern);
        }
    }

    private final String formatLocalDateBasedOnLocale(LocalDate date, String pattern) {
        try {
            return date.toString(getLocaleBasedPattern(pattern));
        } catch (Exception unused) {
            return date.toString(pattern);
        }
    }

    @JvmStatic
    @NotNull
    public static final String formatLocalDateToMMMd(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return INSTANCE.formatLocalDateBasedOnLocale(date, "MMM d");
    }

    @JvmStatic
    @NotNull
    public static final String formatLocalDateTodMMM(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return INSTANCE.formatLocalDateBasedOnLocale(date, "d MMM");
    }

    @JvmStatic
    @NotNull
    public static final String getDeviceTimeFormat(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DateFormat timeFormat = android.text.format.DateFormat.getTimeFormat(context);
        Intrinsics.m123813h(timeFormat, "null cannot be cast to non-null type java.text.SimpleDateFormat");
        String pattern = ((SimpleDateFormat) timeFormat).toPattern();
        Intrinsics.checkNotNullExpressionValue(pattern, "toPattern(...)");
        return pattern;
    }

    @NotNull
    public static final String getFLIGHT_STATS_FORMAT() {
        return FLIGHT_STATS_FORMAT;
    }

    @JvmStatic
    @NotNull
    public static final String getFormattedCalendarMonth(@NotNull Context context, int month, int year) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        switch (month) {
            case 1:
                string = context.getString(C10001R.string.calendar_month_year_01_TEMPLATE);
                break;
            case 2:
                string = context.getString(C10001R.string.calendar_month_year_02_TEMPLATE);
                break;
            case 3:
                string = context.getString(C10001R.string.calendar_month_year_03_TEMPLATE);
                break;
            case 4:
                string = context.getString(C10001R.string.calendar_month_year_04_TEMPLATE);
                break;
            case 5:
                string = context.getString(C10001R.string.calendar_month_year_05_TEMPLATE);
                break;
            case 6:
                string = context.getString(C10001R.string.calendar_month_year_06_TEMPLATE);
                break;
            case 7:
                string = context.getString(C10001R.string.calendar_month_year_07_TEMPLATE);
                break;
            case 8:
                string = context.getString(C10001R.string.calendar_month_year_08_TEMPLATE);
                break;
            case 9:
                string = context.getString(C10001R.string.calendar_month_year_09_TEMPLATE);
                break;
            case 10:
                string = context.getString(C10001R.string.calendar_month_year_10_TEMPLATE);
                break;
            case 11:
                string = context.getString(C10001R.string.calendar_month_year_11_TEMPLATE);
                break;
            case 12:
                string = context.getString(C10001R.string.calendar_month_year_12_TEMPLATE);
                break;
            default:
                return "";
        }
        return C37921a.m113653e(string).m113661k("year", year).m113657b().toString();
    }

    private final String getLocaleBasedPattern(String pattern) {
        String bestDateTimePattern = android.text.format.DateFormat.getBestDateTimePattern(Locale.getDefault(), pattern);
        Intrinsics.m123812g(bestDateTimePattern);
        String str = STANDALONE_DAY_OF_WEEK;
        if (StringsKt.m130301U(bestDateTimePattern, str, false, 2, null)) {
            Intrinsics.m123812g(bestDateTimePattern);
            bestDateTimePattern = C41405k.m130407J(bestDateTimePattern, str, "EEE", false, 4, null);
        }
        Intrinsics.m123812g(bestDateTimePattern);
        return bestDateTimePattern;
    }

    @JvmStatic
    @NotNull
    public static final String localDateToDayOfTheMonth(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return INSTANCE.formatLocalDateBasedOnLocale(date, "d");
    }

    @JvmStatic
    @NotNull
    public static final String localDateToEEEMMMd(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return INSTANCE.formatLocalDateBasedOnLocale(date, "EEE, MMM d");
    }

    @JvmStatic
    @NotNull
    public static final String localDateToMMMMd(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return INSTANCE.formatLocalDateBasedOnLocale(date, "MMMM d");
    }

    @JvmStatic
    @NotNull
    public static final String localDateToMMMd(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return INSTANCE.formatLocalDateBasedOnLocale(date, "MMM d");
    }

    @JvmStatic
    @NotNull
    public static final String localDateToMMMdyyyy(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return INSTANCE.formatLocalDateBasedOnLocale(date, "MMM d, yyyy");
    }

    @JvmStatic
    @NotNull
    public static final String localDateToMMyyyy(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return INSTANCE.formatLocalDateBasedOnLocale(date, "MM / yyyy");
    }

    @JvmStatic
    @NotNull
    public static final String localDateTodMMM(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        String string = date.toString("d MMM");
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @JvmStatic
    @NotNull
    public static final String localeBasedDateWithMonthAndDay(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        try {
            DateFormat dateInstance = DateFormat.getDateInstance(1);
            Intrinsics.m123813h(dateInstance, "null cannot be cast to non-null type java.text.SimpleDateFormat");
            SimpleDateFormat simpleDateFormat = (SimpleDateFormat) dateInstance;
            String pattern = simpleDateFormat.toPattern();
            Intrinsics.checkNotNullExpressionValue(pattern, "toPattern(...)");
            simpleDateFormat.applyPattern(new Regex("([^\\p{Alpha}']|('[\\p{Alpha}]+'))*y+([^\\p{Alpha}']|('[\\p{Alpha}]+'))*").replace(pattern, ""));
            return simpleDateFormat.format(date.toDateTimeAtStartOfDay().toDate()).toString();
        } catch (Exception unused) {
            return localDateToMMMd(date);
        }
    }

    @JvmStatic
    @NotNull
    public static final String yyyyMMddStringToEEEMMMddyyyy(String date) {
        if (date == null) {
            return "";
        }
        DateTime dateTime = DateTimeFormat.forPattern("yyyy-MM-dd").parseDateTime(date);
        Intrinsics.checkNotNullExpressionValue(dateTime, "parseDateTime(...)");
        return dateTimeToEEEMMMddyyyy(dateTime);
    }

    @NotNull
    public final String getSTANDALONE_DAY_OF_WEEK() {
        return STANDALONE_DAY_OF_WEEK;
    }

    @Override // com.expedia.bookings.utils.time.LocaleBasedDateFormatter
    @NotNull
    public String localTimeToPattern(@NotNull LocalDate localDate, @NotNull String pattern) {
        Intrinsics.checkNotNullParameter(localDate, "localDate");
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        return formatLocalDateBasedOnLocale(localDate, pattern);
    }

    @JvmStatic
    @NotNull
    public static final String dateTimeToEEEMMMdyyyy(@NotNull DateTime date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return formatDateTimeBasedOnLocale(date, "EEE MMM d, yyyy");
    }

    @JvmStatic
    public static /* synthetic */ void getFLIGHT_STATS_FORMAT$annotations() {
    }
}
