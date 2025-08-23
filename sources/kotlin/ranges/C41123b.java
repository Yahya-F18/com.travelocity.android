package kotlin.ranges;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import io.ably.lib.transport.Defaults;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.random.RandomKt;
import kotlin.ranges.IntProgression;
import lu3.C45420c;
import org.jetbrains.annotations.NotNull;

/* compiled from: _Ranges.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000f\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\"\u0010\n\u001a\u00020\t*\b\u0012\u0004\u0012\u00020\u00030\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0087\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u001c\u0010\u000e\u001a\u00020\r*\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003H\u0086\u0004¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0011\u0010\u0010\u001a\u00020\r*\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001c\u0010\u0013\u001a\u00020\r*\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0003H\u0086\u0004¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0003*\u00020\u0007H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001c\u0010\u0017\u001a\u00020\u0000*\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003H\u0086\u0004¢\u0006\u0004\b\u0017\u0010\u0018\u001a)\u0010\u001c\u001a\u00028\u0000\"\u000e\b\u0000\u0010\u001a*\b\u0012\u0004\u0012\u00028\u00000\u0019*\u00028\u00002\u0006\u0010\u001b\u001a\u00028\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0019\u0010\u001e\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0019\u0010 \u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007¢\u0006\u0004\b \u0010!\u001a\u0019\u0010#\u001a\u00020\"*\u00020\"2\u0006\u0010\u001b\u001a\u00020\"¢\u0006\u0004\b#\u0010$\u001a\u0019\u0010&\u001a\u00020%*\u00020%2\u0006\u0010\u001b\u001a\u00020%¢\u0006\u0004\b&\u0010'\u001a)\u0010)\u001a\u00028\u0000\"\u000e\b\u0000\u0010\u001a*\b\u0012\u0004\u0012\u00028\u00000\u0019*\u00028\u00002\u0006\u0010(\u001a\u00028\u0000¢\u0006\u0004\b)\u0010\u001d\u001a\u0019\u0010*\u001a\u00020\u0003*\u00020\u00032\u0006\u0010(\u001a\u00020\u0003¢\u0006\u0004\b*\u0010\u001f\u001a\u0019\u0010+\u001a\u00020\u0007*\u00020\u00072\u0006\u0010(\u001a\u00020\u0007¢\u0006\u0004\b+\u0010!\u001a\u0019\u0010,\u001a\u00020\"*\u00020\"2\u0006\u0010(\u001a\u00020\"¢\u0006\u0004\b,\u0010$\u001a\u0019\u0010-\u001a\u00020%*\u00020%2\u0006\u0010(\u001a\u00020%¢\u0006\u0004\b-\u0010'\u001a5\u0010.\u001a\u00028\u0000\"\u000e\b\u0000\u0010\u001a*\b\u0012\u0004\u0012\u00028\u00000\u0019*\u00028\u00002\b\u0010\u001b\u001a\u0004\u0018\u00018\u00002\b\u0010(\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b.\u0010/\u001a!\u00100\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u0003¢\u0006\u0004\b0\u00101\u001a!\u00102\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u0007¢\u0006\u0004\b2\u00103\u001a!\u00104\u001a\u00020\"*\u00020\"2\u0006\u0010\u001b\u001a\u00020\"2\u0006\u0010(\u001a\u00020\"¢\u0006\u0004\b4\u00105\u001a!\u00106\u001a\u00020%*\u00020%2\u0006\u0010\u001b\u001a\u00020%2\u0006\u0010(\u001a\u00020%¢\u0006\u0004\b6\u00107\u001a1\u0010:\u001a\u00028\u0000\"\u000e\b\u0000\u0010\u001a*\b\u0012\u0004\u0012\u00028\u00000\u0019*\u00028\u00002\f\u00109\u001a\b\u0012\u0004\u0012\u00028\u000008H\u0007¢\u0006\u0004\b:\u0010;\u001a/\u0010<\u001a\u00028\u0000\"\u000e\b\u0000\u0010\u001a*\b\u0012\u0004\u0012\u00028\u00000\u0019*\u00028\u00002\f\u00109\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b<\u0010=\u001a\u001f\u0010>\u001a\u00020\u0003*\u00020\u00032\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0004\b>\u0010?\u001a\u001f\u0010@\u001a\u00020\u0007*\u00020\u00072\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b@\u0010A¨\u0006B"}, m122960d2 = {"Lkotlin/ranges/IntRange;", "Lkotlin/random/Random;", "random", "", "z", "(Lkotlin/ranges/IntRange;Lkotlin/random/Random;)I", "Lkotlin/ranges/ClosedRange;", "", "value", "", "y", "(Lkotlin/ranges/ClosedRange;J)Z", UrlParamsAndKeys.destinationKey, "Lkotlin/ranges/IntProgression;", "x", "(II)Lkotlin/ranges/IntProgression;", "A", "(Lkotlin/ranges/IntProgression;)Lkotlin/ranges/IntProgression;", "step", "B", "(Lkotlin/ranges/IntProgression;I)Lkotlin/ranges/IntProgression;", "C", "(J)Ljava/lang/Integer;", "D", "(II)Lkotlin/ranges/IntRange;", "", "T", "minimumValue", "i", "(Ljava/lang/Comparable;Ljava/lang/Comparable;)Ljava/lang/Comparable;", "g", "(II)I", "h", "(JJ)J", "", PhoneLaunchActivity.TAG, "(FF)F", "", "e", "(DD)D", "maximumValue", "n", "l", "m", "k", "j", "u", "(Ljava/lang/Comparable;Ljava/lang/Comparable;Ljava/lang/Comparable;)Ljava/lang/Comparable;", "q", "(III)I", "s", "(JJJ)J", "p", "(FFF)F", "o", "(DDD)D", "Lkotlin/ranges/ClosedFloatingPointRange;", "range", Defaults.ABLY_VERSION_PARAM, "(Ljava/lang/Comparable;Lkotlin/ranges/ClosedFloatingPointRange;)Ljava/lang/Comparable;", "w", "(Ljava/lang/Comparable;Lkotlin/ranges/ClosedRange;)Ljava/lang/Comparable;", "r", "(ILkotlin/ranges/ClosedRange;)I", "t", "(JLkotlin/ranges/ClosedRange;)J", "kotlin-stdlib"}, m122961k = 5, m122962mv = {1, 9, 0}, m122964xi = 49, m122965xs = "kotlin/ranges/RangesKt")
@SourceDebugExtension
/* renamed from: kotlin.ranges.b */
/* loaded from: classes11.dex */
public class C41123b extends C45420c {
    @NotNull
    /* renamed from: A */
    public static IntProgression m123963A(@NotNull IntProgression intProgression) {
        Intrinsics.checkNotNullParameter(intProgression, "<this>");
        return IntProgression.INSTANCE.m123934a(intProgression.getLast(), intProgression.getFirst(), -intProgression.getStep());
    }

    @NotNull
    /* renamed from: B */
    public static IntProgression m123964B(@NotNull IntProgression intProgression, int i14) {
        Intrinsics.checkNotNullParameter(intProgression, "<this>");
        C45420c.m143228a(i14 > 0, Integer.valueOf(i14));
        IntProgression.Companion companion = IntProgression.INSTANCE;
        int iM123930o = intProgression.getFirst();
        int iM123931p = intProgression.getLast();
        if (intProgression.getStep() <= 0) {
            i14 = -i14;
        }
        return companion.m123934a(iM123930o, iM123931p, i14);
    }

    /* renamed from: C */
    public static final Integer m123965C(long j14) {
        if (-2147483648L > j14 || j14 >= 2147483648L) {
            return null;
        }
        return Integer.valueOf((int) j14);
    }

    @NotNull
    /* renamed from: D */
    public static IntRange m123966D(int i14, int i15) {
        return i15 <= Integer.MIN_VALUE ? IntRange.INSTANCE.m123940a() : new IntRange(i14, i15 - 1);
    }

    /* renamed from: e */
    public static double m123967e(double d14, double d15) {
        return d14 < d15 ? d15 : d14;
    }

    /* renamed from: f */
    public static float m123968f(float f14, float f15) {
        return f14 < f15 ? f15 : f14;
    }

    /* renamed from: g */
    public static int m123969g(int i14, int i15) {
        return i14 < i15 ? i15 : i14;
    }

    /* renamed from: h */
    public static long m123970h(long j14, long j15) {
        return j14 < j15 ? j15 : j14;
    }

    @NotNull
    /* renamed from: i */
    public static <T extends Comparable<? super T>> T m123971i(@NotNull T t14, @NotNull T minimumValue) {
        Intrinsics.checkNotNullParameter(t14, "<this>");
        Intrinsics.checkNotNullParameter(minimumValue, "minimumValue");
        return t14.compareTo(minimumValue) < 0 ? minimumValue : t14;
    }

    /* renamed from: j */
    public static double m123972j(double d14, double d15) {
        return d14 > d15 ? d15 : d14;
    }

    /* renamed from: k */
    public static float m123973k(float f14, float f15) {
        return f14 > f15 ? f15 : f14;
    }

    /* renamed from: l */
    public static int m123974l(int i14, int i15) {
        return i14 > i15 ? i15 : i14;
    }

    /* renamed from: m */
    public static long m123975m(long j14, long j15) {
        return j14 > j15 ? j15 : j14;
    }

    @NotNull
    /* renamed from: n */
    public static <T extends Comparable<? super T>> T m123976n(@NotNull T t14, @NotNull T maximumValue) {
        Intrinsics.checkNotNullParameter(t14, "<this>");
        Intrinsics.checkNotNullParameter(maximumValue, "maximumValue");
        return t14.compareTo(maximumValue) > 0 ? maximumValue : t14;
    }

    /* renamed from: o */
    public static double m123977o(double d14, double d15, double d16) {
        if (d15 <= d16) {
            return d14 < d15 ? d15 : d14 > d16 ? d16 : d14;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d16 + " is less than minimum " + d15 + '.');
    }

    /* renamed from: p */
    public static float m123978p(float f14, float f15, float f16) {
        if (f15 <= f16) {
            return f14 < f15 ? f15 : f14 > f16 ? f16 : f14;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f16 + " is less than minimum " + f15 + '.');
    }

    /* renamed from: q */
    public static int m123979q(int i14, int i15, int i16) {
        if (i15 <= i16) {
            return i14 < i15 ? i15 : i14 > i16 ? i16 : i14;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i16 + " is less than minimum " + i15 + '.');
    }

    /* renamed from: r */
    public static int m123980r(int i14, @NotNull ClosedRange<Integer> range) {
        Intrinsics.checkNotNullParameter(range, "range");
        if (range instanceof ClosedFloatingPointRange) {
            return ((Number) m123984v(Integer.valueOf(i14), (ClosedFloatingPointRange) range)).intValue();
        }
        if (!range.isEmpty()) {
            return i14 < ((Number) range.getStart()).intValue() ? ((Number) range.getStart()).intValue() : i14 > ((Number) range.mo123923k()).intValue() ? ((Number) range.mo123923k()).intValue() : i14;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + '.');
    }

    /* renamed from: s */
    public static long m123981s(long j14, long j15, long j16) {
        if (j15 <= j16) {
            return j14 < j15 ? j15 : j14 > j16 ? j16 : j14;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j16 + " is less than minimum " + j15 + '.');
    }

    /* renamed from: t */
    public static long m123982t(long j14, @NotNull ClosedRange<Long> range) {
        Intrinsics.checkNotNullParameter(range, "range");
        if (range instanceof ClosedFloatingPointRange) {
            return ((Number) m123984v(Long.valueOf(j14), (ClosedFloatingPointRange) range)).longValue();
        }
        if (!range.isEmpty()) {
            return j14 < ((Number) range.getStart()).longValue() ? ((Number) range.getStart()).longValue() : j14 > ((Number) range.mo123923k()).longValue() ? ((Number) range.mo123923k()).longValue() : j14;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + '.');
    }

    @NotNull
    /* renamed from: u */
    public static <T extends Comparable<? super T>> T m123983u(@NotNull T t14, T t15, T t16) {
        Intrinsics.checkNotNullParameter(t14, "<this>");
        if (t15 == null || t16 == null) {
            if (t15 != null && t14.compareTo(t15) < 0) {
                return t15;
            }
            if (t16 != null && t14.compareTo(t16) > 0) {
                return t16;
            }
        } else {
            if (t15.compareTo(t16) > 0) {
                throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + t16 + " is less than minimum " + t15 + '.');
            }
            if (t14.compareTo(t15) < 0) {
                return t15;
            }
            if (t14.compareTo(t16) > 0) {
                return t16;
            }
        }
        return t14;
    }

    @SinceKotlin
    @NotNull
    /* renamed from: v */
    public static <T extends Comparable<? super T>> T m123984v(@NotNull T t14, @NotNull ClosedFloatingPointRange<T> range) {
        Intrinsics.checkNotNullParameter(t14, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        if (!range.isEmpty()) {
            return (!range.mo123929j(t14, range.getStart()) || range.mo123929j(range.getStart(), t14)) ? (!range.mo123929j(range.mo123923k(), t14) || range.mo123929j(t14, range.mo123923k())) ? t14 : range.mo123923k() : range.getStart();
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + '.');
    }

    @NotNull
    /* renamed from: w */
    public static <T extends Comparable<? super T>> T m123985w(@NotNull T t14, @NotNull ClosedRange<T> range) {
        Intrinsics.checkNotNullParameter(t14, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        if (range instanceof ClosedFloatingPointRange) {
            return (T) m123984v(t14, (ClosedFloatingPointRange) range);
        }
        if (!range.isEmpty()) {
            return t14.compareTo(range.getStart()) < 0 ? (T) range.getStart() : t14.compareTo(range.mo123923k()) > 0 ? (T) range.mo123923k() : t14;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + '.');
    }

    @NotNull
    /* renamed from: x */
    public static IntProgression m123986x(int i14, int i15) {
        return IntProgression.INSTANCE.m123934a(i14, i15, -1);
    }

    @JvmName
    /* renamed from: y */
    public static boolean m123987y(@NotNull ClosedRange<Integer> closedRange, long j14) {
        Intrinsics.checkNotNullParameter(closedRange, "<this>");
        Integer numM123965C = m123965C(j14);
        if (numM123965C != null) {
            return closedRange.mo123922b(numM123965C);
        }
        return false;
    }

    @SinceKotlin
    /* renamed from: z */
    public static int m123988z(@NotNull IntRange intRange, @NotNull Random random) {
        Intrinsics.checkNotNullParameter(intRange, "<this>");
        Intrinsics.checkNotNullParameter(random, "random");
        try {
            return RandomKt.m123917d(random, intRange);
        } catch (IllegalArgumentException e14) {
            throw new NoSuchElementException(e14.getMessage());
        }
    }
}
