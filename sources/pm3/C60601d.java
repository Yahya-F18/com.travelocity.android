package pm3;

import com.expedia.android.foundation.remotelogger.model.ConfigurationKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import java.math.RoundingMode;
import mm3.C52609q;
import okhttp3.internal.connection.RealConnection;

/* compiled from: LongMath.java */
/* renamed from: pm3.d */
/* loaded from: classes10.dex */
public final class C60601d {

    /* renamed from: a */
    public static final byte[] f240896a = {19, 18, 18, 18, 18, 17, 17, 17, 16, 16, 16, 15, 15, 15, 15, 14, 14, 14, 13, 13, 13, 12, 12, 12, 12, 11, 11, 11, 10, 10, 10, 9, 9, 9, 9, 8, 8, 8, 7, 7, 7, 6, 6, 6, 6, 5, 5, 5, 4, 4, 4, 3, 3, 3, 3, 2, 2, 2, 1, 1, 1, 0, 0, 0};

    /* renamed from: b */
    public static final long[] f240897b = {1, 10, 100, 1000, ConfigurationKt.DEFAULT_LOG_DISPATCH_DELAY, 100000, 1000000, 10000000, 100000000, 1000000000, RealConnection.IDLE_CONNECTION_HEALTHY_NS, 100000000000L, 1000000000000L, 10000000000000L, 100000000000000L, 1000000000000000L, 10000000000000000L, 100000000000000000L, 1000000000000000000L};

    /* renamed from: c */
    public static final long[] f240898c = {3, 31, 316, 3162, 31622, 316227, 3162277, 31622776, 316227766, 3162277660L, 31622776601L, 316227766016L, 3162277660168L, 31622776601683L, 316227766016837L, 3162277660168379L, 31622776601683793L, 316227766016837933L, 3162277660168379331L};

    /* renamed from: d */
    public static final long[] f240899d = {1, 1, 2, 6, 24, 120, 720, 5040, 40320, 362880, 3628800, 39916800, 479001600, 6227020800L, 87178291200L, 1307674368000L, 20922789888000L, 355687428096000L, 6402373705728000L, 121645100408832000L, 2432902008176640000L};

    /* renamed from: e */
    public static final int[] f240900e = {Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, 3810779, 121977, 16175, 4337, 1733, 887, 534, 361, 265, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SERVICE_SPECIFIC_OFF, 169, 143, TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION, OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED, 101, 94, 88, 83, 79, 76, 74, 72, 70, 69, 68, 67, 67, 66, 66, 66, 66};

    /* renamed from: f */
    public static final int[] f240901f = {Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, 2642246, 86251, 11724, 3218, 1313, 684, 419, 287, 214, 169, 139, 119, 105, 95, 87, 81, 76, 73, 70, 68, 66, 64, 63, 62, 62, 61, 61, 61};

    /* renamed from: g */
    public static final long[][] f240902g = {new long[]{291830, 126401071349994536L}, new long[]{885594168, 725270293939359937L, 3569819667048198375L}, new long[]{273919523040L, 15, 7363882082L, 992620450144556L}, new long[]{47636622961200L, 2, 2570940, 211991001, 3749873356L}, new long[]{7999252175582850L, 2, 4130806001517L, 149795463772692060L, 186635894390467037L, 3967304179347715805L}, new long[]{585226005592931976L, 2, 123635709730000L, 9233062284813009L, 43835965440333360L, 761179012939631437L, 1263739024124850375L}, new long[]{Long.MAX_VALUE, 2, 325, 9375, 28178, 450775, 9780504, 1795265022}};

    /* compiled from: LongMath.java */
    /* renamed from: pm3.d$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f240903a;

        static {
            int[] iArr = new int[RoundingMode.values().length];
            f240903a = iArr;
            try {
                iArr[RoundingMode.UNNECESSARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f240903a[RoundingMode.DOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f240903a[RoundingMode.FLOOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f240903a[RoundingMode.UP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f240903a[RoundingMode.CEILING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f240903a[RoundingMode.HALF_DOWN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f240903a[RoundingMode.HALF_UP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f240903a[RoundingMode.HALF_EVEN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* renamed from: a */
    public static long m189241a(long j14, long j15) {
        long j16 = j14 + j15;
        C60602e.m189246b(((j14 ^ j15) < 0) | ((j14 ^ j16) >= 0), "checkedAdd", j14, j15);
        return j16;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: b */
    public static long m189242b(long j14, long j15, RoundingMode roundingMode) {
        C52609q.m165296q(roundingMode);
        long j16 = j14 / j15;
        long j17 = j14 - (j15 * j16);
        if (j17 == 0) {
            return j16;
        }
        int i14 = ((int) ((j14 ^ j15) >> 63)) | 1;
        switch (a.f240903a[roundingMode.ordinal()]) {
            case 1:
                C60602e.m189249e(j17 == 0);
                return j16;
            case 2:
                return j16;
            case 3:
                if (i14 >= 0) {
                    return j16;
                }
                return j16 + i14;
            case 4:
                return j16 + i14;
            case 5:
                if (i14 <= 0) {
                    return j16;
                }
                return j16 + i14;
            case 6:
            case 7:
            case 8:
                long jAbs = Math.abs(j17);
                long jAbs2 = jAbs - (Math.abs(j15) - jAbs);
                if (jAbs2 == 0) {
                    if (roundingMode != RoundingMode.HALF_UP && (roundingMode != RoundingMode.HALF_EVEN || (1 & j16) == 0)) {
                        return j16;
                    }
                } else if (jAbs2 <= 0) {
                    return j16;
                }
                return j16 + i14;
            default:
                throw new AssertionError();
        }
    }

    /* renamed from: c */
    public static long m189243c(long j14, long j15) {
        C60602e.m189247c(PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, j14);
        C60602e.m189247c("b", j15);
        if (j14 == 0) {
            return j15;
        }
        if (j15 == 0) {
            return j14;
        }
        int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j14);
        long jNumberOfTrailingZeros = j14 >> iNumberOfTrailingZeros;
        int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(j15);
        long j16 = j15 >> iNumberOfTrailingZeros2;
        while (jNumberOfTrailingZeros != j16) {
            long j17 = jNumberOfTrailingZeros - j16;
            long j18 = (j17 >> 63) & j17;
            long j19 = (j17 - j18) - j18;
            j16 += j18;
            jNumberOfTrailingZeros = j19 >> Long.numberOfTrailingZeros(j19);
        }
        return jNumberOfTrailingZeros << Math.min(iNumberOfTrailingZeros, iNumberOfTrailingZeros2);
    }

    /* renamed from: d */
    public static long m189244d(long j14, long j15) {
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j14) + Long.numberOfLeadingZeros(~j14) + Long.numberOfLeadingZeros(j15) + Long.numberOfLeadingZeros(~j15);
        if (iNumberOfLeadingZeros > 65) {
            return j14 * j15;
        }
        long j16 = ((j14 ^ j15) >>> 63) + Long.MAX_VALUE;
        if (!((iNumberOfLeadingZeros < 64) | ((j15 == Long.MIN_VALUE) & (j14 < 0)))) {
            long j17 = j14 * j15;
            if (j14 == 0 || j17 / j14 == j15) {
                return j17;
            }
        }
        return j16;
    }
}
