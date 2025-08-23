package kotlin.internal;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.PublishedApi;

/* compiled from: progressionUtil.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\n\u001a\u001f\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0001\u0010\t\u001a'\u0010\u0002\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0002\u0010\n\u001a'\u0010\b\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u000e\u0010\n¨\u0006\u000f"}, m122960d2 = {"", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "e", "(II)I", "", PhoneLaunchActivity.TAG, "(JJ)J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(III)I", "(JJJ)J", "start", "end", "step", "d", "kotlin-stdlib"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class ProgressionUtilKt {
    /* renamed from: a */
    public static final int m123687a(int i14, int i15, int i16) {
        return m123691e(m123691e(i14, i16) - m123691e(i15, i16), i16);
    }

    /* renamed from: b */
    public static final long m123688b(long j14, long j15, long j16) {
        return m123692f(m123692f(j14, j16) - m123692f(j15, j16), j16);
    }

    @PublishedApi
    /* renamed from: c */
    public static final int m123689c(int i14, int i15, int i16) {
        if (i16 > 0) {
            if (i14 < i15) {
                return i15 - m123687a(i15, i14, i16);
            }
        } else {
            if (i16 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (i14 > i15) {
                return i15 + m123687a(i14, i15, -i16);
            }
        }
        return i15;
    }

    @PublishedApi
    /* renamed from: d */
    public static final long m123690d(long j14, long j15, long j16) {
        if (j16 > 0) {
            return j14 >= j15 ? j15 : j15 - m123688b(j15, j14, j16);
        }
        if (j16 < 0) {
            return j14 <= j15 ? j15 : j15 + m123688b(j14, j15, -j16);
        }
        throw new IllegalArgumentException("Step is zero.");
    }

    /* renamed from: e */
    public static final int m123691e(int i14, int i15) {
        int i16 = i14 % i15;
        return i16 >= 0 ? i16 : i16 + i15;
    }

    /* renamed from: f */
    public static final long m123692f(long j14, long j15) {
        long j16 = j14 % j15;
        return j16 >= 0 ? j16 : j16 + j15;
    }
}
