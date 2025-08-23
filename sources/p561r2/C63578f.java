package p561r2;

import com.expedia.p125lx.common.MapConstants;

/* compiled from: LinearCurveFit.java */
/* renamed from: r2.f */
/* loaded from: classes.dex */
public class C63578f extends AbstractC63574b {

    /* renamed from: a */
    public double[] f253663a;

    /* renamed from: b */
    public double[][] f253664b;

    /* renamed from: c */
    public double f253665c;

    /* renamed from: d */
    public boolean f253666d = true;

    /* renamed from: e */
    public double[] f253667e;

    public C63578f(double[] dArr, double[][] dArr2) {
        this.f253665c = Double.NaN;
        int length = dArr.length;
        int length2 = dArr2[0].length;
        this.f253667e = new double[length2];
        this.f253663a = dArr;
        this.f253664b = dArr2;
        if (length2 <= 2) {
            return;
        }
        int i14 = 0;
        double d14 = 0.0d;
        while (true) {
            double d15 = d14;
            if (i14 >= dArr.length) {
                this.f253665c = MapConstants.DEFAULT_COORDINATE;
                return;
            }
            double d16 = dArr2[i14][0];
            if (i14 > 0) {
                Math.hypot(d16 - d14, d16 - d15);
            }
            i14++;
            d14 = d16;
        }
    }

    @Override // p561r2.AbstractC63574b
    /* renamed from: c */
    public double mo197949c(double d14, int i14) {
        double[] dArr = this.f253663a;
        int length = dArr.length;
        int i15 = 0;
        if (this.f253666d) {
            double d15 = dArr[0];
            if (d14 <= d15) {
                return this.f253664b[0][i14] + ((d14 - d15) * m197985h(d15, i14));
            }
            int i16 = length - 1;
            double d16 = dArr[i16];
            if (d14 >= d16) {
                return this.f253664b[i16][i14] + ((d14 - d16) * m197985h(d16, i14));
            }
        } else {
            if (d14 <= dArr[0]) {
                return this.f253664b[0][i14];
            }
            int i17 = length - 1;
            if (d14 >= dArr[i17]) {
                return this.f253664b[i17][i14];
            }
        }
        while (i15 < length - 1) {
            double[] dArr2 = this.f253663a;
            double d17 = dArr2[i15];
            if (d14 == d17) {
                return this.f253664b[i15][i14];
            }
            int i18 = i15 + 1;
            double d18 = dArr2[i18];
            if (d14 < d18) {
                double d19 = (d14 - d17) / (d18 - d17);
                double[][] dArr3 = this.f253664b;
                return (dArr3[i15][i14] * (1.0d - d19)) + (dArr3[i18][i14] * d19);
            }
            i15 = i18;
        }
        return MapConstants.DEFAULT_COORDINATE;
    }

    @Override // p561r2.AbstractC63574b
    /* renamed from: d */
    public void mo197950d(double d14, double[] dArr) {
        double[] dArr2 = this.f253663a;
        int length = dArr2.length;
        int i14 = 0;
        int length2 = this.f253664b[0].length;
        if (this.f253666d) {
            double d15 = dArr2[0];
            if (d14 <= d15) {
                mo197952f(d15, this.f253667e);
                for (int i15 = 0; i15 < length2; i15++) {
                    dArr[i15] = this.f253664b[0][i15] + ((d14 - this.f253663a[0]) * this.f253667e[i15]);
                }
                return;
            }
            int i16 = length - 1;
            double d16 = dArr2[i16];
            if (d14 >= d16) {
                mo197952f(d16, this.f253667e);
                while (i14 < length2) {
                    dArr[i14] = this.f253664b[i16][i14] + ((d14 - this.f253663a[i16]) * this.f253667e[i14]);
                    i14++;
                }
                return;
            }
        } else {
            if (d14 <= dArr2[0]) {
                for (int i17 = 0; i17 < length2; i17++) {
                    dArr[i17] = this.f253664b[0][i17];
                }
                return;
            }
            int i18 = length - 1;
            if (d14 >= dArr2[i18]) {
                while (i14 < length2) {
                    dArr[i14] = this.f253664b[i18][i14];
                    i14++;
                }
                return;
            }
        }
        int i19 = 0;
        while (i19 < length - 1) {
            if (d14 == this.f253663a[i19]) {
                for (int i24 = 0; i24 < length2; i24++) {
                    dArr[i24] = this.f253664b[i19][i24];
                }
            }
            double[] dArr3 = this.f253663a;
            int i25 = i19 + 1;
            double d17 = dArr3[i25];
            if (d14 < d17) {
                double d18 = dArr3[i19];
                double d19 = (d14 - d18) / (d17 - d18);
                while (i14 < length2) {
                    double[][] dArr4 = this.f253664b;
                    dArr[i14] = (dArr4[i19][i14] * (1.0d - d19)) + (dArr4[i25][i14] * d19);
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
        double[] dArr = this.f253663a;
        int length = dArr.length;
        int i14 = 0;
        int length2 = this.f253664b[0].length;
        if (this.f253666d) {
            double d15 = dArr[0];
            if (d14 <= d15) {
                mo197952f(d15, this.f253667e);
                for (int i15 = 0; i15 < length2; i15++) {
                    fArr[i15] = (float) (this.f253664b[0][i15] + ((d14 - this.f253663a[0]) * this.f253667e[i15]));
                }
                return;
            }
            int i16 = length - 1;
            double d16 = dArr[i16];
            if (d14 >= d16) {
                mo197952f(d16, this.f253667e);
                while (i14 < length2) {
                    fArr[i14] = (float) (this.f253664b[i16][i14] + ((d14 - this.f253663a[i16]) * this.f253667e[i14]));
                    i14++;
                }
                return;
            }
        } else {
            if (d14 <= dArr[0]) {
                for (int i17 = 0; i17 < length2; i17++) {
                    fArr[i17] = (float) this.f253664b[0][i17];
                }
                return;
            }
            int i18 = length - 1;
            if (d14 >= dArr[i18]) {
                while (i14 < length2) {
                    fArr[i14] = (float) this.f253664b[i18][i14];
                    i14++;
                }
                return;
            }
        }
        int i19 = 0;
        while (i19 < length - 1) {
            if (d14 == this.f253663a[i19]) {
                for (int i24 = 0; i24 < length2; i24++) {
                    fArr[i24] = (float) this.f253664b[i19][i24];
                }
            }
            double[] dArr2 = this.f253663a;
            int i25 = i19 + 1;
            double d17 = dArr2[i25];
            if (d14 < d17) {
                double d18 = dArr2[i19];
                double d19 = (d14 - d18) / (d17 - d18);
                while (i14 < length2) {
                    double[][] dArr3 = this.f253664b;
                    fArr[i14] = (float) ((dArr3[i19][i14] * (1.0d - d19)) + (dArr3[i25][i14] * d19));
                    i14++;
                }
                return;
            }
            i19 = i25;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x000f A[PHI: r4
  0x000f: PHI (r4v5 double) = (r4v0 double), (r4v2 double) binds: [B:3:0x000d, B:6:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p561r2.AbstractC63574b
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo197952f(double r11, double[] r13) {
        /*
            r10 = this;
            double[] r0 = r10.f253663a
            int r1 = r0.length
            double[][] r2 = r10.f253664b
            r3 = 0
            r2 = r2[r3]
            int r2 = r2.length
            r4 = r0[r3]
            int r6 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r6 > 0) goto L11
        Lf:
            r11 = r4
            goto L1a
        L11:
            int r4 = r1 + (-1)
            r4 = r0[r4]
            int r0 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r0 < 0) goto L1a
            goto Lf
        L1a:
            r0 = r3
        L1b:
            int r4 = r1 + (-1)
            if (r0 >= r4) goto L41
            double[] r4 = r10.f253663a
            int r5 = r0 + 1
            r6 = r4[r5]
            int r8 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r8 > 0) goto L3f
            r11 = r4[r0]
            double r6 = r6 - r11
        L2c:
            if (r3 >= r2) goto L41
            double[][] r11 = r10.f253664b
            r12 = r11[r0]
            r8 = r12[r3]
            r11 = r11[r5]
            r11 = r11[r3]
            double r11 = r11 - r8
            double r11 = r11 / r6
            r13[r3] = r11
            int r3 = r3 + 1
            goto L2c
        L3f:
            r0 = r5
            goto L1b
        L41:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p561r2.C63578f.mo197952f(double, double[]):void");
    }

    @Override // p561r2.AbstractC63574b
    /* renamed from: g */
    public double[] mo197953g() {
        return this.f253663a;
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x000a A[PHI: r3
  0x000a: PHI (r3v4 double) = (r3v0 double), (r3v2 double) binds: [B:3:0x0008, B:6:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public double m197985h(double r8, int r10) {
        /*
            r7 = this;
            double[] r0 = r7.f253663a
            int r1 = r0.length
            r2 = 0
            r3 = r0[r2]
            int r5 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r5 >= 0) goto Lc
        La:
            r8 = r3
            goto L15
        Lc:
            int r3 = r1 + (-1)
            r3 = r0[r3]
            int r0 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r0 < 0) goto L15
            goto La
        L15:
            int r0 = r1 + (-1)
            if (r2 >= r0) goto L35
            double[] r0 = r7.f253663a
            int r3 = r2 + 1
            r4 = r0[r3]
            int r6 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r6 > 0) goto L33
            r8 = r0[r2]
            double r4 = r4 - r8
            double[][] r7 = r7.f253664b
            r8 = r7[r2]
            r8 = r8[r10]
            r7 = r7[r3]
            r0 = r7[r10]
            double r0 = r0 - r8
            double r0 = r0 / r4
            return r0
        L33:
            r2 = r3
            goto L15
        L35:
            r7 = 0
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p561r2.C63578f.m197985h(double, int):double");
    }
}
