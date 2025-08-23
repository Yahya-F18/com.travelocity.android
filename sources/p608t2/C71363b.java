package p608t2;

import p660v2.C77131e;

/* compiled from: Dimension.java */
/* renamed from: t2.b */
/* loaded from: classes.dex */
public class C71363b {

    /* renamed from: i */
    public static final Object f285939i = new Object();

    /* renamed from: j */
    public static final Object f285940j = new Object();

    /* renamed from: k */
    public static final Object f285941k = new Object();

    /* renamed from: l */
    public static final Object f285942l = new Object();

    /* renamed from: m */
    public static final Object f285943m = new Object();

    /* renamed from: n */
    public static final Object f285944n = new Object();

    /* renamed from: a */
    public final int f285945a;

    /* renamed from: b */
    public int f285946b;

    /* renamed from: c */
    public int f285947c;

    /* renamed from: d */
    public float f285948d;

    /* renamed from: e */
    public int f285949e;

    /* renamed from: f */
    public String f285950f;

    /* renamed from: g */
    public Object f285951g;

    /* renamed from: h */
    public boolean f285952h;

    public C71363b() {
        this.f285945a = -2;
        this.f285946b = 0;
        this.f285947c = Integer.MAX_VALUE;
        this.f285948d = 1.0f;
        this.f285949e = 0;
        this.f285950f = null;
        this.f285951g = f285940j;
        this.f285952h = false;
    }

    /* renamed from: a */
    public static C71363b m223210a(int i14) {
        C71363b c71363b = new C71363b(f285939i);
        c71363b.m223218i(i14);
        return c71363b;
    }

    /* renamed from: b */
    public static C71363b m223211b(Object obj) {
        C71363b c71363b = new C71363b(f285939i);
        c71363b.m223219j(obj);
        return c71363b;
    }

    /* renamed from: c */
    public static C71363b m223212c() {
        return new C71363b(f285942l);
    }

    /* renamed from: d */
    public static C71363b m223213d(Object obj, float f14) {
        C71363b c71363b = new C71363b(f285943m);
        c71363b.m223225p(obj, f14);
        return c71363b;
    }

    /* renamed from: e */
    public static C71363b m223214e(String str) {
        C71363b c71363b = new C71363b(f285944n);
        c71363b.m223226q(str);
        return c71363b;
    }

    /* renamed from: f */
    public static C71363b m223215f(Object obj) {
        C71363b c71363b = new C71363b();
        c71363b.m223228s(obj);
        return c71363b;
    }

    /* renamed from: g */
    public static C71363b m223216g() {
        return new C71363b(f285940j);
    }

    /* renamed from: h */
    public void m223217h(C71366e c71366e, C77131e c77131e, int i14) {
        String str = this.f285950f;
        if (str != null) {
            c77131e.m241954F0(str);
        }
        int i15 = 2;
        if (i14 == 0) {
            if (this.f285952h) {
                c77131e.m241978R0(C77131e.b.MATCH_CONSTRAINT);
                Object obj = this.f285951g;
                if (obj == f285940j) {
                    i15 = 1;
                } else if (obj != f285943m) {
                    i15 = 0;
                }
                c77131e.m241980S0(i15, this.f285946b, this.f285947c, this.f285948d);
                return;
            }
            int i16 = this.f285946b;
            if (i16 > 0) {
                c77131e.m242000c1(i16);
            }
            int i17 = this.f285947c;
            if (i17 < Integer.MAX_VALUE) {
                c77131e.m241994Z0(i17);
            }
            Object obj2 = this.f285951g;
            if (obj2 == f285940j) {
                c77131e.m241978R0(C77131e.b.WRAP_CONTENT);
                return;
            }
            if (obj2 == f285942l) {
                c77131e.m241978R0(C77131e.b.MATCH_PARENT);
                return;
            } else {
                if (obj2 == null) {
                    c77131e.m241978R0(C77131e.b.FIXED);
                    c77131e.m242028m1(this.f285949e);
                    return;
                }
                return;
            }
        }
        if (this.f285952h) {
            c77131e.m242016i1(C77131e.b.MATCH_CONSTRAINT);
            Object obj3 = this.f285951g;
            if (obj3 == f285940j) {
                i15 = 1;
            } else if (obj3 != f285943m) {
                i15 = 0;
            }
            c77131e.m242019j1(i15, this.f285946b, this.f285947c, this.f285948d);
            return;
        }
        int i18 = this.f285946b;
        if (i18 > 0) {
            c77131e.m241998b1(i18);
        }
        int i19 = this.f285947c;
        if (i19 < Integer.MAX_VALUE) {
            c77131e.m241992Y0(i19);
        }
        Object obj4 = this.f285951g;
        if (obj4 == f285940j) {
            c77131e.m242016i1(C77131e.b.WRAP_CONTENT);
            return;
        }
        if (obj4 == f285942l) {
            c77131e.m242016i1(C77131e.b.MATCH_PARENT);
        } else if (obj4 == null) {
            c77131e.m242016i1(C77131e.b.FIXED);
            c77131e.m241970N0(this.f285949e);
        }
    }

    /* renamed from: i */
    public C71363b m223218i(int i14) {
        this.f285951g = null;
        this.f285949e = i14;
        return this;
    }

    /* renamed from: j */
    public C71363b m223219j(Object obj) {
        this.f285951g = obj;
        if (obj instanceof Integer) {
            this.f285949e = ((Integer) obj).intValue();
            this.f285951g = null;
        }
        return this;
    }

    /* renamed from: k */
    public int m223220k() {
        return this.f285949e;
    }

    /* renamed from: l */
    public C71363b m223221l(int i14) {
        if (this.f285947c >= 0) {
            this.f285947c = i14;
        }
        return this;
    }

    /* renamed from: m */
    public C71363b m223222m(Object obj) {
        Object obj2 = f285940j;
        if (obj == obj2 && this.f285952h) {
            this.f285951g = obj2;
            this.f285947c = Integer.MAX_VALUE;
        }
        return this;
    }

    /* renamed from: n */
    public C71363b m223223n(int i14) {
        if (i14 >= 0) {
            this.f285946b = i14;
        }
        return this;
    }

    /* renamed from: o */
    public C71363b m223224o(Object obj) {
        if (obj == f285940j) {
            this.f285946b = -2;
        }
        return this;
    }

    /* renamed from: p */
    public C71363b m223225p(Object obj, float f14) {
        this.f285948d = f14;
        return this;
    }

    /* renamed from: q */
    public C71363b m223226q(String str) {
        this.f285950f = str;
        return this;
    }

    /* renamed from: r */
    public C71363b m223227r(int i14) {
        this.f285952h = true;
        if (i14 >= 0) {
            this.f285947c = i14;
        }
        return this;
    }

    /* renamed from: s */
    public C71363b m223228s(Object obj) {
        this.f285951g = obj;
        this.f285952h = true;
        return this;
    }

    public C71363b(Object obj) {
        this.f285945a = -2;
        this.f285946b = 0;
        this.f285947c = Integer.MAX_VALUE;
        this.f285948d = 1.0f;
        this.f285949e = 0;
        this.f285950f = null;
        this.f285952h = false;
        this.f285951g = obj;
    }
}
