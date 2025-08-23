package ap2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalUnit;
import ke.Date;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: DateUtils.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ?\u0010\u0010\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u000f0\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0016\u001a\u00020\u00152\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u00122\b\u0010\u001c\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lap2/g;", "", "<init>", "()V", "Ljava/time/LocalDate;", "selection", "", "pattern", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/time/LocalDate;Ljava/lang/String;)Ljava/lang/String;", "", "startDate", "endDate", "dateFormat", "Lkotlin/Triple;", "", "d", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)Lkotlin/Triple;", "Lke/z;", "b", "(Lke/z;Lke/z;)I", "Lap2/j;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/lang/String;)Lap2/j;", "e", "()Ljava/lang/String;", "date", "lowerBound", "upperBound", "", PhoneLaunchActivity.TAG, "(Ljava/time/LocalDate;Lke/z;Lke/z;)Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ap2.g */
/* loaded from: classes2.dex */
public final class C5052g {

    /* renamed from: b */
    @NotNull
    public static final Triple f27445b = new Triple(null, null, -1);

    /* JADX WARN: Removed duplicated region for block: B:9:0x000f  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String m23922a(java.time.LocalDate r3, java.lang.String r4) {
        /*
            r2 = this;
            java.lang.String r2 = "MMM d"
            r0 = 0
            if (r4 == 0) goto Lf
            int r1 = r4.length()
            if (r1 <= 0) goto Lc
            goto Ld
        Lc:
            r4 = r0
        Ld:
            if (r4 != 0) goto L10
        Lf:
            r4 = r2
        L10:
            java.time.format.DateTimeFormatter r2 = java.time.format.DateTimeFormatter.ofPattern(r4)     // Catch: java.lang.IllegalArgumentException -> L15
            goto L19
        L15:
            java.time.format.DateTimeFormatter r2 = java.time.format.DateTimeFormatter.ofPattern(r2)
        L19:
            if (r3 == 0) goto L1f
            java.lang.String r0 = r3.format(r2)
        L1f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ap2.C5052g.m23922a(java.time.LocalDate, java.lang.String):java.lang.String");
    }

    /* renamed from: b */
    public final int m23923b(@NotNull Date startDate, @NotNull Date endDate) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        return (int) Math.abs(ChronoUnit.DAYS.between(LocalDate.of(startDate.getYear(), startDate.getMonth(), startDate.getDay()), LocalDate.of(endDate.getYear(), endDate.getMonth(), endDate.getDay())));
    }

    @NotNull
    /* renamed from: c */
    public final PeriodAndDuration m23924c(LocalDate startDate, LocalDate endDate, @NotNull String dateFormat) {
        Intrinsics.checkNotNullParameter(dateFormat, "dateFormat");
        if (startDate == null || endDate == null) {
            return new PeriodAndDuration(null, null, 0, 7, null);
        }
        int iUntil = (int) startDate.until(endDate, ChronoUnit.DAYS);
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern(dateFormat);
        return new PeriodAndDuration(startDate.format(dateTimeFormatterOfPattern), endDate.format(dateTimeFormatterOfPattern), iUntil);
    }

    @NotNull
    /* renamed from: d */
    public final Triple<String, String, Integer> m23925d(Long startDate, Long endDate, @NotNull String dateFormat) {
        Intrinsics.checkNotNullParameter(dateFormat, "dateFormat");
        if (startDate == null || startDate.longValue() == 0 || endDate == null || endDate.longValue() == 0) {
            return f27445b;
        }
        LocalDateTime localDateTimeM23929b = C5053h.m23929b(startDate);
        LocalDateTime localDateTimeM23929b2 = C5053h.m23929b(endDate);
        if (localDateTimeM23929b == null || localDateTimeM23929b2 == null) {
            return f27445b;
        }
        int iUntil = (int) localDateTimeM23929b.until(localDateTimeM23929b2, ChronoUnit.DAYS);
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern(dateFormat);
        return new Triple<>(localDateTimeM23929b.format(dateTimeFormatterOfPattern), localDateTimeM23929b2.format(dateTimeFormatterOfPattern), Integer.valueOf(iUntil));
    }

    @NotNull
    /* renamed from: e */
    public final String m23926e() {
        String str = LocalTime.now().plus(30 - (r3.getMinute() % 15), (TemporalUnit) ChronoUnit.MINUTES).format(DateTimeFormatter.ofPattern(CarResultsDeepLinkParserKt.CAR_DEFAULT_TIME_FORMAT_PATTERN_12_HOUR));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* renamed from: f */
    public final boolean m23927f(@NotNull LocalDate date, Date lowerBound, Date upperBound) {
        Intrinsics.checkNotNullParameter(date, "date");
        if (lowerBound == null || upperBound == null) {
            return true;
        }
        return (date.isBefore(LocalDate.now()) || date.isBefore(LocalDate.of(lowerBound.getYear(), lowerBound.getMonth(), lowerBound.getDay())) || date.isAfter(LocalDate.of(upperBound.getYear(), upperBound.getMonth(), upperBound.getDay()))) ? false : true;
    }
}
