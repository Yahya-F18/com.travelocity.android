package kotlin.time;

import com.expedia.flights.shared.FlightsConstants;
import java.util.Collection;
import java.util.Iterator;
import ju3.C38171b;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.ranges.IntRange;
import kotlin.text.C41405k;
import kotlin.text.C41407m;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import org.jetbrains.annotations.NotNull;

/* compiled from: Duration.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\n\u001a\u00020\u0003*\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\u0010\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0016\u001a\u0017\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0016\u001a\u0017\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u0016\u001a\u001f\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001f\u0010 \u001a\u0017\u0010!\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\u0016\u001a\u0017\u0010\"\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\u0016¨\u0006#"}, m122960d2 = {"", "Lkotlin/time/DurationUnit;", "unit", "Lkotlin/time/Duration;", "s", "(ILkotlin/time/DurationUnit;)J", "", "t", "(JLkotlin/time/DurationUnit;)J", "", "r", "(DLkotlin/time/DurationUnit;)J", "", "value", "", "strictIso", "p", "(Ljava/lang/String;Z)J", "q", "(Ljava/lang/String;)J", "nanos", "o", "(J)J", "millis", "n", "normalNanos", "l", "normalMillis", "j", "normalValue", "unitDiscriminator", "i", "(JI)J", "m", "k", "kotlin-stdlib"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class DurationKt {
    /* renamed from: i */
    public static final long m130498i(long j14, int i14) {
        return Duration.m130474r((j14 << 1) + i14);
    }

    /* renamed from: j */
    public static final long m130499j(long j14) {
        return Duration.m130474r((j14 << 1) + 1);
    }

    /* renamed from: k */
    public static final long m130500k(long j14) {
        return (-4611686018426L > j14 || j14 >= 4611686018427L) ? m130499j(C41123b.m123981s(j14, -4611686018427387903L, 4611686018427387903L)) : m130501l(m130503n(j14));
    }

    /* renamed from: l */
    public static final long m130501l(long j14) {
        return Duration.m130474r(j14 << 1);
    }

    /* renamed from: m */
    public static final long m130502m(long j14) {
        return (-4611686018426999999L > j14 || j14 >= 4611686018427000000L) ? m130499j(m130504o(j14)) : m130501l(j14);
    }

    /* renamed from: n */
    public static final long m130503n(long j14) {
        return j14 * 1000000;
    }

    /* renamed from: o */
    public static final long m130504o(long j14) {
        return j14 / 1000000;
    }

    /* renamed from: p */
    public static final long m130505p(String str, boolean z14) {
        int i14;
        char cCharAt;
        char cCharAt2;
        int i15;
        boolean z15;
        int length = str.length();
        if (length == 0) {
            throw new IllegalArgumentException("The string is empty");
        }
        Duration.Companion companion = Duration.INSTANCE;
        long jM130487c = companion.m130487c();
        char cCharAt3 = str.charAt(0);
        int length2 = (cCharAt3 == '+' || cCharAt3 == '-') ? 1 : 0;
        boolean z16 = length2 > 0;
        boolean z17 = z16 && StringsKt.m130308X0(str, '-', false, 2, null);
        if (length <= length2) {
            throw new IllegalArgumentException("No components");
        }
        char c14 = ':';
        char c15 = '0';
        if (str.charAt(length2) == 'P') {
            int i16 = length2 + 1;
            if (i16 == length) {
                throw new IllegalArgumentException();
            }
            boolean z18 = false;
            DurationUnit durationUnit = null;
            while (i16 < length) {
                if (str.charAt(i16) != 'T') {
                    int i17 = i16;
                    while (true) {
                        if (i17 >= str.length()) {
                            i15 = length;
                            break;
                        }
                        char cCharAt4 = str.charAt(i17);
                        if (c15 > cCharAt4 || cCharAt4 >= c14) {
                            i15 = length;
                            if (!StringsKt.m130299T("+-.", cCharAt4, false, 2, null)) {
                                break;
                            }
                        } else {
                            i15 = length;
                        }
                        i17++;
                        length = i15;
                        c15 = '0';
                        c14 = ':';
                    }
                    Intrinsics.m123813h(str, "null cannot be cast to non-null type java.lang.String");
                    String strSubstring = str.substring(i16, i17);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    if (strSubstring.length() == 0) {
                        throw new IllegalArgumentException();
                    }
                    int length3 = i16 + strSubstring.length();
                    if (length3 < 0 || length3 >= str.length()) {
                        throw new IllegalArgumentException("Missing unit for value " + strSubstring);
                    }
                    char cCharAt5 = str.charAt(length3);
                    i16 = length3 + 1;
                    DurationUnit durationUnitM130516e = DurationUnitKt__DurationUnitKt.m130516e(cCharAt5, z18);
                    if (durationUnit != null && durationUnit.compareTo(durationUnitM130516e) <= 0) {
                        throw new IllegalArgumentException("Unexpected order of duration components");
                    }
                    int iK0 = StringsKt.m130333k0(strSubstring, '.', 0, false, 6, null);
                    if (durationUnitM130516e != DurationUnit.f164534h || iK0 <= 0) {
                        z15 = z18;
                        jM130487c = Duration.m130459Q(jM130487c, m130509t(m130506q(strSubstring), durationUnitM130516e));
                    } else {
                        Intrinsics.m123813h(strSubstring, "null cannot be cast to non-null type java.lang.String");
                        String strSubstring2 = strSubstring.substring(0, iK0);
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        z15 = z18;
                        long jM130459Q = Duration.m130459Q(jM130487c, m130509t(m130506q(strSubstring2), durationUnitM130516e));
                        Intrinsics.m123813h(strSubstring, "null cannot be cast to non-null type java.lang.String");
                        String strSubstring3 = strSubstring.substring(iK0);
                        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                        jM130487c = Duration.m130459Q(jM130459Q, m130507r(Double.parseDouble(strSubstring3), durationUnitM130516e));
                    }
                    z18 = z15;
                    durationUnit = durationUnitM130516e;
                    length = i15;
                    c15 = '0';
                    c14 = ':';
                } else {
                    if (z18 || (i16 = i16 + 1) == length) {
                        throw new IllegalArgumentException();
                    }
                    z18 = true;
                }
            }
        } else {
            if (z14) {
                throw new IllegalArgumentException();
            }
            char c16 = '0';
            if (C41405k.m130401D(str, length2, "Infinity", 0, Math.max(length - length2, 8), true)) {
                jM130487c = companion.m130485a();
            } else {
                boolean z19 = !z16;
                if (z16 && str.charAt(length2) == '(' && C41407m.m130426E1(str) == ')') {
                    length2++;
                    int i18 = length - 1;
                    if (length2 == i18) {
                        throw new IllegalArgumentException("No components");
                    }
                    i14 = i18;
                    z19 = true;
                } else {
                    i14 = length;
                }
                boolean z24 = false;
                DurationUnit durationUnit2 = null;
                while (length2 < i14) {
                    if (z24 && z19) {
                        while (length2 < str.length() && str.charAt(length2) == ' ') {
                            length2++;
                        }
                    }
                    int i19 = length2;
                    while (i19 < str.length() && ((c16 <= (cCharAt2 = str.charAt(i19)) && cCharAt2 < ':') || cCharAt2 == '.')) {
                        i19++;
                    }
                    Intrinsics.m123813h(str, "null cannot be cast to non-null type java.lang.String");
                    String strSubstring4 = str.substring(length2, i19);
                    Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                    if (strSubstring4.length() == 0) {
                        throw new IllegalArgumentException();
                    }
                    int length4 = length2 + strSubstring4.length();
                    int i24 = length4;
                    while (i24 < str.length() && 'a' <= (cCharAt = str.charAt(i24)) && cCharAt < '{') {
                        i24++;
                    }
                    Intrinsics.m123813h(str, "null cannot be cast to non-null type java.lang.String");
                    String strSubstring5 = str.substring(length4, i24);
                    Intrinsics.checkNotNullExpressionValue(strSubstring5, "substring(...)");
                    length2 = length4 + strSubstring5.length();
                    DurationUnit durationUnitM130517f = DurationUnitKt__DurationUnitKt.m130517f(strSubstring5);
                    if (durationUnit2 != null && durationUnit2.compareTo(durationUnitM130517f) <= 0) {
                        throw new IllegalArgumentException("Unexpected order of duration components");
                    }
                    int iK02 = StringsKt.m130333k0(strSubstring4, '.', 0, false, 6, null);
                    if (iK02 > 0) {
                        Intrinsics.m123813h(strSubstring4, "null cannot be cast to non-null type java.lang.String");
                        String strSubstring6 = strSubstring4.substring(0, iK02);
                        Intrinsics.checkNotNullExpressionValue(strSubstring6, "substring(...)");
                        long jM130459Q2 = Duration.m130459Q(jM130487c, m130509t(Long.parseLong(strSubstring6), durationUnitM130517f));
                        Intrinsics.m123813h(strSubstring4, "null cannot be cast to non-null type java.lang.String");
                        String strSubstring7 = strSubstring4.substring(iK02);
                        Intrinsics.checkNotNullExpressionValue(strSubstring7, "substring(...)");
                        jM130487c = Duration.m130459Q(jM130459Q2, m130507r(Double.parseDouble(strSubstring7), durationUnitM130517f));
                        if (length2 < i14) {
                            throw new IllegalArgumentException("Fractional component must be last");
                        }
                    } else {
                        jM130487c = Duration.m130459Q(jM130487c, m130509t(Long.parseLong(strSubstring4), durationUnitM130517f));
                    }
                    durationUnit2 = durationUnitM130517f;
                    z24 = true;
                    c16 = '0';
                }
            }
        }
        return z17 ? Duration.m130466X(jM130487c) : jM130487c;
    }

    /* renamed from: q */
    public static final long m130506q(String str) {
        int length = str.length();
        int i14 = (length <= 0 || !StringsKt.m130299T("+-", str.charAt(0), false, 2, null)) ? 0 : 1;
        if (length - i14 > 16) {
            Iterable intRange = new IntRange(i14, StringsKt.m130323f0(str));
            if (!(intRange instanceof Collection) || !((Collection) intRange).isEmpty()) {
                Iterator it = intRange.iterator();
                while (it.hasNext()) {
                    char cCharAt = str.charAt(((IntIterator) it).nextInt());
                    if ('0' > cCharAt || cCharAt >= ':') {
                    }
                }
            }
            return str.charAt(0) == '-' ? Long.MIN_VALUE : Long.MAX_VALUE;
        }
        return C41405k.m130413P(str, FlightsConstants.PLUS_OPERATOR, false, 2, null) ? Long.parseLong(C41407m.m130422A1(str, 1)) : Long.parseLong(str);
    }

    @SinceKotlin
    @WasExperimental
    /* renamed from: r */
    public static final long m130507r(double d14, @NotNull DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        double dM130512a = DurationUnitKt__DurationUnitJvmKt.m130512a(d14, unit, DurationUnit.f164531e);
        if (Double.isNaN(dM130512a)) {
            throw new IllegalArgumentException("Duration value cannot be NaN.");
        }
        long jM114356e = C38171b.m114356e(dM130512a);
        return (-4611686018426999999L > jM114356e || jM114356e >= 4611686018427000000L) ? m130500k(C38171b.m114356e(DurationUnitKt__DurationUnitJvmKt.m130512a(d14, unit, DurationUnit.f164533g))) : m130501l(jM114356e);
    }

    @SinceKotlin
    @WasExperimental
    /* renamed from: s */
    public static final long m130508s(int i14, @NotNull DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        return unit.compareTo(DurationUnit.f164534h) <= 0 ? m130501l(DurationUnitKt__DurationUnitJvmKt.m130514c(i14, unit, DurationUnit.f164531e)) : m130509t(i14, unit);
    }

    @SinceKotlin
    @WasExperimental
    /* renamed from: t */
    public static final long m130509t(long j14, @NotNull DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        DurationUnit durationUnit = DurationUnit.f164531e;
        long jM130514c = DurationUnitKt__DurationUnitJvmKt.m130514c(4611686018426999999L, durationUnit, unit);
        return ((-jM130514c) > j14 || j14 > jM130514c) ? m130499j(C41123b.m123981s(DurationUnitKt__DurationUnitJvmKt.m130513b(j14, unit, DurationUnit.f164533g), -4611686018427387903L, 4611686018427387903L)) : m130501l(DurationUnitKt__DurationUnitJvmKt.m130514c(j14, unit, durationUnit));
    }
}
