package p052c3;

import android.graphics.Color;
import androidx.annotation.NonNull;
import com.expedia.bookings.data.SuggestionResultType;

/* compiled from: ColorUtils.java */
/* renamed from: c3.b */
/* loaded from: classes.dex */
public final class C7441b {

    /* renamed from: a */
    public static final ThreadLocal<double[]> f38450a = new ThreadLocal<>();

    /* renamed from: a */
    public static int m31263a(@NonNull float[] fArr) {
        int iRound;
        int iRound2;
        int iRound3;
        float f14 = fArr[0];
        float f15 = fArr[1];
        float f16 = fArr[2];
        float fAbs = (1.0f - Math.abs((f16 * 2.0f) - 1.0f)) * f15;
        float f17 = f16 - (0.5f * fAbs);
        float fAbs2 = (1.0f - Math.abs(((f14 / 60.0f) % 2.0f) - 1.0f)) * fAbs;
        switch (((int) f14) / 60) {
            case 0:
                iRound = Math.round((fAbs + f17) * 255.0f);
                iRound2 = Math.round((fAbs2 + f17) * 255.0f);
                iRound3 = Math.round(f17 * 255.0f);
                break;
            case 1:
                iRound = Math.round((fAbs2 + f17) * 255.0f);
                iRound2 = Math.round((fAbs + f17) * 255.0f);
                iRound3 = Math.round(f17 * 255.0f);
                break;
            case 2:
                iRound = Math.round(f17 * 255.0f);
                iRound2 = Math.round((fAbs + f17) * 255.0f);
                iRound3 = Math.round((fAbs2 + f17) * 255.0f);
                break;
            case 3:
                iRound = Math.round(f17 * 255.0f);
                iRound2 = Math.round((fAbs2 + f17) * 255.0f);
                iRound3 = Math.round((fAbs + f17) * 255.0f);
                break;
            case 4:
                iRound = Math.round((fAbs2 + f17) * 255.0f);
                iRound2 = Math.round(f17 * 255.0f);
                iRound3 = Math.round((fAbs + f17) * 255.0f);
                break;
            case 5:
            case 6:
                iRound = Math.round((fAbs + f17) * 255.0f);
                iRound2 = Math.round(f17 * 255.0f);
                iRound3 = Math.round((fAbs2 + f17) * 255.0f);
                break;
            default:
                iRound3 = 0;
                iRound = 0;
                iRound2 = 0;
                break;
        }
        return Color.rgb(m31277o(iRound, 0, SuggestionResultType.REGION), m31277o(iRound2, 0, SuggestionResultType.REGION), m31277o(iRound3, 0, SuggestionResultType.REGION));
    }

    /* renamed from: b */
    public static void m31264b(int i14, int i15, int i16, @NonNull float[] fArr) {
        float f14;
        float fAbs;
        float f15 = i14 / 255.0f;
        float f16 = i15 / 255.0f;
        float f17 = i16 / 255.0f;
        float fMax = Math.max(f15, Math.max(f16, f17));
        float fMin = Math.min(f15, Math.min(f16, f17));
        float f18 = fMax - fMin;
        float f19 = (fMax + fMin) / 2.0f;
        if (fMax == fMin) {
            f14 = 0.0f;
            fAbs = 0.0f;
        } else {
            f14 = fMax == f15 ? ((f16 - f17) / f18) % 6.0f : fMax == f16 ? ((f17 - f15) / f18) + 2.0f : 4.0f + ((f15 - f16) / f18);
            fAbs = f18 / (1.0f - Math.abs((2.0f * f19) - 1.0f));
        }
        float f24 = (f14 * 60.0f) % 360.0f;
        if (f24 < 0.0f) {
            f24 += 360.0f;
        }
        fArr[0] = m31276n(f24, 0.0f, 360.0f);
        fArr[1] = m31276n(fAbs, 0.0f, 1.0f);
        fArr[2] = m31276n(f19, 0.0f, 1.0f);
    }

    /* renamed from: c */
    public static void m31265c(int i14, int i15, int i16, @NonNull double[] dArr) {
        if (dArr.length != 3) {
            throw new IllegalArgumentException("outXyz must have a length of 3.");
        }
        double d14 = i14 / 255.0d;
        double dPow = d14 < 0.04045d ? d14 / 12.92d : Math.pow((d14 + 0.055d) / 1.055d, 2.4d);
        double d15 = i15 / 255.0d;
        double dPow2 = d15 < 0.04045d ? d15 / 12.92d : Math.pow((d15 + 0.055d) / 1.055d, 2.4d);
        double d16 = i16 / 255.0d;
        double dPow3 = d16 < 0.04045d ? d16 / 12.92d : Math.pow((d16 + 0.055d) / 1.055d, 2.4d);
        dArr[0] = ((0.4124d * dPow) + (0.3576d * dPow2) + (0.1805d * dPow3)) * 100.0d;
        dArr[1] = ((0.2126d * dPow) + (0.7152d * dPow2) + (0.0722d * dPow3)) * 100.0d;
        dArr[2] = ((dPow * 0.0193d) + (dPow2 * 0.1192d) + (dPow3 * 0.9505d)) * 100.0d;
    }

    /* renamed from: d */
    public static int m31266d(double d14, double d15, double d16) {
        double d17 = (((3.2406d * d14) + ((-1.5372d) * d15)) + ((-0.4986d) * d16)) / 100.0d;
        double d18 = ((((-0.9689d) * d14) + (1.8758d * d15)) + (0.0415d * d16)) / 100.0d;
        double d19 = (((0.0557d * d14) + ((-0.204d) * d15)) + (1.057d * d16)) / 100.0d;
        return Color.rgb(m31277o((int) Math.round((d17 > 0.0031308d ? (Math.pow(d17, 0.4166666666666667d) * 1.055d) - 0.055d : d17 * 12.92d) * 255.0d), 0, SuggestionResultType.REGION), m31277o((int) Math.round((d18 > 0.0031308d ? (Math.pow(d18, 0.4166666666666667d) * 1.055d) - 0.055d : d18 * 12.92d) * 255.0d), 0, SuggestionResultType.REGION), m31277o((int) Math.round((d19 > 0.0031308d ? (Math.pow(d19, 0.4166666666666667d) * 1.055d) - 0.055d : d19 * 12.92d) * 255.0d), 0, SuggestionResultType.REGION));
    }

    /* renamed from: e */
    public static int m31267e(int i14, int i15, float f14) {
        float f15 = 1.0f - f14;
        return Color.argb((int) ((Color.alpha(i14) * f15) + (Color.alpha(i15) * f14)), (int) ((Color.red(i14) * f15) + (Color.red(i15) * f14)), (int) ((Color.green(i14) * f15) + (Color.green(i15) * f14)), (int) ((Color.blue(i14) * f15) + (Color.blue(i15) * f14)));
    }

    /* renamed from: f */
    public static double m31268f(int i14, int i15) {
        if (Color.alpha(i15) != 255) {
            throw new IllegalArgumentException("background can not be translucent: #" + Integer.toHexString(i15));
        }
        if (Color.alpha(i14) < 255) {
            i14 = m31274l(i14, i15);
        }
        double dM31269g = m31269g(i14) + 0.05d;
        double dM31269g2 = m31269g(i15) + 0.05d;
        return Math.max(dM31269g, dM31269g2) / Math.min(dM31269g, dM31269g2);
    }

    /* renamed from: g */
    public static double m31269g(int i14) {
        double[] dArrM31278p = m31278p();
        m31272j(i14, dArrM31278p);
        return dArrM31278p[1] / 100.0d;
    }

    /* renamed from: h */
    public static int m31270h(int i14, int i15, float f14) {
        int iAlpha = Color.alpha(i15);
        int i16 = SuggestionResultType.REGION;
        if (iAlpha != 255) {
            throw new IllegalArgumentException("background can not be translucent: #" + Integer.toHexString(i15));
        }
        double d14 = f14;
        if (m31268f(m31279q(i14, SuggestionResultType.REGION), i15) < d14) {
            return -1;
        }
        int i17 = 0;
        for (int i18 = 0; i18 <= 10 && i16 - i17 > 1; i18++) {
            int i19 = (i17 + i16) / 2;
            if (m31268f(m31279q(i14, i19), i15) < d14) {
                i17 = i19;
            } else {
                i16 = i19;
            }
        }
        return i16;
    }

    /* renamed from: i */
    public static void m31271i(int i14, @NonNull float[] fArr) {
        m31264b(Color.red(i14), Color.green(i14), Color.blue(i14), fArr);
    }

    /* renamed from: j */
    public static void m31272j(int i14, @NonNull double[] dArr) {
        m31265c(Color.red(i14), Color.green(i14), Color.blue(i14), dArr);
    }

    /* renamed from: k */
    public static int m31273k(int i14, int i15) {
        return 255 - (((255 - i15) * (255 - i14)) / SuggestionResultType.REGION);
    }

    /* renamed from: l */
    public static int m31274l(int i14, int i15) {
        int iAlpha = Color.alpha(i15);
        int iAlpha2 = Color.alpha(i14);
        int iM31273k = m31273k(iAlpha2, iAlpha);
        return Color.argb(iM31273k, m31275m(Color.red(i14), iAlpha2, Color.red(i15), iAlpha, iM31273k), m31275m(Color.green(i14), iAlpha2, Color.green(i15), iAlpha, iM31273k), m31275m(Color.blue(i14), iAlpha2, Color.blue(i15), iAlpha, iM31273k));
    }

    /* renamed from: m */
    public static int m31275m(int i14, int i15, int i16, int i17, int i18) {
        if (i18 == 0) {
            return 0;
        }
        return (((i14 * SuggestionResultType.REGION) * i15) + ((i16 * i17) * (255 - i15))) / (i18 * SuggestionResultType.REGION);
    }

    /* renamed from: n */
    public static float m31276n(float f14, float f15, float f16) {
        return f14 < f15 ? f15 : Math.min(f14, f16);
    }

    /* renamed from: o */
    public static int m31277o(int i14, int i15, int i16) {
        return i14 < i15 ? i15 : Math.min(i14, i16);
    }

    /* renamed from: p */
    public static double[] m31278p() {
        ThreadLocal<double[]> threadLocal = f38450a;
        double[] dArr = threadLocal.get();
        if (dArr != null) {
            return dArr;
        }
        double[] dArr2 = new double[3];
        threadLocal.set(dArr2);
        return dArr2;
    }

    /* renamed from: q */
    public static int m31279q(int i14, int i15) {
        if (i15 < 0 || i15 > 255) {
            throw new IllegalArgumentException("alpha must be between 0 and 255.");
        }
        return (i14 & 16777215) | (i15 << 24);
    }
}
