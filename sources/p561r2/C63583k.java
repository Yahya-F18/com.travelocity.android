package p561r2;

import com.expedia.p125lx.common.MapConstants;
import java.lang.reflect.Array;
import java.util.Arrays;

/* compiled from: StepCurve.java */
/* renamed from: r2.k */
/* loaded from: classes.dex */
public class C63583k extends C63575c {

    /* renamed from: d */
    public C63579g f253688d;

    public C63583k(String str) {
        this.f253626a = str;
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
        this.f253688d = m198005d(Arrays.copyOf(dArr, i14 + 1));
    }

    /* renamed from: d */
    public static C63579g m198005d(double[] dArr) {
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
        C63579g c63579g = new C63579g(dArr3, dArr2);
        System.out.println(" 0 " + c63579g.mo197949c(MapConstants.DEFAULT_COORDINATE, 0));
        System.out.println(" 1 " + c63579g.mo197949c(1.0d, 0));
        return c63579g;
    }

    @Override // p561r2.C63575c
    /* renamed from: a */
    public double mo197968a(double d14) {
        return this.f253688d.mo197949c(d14, 0);
    }

    @Override // p561r2.C63575c
    /* renamed from: b */
    public double mo197969b(double d14) {
        return this.f253688d.m197990k(d14, 0);
    }
}
