package com.expedia.bookings.extensions;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import org.joda.time.LocalDate;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;

/* compiled from: StringExtensions.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0006\u001a\u00020\u0007*\u00020\u0007\u001a\u0018\u0010\b\u001a\u0004\u0018\u00010\t*\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u001a\f\u0010\u000b\u001a\u0004\u0018\u00010\f*\u00020\u0007\u001a\f\u0010\r\u001a\u0004\u0018\u00010\t*\u00020\u0007\"\u0018\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0003\"\u0018\u0010\u0004\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0003\"\u0018\u0010\u0005\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0003¨\u0006\u000e"}, m122960d2 = {"yearMonthDayHourMinuteSecondTimezoneFormatter", "Lorg/joda/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "Lorg/joda/time/format/DateTimeFormatter;", "yearMonthDayHourMinuteSecondFormatter", "yearMonthDayFormatter", "urlDecode", "", "toLocalDate", "Lorg/joda/time/LocalDate;", "format", "toDateTime", "Lorg/joda/time/DateTime;", "tryLocalDateAndDateTime", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class StringExtensionsKt {
    private static final DateTimeFormatter yearMonthDayHourMinuteSecondTimezoneFormatter = DateTimeFormat.forPattern("yyyy-MM-dd'T'HH:mm:ssZ");
    private static final DateTimeFormatter yearMonthDayHourMinuteSecondFormatter = DateTimeFormat.forPattern("yyyy-MM-dd'T'HH:mm:ss");
    private static final DateTimeFormatter yearMonthDayFormatter = DateTimeFormat.forPattern("yyyy-MM-dd");

    public static final DateTime toDateTime(@NotNull final String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        DateTime dateTime = (DateTime) TryExtensionsKt.tryOrNull(new Function0() { // from class: com.expedia.bookings.extensions.z
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StringExtensionsKt.toDateTime$lambda$2(str);
            }
        });
        return dateTime == null ? (DateTime) TryExtensionsKt.tryOrNull(new Function0() { // from class: com.expedia.bookings.extensions.a0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StringExtensionsKt.toDateTime$lambda$3(str);
            }
        }) : dateTime;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DateTime toDateTime$lambda$2(String str) {
        return DateTime.parse(str, yearMonthDayHourMinuteSecondTimezoneFormatter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DateTime toDateTime$lambda$3(String str) {
        return DateTime.parse(str, yearMonthDayHourMinuteSecondFormatter);
    }

    public static final LocalDate toLocalDate(@NotNull final String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str2 != null) {
            final DateTimeFormatter dateTimeFormatterForPattern = DateTimeFormat.forPattern(str2);
            LocalDate localDate = (LocalDate) TryExtensionsKt.tryOrNull(new Function0() { // from class: com.expedia.bookings.extensions.b0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LocalDate.parse(str, dateTimeFormatterForPattern);
                }
            });
            if (localDate != null) {
                return localDate;
            }
        }
        final DateTimeFormatter dateTimeFormatter = str.length() > 10 ? yearMonthDayHourMinuteSecondFormatter : yearMonthDayFormatter;
        return (LocalDate) TryExtensionsKt.tryOrNull(new Function0() { // from class: com.expedia.bookings.extensions.c0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LocalDate.parse(str, dateTimeFormatter);
            }
        });
    }

    public static /* synthetic */ LocalDate toLocalDate$default(String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str2 = null;
        }
        return toLocalDate(str, str2);
    }

    public static final LocalDate tryLocalDateAndDateTime(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        LocalDate localDate$default = toLocalDate$default(str, null, 1, null);
        if (localDate$default != null) {
            return localDate$default;
        }
        DateTime dateTime = toDateTime(str);
        if (dateTime != null) {
            return dateTime.toLocalDate();
        }
        return null;
    }

    @NotNull
    public static final String urlDecode(@NotNull String str) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String strDecode = URLDecoder.decode(str, "UTF-8");
        Intrinsics.checkNotNullExpressionValue(strDecode, "decode(...)");
        return strDecode;
    }
}
