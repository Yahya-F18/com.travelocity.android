package p561r2;

import com.expedia.p125lx.common.MapConstants;
import java.util.Arrays;

/* compiled from: Oscillator.java */
/* renamed from: r2.h */
/* loaded from: classes.dex */
public class C63580h {

    /* renamed from: c */
    public double[] f253675c;

    /* renamed from: d */
    public String f253676d;

    /* renamed from: e */
    public C63579g f253677e;

    /* renamed from: f */
    public int f253678f;

    /* renamed from: a */
    public float[] f253673a = new float[0];

    /* renamed from: b */
    public double[] f253674b = new double[0];

    /* renamed from: g */
    public double f253679g = 6.283185307179586d;

    /* renamed from: h */
    public boolean f253680h = false;

    /* renamed from: a */
    public void m197991a(double d14, float f14) {
        int length = this.f253673a.length + 1;
        int iBinarySearch = Arrays.binarySearch(this.f253674b, d14);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        this.f253674b = Arrays.copyOf(this.f253674b, length);
        this.f253673a = Arrays.copyOf(this.f253673a, length);
        this.f253675c = new double[length];
        double[] dArr = this.f253674b;
        System.arraycopy(dArr, iBinarySearch, dArr, iBinarySearch + 1, (length - iBinarySearch) - 1);
        this.f253674b[iBinarySearch] = d14;
        this.f253673a[iBinarySearch] = f14;
        this.f253680h = false;
    }

    /* renamed from: b */
    public double m197992b(double d14) {
        if (d14 < MapConstants.DEFAULT_COORDINATE) {
            d14 = 0.0d;
        } else if (d14 > 1.0d) {
            d14 = 1.0d;
        }
        int iBinarySearch = Arrays.binarySearch(this.f253674b, d14);
        if (iBinarySearch > 0) {
            return 1.0d;
        }
        if (iBinarySearch == 0) {
            return MapConstants.DEFAULT_COORDINATE;
        }
        int i14 = -iBinarySearch;
        int i15 = i14 - 1;
        float[] fArr = this.f253673a;
        float f14 = fArr[i15];
        int i16 = i14 - 2;
        float f15 = fArr[i16];
        double[] dArr = this.f253674b;
        double d15 = dArr[i15];
        double d16 = dArr[i16];
        double d17 = (f14 - f15) / (d15 - d16);
        return this.f253675c[i16] + ((f15 - (d17 * d16)) * (d14 - d16)) + ((d17 * ((d14 * d14) - (d16 * d16))) / 2.0d);
    }

    /* renamed from: c */
    public double m197993c(double d14, double d15) {
        double dM197992b = m197992b(d14) + d15;
        switch (this.f253678f) {
            case 1:
                return Math.signum(0.5d - (dM197992b % 1.0d));
            case 2:
                return 1.0d - Math.abs((((dM197992b * 4.0d) + 1.0d) % 4.0d) - 2.0d);
            case 3:
                return (((dM197992b * 2.0d) + 1.0d) % 2.0d) - 1.0d;
            case 4:
                return 1.0d - (((dM197992b * 2.0d) + 1.0d) % 2.0d);
            case 5:
                return Math.cos(this.f253679g * (d15 + dM197992b));
            case 6:
                double dAbs = 1.0d - Math.abs(((dM197992b * 4.0d) % 4.0d) - 2.0d);
                return 1.0d - (dAbs * dAbs);
            case 7:
                return this.f253677e.mo197949c(dM197992b % 1.0d, 0);
            default:
                return Math.sin(this.f253679g * dM197992b);
        }
    }

    /* renamed from: d */
    public void m197994d() {
        double d14 = 0.0d;
        int i14 = 0;
        while (true) {
            if (i14 >= this.f253673a.length) {
                break;
            }
            d14 += r7[i14];
            i14++;
        }
        double d15 = 0.0d;
        int i15 = 1;
        while (true) {
            float[] fArr = this.f253673a;
            if (i15 >= fArr.length) {
                break;
            }
            int i16 = i15 - 1;
            float f14 = (fArr[i16] + fArr[i15]) / 2.0f;
            double[] dArr = this.f253674b;
            d15 += (dArr[i15] - dArr[i16]) * f14;
            i15++;
        }
        int i17 = 0;
        while (true) {
            float[] fArr2 = this.f253673a;
            if (i17 >= fArr2.length) {
                break;
            }
            fArr2[i17] = (float) (fArr2[i17] * (d14 / d15));
            i17++;
        }
        this.f253675c[0] = 0.0d;
        int i18 = 1;
        while (true) {
            float[] fArr3 = this.f253673a;
            if (i18 >= fArr3.length) {
                this.f253680h = true;
                return;
            }
            int i19 = i18 - 1;
            float f15 = (fArr3[i19] + fArr3[i18]) / 2.0f;
            double[] dArr2 = this.f253674b;
            double d16 = dArr2[i18] - dArr2[i19];
            double[] dArr3 = this.f253675c;
            dArr3[i18] = dArr3[i19] + (d16 * f15);
            i18++;
        }
    }

    /* renamed from: e */
    public void m197995e(int i14, String str) {
        this.f253678f = i14;
        this.f253676d = str;
        if (str != null) {
            this.f253677e = C63579g.m197986h(str);
        }
    }

    public String toString() {
        return "pos =" + Arrays.toString(this.f253674b) + " period=" + Arrays.toString(this.f253673a);
    }
}
