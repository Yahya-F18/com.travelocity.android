package p502p2;

import java.util.ArrayList;
import p502p2.C59327d;
import p502p2.C59332i;

/* compiled from: ArrayRow.java */
/* renamed from: p2.b */
/* loaded from: classes.dex */
public class C59325b implements C59327d.a {

    /* renamed from: e */
    public a f235730e;

    /* renamed from: a */
    public C59332i f235726a = null;

    /* renamed from: b */
    public float f235727b = 0.0f;

    /* renamed from: c */
    public boolean f235728c = false;

    /* renamed from: d */
    public ArrayList<C59332i> f235729d = new ArrayList<>();

    /* renamed from: f */
    public boolean f235731f = false;

    /* compiled from: ArrayRow.java */
    /* renamed from: p2.b$a */
    public interface a {
        /* renamed from: a */
        float mo185557a(C59325b c59325b, boolean z14);

        /* renamed from: b */
        C59332i mo185558b(int i14);

        /* renamed from: c */
        void mo185559c(C59332i c59332i, float f14, boolean z14);

        void clear();

        /* renamed from: d */
        float mo185560d(C59332i c59332i);

        /* renamed from: e */
        float mo185561e(C59332i c59332i, boolean z14);

        /* renamed from: f */
        void mo185562f(float f14);

        /* renamed from: g */
        void mo185563g(C59332i c59332i, float f14);

        /* renamed from: h */
        void mo185564h();

        /* renamed from: i */
        int mo185565i();

        /* renamed from: j */
        float mo185566j(int i14);

        /* renamed from: k */
        boolean mo185567k(C59332i c59332i);
    }

    public C59325b() {
    }

    /* renamed from: A */
    public void m185568A(C59327d c59327d, C59332i c59332i, boolean z14) {
        if (c59332i == null || !c59332i.f235781j) {
            return;
        }
        this.f235727b += c59332i.f235780i * this.f235730e.mo185560d(c59332i);
        this.f235730e.mo185561e(c59332i, z14);
        if (z14) {
            c59332i.m185644k(this);
        }
        if (C59327d.f235738t && this.f235730e.mo185565i() == 0) {
            this.f235731f = true;
            c59327d.f235744a = true;
        }
    }

    /* renamed from: B */
    public void mo185569B(C59327d c59327d, C59325b c59325b, boolean z14) {
        this.f235727b += c59325b.f235727b * this.f235730e.mo185557a(c59325b, z14);
        if (z14) {
            c59325b.f235726a.m185644k(this);
        }
        if (C59327d.f235738t && this.f235726a != null && this.f235730e.mo185565i() == 0) {
            this.f235731f = true;
            c59327d.f235744a = true;
        }
    }

    /* renamed from: C */
    public void m185570C(C59327d c59327d, C59332i c59332i, boolean z14) {
        if (c59332i == null || !c59332i.f235788q) {
            return;
        }
        float fMo185560d = this.f235730e.mo185560d(c59332i);
        this.f235727b += c59332i.f235790s * fMo185560d;
        this.f235730e.mo185561e(c59332i, z14);
        if (z14) {
            c59332i.m185644k(this);
        }
        this.f235730e.mo185559c(c59327d.f235757n.f235735d[c59332i.f235789r], fMo185560d, z14);
        if (C59327d.f235738t && this.f235730e.mo185565i() == 0) {
            this.f235731f = true;
            c59327d.f235744a = true;
        }
    }

    /* renamed from: D */
    public void m185571D(C59327d c59327d) {
        if (c59327d.f235750g.length == 0) {
            return;
        }
        boolean z14 = false;
        while (!z14) {
            int iMo185565i = this.f235730e.mo185565i();
            for (int i14 = 0; i14 < iMo185565i; i14++) {
                C59332i c59332iMo185558b = this.f235730e.mo185558b(i14);
                if (c59332iMo185558b.f235778g != -1 || c59332iMo185558b.f235781j || c59332iMo185558b.f235788q) {
                    this.f235729d.add(c59332iMo185558b);
                }
            }
            int size = this.f235729d.size();
            if (size > 0) {
                for (int i15 = 0; i15 < size; i15++) {
                    C59332i c59332i = this.f235729d.get(i15);
                    if (c59332i.f235781j) {
                        m185568A(c59327d, c59332i, true);
                    } else if (c59332i.f235788q) {
                        m185570C(c59327d, c59332i, true);
                    } else {
                        mo185569B(c59327d, c59327d.f235750g[c59332i.f235778g], true);
                    }
                }
                this.f235729d.clear();
            } else {
                z14 = true;
            }
        }
        if (C59327d.f235738t && this.f235726a != null && this.f235730e.mo185565i() == 0) {
            this.f235731f = true;
            c59327d.f235744a = true;
        }
    }

    @Override // p502p2.C59327d.a
    /* renamed from: a */
    public void mo185572a(C59332i c59332i) {
        int i14 = c59332i.f235779h;
        float f14 = 1.0f;
        if (i14 != 1) {
            if (i14 == 2) {
                f14 = 1000.0f;
            } else if (i14 == 3) {
                f14 = 1000000.0f;
            } else if (i14 == 4) {
                f14 = 1.0E9f;
            } else if (i14 == 5) {
                f14 = 1.0E12f;
            }
        }
        this.f235730e.mo185563g(c59332i, f14);
    }

    @Override // p502p2.C59327d.a
    /* renamed from: b */
    public void mo185573b(C59327d.a aVar) {
        if (aVar instanceof C59325b) {
            C59325b c59325b = (C59325b) aVar;
            this.f235726a = null;
            this.f235730e.clear();
            for (int i14 = 0; i14 < c59325b.f235730e.mo185565i(); i14++) {
                this.f235730e.mo185559c(c59325b.f235730e.mo185558b(i14), c59325b.f235730e.mo185566j(i14), true);
            }
        }
    }

    @Override // p502p2.C59327d.a
    /* renamed from: c */
    public C59332i mo185574c(C59327d c59327d, boolean[] zArr) {
        return m185594w(zArr, null);
    }

    @Override // p502p2.C59327d.a
    public void clear() {
        this.f235730e.clear();
        this.f235726a = null;
        this.f235727b = 0.0f;
    }

    /* renamed from: d */
    public C59325b m185575d(C59327d c59327d, int i14) {
        this.f235730e.mo185563g(c59327d.m185619o(i14, "ep"), 1.0f);
        this.f235730e.mo185563g(c59327d.m185619o(i14, "em"), -1.0f);
        return this;
    }

    /* renamed from: e */
    public C59325b m185576e(C59332i c59332i, int i14) {
        this.f235730e.mo185563g(c59332i, i14);
        return this;
    }

    /* renamed from: f */
    public boolean m185577f(C59327d c59327d) {
        boolean z14;
        C59332i c59332iM185578g = m185578g(c59327d);
        if (c59332iM185578g == null) {
            z14 = true;
        } else {
            m185595x(c59332iM185578g);
            z14 = false;
        }
        if (this.f235730e.mo185565i() == 0) {
            this.f235731f = true;
        }
        return z14;
    }

    /* renamed from: g */
    public C59332i m185578g(C59327d c59327d) {
        int iMo185565i = this.f235730e.mo185565i();
        C59332i c59332i = null;
        float f14 = 0.0f;
        float f15 = 0.0f;
        boolean z14 = false;
        boolean z15 = false;
        C59332i c59332i2 = null;
        for (int i14 = 0; i14 < iMo185565i; i14++) {
            float fMo185566j = this.f235730e.mo185566j(i14);
            C59332i c59332iMo185558b = this.f235730e.mo185558b(i14);
            if (c59332iMo185558b.f235784m == C59332i.a.UNRESTRICTED) {
                if (c59332i == null || f14 > fMo185566j) {
                    boolean zM185592u = m185592u(c59332iMo185558b, c59327d);
                    z14 = zM185592u;
                    f14 = fMo185566j;
                    c59332i = c59332iMo185558b;
                } else if (!z14 && m185592u(c59332iMo185558b, c59327d)) {
                    f14 = fMo185566j;
                    c59332i = c59332iMo185558b;
                    z14 = true;
                }
            } else if (c59332i == null && fMo185566j < 0.0f) {
                if (c59332i2 == null || f15 > fMo185566j) {
                    boolean zM185592u2 = m185592u(c59332iMo185558b, c59327d);
                    z15 = zM185592u2;
                    f15 = fMo185566j;
                    c59332i2 = c59332iMo185558b;
                } else if (!z15 && m185592u(c59332iMo185558b, c59327d)) {
                    f15 = fMo185566j;
                    c59332i2 = c59332iMo185558b;
                    z15 = true;
                }
            }
        }
        return c59332i != null ? c59332i : c59332i2;
    }

    @Override // p502p2.C59327d.a
    public C59332i getKey() {
        return this.f235726a;
    }

    /* renamed from: h */
    public C59325b m185579h(C59332i c59332i, C59332i c59332i2, int i14, float f14, C59332i c59332i3, C59332i c59332i4, int i15) {
        if (c59332i2 == c59332i3) {
            this.f235730e.mo185563g(c59332i, 1.0f);
            this.f235730e.mo185563g(c59332i4, 1.0f);
            this.f235730e.mo185563g(c59332i2, -2.0f);
            return this;
        }
        if (f14 == 0.5f) {
            this.f235730e.mo185563g(c59332i, 1.0f);
            this.f235730e.mo185563g(c59332i2, -1.0f);
            this.f235730e.mo185563g(c59332i3, -1.0f);
            this.f235730e.mo185563g(c59332i4, 1.0f);
            if (i14 > 0 || i15 > 0) {
                this.f235727b = (-i14) + i15;
                return this;
            }
        } else {
            if (f14 <= 0.0f) {
                this.f235730e.mo185563g(c59332i, -1.0f);
                this.f235730e.mo185563g(c59332i2, 1.0f);
                this.f235727b = i14;
                return this;
            }
            if (f14 >= 1.0f) {
                this.f235730e.mo185563g(c59332i4, -1.0f);
                this.f235730e.mo185563g(c59332i3, 1.0f);
                this.f235727b = -i15;
                return this;
            }
            float f15 = 1.0f - f14;
            this.f235730e.mo185563g(c59332i, f15 * 1.0f);
            this.f235730e.mo185563g(c59332i2, f15 * (-1.0f));
            this.f235730e.mo185563g(c59332i3, (-1.0f) * f14);
            this.f235730e.mo185563g(c59332i4, 1.0f * f14);
            if (i14 > 0 || i15 > 0) {
                this.f235727b = ((-i14) * f15) + (i15 * f14);
                return this;
            }
        }
        return this;
    }

    /* renamed from: i */
    public C59325b m185580i(C59332i c59332i, int i14) {
        this.f235726a = c59332i;
        float f14 = i14;
        c59332i.f235780i = f14;
        this.f235727b = f14;
        this.f235731f = true;
        return this;
    }

    @Override // p502p2.C59327d.a
    public boolean isEmpty() {
        return this.f235726a == null && this.f235727b == 0.0f && this.f235730e.mo185565i() == 0;
    }

    /* renamed from: j */
    public C59325b m185581j(C59332i c59332i, C59332i c59332i2, float f14) {
        this.f235730e.mo185563g(c59332i, -1.0f);
        this.f235730e.mo185563g(c59332i2, f14);
        return this;
    }

    /* renamed from: k */
    public C59325b m185582k(C59332i c59332i, C59332i c59332i2, C59332i c59332i3, C59332i c59332i4, float f14) {
        this.f235730e.mo185563g(c59332i, -1.0f);
        this.f235730e.mo185563g(c59332i2, 1.0f);
        this.f235730e.mo185563g(c59332i3, f14);
        this.f235730e.mo185563g(c59332i4, -f14);
        return this;
    }

    /* renamed from: l */
    public C59325b m185583l(float f14, float f15, float f16, C59332i c59332i, C59332i c59332i2, C59332i c59332i3, C59332i c59332i4) {
        this.f235727b = 0.0f;
        if (f15 == 0.0f || f14 == f16) {
            this.f235730e.mo185563g(c59332i, 1.0f);
            this.f235730e.mo185563g(c59332i2, -1.0f);
            this.f235730e.mo185563g(c59332i4, 1.0f);
            this.f235730e.mo185563g(c59332i3, -1.0f);
            return this;
        }
        if (f14 == 0.0f) {
            this.f235730e.mo185563g(c59332i, 1.0f);
            this.f235730e.mo185563g(c59332i2, -1.0f);
            return this;
        }
        if (f16 == 0.0f) {
            this.f235730e.mo185563g(c59332i3, 1.0f);
            this.f235730e.mo185563g(c59332i4, -1.0f);
            return this;
        }
        float f17 = (f14 / f15) / (f16 / f15);
        this.f235730e.mo185563g(c59332i, 1.0f);
        this.f235730e.mo185563g(c59332i2, -1.0f);
        this.f235730e.mo185563g(c59332i4, f17);
        this.f235730e.mo185563g(c59332i3, -f17);
        return this;
    }

    /* renamed from: m */
    public C59325b m185584m(C59332i c59332i, int i14) {
        if (i14 < 0) {
            this.f235727b = i14 * (-1);
            this.f235730e.mo185563g(c59332i, 1.0f);
            return this;
        }
        this.f235727b = i14;
        this.f235730e.mo185563g(c59332i, -1.0f);
        return this;
    }

    /* renamed from: n */
    public C59325b m185585n(C59332i c59332i, C59332i c59332i2, int i14) {
        boolean z14 = false;
        if (i14 != 0) {
            if (i14 < 0) {
                i14 *= -1;
                z14 = true;
            }
            this.f235727b = i14;
        }
        if (z14) {
            this.f235730e.mo185563g(c59332i, 1.0f);
            this.f235730e.mo185563g(c59332i2, -1.0f);
            return this;
        }
        this.f235730e.mo185563g(c59332i, -1.0f);
        this.f235730e.mo185563g(c59332i2, 1.0f);
        return this;
    }

    /* renamed from: o */
    public C59325b m185586o(C59332i c59332i, C59332i c59332i2, C59332i c59332i3, int i14) {
        boolean z14 = false;
        if (i14 != 0) {
            if (i14 < 0) {
                i14 *= -1;
                z14 = true;
            }
            this.f235727b = i14;
        }
        if (z14) {
            this.f235730e.mo185563g(c59332i, 1.0f);
            this.f235730e.mo185563g(c59332i2, -1.0f);
            this.f235730e.mo185563g(c59332i3, -1.0f);
            return this;
        }
        this.f235730e.mo185563g(c59332i, -1.0f);
        this.f235730e.mo185563g(c59332i2, 1.0f);
        this.f235730e.mo185563g(c59332i3, 1.0f);
        return this;
    }

    /* renamed from: p */
    public C59325b m185587p(C59332i c59332i, C59332i c59332i2, C59332i c59332i3, int i14) {
        boolean z14 = false;
        if (i14 != 0) {
            if (i14 < 0) {
                i14 *= -1;
                z14 = true;
            }
            this.f235727b = i14;
        }
        if (z14) {
            this.f235730e.mo185563g(c59332i, 1.0f);
            this.f235730e.mo185563g(c59332i2, -1.0f);
            this.f235730e.mo185563g(c59332i3, 1.0f);
            return this;
        }
        this.f235730e.mo185563g(c59332i, -1.0f);
        this.f235730e.mo185563g(c59332i2, 1.0f);
        this.f235730e.mo185563g(c59332i3, -1.0f);
        return this;
    }

    /* renamed from: q */
    public C59325b m185588q(C59332i c59332i, C59332i c59332i2, C59332i c59332i3, C59332i c59332i4, float f14) {
        this.f235730e.mo185563g(c59332i3, 0.5f);
        this.f235730e.mo185563g(c59332i4, 0.5f);
        this.f235730e.mo185563g(c59332i, -0.5f);
        this.f235730e.mo185563g(c59332i2, -0.5f);
        this.f235727b = -f14;
        return this;
    }

    /* renamed from: r */
    public void m185589r() {
        float f14 = this.f235727b;
        if (f14 < 0.0f) {
            this.f235727b = f14 * (-1.0f);
            this.f235730e.mo185564h();
        }
    }

    /* renamed from: s */
    public boolean m185590s() {
        C59332i c59332i = this.f235726a;
        if (c59332i != null) {
            return c59332i.f235784m == C59332i.a.UNRESTRICTED || this.f235727b >= 0.0f;
        }
        return false;
    }

    /* renamed from: t */
    public boolean m185591t(C59332i c59332i) {
        return this.f235730e.mo185567k(c59332i);
    }

    public String toString() {
        return m185597z();
    }

    /* renamed from: u */
    public final boolean m185592u(C59332i c59332i, C59327d c59327d) {
        return c59332i.f235787p <= 1;
    }

    /* renamed from: v */
    public C59332i m185593v(C59332i c59332i) {
        return m185594w(null, c59332i);
    }

    /* renamed from: w */
    public final C59332i m185594w(boolean[] zArr, C59332i c59332i) {
        C59332i.a aVar;
        int iMo185565i = this.f235730e.mo185565i();
        C59332i c59332i2 = null;
        float f14 = 0.0f;
        for (int i14 = 0; i14 < iMo185565i; i14++) {
            float fMo185566j = this.f235730e.mo185566j(i14);
            if (fMo185566j < 0.0f) {
                C59332i c59332iMo185558b = this.f235730e.mo185558b(i14);
                if ((zArr == null || !zArr[c59332iMo185558b.f235777f]) && c59332iMo185558b != c59332i && (((aVar = c59332iMo185558b.f235784m) == C59332i.a.SLACK || aVar == C59332i.a.ERROR) && fMo185566j < f14)) {
                    f14 = fMo185566j;
                    c59332i2 = c59332iMo185558b;
                }
            }
        }
        return c59332i2;
    }

    /* renamed from: x */
    public void m185595x(C59332i c59332i) {
        C59332i c59332i2 = this.f235726a;
        if (c59332i2 != null) {
            this.f235730e.mo185563g(c59332i2, -1.0f);
            this.f235726a.f235778g = -1;
            this.f235726a = null;
        }
        float fMo185561e = this.f235730e.mo185561e(c59332i, true) * (-1.0f);
        this.f235726a = c59332i;
        if (fMo185561e == 1.0f) {
            return;
        }
        this.f235727b /= fMo185561e;
        this.f235730e.mo185562f(fMo185561e);
    }

    /* renamed from: y */
    public void m185596y() {
        this.f235726a = null;
        this.f235730e.clear();
        this.f235727b = 0.0f;
        this.f235731f = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d0  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String m185597z() {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p502p2.C59325b.m185597z():java.lang.String");
    }

    public C59325b(C59326c c59326c) {
        this.f235730e = new C59324a(this, c59326c);
    }
}
