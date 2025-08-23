package kotlin.internal;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.UInt;
import kotlin.ULong;

/* compiled from: UProgressionUtil.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\u001a'\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0001\u0010\u0004\u001a'\u0010\u0002\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0002\u0010\u0006\u001a'\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\u000b\u0010\u0004\u001a'\u0010\u0003\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\fH\u0001¢\u0006\u0004\b\u0003\u0010\u0006¨\u0006\r"}, m122960d2 = {"Lkotlin/UInt;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(III)I", "Lkotlin/ULong;", "(JJJ)J", "start", "end", "", "step", "d", "", "kotlin-stdlib"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class UProgressionUtilKt {
    /* renamed from: a */
    public static final int m123694a(int i14, int i15, int i16) {
        int iRemainderUnsigned = Integer.remainderUnsigned(i14, i16);
        int iRemainderUnsigned2 = Integer.remainderUnsigned(i15, i16);
        int iCompareUnsigned = Integer.compareUnsigned(iRemainderUnsigned, iRemainderUnsigned2);
        int iM123016b = UInt.m123016b(iRemainderUnsigned - iRemainderUnsigned2);
        return iCompareUnsigned >= 0 ? iM123016b : UInt.m123016b(iM123016b + i16);
    }

    /* renamed from: b */
    public static final long m123695b(long j14, long j15, long j16) {
        long jRemainderUnsigned = Long.remainderUnsigned(j14, j16);
        long jRemainderUnsigned2 = Long.remainderUnsigned(j15, j16);
        int iCompareUnsigned = Long.compareUnsigned(jRemainderUnsigned, jRemainderUnsigned2);
        long jM123039b = ULong.m123039b(jRemainderUnsigned - jRemainderUnsigned2);
        return iCompareUnsigned >= 0 ? jM123039b : ULong.m123039b(jM123039b + j16);
    }

    @SinceKotlin
    @PublishedApi
    /* renamed from: c */
    public static final long m123696c(long j14, long j15, long j16) {
        if (j16 > 0) {
            return Long.compareUnsigned(j14, j15) >= 0 ? j15 : ULong.m123039b(j15 - m123695b(j15, j14, ULong.m123039b(j16)));
        }
        if (j16 < 0) {
            return Long.compareUnsigned(j14, j15) <= 0 ? j15 : ULong.m123039b(j15 + m123695b(j14, j15, ULong.m123039b(-j16)));
        }
        throw new IllegalArgumentException("Step is zero.");
    }

    @SinceKotlin
    @PublishedApi
    /* renamed from: d */
    public static final int m123697d(int i14, int i15, int i16) {
        if (i16 > 0) {
            if (Integer.compareUnsigned(i14, i15) < 0) {
                return UInt.m123016b(i15 - m123694a(i15, i14, UInt.m123016b(i16)));
            }
        } else {
            if (i16 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (Integer.compareUnsigned(i14, i15) > 0) {
                return UInt.m123016b(i15 + m123694a(i14, i15, UInt.m123016b(-i16)));
            }
        }
        return i15;
    }
}
