package p502p2;

import java.util.Arrays;
import java.util.HashMap;
import p502p2.C59332i;
import p660v2.C77130d;
import p660v2.C77131e;

/* compiled from: LinearSystem.java */
/* renamed from: p2.d */
/* loaded from: classes.dex */
public class C59327d {

    /* renamed from: r */
    public static boolean f235736r = false;

    /* renamed from: s */
    public static boolean f235737s = true;

    /* renamed from: t */
    public static boolean f235738t = true;

    /* renamed from: u */
    public static boolean f235739u = true;

    /* renamed from: v */
    public static boolean f235740v = false;

    /* renamed from: w */
    public static int f235741w = 1000;

    /* renamed from: x */
    public static long f235742x;

    /* renamed from: y */
    public static long f235743y;

    /* renamed from: d */
    public a f235747d;

    /* renamed from: g */
    public C59325b[] f235750g;

    /* renamed from: n */
    public final C59326c f235757n;

    /* renamed from: q */
    public a f235760q;

    /* renamed from: a */
    public boolean f235744a = false;

    /* renamed from: b */
    public int f235745b = 0;

    /* renamed from: c */
    public HashMap<String, C59332i> f235746c = null;

    /* renamed from: e */
    public int f235748e = 32;

    /* renamed from: f */
    public int f235749f = 32;

    /* renamed from: h */
    public boolean f235751h = false;

    /* renamed from: i */
    public boolean f235752i = false;

    /* renamed from: j */
    public boolean[] f235753j = new boolean[32];

    /* renamed from: k */
    public int f235754k = 1;

    /* renamed from: l */
    public int f235755l = 0;

    /* renamed from: m */
    public int f235756m = 32;

    /* renamed from: o */
    public C59332i[] f235758o = new C59332i[f235741w];

    /* renamed from: p */
    public int f235759p = 0;

    /* compiled from: LinearSystem.java */
    /* renamed from: p2.d$a */
    public interface a {
        /* renamed from: a */
        void mo185572a(C59332i c59332i);

        /* renamed from: b */
        void mo185573b(a aVar);

        /* renamed from: c */
        C59332i mo185574c(C59327d c59327d, boolean[] zArr);

        void clear();

        C59332i getKey();

        boolean isEmpty();
    }

    /* compiled from: LinearSystem.java */
    /* renamed from: p2.d$b */
    public class b extends C59325b {
        public b(C59326c c59326c) {
            this.f235730e = new C59333j(this, c59326c);
        }
    }

    public C59327d() {
        this.f235750g = null;
        this.f235750g = new C59325b[32];
        m185603D();
        C59326c c59326c = new C59326c();
        this.f235757n = c59326c;
        this.f235747d = new C59331h(c59326c);
        if (f235740v) {
            this.f235760q = new b(c59326c);
        } else {
            this.f235760q = new C59325b(c59326c);
        }
    }

    /* renamed from: s */
    public static C59325b m185598s(C59327d c59327d, C59332i c59332i, C59332i c59332i2, float f14) {
        return c59327d.m185622r().m185581j(c59332i, c59332i2, f14);
    }

    /* renamed from: x */
    public static C59328e m185599x() {
        return null;
    }

    /* renamed from: A */
    public void m185600A() throws Exception {
        if (this.f235747d.isEmpty()) {
            m185618n();
            return;
        }
        if (!this.f235751h && !this.f235752i) {
            m185601B(this.f235747d);
            return;
        }
        for (int i14 = 0; i14 < this.f235755l; i14++) {
            if (!this.f235750g[i14].f235731f) {
                m185601B(this.f235747d);
                return;
            }
        }
        m185618n();
    }

    /* renamed from: B */
    public void m185601B(a aVar) throws Exception {
        m185624u(aVar);
        m185602C(aVar, false);
        m185618n();
    }

    /* renamed from: C */
    public final int m185602C(a aVar, boolean z14) {
        for (int i14 = 0; i14 < this.f235754k; i14++) {
            this.f235753j[i14] = false;
        }
        boolean z15 = false;
        int i15 = 0;
        while (!z15) {
            i15++;
            if (i15 < this.f235754k * 2) {
                if (aVar.getKey() != null) {
                    this.f235753j[aVar.getKey().f235777f] = true;
                }
                C59332i c59332iMo185574c = aVar.mo185574c(this, this.f235753j);
                if (c59332iMo185574c != null) {
                    boolean[] zArr = this.f235753j;
                    int i16 = c59332iMo185574c.f235777f;
                    if (!zArr[i16]) {
                        zArr[i16] = true;
                    }
                }
                if (c59332iMo185574c != null) {
                    float f14 = Float.MAX_VALUE;
                    int i17 = -1;
                    for (int i18 = 0; i18 < this.f235755l; i18++) {
                        C59325b c59325b = this.f235750g[i18];
                        if (c59325b.f235726a.f235784m != C59332i.a.UNRESTRICTED && !c59325b.f235731f && c59325b.m185591t(c59332iMo185574c)) {
                            float fMo185560d = c59325b.f235730e.mo185560d(c59332iMo185574c);
                            if (fMo185560d < 0.0f) {
                                float f15 = (-c59325b.f235727b) / fMo185560d;
                                if (f15 < f14) {
                                    i17 = i18;
                                    f14 = f15;
                                }
                            }
                        }
                    }
                    if (i17 > -1) {
                        C59325b c59325b2 = this.f235750g[i17];
                        c59325b2.f235726a.f235778g = -1;
                        c59325b2.m185595x(c59332iMo185574c);
                        C59332i c59332i = c59325b2.f235726a;
                        c59332i.f235778g = i17;
                        c59332i.m185648q(this, c59325b2);
                    }
                } else {
                    z15 = true;
                }
            }
            return i15;
        }
        return i15;
    }

    /* renamed from: D */
    public final void m185603D() {
        int i14 = 0;
        if (f235740v) {
            while (i14 < this.f235755l) {
                C59325b c59325b = this.f235750g[i14];
                if (c59325b != null) {
                    this.f235757n.f235732a.mo185630b(c59325b);
                }
                this.f235750g[i14] = null;
                i14++;
            }
            return;
        }
        while (i14 < this.f235755l) {
            C59325b c59325b2 = this.f235750g[i14];
            if (c59325b2 != null) {
                this.f235757n.f235733b.mo185630b(c59325b2);
            }
            this.f235750g[i14] = null;
            i14++;
        }
    }

    /* renamed from: E */
    public void m185604E() {
        C59326c c59326c;
        int i14 = 0;
        while (true) {
            c59326c = this.f235757n;
            C59332i[] c59332iArr = c59326c.f235735d;
            if (i14 >= c59332iArr.length) {
                break;
            }
            C59332i c59332i = c59332iArr[i14];
            if (c59332i != null) {
                c59332i.m185645l();
            }
            i14++;
        }
        c59326c.f235734c.mo185631c(this.f235758o, this.f235759p);
        this.f235759p = 0;
        Arrays.fill(this.f235757n.f235735d, (Object) null);
        HashMap<String, C59332i> map = this.f235746c;
        if (map != null) {
            map.clear();
        }
        this.f235745b = 0;
        this.f235747d.clear();
        this.f235754k = 1;
        for (int i15 = 0; i15 < this.f235755l; i15++) {
            C59325b c59325b = this.f235750g[i15];
            if (c59325b != null) {
                c59325b.f235728c = false;
            }
        }
        m185603D();
        this.f235755l = 0;
        if (f235740v) {
            this.f235760q = new b(this.f235757n);
        } else {
            this.f235760q = new C59325b(this.f235757n);
        }
    }

    /* renamed from: a */
    public final C59332i m185605a(C59332i.a aVar, String str) {
        C59332i c59332iMo185629a = this.f235757n.f235734c.mo185629a();
        if (c59332iMo185629a == null) {
            c59332iMo185629a = new C59332i(aVar, str);
            c59332iMo185629a.m185647p(aVar, str);
        } else {
            c59332iMo185629a.m185645l();
            c59332iMo185629a.m185647p(aVar, str);
        }
        int i14 = this.f235759p;
        int i15 = f235741w;
        if (i14 >= i15) {
            int i16 = i15 * 2;
            f235741w = i16;
            this.f235758o = (C59332i[]) Arrays.copyOf(this.f235758o, i16);
        }
        C59332i[] c59332iArr = this.f235758o;
        int i17 = this.f235759p;
        this.f235759p = i17 + 1;
        c59332iArr[i17] = c59332iMo185629a;
        return c59332iMo185629a;
    }

    /* renamed from: b */
    public void m185606b(C77131e c77131e, C77131e c77131e2, float f14, int i14) {
        C77130d.b bVar = C77130d.b.LEFT;
        C59332i c59332iM185621q = m185621q(c77131e.mo242032o(bVar));
        C77130d.b bVar2 = C77130d.b.TOP;
        C59332i c59332iM185621q2 = m185621q(c77131e.mo242032o(bVar2));
        C77130d.b bVar3 = C77130d.b.RIGHT;
        C59332i c59332iM185621q3 = m185621q(c77131e.mo242032o(bVar3));
        C77130d.b bVar4 = C77130d.b.BOTTOM;
        C59332i c59332iM185621q4 = m185621q(c77131e.mo242032o(bVar4));
        C59332i c59332iM185621q5 = m185621q(c77131e2.mo242032o(bVar));
        C59332i c59332iM185621q6 = m185621q(c77131e2.mo242032o(bVar2));
        C59332i c59332iM185621q7 = m185621q(c77131e2.mo242032o(bVar3));
        C59332i c59332iM185621q8 = m185621q(c77131e2.mo242032o(bVar4));
        C59325b c59325bM185622r = m185622r();
        double d14 = f14;
        double d15 = i14;
        c59325bM185622r.m185588q(c59332iM185621q2, c59332iM185621q4, c59332iM185621q6, c59332iM185621q8, (float) (Math.sin(d14) * d15));
        m185608d(c59325bM185622r);
        C59325b c59325bM185622r2 = m185622r();
        c59325bM185622r2.m185588q(c59332iM185621q, c59332iM185621q3, c59332iM185621q5, c59332iM185621q7, (float) (Math.cos(d14) * d15));
        m185608d(c59325bM185622r2);
    }

    /* renamed from: c */
    public void m185607c(C59332i c59332i, C59332i c59332i2, int i14, float f14, C59332i c59332i3, C59332i c59332i4, int i15, int i16) {
        C59325b c59325bM185622r = m185622r();
        c59325bM185622r.m185579h(c59332i, c59332i2, i14, f14, c59332i3, c59332i4, i15);
        if (i16 != 8) {
            c59325bM185622r.m185575d(this, i16);
        }
        m185608d(c59325bM185622r);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x007c  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m185608d(p502p2.C59325b r6) {
        /*
            r5 = this;
            if (r6 != 0) goto L4
            goto L8a
        L4:
            int r0 = r5.f235755l
            r1 = 1
            int r0 = r0 + r1
            int r2 = r5.f235756m
            if (r0 >= r2) goto L13
            int r0 = r5.f235754k
            int r0 = r0 + r1
            int r2 = r5.f235749f
            if (r0 < r2) goto L16
        L13:
            r5.m185628z()
        L16:
            boolean r0 = r6.f235731f
            r2 = 0
            if (r0 != 0) goto L85
            r6.m185571D(r5)
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L25
            goto L8a
        L25:
            r6.m185589r()
            boolean r0 = r6.m185577f(r5)
            if (r0 == 0) goto L7c
            p2.i r0 = r5.m185620p()
            r6.f235726a = r0
            int r3 = r5.f235755l
            r5.m185616l(r6)
            int r4 = r5.f235755l
            int r3 = r3 + r1
            if (r4 != r3) goto L7c
            p2.d$a r2 = r5.f235760q
            r2.mo185573b(r6)
            p2.d$a r2 = r5.f235760q
            r5.m185602C(r2, r1)
            int r2 = r0.f235778g
            r3 = -1
            if (r2 != r3) goto L7d
            p2.i r2 = r6.f235726a
            if (r2 != r0) goto L5a
            p2.i r0 = r6.m185593v(r0)
            if (r0 == 0) goto L5a
            r6.m185595x(r0)
        L5a:
            boolean r0 = r6.f235731f
            if (r0 != 0) goto L63
            p2.i r0 = r6.f235726a
            r0.m185648q(r5, r6)
        L63:
            boolean r0 = p502p2.C59327d.f235740v
            if (r0 == 0) goto L6f
            p2.c r0 = r5.f235757n
            p2.f<p2.b> r0 = r0.f235732a
            r0.mo185630b(r6)
            goto L76
        L6f:
            p2.c r0 = r5.f235757n
            p2.f<p2.b> r0 = r0.f235733b
            r0.mo185630b(r6)
        L76:
            int r0 = r5.f235755l
            int r0 = r0 - r1
            r5.f235755l = r0
            goto L7d
        L7c:
            r1 = r2
        L7d:
            boolean r0 = r6.m185590s()
            if (r0 != 0) goto L84
            goto L8a
        L84:
            r2 = r1
        L85:
            if (r2 != 0) goto L8a
            r5.m185616l(r6)
        L8a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p502p2.C59327d.m185608d(p2.b):void");
    }

    /* renamed from: e */
    public C59325b m185609e(C59332i c59332i, C59332i c59332i2, int i14, int i15) {
        if (f235737s && i15 == 8 && c59332i2.f235781j && c59332i.f235778g == -1) {
            c59332i.m185646m(this, c59332i2.f235780i + i14);
            return null;
        }
        C59325b c59325bM185622r = m185622r();
        c59325bM185622r.m185585n(c59332i, c59332i2, i14);
        if (i15 != 8) {
            c59325bM185622r.m185575d(this, i15);
        }
        m185608d(c59325bM185622r);
        return c59325bM185622r;
    }

    /* renamed from: f */
    public void m185610f(C59332i c59332i, int i14) {
        if (f235737s && c59332i.f235778g == -1) {
            float f14 = i14;
            c59332i.m185646m(this, f14);
            for (int i15 = 0; i15 < this.f235745b + 1; i15++) {
                C59332i c59332i2 = this.f235757n.f235735d[i15];
                if (c59332i2 != null && c59332i2.f235788q && c59332i2.f235789r == c59332i.f235777f) {
                    c59332i2.m185646m(this, c59332i2.f235790s + f14);
                }
            }
            return;
        }
        int i16 = c59332i.f235778g;
        if (i16 == -1) {
            C59325b c59325bM185622r = m185622r();
            c59325bM185622r.m185580i(c59332i, i14);
            m185608d(c59325bM185622r);
            return;
        }
        C59325b c59325b = this.f235750g[i16];
        if (c59325b.f235731f) {
            c59325b.f235727b = i14;
            return;
        }
        if (c59325b.f235730e.mo185565i() == 0) {
            c59325b.f235731f = true;
            c59325b.f235727b = i14;
        } else {
            C59325b c59325bM185622r2 = m185622r();
            c59325bM185622r2.m185584m(c59332i, i14);
            m185608d(c59325bM185622r2);
        }
    }

    /* renamed from: g */
    public void m185611g(C59332i c59332i, C59332i c59332i2, int i14, boolean z14) {
        C59325b c59325bM185622r = m185622r();
        C59332i c59332iM185623t = m185623t();
        c59332iM185623t.f235779h = 0;
        c59325bM185622r.m185586o(c59332i, c59332i2, c59332iM185623t, i14);
        m185608d(c59325bM185622r);
    }

    /* renamed from: h */
    public void m185612h(C59332i c59332i, C59332i c59332i2, int i14, int i15) {
        C59325b c59325bM185622r = m185622r();
        C59332i c59332iM185623t = m185623t();
        c59332iM185623t.f235779h = 0;
        c59325bM185622r.m185586o(c59332i, c59332i2, c59332iM185623t, i14);
        if (i15 != 8) {
            m185617m(c59325bM185622r, (int) (c59325bM185622r.f235730e.mo185560d(c59332iM185623t) * (-1.0f)), i15);
        }
        m185608d(c59325bM185622r);
    }

    /* renamed from: i */
    public void m185613i(C59332i c59332i, C59332i c59332i2, int i14, boolean z14) {
        C59325b c59325bM185622r = m185622r();
        C59332i c59332iM185623t = m185623t();
        c59332iM185623t.f235779h = 0;
        c59325bM185622r.m185587p(c59332i, c59332i2, c59332iM185623t, i14);
        m185608d(c59325bM185622r);
    }

    /* renamed from: j */
    public void m185614j(C59332i c59332i, C59332i c59332i2, int i14, int i15) {
        C59325b c59325bM185622r = m185622r();
        C59332i c59332iM185623t = m185623t();
        c59332iM185623t.f235779h = 0;
        c59325bM185622r.m185587p(c59332i, c59332i2, c59332iM185623t, i14);
        if (i15 != 8) {
            m185617m(c59325bM185622r, (int) (c59325bM185622r.f235730e.mo185560d(c59332iM185623t) * (-1.0f)), i15);
        }
        m185608d(c59325bM185622r);
    }

    /* renamed from: k */
    public void m185615k(C59332i c59332i, C59332i c59332i2, C59332i c59332i3, C59332i c59332i4, float f14, int i14) {
        C59325b c59325bM185622r = m185622r();
        c59325bM185622r.m185582k(c59332i, c59332i2, c59332i3, c59332i4, f14);
        if (i14 != 8) {
            c59325bM185622r.m185575d(this, i14);
        }
        m185608d(c59325bM185622r);
    }

    /* renamed from: l */
    public final void m185616l(C59325b c59325b) {
        int i14;
        if (f235738t && c59325b.f235731f) {
            c59325b.f235726a.m185646m(this, c59325b.f235727b);
        } else {
            C59325b[] c59325bArr = this.f235750g;
            int i15 = this.f235755l;
            c59325bArr[i15] = c59325b;
            C59332i c59332i = c59325b.f235726a;
            c59332i.f235778g = i15;
            this.f235755l = i15 + 1;
            c59332i.m185648q(this, c59325b);
        }
        if (f235738t && this.f235744a) {
            int i16 = 0;
            while (i16 < this.f235755l) {
                if (this.f235750g[i16] == null) {
                    System.out.println("WTF");
                }
                C59325b c59325b2 = this.f235750g[i16];
                if (c59325b2 != null && c59325b2.f235731f) {
                    c59325b2.f235726a.m185646m(this, c59325b2.f235727b);
                    if (f235740v) {
                        this.f235757n.f235732a.mo185630b(c59325b2);
                    } else {
                        this.f235757n.f235733b.mo185630b(c59325b2);
                    }
                    this.f235750g[i16] = null;
                    int i17 = i16 + 1;
                    int i18 = i17;
                    while (true) {
                        i14 = this.f235755l;
                        if (i17 >= i14) {
                            break;
                        }
                        C59325b[] c59325bArr2 = this.f235750g;
                        int i19 = i17 - 1;
                        C59325b c59325b3 = c59325bArr2[i17];
                        c59325bArr2[i19] = c59325b3;
                        C59332i c59332i2 = c59325b3.f235726a;
                        if (c59332i2.f235778g == i17) {
                            c59332i2.f235778g = i19;
                        }
                        i18 = i17;
                        i17++;
                    }
                    if (i18 < i14) {
                        this.f235750g[i18] = null;
                    }
                    this.f235755l = i14 - 1;
                    i16--;
                }
                i16++;
            }
            this.f235744a = false;
        }
    }

    /* renamed from: m */
    public void m185617m(C59325b c59325b, int i14, int i15) {
        c59325b.m185576e(m185619o(i15, null), i14);
    }

    /* renamed from: n */
    public final void m185618n() {
        for (int i14 = 0; i14 < this.f235755l; i14++) {
            C59325b c59325b = this.f235750g[i14];
            c59325b.f235726a.f235780i = c59325b.f235727b;
        }
    }

    /* renamed from: o */
    public C59332i m185619o(int i14, String str) {
        if (this.f235754k + 1 >= this.f235749f) {
            m185628z();
        }
        C59332i c59332iM185605a = m185605a(C59332i.a.ERROR, str);
        int i15 = this.f235745b + 1;
        this.f235745b = i15;
        this.f235754k++;
        c59332iM185605a.f235777f = i15;
        c59332iM185605a.f235779h = i14;
        this.f235757n.f235735d[i15] = c59332iM185605a;
        this.f235747d.mo185572a(c59332iM185605a);
        return c59332iM185605a;
    }

    /* renamed from: p */
    public C59332i m185620p() {
        if (this.f235754k + 1 >= this.f235749f) {
            m185628z();
        }
        C59332i c59332iM185605a = m185605a(C59332i.a.SLACK, null);
        int i14 = this.f235745b + 1;
        this.f235745b = i14;
        this.f235754k++;
        c59332iM185605a.f235777f = i14;
        this.f235757n.f235735d[i14] = c59332iM185605a;
        return c59332iM185605a;
    }

    /* renamed from: q */
    public C59332i m185621q(Object obj) {
        C59332i c59332iM241930i = null;
        if (obj == null) {
            return null;
        }
        if (this.f235754k + 1 >= this.f235749f) {
            m185628z();
        }
        if (obj instanceof C77130d) {
            C77130d c77130d = (C77130d) obj;
            c59332iM241930i = c77130d.m241930i();
            if (c59332iM241930i == null) {
                c77130d.m241940s(this.f235757n);
                c59332iM241930i = c77130d.m241930i();
            }
            int i14 = c59332iM241930i.f235777f;
            if (i14 != -1 && i14 <= this.f235745b && this.f235757n.f235735d[i14] != null) {
                return c59332iM241930i;
            }
            if (i14 != -1) {
                c59332iM241930i.m185645l();
            }
            int i15 = this.f235745b + 1;
            this.f235745b = i15;
            this.f235754k++;
            c59332iM241930i.f235777f = i15;
            c59332iM241930i.f235784m = C59332i.a.UNRESTRICTED;
            this.f235757n.f235735d[i15] = c59332iM241930i;
        }
        return c59332iM241930i;
    }

    /* renamed from: r */
    public C59325b m185622r() {
        C59325b c59325bMo185629a;
        if (f235740v) {
            c59325bMo185629a = this.f235757n.f235732a.mo185629a();
            if (c59325bMo185629a == null) {
                c59325bMo185629a = new b(this.f235757n);
                f235743y++;
            } else {
                c59325bMo185629a.m185596y();
            }
        } else {
            c59325bMo185629a = this.f235757n.f235733b.mo185629a();
            if (c59325bMo185629a == null) {
                c59325bMo185629a = new C59325b(this.f235757n);
                f235742x++;
            } else {
                c59325bMo185629a.m185596y();
            }
        }
        C59332i.m185641i();
        return c59325bMo185629a;
    }

    /* renamed from: t */
    public C59332i m185623t() {
        if (this.f235754k + 1 >= this.f235749f) {
            m185628z();
        }
        C59332i c59332iM185605a = m185605a(C59332i.a.SLACK, null);
        int i14 = this.f235745b + 1;
        this.f235745b = i14;
        this.f235754k++;
        c59332iM185605a.f235777f = i14;
        this.f235757n.f235735d[i14] = c59332iM185605a;
        return c59332iM185605a;
    }

    /* renamed from: u */
    public final int m185624u(a aVar) throws Exception {
        float f14;
        float f15;
        for (int i14 = 0; i14 < this.f235755l; i14++) {
            C59325b c59325b = this.f235750g[i14];
            if (c59325b.f235726a.f235784m != C59332i.a.UNRESTRICTED) {
                float f16 = 0.0f;
                if (c59325b.f235727b < 0.0f) {
                    boolean z14 = false;
                    int i15 = 0;
                    while (!z14) {
                        i15++;
                        float f17 = Float.MAX_VALUE;
                        int i16 = 0;
                        int i17 = -1;
                        int i18 = -1;
                        int i19 = 0;
                        while (true) {
                            if (i16 >= this.f235755l) {
                                break;
                            }
                            C59325b c59325b2 = this.f235750g[i16];
                            if (c59325b2.f235726a.f235784m == C59332i.a.UNRESTRICTED || c59325b2.f235731f || c59325b2.f235727b >= f16) {
                                f14 = f16;
                            } else if (f235739u) {
                                int iMo185565i = c59325b2.f235730e.mo185565i();
                                int i24 = 0;
                                while (i24 < iMo185565i) {
                                    C59332i c59332iMo185558b = c59325b2.f235730e.mo185558b(i24);
                                    float fMo185560d = c59325b2.f235730e.mo185560d(c59332iMo185558b);
                                    if (fMo185560d <= f16) {
                                        f15 = f16;
                                    } else {
                                        f15 = f16;
                                        for (int i25 = 0; i25 < 9; i25++) {
                                            float f18 = c59332iMo185558b.f235782k[i25] / fMo185560d;
                                            if ((f18 < f17 && i25 == i19) || i25 > i19) {
                                                i19 = i25;
                                                i18 = c59332iMo185558b.f235777f;
                                                i17 = i16;
                                                f17 = f18;
                                            }
                                        }
                                    }
                                    i24++;
                                    f16 = f15;
                                }
                                f14 = f16;
                            } else {
                                f14 = f16;
                                for (int i26 = 1; i26 < this.f235754k; i26++) {
                                    C59332i c59332i = this.f235757n.f235735d[i26];
                                    float fMo185560d2 = c59325b2.f235730e.mo185560d(c59332i);
                                    if (fMo185560d2 > f14) {
                                        for (int i27 = 0; i27 < 9; i27++) {
                                            float f19 = c59332i.f235782k[i27] / fMo185560d2;
                                            if ((f19 < f17 && i27 == i19) || i27 > i19) {
                                                i19 = i27;
                                                i17 = i16;
                                                i18 = i26;
                                                f17 = f19;
                                            }
                                        }
                                    }
                                }
                            }
                            i16++;
                            f16 = f14;
                        }
                        float f24 = f16;
                        if (i17 != -1) {
                            C59325b c59325b3 = this.f235750g[i17];
                            c59325b3.f235726a.f235778g = -1;
                            c59325b3.m185595x(this.f235757n.f235735d[i18]);
                            C59332i c59332i2 = c59325b3.f235726a;
                            c59332i2.f235778g = i17;
                            c59332i2.m185648q(this, c59325b3);
                        } else {
                            z14 = true;
                        }
                        if (i15 > this.f235754k / 2) {
                            z14 = true;
                        }
                        f16 = f24;
                    }
                    return i15;
                }
            }
        }
        return 0;
    }

    /* renamed from: w */
    public C59326c m185626w() {
        return this.f235757n;
    }

    /* renamed from: y */
    public int m185627y(Object obj) {
        C59332i c59332iM241930i = ((C77130d) obj).m241930i();
        if (c59332iM241930i != null) {
            return (int) (c59332iM241930i.f235780i + 0.5f);
        }
        return 0;
    }

    /* renamed from: z */
    public final void m185628z() {
        int i14 = this.f235748e * 2;
        this.f235748e = i14;
        this.f235750g = (C59325b[]) Arrays.copyOf(this.f235750g, i14);
        C59326c c59326c = this.f235757n;
        c59326c.f235735d = (C59332i[]) Arrays.copyOf(c59326c.f235735d, this.f235748e);
        int i15 = this.f235748e;
        this.f235753j = new boolean[i15];
        this.f235749f = i15;
        this.f235756m = i15;
    }

    /* renamed from: v */
    public void m185625v(C59328e c59328e) {
    }
}
