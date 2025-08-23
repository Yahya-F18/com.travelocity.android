package pm3;

import com.expedia.bookings.utils.Constants;
import java.math.RoundingMode;
import mm3.C52609q;
import okhttp3.internal.http2.Http2Connection;

/* compiled from: IntMath.java */
/* renamed from: pm3.c */
/* loaded from: classes10.dex */
public final class C60600c {

    /* renamed from: a */
    public static final byte[] f240890a = {9, 9, 9, 8, 8, 8, 7, 7, 7, 6, 6, 6, 6, 5, 5, 5, 4, 4, 4, 3, 3, 3, 3, 2, 2, 2, 1, 1, 1, 0, 0, 0, 0};

    /* renamed from: b */
    public static final int[] f240891b = {1, 10, 100, 1000, Constants.LX_LAST_PAGE_INDEX, 100000, 1000000, 10000000, 100000000, Http2Connection.DEGRADED_PONG_TIMEOUT_NS};

    /* renamed from: c */
    public static final int[] f240892c = {3, 31, 316, 3162, 31622, 316227, 3162277, 31622776, 316227766, Integer.MAX_VALUE};

    /* renamed from: d */
    public static final int[] f240893d = {1, 1, 2, 6, 24, Constants.SWIPE_MIN_DISTANCE, 720, 5040, 40320, 362880, 3628800, 39916800, 479001600};

    /* renamed from: e */
    public static int[] f240894e = {Integer.MAX_VALUE, Integer.MAX_VALUE, 65536, 2345, 477, 193, 110, 75, 58, 49, 43, 39, 37, 35, 34, 34, 33};

    /* compiled from: IntMath.java */
    /* renamed from: pm3.c$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f240895a;

        static {
            int[] iArr = new int[RoundingMode.values().length];
            f240895a = iArr;
            try {
                iArr[RoundingMode.UNNECESSARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f240895a[RoundingMode.DOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f240895a[RoundingMode.FLOOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f240895a[RoundingMode.UP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f240895a[RoundingMode.CEILING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f240895a[RoundingMode.HALF_DOWN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f240895a[RoundingMode.HALF_UP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f240895a[RoundingMode.HALF_EVEN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static int m189237a(int i14, int i15, RoundingMode roundingMode) {
        C52609q.m165296q(roundingMode);
        if (i15 == 0) {
            throw new ArithmeticException("/ by zero");
        }
        int i16 = i14 / i15;
        int i17 = i14 - (i15 * i16);
        if (i17 == 0) {
            return i16;
        }
        int i18 = ((i14 ^ i15) >> 31) | 1;
        switch (a.f240895a[roundingMode.ordinal()]) {
            case 1:
                C60602e.m189249e(i17 == 0);
                return i16;
            case 2:
                return i16;
            case 3:
                if (i18 >= 0) {
                    return i16;
                }
                return i16 + i18;
            case 4:
                return i16 + i18;
            case 5:
                if (i18 <= 0) {
                    return i16;
                }
                return i16 + i18;
            case 6:
            case 7:
            case 8:
                int iAbs = Math.abs(i17);
                int iAbs2 = iAbs - (Math.abs(i15) - iAbs);
                if (iAbs2 == 0) {
                    if (roundingMode != RoundingMode.HALF_UP) {
                        if (!((roundingMode == RoundingMode.HALF_EVEN) & ((i16 & 1) != 0))) {
                            return i16;
                        }
                    }
                } else if (iAbs2 <= 0) {
                    return i16;
                }
                return i16 + i18;
            default:
                throw new AssertionError();
        }
    }

    /* renamed from: b */
    public static boolean m189238b(int i14) {
        return (i14 > 0) & ((i14 & (i14 + (-1))) == 0);
    }

    /* renamed from: c */
    public static int m189239c(int i14, int i15) {
        return (~(~(i14 - i15))) >>> 31;
    }

    /* renamed from: d */
    public static int m189240d(int i14, RoundingMode roundingMode) {
        C60602e.m189248d("x", i14);
        switch (a.f240895a[roundingMode.ordinal()]) {
            case 1:
                C60602e.m189249e(m189238b(i14));
                break;
            case 2:
            case 3:
                break;
            case 4:
            case 5:
                return 32 - Integer.numberOfLeadingZeros(i14 - 1);
            case 6:
            case 7:
            case 8:
                int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i14);
                return (31 - iNumberOfLeadingZeros) + m189239c((-1257966797) >>> iNumberOfLeadingZeros, i14);
            default:
                throw new AssertionError();
        }
        return 31 - Integer.numberOfLeadingZeros(i14);
    }
}
