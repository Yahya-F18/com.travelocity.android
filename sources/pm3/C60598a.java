package pm3;

import com.expedia.p125lx.common.MapConstants;
import java.math.RoundingMode;

/* compiled from: DoubleMath.java */
/* renamed from: pm3.a */
/* loaded from: classes10.dex */
public final class C60598a {

    /* renamed from: a */
    public static final double f240887a = Math.log(2.0d);

    /* renamed from: b */
    public static final double[] f240888b = {1.0d, 2.0922789888E13d, 2.631308369336935E35d, 1.2413915592536073E61d, 1.2688693218588417E89d, 7.156945704626381E118d, 9.916779348709496E149d, 1.974506857221074E182d, 3.856204823625804E215d, 5.5502938327393044E249d, 4.7147236359920616E284d};

    /* compiled from: DoubleMath.java */
    /* renamed from: pm3.a$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f240889a;

        static {
            int[] iArr = new int[RoundingMode.values().length];
            f240889a = iArr;
            try {
                iArr[RoundingMode.UNNECESSARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f240889a[RoundingMode.FLOOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f240889a[RoundingMode.CEILING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f240889a[RoundingMode.DOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f240889a[RoundingMode.UP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f240889a[RoundingMode.HALF_EVEN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f240889a[RoundingMode.HALF_UP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f240889a[RoundingMode.HALF_DOWN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* renamed from: a */
    public static boolean m189232a(double d14) {
        if (C60599b.m189236b(d14)) {
            return d14 == MapConstants.DEFAULT_COORDINATE || 52 - Long.numberOfTrailingZeros(C60599b.m189235a(d14)) <= Math.getExponent(d14);
        }
        return false;
    }

    /* renamed from: b */
    public static double m189233b(double d14, RoundingMode roundingMode) {
        if (!C60599b.m189236b(d14)) {
            throw new ArithmeticException("input is infinite or NaN");
        }
        switch (a.f240889a[roundingMode.ordinal()]) {
            case 1:
                C60602e.m189249e(m189232a(d14));
                return d14;
            case 2:
                return (d14 >= MapConstants.DEFAULT_COORDINATE || m189232a(d14)) ? d14 : ((long) d14) - 1;
            case 3:
                return (d14 <= MapConstants.DEFAULT_COORDINATE || m189232a(d14)) ? d14 : ((long) d14) + 1;
            case 4:
                return d14;
            case 5:
                if (m189232a(d14)) {
                    return d14;
                }
                return ((long) d14) + (d14 > MapConstants.DEFAULT_COORDINATE ? 1 : -1);
            case 6:
                return Math.rint(d14);
            case 7:
                double dRint = Math.rint(d14);
                return Math.abs(d14 - dRint) == 0.5d ? d14 + Math.copySign(0.5d, d14) : dRint;
            case 8:
                double dRint2 = Math.rint(d14);
                return Math.abs(d14 - dRint2) == 0.5d ? d14 : dRint2;
            default:
                throw new AssertionError();
        }
    }

    /* renamed from: c */
    public static long m189234c(double d14, RoundingMode roundingMode) {
        double dM189233b = m189233b(d14, roundingMode);
        C60602e.m189245a(((-9.223372036854776E18d) - dM189233b < 1.0d) & (dM189233b < 9.223372036854776E18d), d14, roundingMode);
        return (long) dM189233b;
    }
}
