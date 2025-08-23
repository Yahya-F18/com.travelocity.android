package p008a6;

import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4211x;
import androidx.media3.common.util.C4212y;
import java.util.ArrayList;
import java.util.zip.Inflater;
import p008a6.C0279d;

/* compiled from: ProjectionDecoder.java */
/* renamed from: a6.e */
/* loaded from: classes.dex */
public final class C0280e {
    /* renamed from: a */
    public static C0279d m803a(byte[] bArr, int i14) {
        ArrayList<C0279d.a> arrayListM808f;
        C4212y c4212y = new C4212y(bArr);
        try {
            arrayListM808f = m805c(c4212y) ? m808f(c4212y) : m807e(c4212y);
        } catch (ArrayIndexOutOfBoundsException unused) {
            arrayListM808f = null;
        }
        if (arrayListM808f == null) {
            return null;
        }
        int size = arrayListM808f.size();
        if (size == 1) {
            return new C0279d(arrayListM808f.get(0), i14);
        }
        if (size != 2) {
            return null;
        }
        return new C0279d(arrayListM808f.get(0), arrayListM808f.get(1), i14);
    }

    /* renamed from: b */
    public static int m804b(int i14) {
        return (-(i14 & 1)) ^ (i14 >> 1);
    }

    /* renamed from: c */
    public static boolean m805c(C4212y c4212y) {
        c4212y.m19402V(4);
        int iM19420q = c4212y.m19420q();
        c4212y.m19401U(0);
        return iM19420q == 1886547818;
    }

    /* renamed from: d */
    public static C0279d.a m806d(C4212y c4212y) {
        int iM19420q = c4212y.m19420q();
        C0279d.a aVar = null;
        if (iM19420q > 10000) {
            return null;
        }
        float[] fArr = new float[iM19420q];
        for (int i14 = 0; i14 < iM19420q; i14++) {
            fArr[i14] = c4212y.m19419p();
        }
        int iM19420q2 = c4212y.m19420q();
        if (iM19420q2 > 32000) {
            return null;
        }
        double d14 = 2.0d;
        double dLog = Math.log(2.0d);
        int iCeil = (int) Math.ceil(Math.log(iM19420q * 2.0d) / dLog);
        C4211x c4211x = new C4211x(c4212y.m19408e());
        int i15 = 8;
        c4211x.m19377p(c4212y.m19409f() * 8);
        float[] fArr2 = new float[iM19420q2 * 5];
        int[] iArr = new int[5];
        int i16 = 0;
        int i17 = 0;
        while (i16 < iM19420q2) {
            C0279d.a aVar2 = aVar;
            int i18 = 0;
            while (i18 < 5) {
                int iM804b = iArr[i18] + m804b(c4211x.m19369h(iCeil));
                if (iM804b >= iM19420q || iM804b < 0) {
                    return aVar2;
                }
                fArr2[i17] = fArr[iM804b];
                iArr[i18] = iM804b;
                i18++;
                i17++;
            }
            i16++;
            aVar = aVar2;
        }
        C0279d.a aVar3 = aVar;
        c4211x.m19377p((c4211x.m19366e() + 7) & (-8));
        int i19 = 32;
        int iM19369h = c4211x.m19369h(32);
        C0279d.b[] bVarArr = new C0279d.b[iM19369h];
        int i24 = 0;
        while (i24 < iM19369h) {
            int iM19369h2 = c4211x.m19369h(i15);
            int iM19369h3 = c4211x.m19369h(i15);
            int iM19369h4 = c4211x.m19369h(i19);
            if (iM19369h4 > 128000) {
                return aVar3;
            }
            int i25 = iM19369h;
            int iCeil2 = (int) Math.ceil(Math.log(iM19420q2 * d14) / dLog);
            float[] fArr3 = new float[iM19369h4 * 3];
            float[] fArr4 = new float[iM19369h4 * 2];
            int i26 = 0;
            int i27 = 0;
            while (i26 < iM19369h4) {
                int iM804b2 = i27 + m804b(c4211x.m19369h(iCeil2));
                if (iM804b2 < 0 || iM804b2 >= iM19420q2) {
                    return aVar3;
                }
                int i28 = i26 * 3;
                int i29 = iM804b2 * 5;
                fArr3[i28] = fArr2[i29];
                fArr3[i28 + 1] = fArr2[i29 + 1];
                fArr3[i28 + 2] = fArr2[i29 + 2];
                int i34 = i26 * 2;
                fArr4[i34] = fArr2[i29 + 3];
                fArr4[i34 + 1] = fArr2[i29 + 4];
                i26++;
                i27 = iM804b2;
            }
            bVarArr[i24] = new C0279d.b(iM19369h2, fArr3, fArr4, iM19369h3);
            i24++;
            iM19369h = i25;
            i19 = 32;
            d14 = 2.0d;
            i15 = 8;
        }
        return new C0279d.a(bVarArr);
    }

    /* renamed from: e */
    public static ArrayList<C0279d.a> m807e(C4212y c4212y) {
        if (c4212y.m19388H() != 0) {
            return null;
        }
        c4212y.m19402V(7);
        int iM19420q = c4212y.m19420q();
        if (iM19420q == 1684433976) {
            C4212y c4212y2 = new C4212y();
            Inflater inflater = new Inflater(true);
            try {
                if (!C4197k0.m19191D0(c4212y, c4212y2, inflater)) {
                    return null;
                }
                inflater.end();
                c4212y = c4212y2;
            } finally {
                inflater.end();
            }
        } else if (iM19420q != 1918990112) {
            return null;
        }
        return m809g(c4212y);
    }

    /* renamed from: f */
    public static ArrayList<C0279d.a> m808f(C4212y c4212y) {
        int iM19420q;
        c4212y.m19402V(8);
        int iM19409f = c4212y.m19409f();
        int iM19410g = c4212y.m19410g();
        while (iM19409f < iM19410g && (iM19420q = c4212y.m19420q() + iM19409f) > iM19409f && iM19420q <= iM19410g) {
            int iM19420q2 = c4212y.m19420q();
            if (iM19420q2 == 2037673328 || iM19420q2 == 1836279920) {
                c4212y.m19400T(iM19420q);
                return m807e(c4212y);
            }
            c4212y.m19401U(iM19420q);
            iM19409f = iM19420q;
        }
        return null;
    }

    /* renamed from: g */
    public static ArrayList<C0279d.a> m809g(C4212y c4212y) {
        ArrayList<C0279d.a> arrayList = new ArrayList<>();
        int iM19409f = c4212y.m19409f();
        int iM19410g = c4212y.m19410g();
        while (iM19409f < iM19410g) {
            int iM19420q = c4212y.m19420q() + iM19409f;
            if (iM19420q <= iM19409f || iM19420q > iM19410g) {
                return null;
            }
            if (c4212y.m19420q() == 1835365224) {
                C0279d.a aVarM806d = m806d(c4212y);
                if (aVarM806d == null) {
                    return null;
                }
                arrayList.add(aVarM806d);
            }
            c4212y.m19401U(iM19420q);
            iM19409f = iM19420q;
        }
        return arrayList;
    }
}
