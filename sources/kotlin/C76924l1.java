package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.p125lx.common.MapConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SpringEstimation.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u001a7\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a7\u0010\n\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a/\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a/\u0010\u0012\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0011\u001a7\u0010\u0014\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a?\u0010\u0017\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"", "stiffness", "dampingRatio", "initialVelocity", "initialDisplacement", "delta", "", "b", "(FFFFF)J", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(DDDDD)J", "Lv/v;", "firstRoot", "p0", "v0", "g", "(Lv/v;DDD)D", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "secondRoot", "e", "(Lv/v;Lv/v;DDD)D", "initialPosition", "d", "(Lv/v;Lv/v;DDDD)J", "animation-core_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v.l1 */
/* loaded from: classes.dex */
public final class C76924l1 {
    /* renamed from: a */
    public static final long m241021a(double d14, double d15, double d16, double d17, double d18) {
        double dSqrt = 2.0d * d15 * Math.sqrt(d14);
        double d19 = (dSqrt * dSqrt) - (d14 * 4.0d);
        double d24 = -dSqrt;
        ComplexDouble complexDoubleM241251a = C76961w.m241251a(d19);
        complexDoubleM241251a._real += d24;
        complexDoubleM241251a._real *= 0.5d;
        complexDoubleM241251a._imaginary *= 0.5d;
        ComplexDouble complexDoubleM241251a2 = C76961w.m241251a(d19);
        double d25 = -1;
        complexDoubleM241251a2._real *= d25;
        complexDoubleM241251a2._imaginary *= d25;
        complexDoubleM241251a2._real += d24;
        complexDoubleM241251a2._real *= 0.5d;
        complexDoubleM241251a2._imaginary *= 0.5d;
        return m241024d(complexDoubleM241251a, complexDoubleM241251a2, d15, d16, d17, d18);
    }

    /* renamed from: b */
    public static final long m241022b(float f14, float f15, float f16, float f17, float f18) {
        if (f15 == 0.0f) {
            return 9223372036854L;
        }
        return m241021a(f14, f15, f16, f17, f18);
    }

    /* renamed from: c */
    public static final double m241023c(ComplexDouble complexDouble, double d14, double d15, double d16) {
        double d17 = d16;
        double d18 = complexDouble.get_real();
        double d19 = d18 * d14;
        double d24 = d15 - d19;
        double dLog = Math.log(Math.abs(d17 / d14)) / d18;
        double dLog2 = Math.log(Math.abs(d17 / d24));
        double dLog3 = dLog2;
        for (int i14 = 0; i14 < 6; i14++) {
            dLog3 = dLog2 - Math.log(Math.abs(dLog3 / d18));
        }
        double d25 = dLog3 / d18;
        if (!((Double.isInfinite(dLog) || Double.isNaN(dLog)) ? false : true)) {
            dLog = d25;
        } else if ((Double.isInfinite(d25) || Double.isNaN(d25)) ? false : true) {
            dLog = Math.max(dLog, d25);
        }
        double d26 = (-(d19 + d24)) / (d18 * d24);
        double d27 = d18 * d26;
        double dExp = (Math.exp(d27) * d14) + (d24 * d26 * Math.exp(d27));
        if (Double.isNaN(d26) || d26 <= MapConstants.DEFAULT_COORDINATE) {
            d17 = -d17;
        } else if (d26 <= MapConstants.DEFAULT_COORDINATE || (-dExp) >= d17) {
            dLog = (-(2.0d / d18)) - (d14 / d24);
        } else {
            if (d24 < MapConstants.DEFAULT_COORDINATE && d14 > MapConstants.DEFAULT_COORDINATE) {
                dLog = 0.0d;
            }
            d17 = -d17;
        }
        double dAbs = Double.MAX_VALUE;
        int i15 = 0;
        while (dAbs > 0.001d && i15 < 100) {
            i15++;
            double d28 = d18 * dLog;
            double d29 = d17;
            double dExp2 = dLog - ((((d14 + (d24 * dLog)) * Math.exp(d28)) + d17) / ((((1 + d28) * d24) + d19) * Math.exp(d28)));
            dAbs = Math.abs(dLog - dExp2);
            dLog = dExp2;
            d17 = d29;
        }
        return dLog;
    }

    /* renamed from: d */
    public static final long m241024d(ComplexDouble complexDouble, ComplexDouble complexDouble2, double d14, double d15, double d16, double d17) {
        if (d16 == MapConstants.DEFAULT_COORDINATE && d15 == MapConstants.DEFAULT_COORDINATE) {
            return 0L;
        }
        if (d16 < MapConstants.DEFAULT_COORDINATE) {
            d15 = -d15;
        }
        double d18 = d15;
        double dAbs = Math.abs(d16);
        return (long) ((d14 > 1.0d ? m241025e(complexDouble, complexDouble2, dAbs, d18, d17) : d14 < 1.0d ? m241027g(complexDouble, dAbs, d18, d17) : m241023c(complexDouble, dAbs, d18, d17)) * 1000.0d);
    }

    /* renamed from: e */
    public static final double m241025e(ComplexDouble complexDouble, ComplexDouble complexDouble2, double d14, double d15, double d16) {
        double d17 = d16;
        double d18 = complexDouble.get_real();
        double d19 = complexDouble2.get_real();
        double d24 = d18 - d19;
        double d25 = ((d18 * d14) - d15) / d24;
        double d26 = d14 - d25;
        double dLog = Math.log(Math.abs(d17 / d26)) / d18;
        double dLog2 = Math.log(Math.abs(d17 / d25)) / d19;
        if ((Double.isInfinite(dLog) || Double.isNaN(dLog)) ? false : true) {
            if ((Double.isInfinite(dLog2) || Double.isNaN(dLog2)) ? false : true) {
                dLog = Math.max(dLog, dLog2);
            }
            dLog2 = dLog;
        }
        double d27 = d26 * d18;
        double dLog3 = Math.log(d27 / ((-d25) * d19)) / (d19 - d18);
        if (Double.isNaN(dLog3) || dLog3 <= MapConstants.DEFAULT_COORDINATE) {
            d17 = -d17;
        } else if (dLog3 <= MapConstants.DEFAULT_COORDINATE || (-m241026f(d26, d18, dLog3, d25, d19)) >= d17) {
            dLog2 = Math.log((-((d25 * d19) * d19)) / (d27 * d18)) / d24;
        } else {
            if (d25 > MapConstants.DEFAULT_COORDINATE && d26 < MapConstants.DEFAULT_COORDINATE) {
                dLog2 = 0.0d;
            }
            d17 = -d17;
        }
        double d28 = d25 * d19;
        if (Math.abs((Math.exp(d18 * dLog2) * d27) + (Math.exp(d19 * dLog2) * d28)) < 1.0E-4d) {
            return dLog2;
        }
        double d29 = Double.MAX_VALUE;
        double d34 = d17;
        int i14 = 0;
        while (d29 > 0.001d && i14 < 100) {
            i14++;
            double d35 = d18 * dLog2;
            double d36 = d19 * dLog2;
            double dExp = dLog2 - ((((Math.exp(d35) * d26) + (Math.exp(d36) * d25)) + d34) / ((Math.exp(d35) * d27) + (Math.exp(d36) * d28)));
            double dAbs = Math.abs(dLog2 - dExp);
            dLog2 = dExp;
            d29 = dAbs;
        }
        return dLog2;
    }

    /* renamed from: f */
    public static final double m241026f(double d14, double d15, double d16, double d17, double d18) {
        return (d14 * Math.exp(d15 * d16)) + (d17 * Math.exp(d18 * d16));
    }

    /* renamed from: g */
    public static final double m241027g(ComplexDouble complexDouble, double d14, double d15, double d16) {
        double d17 = complexDouble.get_real();
        double d18 = (d15 - (d17 * d14)) / complexDouble.get_imaginary();
        return Math.log(d16 / Math.sqrt((d14 * d14) + (d18 * d18))) / d17;
    }
}
