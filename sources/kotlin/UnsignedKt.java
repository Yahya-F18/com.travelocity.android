package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: UnsignedJVM.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001f\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\tH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"", "v1", "v2", "b", "(II)I", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(JJ)I", "value", "", "d", "(J)D", "Lkotlin/ULong;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(D)J", "base", "", "e", "(JI)Ljava/lang/String;", "kotlin-stdlib"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@JvmName
/* loaded from: classes11.dex */
public final class UnsignedKt {
    @PublishedApi
    /* renamed from: a */
    public static final long m123085a(double d14) {
        if (Double.isNaN(d14) || d14 <= m123088d(0L)) {
            return 0L;
        }
        if (d14 >= m123088d(-1L)) {
            return -1L;
        }
        return d14 < 9.223372036854776E18d ? ULong.m123039b((long) d14) : ULong.m123039b(ULong.m123039b((long) (d14 - 9.223372036854776E18d)) - Long.MIN_VALUE);
    }

    @PublishedApi
    /* renamed from: b */
    public static final int m123086b(int i14, int i15) {
        return Intrinsics.m123814i(i14 ^ Integer.MIN_VALUE, i15 ^ Integer.MIN_VALUE);
    }

    @PublishedApi
    /* renamed from: c */
    public static final int m123087c(long j14, long j15) {
        return Intrinsics.m123815j(j14 ^ Long.MIN_VALUE, j15 ^ Long.MIN_VALUE);
    }

    @PublishedApi
    /* renamed from: d */
    public static final double m123088d(long j14) {
        return ((j14 >>> 11) * 2048) + (j14 & 2047);
    }

    @NotNull
    /* renamed from: e */
    public static final String m123089e(long j14, int i14) {
        if (j14 >= 0) {
            String string = Long.toString(j14, CharsKt.checkRadix(i14));
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        long j15 = i14;
        long j16 = ((j14 >>> 1) / j15) << 1;
        long j17 = j14 - (j16 * j15);
        if (j17 >= j15) {
            j17 -= j15;
            j16++;
        }
        StringBuilder sb4 = new StringBuilder();
        String string2 = Long.toString(j16, CharsKt.checkRadix(i14));
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        sb4.append(string2);
        String string3 = Long.toString(j17, CharsKt.checkRadix(i14));
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        sb4.append(string3);
        return sb4.toString();
    }
}
