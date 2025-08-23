package p561r2;

import com.expedia.p125lx.common.MapConstants;
import java.lang.reflect.Array;
import java.util.Arrays;

/* compiled from: MonotonicCurveFit.java */
/* renamed from: r2.g */
/* loaded from: classes.dex */
public class C63579g extends AbstractC63574b {

    /* renamed from: a */
    public double[] f253668a;

    /* renamed from: b */
    public double[][] f253669b;

    /* renamed from: c */
    public double[][] f253670c;

    /* renamed from: d */
    public boolean f253671d = true;

    /* renamed from: e */
    public double[] f253672e;

    public C63579g(double[] dArr, double[][] dArr2) {
        int length = dArr.length;
        int length2 = dArr2[0].length;
        this.f253672e = new double[length2];
        int i14 = length - 1;
        Class cls = Double.TYPE;
        double[][] dArr3 = (double[][]) Array.newInstance((Class<?>) cls, i14, length2);
        double[][] dArr4 = (double[][]) Array.newInstance((Class<?>) cls, length, length2);
        for (int i15 = 0; i15 < length2; i15++) {
            int i16 = 0;
            while (i16 < i14) {
                int i17 = i16 + 1;
                double d14 = dArr[i17] - dArr[i16];
                double[] dArr5 = dArr3[i16];
                double d15 = (dArr2[i17][i15] - dArr2[i16][i15]) / d14;
                dArr5[i15] = d15;
                if (i16 == 0) {
                    dArr4[i16][i15] = d15;
                } else {
                    dArr4[i16][i15] = (dArr3[i16 - 1][i15] + d15) * 0.5d;
                }
                i16 = i17;
            }
            dArr4[i14][i15] = dArr3[length - 2][i15];
        }
        for (int i18 = 0; i18 < i14; i18++) {
            for (int i19 = 0; i19 < length2; i19++) {
                double d16 = dArr3[i18][i19];
                if (d16 == MapConstants.DEFAULT_COORDINATE) {
                    dArr4[i18][i19] = 0.0d;
                    dArr4[i18 + 1][i19] = 0.0d;
                } else {
                    double d17 = dArr4[i18][i19] / d16;
                    int i24 = i18 + 1;
                    double d18 = dArr4[i24][i19] / d16;
                    double dHypot = Math.hypot(d17, d18);
                    if (dHypot > 9.0d) {
                        double d19 = 3.0d / dHypot;
                        double[] dArr6 = dArr4[i18];
                        double[] dArr7 = dArr3[i18];
                        dArr6[i19] = d17 * d19 * dArr7[i19];
                        dArr4[i24][i19] = d19 * d18 * dArr7[i19];
                    }
                }
            }
        }
        this.f253668a = dArr;
        this.f253669b = dArr2;
        this.f253670c = dArr4;
    }

    /* renamed from: h */
    public static C63579g m197986h(String str) {
        double[] dArr = new double[str.length() / 2];
        int iIndexOf = str.indexOf(40) + 1;
        int iIndexOf2 = str.indexOf(44, iIndexOf);
        int i14 = 0;
        while (iIndexOf2 != -1) {
            dArr[i14] = Double.parseDouble(str.substring(iIndexOf, iIndexOf2).trim());
            iIndexOf = iIndexOf2 + 1;
            iIndexOf2 = str.indexOf(44, iIndexOf);
            i14++;
        }
        dArr[i14] = Double.parseDouble(str.substring(iIndexOf, str.indexOf(41, iIndexOf)).trim());
        return m197987i(Arrays.copyOf(dArr, i14 + 1));
    }

    /* renamed from: i */
    public static C63579g m197987i(double[] dArr) {
        int length = (dArr.length * 3) - 2;
        int length2 = dArr.length - 1;
        double d14 = 1.0d / length2;
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, length, 1);
        double[] dArr3 = new double[length];
        for (int i14 = 0; i14 < dArr.length; i14++) {
            double d15 = dArr[i14];
            int i15 = i14 + length2;
            dArr2[i15][0] = d15;
            double d16 = i14 * d14;
            dArr3[i15] = d16;
            if (i14 > 0) {
                int i16 = (length2 * 2) + i14;
                dArr2[i16][0] = d15 + 1.0d;
                dArr3[i16] = d16 + 1.0d;
                int i17 = i14 - 1;
                dArr2[i17][0] = (d15 - 1.0d) - d14;
                dArr3[i17] = (d16 - 1.0d) - d14;
            }
        }
        return new C63579g(dArr3, dArr2);
    }

    /* renamed from: j */
    public static double m197988j(double d14, double d15, double d16, double d17, double d18, double d19) {
        double d24 = d15 * d15;
        double d25 = d15 * 6.0d;
        double d26 = (((((-6.0d) * d24) * d17) + (d25 * d17)) + ((6.0d * d24) * d16)) - (d25 * d16);
        double d27 = 3.0d * d14;
        return ((((d26 + ((d27 * d19) * d24)) + ((d27 * d18) * d24)) - (((2.0d * d14) * d19) * d15)) - (((4.0d * d14) * d18) * d15)) + (d14 * d18);
    }

    /* renamed from: l */
    public static double m197989l(double d14, double d15, double d16, double d17, double d18, double d19) {
        double d24 = d15 * d15;
        double d25 = d24 * d15;
        double d26 = 3.0d * d24;
        double d27 = ((((((-2.0d) * d25) * d17) + (d26 * d17)) + ((d25 * 2.0d) * d16)) - (d26 * d16)) + d16;
        double d28 = d14 * d19;
        double d29 = d14 * d18;
        return ((((d27 + (d28 * d25)) + (d25 * d29)) - (d28 * d24)) - (((d14 * 2.0d) * d18) * d24)) + (d29 * d15);
    }

    @Override // p561r2.AbstractC63574b
    /* renamed from: c */
    public double mo197949c(double d14, int i14) {
        double d15;
        double d16;
        double dM197990k;
        double[] dArr = this.f253668a;
        int length = dArr.length;
        int i15 = 0;
        if (this.f253671d) {
            double d17 = dArr[0];
            if (d14 <= d17) {
                d15 = this.f253669b[0][i14];
                d16 = d14 - d17;
                dM197990k = m197990k(d17, i14);
            } else {
                int i16 = length - 1;
                double d18 = dArr[i16];
                if (d14 >= d18) {
                    d15 = this.f253669b[i16][i14];
                    d16 = d14 - d18;
                    dM197990k = m197990k(d18, i14);
                }
            }
            return d15 + (d16 * dM197990k);
        }
        if (d14 <= dArr[0]) {
            return this.f253669b[0][i14];
        }
        int i17 = length - 1;
        if (d14 >= dArr[i17]) {
            return this.f253669b[i17][i14];
        }
        while (i15 < length - 1) {
            double[] dArr2 = this.f253668a;
            double d19 = dArr2[i15];
            if (d14 == d19) {
                return this.f253669b[i15][i14];
            }
            int i18 = i15 + 1;
            double d24 = dArr2[i18];
            if (d14 < d24) {
                double d25 = d24 - d19;
                double d26 = (d14 - d19) / d25;
                double[][] dArr3 = this.f253669b;
                double d27 = dArr3[i15][i14];
                double d28 = dArr3[i18][i14];
                double[][] dArr4 = this.f253670c;
                return m197989l(d25, d26, d27, d28, dArr4[i15][i14], dArr4[i18][i14]);
            }
            i15 = i18;
        }
        return MapConstants.DEFAULT_COORDINATE;
    }

    @Override // p561r2.AbstractC63574b
    /* renamed from: d */
    public void mo197950d(double d14, double[] dArr) {
        double[] dArr2 = this.f253668a;
        int length = dArr2.length;
        int i14 = 0;
        int length2 = this.f253669b[0].length;
        if (this.f253671d) {
            double d15 = dArr2[0];
            if (d14 <= d15) {
                mo197952f(d15, this.f253672e);
                for (int i15 = 0; i15 < length2; i15++) {
                    dArr[i15] = this.f253669b[0][i15] + ((d14 - this.f253668a[0]) * this.f253672e[i15]);
                }
                return;
            }
            int i16 = length - 1;
            double d16 = dArr2[i16];
            if (d14 >= d16) {
                mo197952f(d16, this.f253672e);
                while (i14 < length2) {
                    dArr[i14] = this.f253669b[i16][i14] + ((d14 - this.f253668a[i16]) * this.f253672e[i14]);
                    i14++;
                }
                return;
            }
        } else {
            if (d14 <= dArr2[0]) {
                for (int i17 = 0; i17 < length2; i17++) {
                    dArr[i17] = this.f253669b[0][i17];
                }
                return;
            }
            int i18 = length - 1;
            if (d14 >= dArr2[i18]) {
                while (i14 < length2) {
                    dArr[i14] = this.f253669b[i18][i14];
                    i14++;
                }
                return;
            }
        }
        int i19 = 0;
        while (i19 < length - 1) {
            if (d14 == this.f253668a[i19]) {
                for (int i24 = 0; i24 < length2; i24++) {
                    dArr[i24] = this.f253669b[i19][i24];
                }
            }
            double[] dArr3 = this.f253668a;
            int i25 = i19 + 1;
            double d17 = dArr3[i25];
            if (d14 < d17) {
                double d18 = dArr3[i19];
                double d19 = d17 - d18;
                double d24 = (d14 - d18) / d19;
                while (i14 < length2) {
                    double[][] dArr4 = this.f253669b;
                    double d25 = dArr4[i19][i14];
                    double d26 = dArr4[i25][i14];
                    double[][] dArr5 = this.f253670c;
                    dArr[i14] = m197989l(d19, d24, d25, d26, dArr5[i19][i14], dArr5[i25][i14]);
                    i14++;
                }
                return;
            }
            i19 = i25;
        }
    }

    @Override // p561r2.AbstractC63574b
    /* renamed from: e */
    public void mo197951e(double d14, float[] fArr) {
        double[] dArr = this.f253668a;
        int length = dArr.length;
        int i14 = 0;
        int length2 = this.f253669b[0].length;
        if (this.f253671d) {
            double d15 = dArr[0];
            if (d14 <= d15) {
                mo197952f(d15, this.f253672e);
                for (int i15 = 0; i15 < length2; i15++) {
                    fArr[i15] = (float) (this.f253669b[0][i15] + ((d14 - this.f253668a[0]) * this.f253672e[i15]));
                }
                return;
            }
            int i16 = length - 1;
            double d16 = dArr[i16];
            if (d14 >= d16) {
                mo197952f(d16, this.f253672e);
                while (i14 < length2) {
                    fArr[i14] = (float) (this.f253669b[i16][i14] + ((d14 - this.f253668a[i16]) * this.f253672e[i14]));
                    i14++;
                }
                return;
            }
        } else {
            if (d14 <= dArr[0]) {
                for (int i17 = 0; i17 < length2; i17++) {
                    fArr[i17] = (float) this.f253669b[0][i17];
                }
                return;
            }
            int i18 = length - 1;
            if (d14 >= dArr[i18]) {
                while (i14 < length2) {
                    fArr[i14] = (float) this.f253669b[i18][i14];
                    i14++;
                }
                return;
            }
        }
        int i19 = 0;
        while (i19 < length - 1) {
            if (d14 == this.f253668a[i19]) {
                for (int i24 = 0; i24 < length2; i24++) {
                    fArr[i24] = (float) this.f253669b[i19][i24];
                }
            }
            double[] dArr2 = this.f253668a;
            int i25 = i19 + 1;
            double d17 = dArr2[i25];
            if (d14 < d17) {
                double d18 = dArr2[i19];
                double d19 = d17 - d18;
                double d24 = (d14 - d18) / d19;
                while (i14 < length2) {
                    double[][] dArr3 = this.f253669b;
                    double d25 = dArr3[i19][i14];
                    double d26 = dArr3[i25][i14];
                    double[][] dArr4 = this.f253670c;
                    fArr[i14] = (float) m197989l(d19, d24, d25, d26, dArr4[i19][i14], dArr4[i25][i14]);
                    i14++;
                }
                return;
            }
            i19 = i25;
        }
    }

    @Override // p561r2.AbstractC63574b
    /* renamed from: f */
    public void mo197952f(double d14, double[] dArr) {
        double[] dArr2 = this.f253668a;
        int length = dArr2.length;
        int length2 = this.f253669b[0].length;
        double d15 = dArr2[0];
        if (d14 > d15) {
            d15 = dArr2[length - 1];
            if (d14 < d15) {
                d15 = d14;
            }
        }
        int i14 = 0;
        while (i14 < length - 1) {
            double[] dArr3 = this.f253668a;
            int i15 = i14 + 1;
            double d16 = dArr3[i15];
            if (d15 <= d16) {
                double d17 = dArr3[i14];
                double d18 = d16 - d17;
                double d19 = (d15 - d17) / d18;
                for (int i16 = 0; i16 < length2; i16++) {
                    double[][] dArr4 = this.f253669b;
                    double d24 = dArr4[i14][i16];
                    double d25 = dArr4[i15][i16];
                    double[][] dArr5 = this.f253670c;
                    dArr[i16] = m197988j(d18, d19, d24, d25, dArr5[i14][i16], dArr5[i15][i16]) / d18;
                }
                return;
            }
            i14 = i15;
        }
    }

    @Override // p561r2.AbstractC63574b
    /* renamed from: g */
    public double[] mo197953g() {
        return this.f253668a;
    }

    /* renamed from: k */
    public double m197990k(double d14, int i14) {
        double[] dArr = this.f253668a;
        int length = dArr.length;
        int i15 = 0;
        double d15 = dArr[0];
        if (d14 >= d15) {
            d15 = dArr[length - 1];
            if (d14 < d15) {
                d15 = d14;
            }
        }
        while (i15 < length - 1) {
            double[] dArr2 = this.f253668a;
            int i16 = i15 + 1;
            double d16 = dArr2[i16];
            if (d15 <= d16) {
                double d17 = dArr2[i15];
                double d18 = d16 - d17;
                double d19 = (d15 - d17) / d18;
                double[][] dArr3 = this.f253669b;
                double d24 = dArr3[i15][i14];
                double d25 = dArr3[i16][i14];
                double[][] dArr4 = this.f253670c;
                return m197988j(d18, d19, d24, d25, dArr4[i15][i14], dArr4[i16][i14]) / d18;
            }
            i15 = i16;
        }
        return MapConstants.DEFAULT_COORDINATE;
    }
}
