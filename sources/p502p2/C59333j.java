package p502p2;

import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import java.util.Arrays;
import p502p2.C59325b;

/* compiled from: SolverVariableValues.java */
/* renamed from: p2.j */
/* loaded from: classes.dex */
public class C59333j implements C59325b.a {

    /* renamed from: n */
    public static float f235798n = 0.001f;

    /* renamed from: a */
    public final int f235799a = -1;

    /* renamed from: b */
    public int f235800b = 16;

    /* renamed from: c */
    public int f235801c = 16;

    /* renamed from: d */
    public int[] f235802d = new int[16];

    /* renamed from: e */
    public int[] f235803e = new int[16];

    /* renamed from: f */
    public int[] f235804f = new int[16];

    /* renamed from: g */
    public float[] f235805g = new float[16];

    /* renamed from: h */
    public int[] f235806h = new int[16];

    /* renamed from: i */
    public int[] f235807i = new int[16];

    /* renamed from: j */
    public int f235808j = 0;

    /* renamed from: k */
    public int f235809k = -1;

    /* renamed from: l */
    public final C59325b f235810l;

    /* renamed from: m */
    public final C59326c f235811m;

    public C59333j(C59325b c59325b, C59326c c59326c) {
        this.f235810l = c59325b;
        this.f235811m = c59326c;
        clear();
    }

    @Override // p502p2.C59325b.a
    /* renamed from: a */
    public float mo185557a(C59325b c59325b, boolean z14) {
        float fMo185560d = mo185560d(c59325b.f235726a);
        mo185561e(c59325b.f235726a, z14);
        C59333j c59333j = (C59333j) c59325b.f235730e;
        int iMo185565i = c59333j.mo185565i();
        int i14 = 0;
        int i15 = 0;
        while (i14 < iMo185565i) {
            int i16 = c59333j.f235804f[i15];
            if (i16 != -1) {
                mo185559c(this.f235811m.f235735d[i16], c59333j.f235805g[i15] * fMo185560d, z14);
                i14++;
            }
            i15++;
        }
        return fMo185560d;
    }

    @Override // p502p2.C59325b.a
    /* renamed from: b */
    public C59332i mo185558b(int i14) {
        int i15 = this.f235808j;
        if (i15 == 0) {
            return null;
        }
        int i16 = this.f235809k;
        for (int i17 = 0; i17 < i15; i17++) {
            if (i17 == i14 && i16 != -1) {
                return this.f235811m.f235735d[this.f235804f[i16]];
            }
            i16 = this.f235807i[i16];
            if (i16 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // p502p2.C59325b.a
    /* renamed from: c */
    public void mo185559c(C59332i c59332i, float f14, boolean z14) {
        float f15 = f235798n;
        if (f14 <= (-f15) || f14 >= f15) {
            int iM185653p = m185653p(c59332i);
            if (iM185653p == -1) {
                mo185563g(c59332i, f14);
                return;
            }
            float[] fArr = this.f235805g;
            float f16 = fArr[iM185653p] + f14;
            fArr[iM185653p] = f16;
            float f17 = f235798n;
            if (f16 <= (-f17) || f16 >= f17) {
                return;
            }
            fArr[iM185653p] = 0.0f;
            mo185561e(c59332i, z14);
        }
    }

    @Override // p502p2.C59325b.a
    public void clear() {
        int i14 = this.f235808j;
        for (int i15 = 0; i15 < i14; i15++) {
            C59332i c59332iMo185558b = mo185558b(i15);
            if (c59332iMo185558b != null) {
                c59332iMo185558b.m185644k(this.f235810l);
            }
        }
        for (int i16 = 0; i16 < this.f235800b; i16++) {
            this.f235804f[i16] = -1;
            this.f235803e[i16] = -1;
        }
        for (int i17 = 0; i17 < this.f235801c; i17++) {
            this.f235802d[i17] = -1;
        }
        this.f235808j = 0;
        this.f235809k = -1;
    }

    @Override // p502p2.C59325b.a
    /* renamed from: d */
    public float mo185560d(C59332i c59332i) {
        int iM185653p = m185653p(c59332i);
        if (iM185653p != -1) {
            return this.f235805g[iM185653p];
        }
        return 0.0f;
    }

    @Override // p502p2.C59325b.a
    /* renamed from: e */
    public float mo185561e(C59332i c59332i, boolean z14) {
        int iM185653p = m185653p(c59332i);
        if (iM185653p == -1) {
            return 0.0f;
        }
        m185655r(c59332i);
        float f14 = this.f235805g[iM185653p];
        if (this.f235809k == iM185653p) {
            this.f235809k = this.f235807i[iM185653p];
        }
        this.f235804f[iM185653p] = -1;
        int[] iArr = this.f235806h;
        int i14 = iArr[iM185653p];
        if (i14 != -1) {
            int[] iArr2 = this.f235807i;
            iArr2[i14] = iArr2[iM185653p];
        }
        int i15 = this.f235807i[iM185653p];
        if (i15 != -1) {
            iArr[i15] = iArr[iM185653p];
        }
        this.f235808j--;
        c59332i.f235787p--;
        if (z14) {
            c59332i.m185644k(this.f235810l);
        }
        return f14;
    }

    @Override // p502p2.C59325b.a
    /* renamed from: f */
    public void mo185562f(float f14) {
        int i14 = this.f235808j;
        int i15 = this.f235809k;
        for (int i16 = 0; i16 < i14; i16++) {
            float[] fArr = this.f235805g;
            fArr[i15] = fArr[i15] / f14;
            i15 = this.f235807i[i15];
            if (i15 == -1) {
                return;
            }
        }
    }

    @Override // p502p2.C59325b.a
    /* renamed from: g */
    public void mo185563g(C59332i c59332i, float f14) {
        float f15 = f235798n;
        if (f14 > (-f15) && f14 < f15) {
            mo185561e(c59332i, true);
            return;
        }
        if (this.f235808j == 0) {
            m185650m(0, c59332i, f14);
            m185649l(c59332i, 0);
            this.f235809k = 0;
            return;
        }
        int iM185653p = m185653p(c59332i);
        if (iM185653p != -1) {
            this.f235805g[iM185653p] = f14;
            return;
        }
        if (this.f235808j + 1 >= this.f235800b) {
            m185652o();
        }
        int i14 = this.f235808j;
        int i15 = this.f235809k;
        int i16 = -1;
        for (int i17 = 0; i17 < i14; i17++) {
            int i18 = this.f235804f[i15];
            int i19 = c59332i.f235777f;
            if (i18 == i19) {
                this.f235805g[i15] = f14;
                return;
            }
            if (i18 < i19) {
                i16 = i15;
            }
            i15 = this.f235807i[i15];
            if (i15 == -1) {
                break;
            }
        }
        m185654q(i16, c59332i, f14);
    }

    @Override // p502p2.C59325b.a
    /* renamed from: h */
    public void mo185564h() {
        int i14 = this.f235808j;
        int i15 = this.f235809k;
        for (int i16 = 0; i16 < i14; i16++) {
            float[] fArr = this.f235805g;
            fArr[i15] = fArr[i15] * (-1.0f);
            i15 = this.f235807i[i15];
            if (i15 == -1) {
                return;
            }
        }
    }

    @Override // p502p2.C59325b.a
    /* renamed from: i */
    public int mo185565i() {
        return this.f235808j;
    }

    @Override // p502p2.C59325b.a
    /* renamed from: j */
    public float mo185566j(int i14) {
        int i15 = this.f235808j;
        int i16 = this.f235809k;
        for (int i17 = 0; i17 < i15; i17++) {
            if (i17 == i14) {
                return this.f235805g[i16];
            }
            i16 = this.f235807i[i16];
            if (i16 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // p502p2.C59325b.a
    /* renamed from: k */
    public boolean mo185567k(C59332i c59332i) {
        return m185653p(c59332i) != -1;
    }

    /* renamed from: l */
    public final void m185649l(C59332i c59332i, int i14) {
        int[] iArr;
        int i15 = c59332i.f235777f % this.f235801c;
        int[] iArr2 = this.f235802d;
        int i16 = iArr2[i15];
        if (i16 == -1) {
            iArr2[i15] = i14;
        } else {
            while (true) {
                iArr = this.f235803e;
                int i17 = iArr[i16];
                if (i17 == -1) {
                    break;
                } else {
                    i16 = i17;
                }
            }
            iArr[i16] = i14;
        }
        this.f235803e[i14] = -1;
    }

    /* renamed from: m */
    public final void m185650m(int i14, C59332i c59332i, float f14) {
        this.f235804f[i14] = c59332i.f235777f;
        this.f235805g[i14] = f14;
        this.f235806h[i14] = -1;
        this.f235807i[i14] = -1;
        c59332i.m185642a(this.f235810l);
        c59332i.f235787p++;
        this.f235808j++;
    }

    /* renamed from: n */
    public final int m185651n() {
        for (int i14 = 0; i14 < this.f235800b; i14++) {
            if (this.f235804f[i14] == -1) {
                return i14;
            }
        }
        return -1;
    }

    /* renamed from: o */
    public final void m185652o() {
        int i14 = this.f235800b * 2;
        this.f235804f = Arrays.copyOf(this.f235804f, i14);
        this.f235805g = Arrays.copyOf(this.f235805g, i14);
        this.f235806h = Arrays.copyOf(this.f235806h, i14);
        this.f235807i = Arrays.copyOf(this.f235807i, i14);
        this.f235803e = Arrays.copyOf(this.f235803e, i14);
        for (int i15 = this.f235800b; i15 < i14; i15++) {
            this.f235804f[i15] = -1;
            this.f235803e[i15] = -1;
        }
        this.f235800b = i14;
    }

    /* renamed from: p */
    public int m185653p(C59332i c59332i) {
        if (this.f235808j != 0 && c59332i != null) {
            int i14 = c59332i.f235777f;
            int i15 = this.f235802d[i14 % this.f235801c];
            if (i15 == -1) {
                return -1;
            }
            if (this.f235804f[i15] == i14) {
                return i15;
            }
            do {
                i15 = this.f235803e[i15];
                if (i15 == -1) {
                    break;
                }
            } while (this.f235804f[i15] != i14);
            if (i15 != -1 && this.f235804f[i15] == i14) {
                return i15;
            }
        }
        return -1;
    }

    /* renamed from: q */
    public final void m185654q(int i14, C59332i c59332i, float f14) {
        int iM185651n = m185651n();
        m185650m(iM185651n, c59332i, f14);
        if (i14 != -1) {
            this.f235806h[iM185651n] = i14;
            int[] iArr = this.f235807i;
            iArr[iM185651n] = iArr[i14];
            iArr[i14] = iM185651n;
        } else {
            this.f235806h[iM185651n] = -1;
            if (this.f235808j > 0) {
                this.f235807i[iM185651n] = this.f235809k;
                this.f235809k = iM185651n;
            } else {
                this.f235807i[iM185651n] = -1;
            }
        }
        int i15 = this.f235807i[iM185651n];
        if (i15 != -1) {
            this.f235806h[i15] = iM185651n;
        }
        m185649l(c59332i, iM185651n);
    }

    /* renamed from: r */
    public final void m185655r(C59332i c59332i) {
        int[] iArr;
        int i14;
        int i15 = c59332i.f235777f;
        int i16 = i15 % this.f235801c;
        int[] iArr2 = this.f235802d;
        int i17 = iArr2[i16];
        if (i17 == -1) {
            return;
        }
        if (this.f235804f[i17] == i15) {
            int[] iArr3 = this.f235803e;
            iArr2[i16] = iArr3[i17];
            iArr3[i17] = -1;
            return;
        }
        while (true) {
            iArr = this.f235803e;
            i14 = iArr[i17];
            if (i14 == -1 || this.f235804f[i14] == i15) {
                break;
            } else {
                i17 = i14;
            }
        }
        if (i14 == -1 || this.f235804f[i14] != i15) {
            return;
        }
        iArr[i17] = iArr[i14];
        iArr[i14] = -1;
    }

    public String toString() {
        String str = hashCode() + " { ";
        int i14 = this.f235808j;
        for (int i15 = 0; i15 < i14; i15++) {
            C59332i c59332iMo185558b = mo185558b(i15);
            if (c59332iMo185558b != null) {
                String str2 = str + c59332iMo185558b + " = " + mo185566j(i15) + " ";
                int iM185653p = m185653p(c59332iMo185558b);
                String str3 = str2 + "[p: ";
                String str4 = (this.f235806h[iM185653p] != -1 ? str3 + this.f235811m.f235735d[this.f235804f[this.f235806h[iM185653p]]] : str3 + DevicePublicKeyStringDef.NONE) + ", n: ";
                str = (this.f235807i[iM185653p] != -1 ? str4 + this.f235811m.f235735d[this.f235804f[this.f235807i[iM185653p]]] : str4 + DevicePublicKeyStringDef.NONE) + "]";
            }
        }
        return str + " }";
    }
}
