package com.expedia.cars.utils;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import org.joda.time.LocalDate;

/* compiled from: TimeFormatters.kt */
@Metadata(m122959d1 = {"\u00004\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a&\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00040\tj\b\u0012\u0004\u0012\u00020\u0004`\n2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004\u001a(\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u00040\tj\b\u0012\u0004\u0012\u00020\u0004`\n2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0002\u001a\u001e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004\u001a\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u0004\u001a\u001c\u0010\u0013\u001a\u00020\u0004*\u0004\u0018\u00010\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0004\u001a\u0006\u0010\u0016\u001a\u00020\u0017\u001a\u0016\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0017\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m122960d2 = {"CAR_MIN_THRESHOLD_BOOKING_WINDOW", "", "CAR_MAX_TIME_INTERVAL_VALUE", "CAR_DEFAULT_TIME_FORMAT_PATTERN_12_HOUR", "", "CAR_DEFAULT_TIME_FORMAT_PATTERN_24_HOUR", "FILE_NAME_FORMAT", "DEFAULT_TIME", "getCarTimeList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "pattern", C20314k.a.f69542n, "getCarCompleteTimeList", "getTimeBasedOnPOSAndLocale", "calendar", "Ljava/util/Calendar;", "getLocaleFormat", "Ljava/util/Locale;", "formatTimeForCarSrp", "format", "localeIdentifier", "today", "Lorg/joda/time/LocalDate;", "earliestDate", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TimeFormattersKt {

    @NotNull
    public static final String CAR_DEFAULT_TIME_FORMAT_PATTERN_12_HOUR = "hhmmaa";

    @NotNull
    public static final String CAR_DEFAULT_TIME_FORMAT_PATTERN_24_HOUR = "HHmm";
    public static final int CAR_MAX_TIME_INTERVAL_VALUE = 95;
    public static final int CAR_MIN_THRESHOLD_BOOKING_WINDOW = 15;

    @NotNull
    public static final String DEFAULT_TIME = "1030AM";

    @NotNull
    public static final String FILE_NAME_FORMAT = "yyyyMMdd_HHmmss";

    @NotNull
    public static final LocalDate earliestDate(@NotNull LocalDate a14, @NotNull LocalDate b14) {
        Intrinsics.checkNotNullParameter(a14, "a");
        Intrinsics.checkNotNullParameter(b14, "b");
        return a14.isBefore(b14) ? a14 : b14;
    }

    @NotNull
    public static final String formatTimeForCarSrp(String str, @NotNull String format, @NotNull String localeIdentifier) {
        Object objM122974b;
        Object objM122974b2;
        Object objM122974b3;
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(localeIdentifier, "localeIdentifier");
        if (str == null || StringsKt.m130339n0(str)) {
            str = DEFAULT_TIME;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String strX0 = StringsKt.m130301U(lowerCase, "m", false, 2, null) ? StringsKt.m130359x0(str, 6, '0') : StringsKt.m130359x0(str, 4, '0');
        try {
            Result.Companion companion = Result.INSTANCE;
            objM122974b = Result.m122974b(new SimpleDateFormat(format, Locale.US).parse(strX0));
        } catch (Throwable th4) {
            Result.Companion companion2 = Result.INSTANCE;
            objM122974b = Result.m122974b(ResultKt.m122983a(th4));
        }
        if (Result.m122979g(objM122974b)) {
            objM122974b = null;
        }
        Date date = (Date) objM122974b;
        if (date == null) {
            try {
                objM122974b2 = Result.m122974b(new SimpleDateFormat("hhmmaa", Locale.US).parse(strX0));
            } catch (Throwable th5) {
                Result.Companion companion3 = Result.INSTANCE;
                objM122974b2 = Result.m122974b(ResultKt.m122983a(th5));
            }
            Date date2 = (Date) (Result.m122979g(objM122974b2) ? null : objM122974b2);
            if (date2 == null) {
                try {
                    objM122974b3 = Result.m122974b(new SimpleDateFormat("HHmm", Locale.US).parse(strX0));
                } catch (Throwable th6) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM122974b3 = Result.m122974b(ResultKt.m122983a(th6));
                }
                ResultKt.m122984b(objM122974b3);
                date = (Date) objM122974b3;
            } else {
                date = date2;
            }
            if (date == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
        }
        String str2 = new SimpleDateFormat(format, getLocaleFormat(localeIdentifier)).format(date);
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    private static final ArrayList<String> getCarCompleteTimeList(String str, String str2) {
        ArrayList<String> arrayList = new ArrayList<>();
        GregorianCalendar gregorianCalendar = new GregorianCalendar(0, 0, 0, 0, 0);
        for (int i14 = 0; i14 < 96; i14++) {
            arrayList.add(getTimeBasedOnPOSAndLocale(gregorianCalendar, str2, str));
            gregorianCalendar.add(12, 15);
        }
        return arrayList;
    }

    @NotNull
    public static final ArrayList<String> getCarTimeList(@NotNull String pattern, @NotNull String locale) {
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        Intrinsics.checkNotNullParameter(locale, "locale");
        return getCarCompleteTimeList(pattern, locale);
    }

    @NotNull
    public static final Locale getLocaleFormat(@NotNull String locale) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        List listSplit$default = StringsKt.split$default(locale, new String[]{"_"}, false, 0, 6, null);
        return new Locale((String) listSplit$default.get(0), (String) listSplit$default.get(1));
    }

    @NotNull
    public static final String getTimeBasedOnPOSAndLocale(@NotNull Calendar calendar, @NotNull String locale, @NotNull String pattern) {
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, getLocaleFormat(locale));
        simpleDateFormat.setCalendar(new GregorianCalendar());
        simpleDateFormat.setTimeZone(TimeZone.getDefault());
        String str = simpleDateFormat.format(calendar.getTime());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public static final LocalDate today() {
        LocalDate localDate = DateTime.now().toLocalDate();
        Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
        return localDate;
    }
}
