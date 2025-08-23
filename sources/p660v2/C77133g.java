package p660v2;

import java.util.ArrayList;
import p502p2.C59327d;
import p660v2.C77131e;

/* compiled from: Flow.java */
/* renamed from: v2.g */
/* loaded from: classes.dex */
public class C77133g extends C77138l {

    /* renamed from: x1 */
    public C77131e[] f313433x1;

    /* renamed from: a1 */
    public int f313410a1 = -1;

    /* renamed from: b1 */
    public int f313411b1 = -1;

    /* renamed from: c1 */
    public int f313412c1 = -1;

    /* renamed from: d1 */
    public int f313413d1 = -1;

    /* renamed from: e1 */
    public int f313414e1 = -1;

    /* renamed from: f1 */
    public int f313415f1 = -1;

    /* renamed from: g1 */
    public float f313416g1 = 0.5f;

    /* renamed from: h1 */
    public float f313417h1 = 0.5f;

    /* renamed from: i1 */
    public float f313418i1 = 0.5f;

    /* renamed from: j1 */
    public float f313419j1 = 0.5f;

    /* renamed from: k1 */
    public float f313420k1 = 0.5f;

    /* renamed from: l1 */
    public float f313421l1 = 0.5f;

    /* renamed from: m1 */
    public int f313422m1 = 0;

    /* renamed from: n1 */
    public int f313423n1 = 0;

    /* renamed from: o1 */
    public int f313424o1 = 2;

    /* renamed from: p1 */
    public int f313425p1 = 2;

    /* renamed from: q1 */
    public int f313426q1 = 0;

    /* renamed from: r1 */
    public int f313427r1 = -1;

    /* renamed from: s1 */
    public int f313428s1 = 0;

    /* renamed from: t1 */
    public ArrayList<a> f313429t1 = new ArrayList<>();

    /* renamed from: u1 */
    public C77131e[] f313430u1 = null;

    /* renamed from: v1 */
    public C77131e[] f313431v1 = null;

    /* renamed from: w1 */
    public int[] f313432w1 = null;

    /* renamed from: y1 */
    public int f313434y1 = 0;

    /* compiled from: Flow.java */
    /* renamed from: v2.g$a */
    public class a {

        /* renamed from: a */
        public int f313435a;

        /* renamed from: d */
        public C77130d f313438d;

        /* renamed from: e */
        public C77130d f313439e;

        /* renamed from: f */
        public C77130d f313440f;

        /* renamed from: g */
        public C77130d f313441g;

        /* renamed from: h */
        public int f313442h;

        /* renamed from: i */
        public int f313443i;

        /* renamed from: j */
        public int f313444j;

        /* renamed from: k */
        public int f313445k;

        /* renamed from: q */
        public int f313451q;

        /* renamed from: b */
        public C77131e f313436b = null;

        /* renamed from: c */
        public int f313437c = 0;

        /* renamed from: l */
        public int f313446l = 0;

        /* renamed from: m */
        public int f313447m = 0;

        /* renamed from: n */
        public int f313448n = 0;

        /* renamed from: o */
        public int f313449o = 0;

        /* renamed from: p */
        public int f313450p = 0;

        public a(int i14, C77130d c77130d, C77130d c77130d2, C77130d c77130d3, C77130d c77130d4, int i15) {
            this.f313442h = 0;
            this.f313443i = 0;
            this.f313444j = 0;
            this.f313445k = 0;
            this.f313451q = 0;
            this.f313435a = i14;
            this.f313438d = c77130d;
            this.f313439e = c77130d2;
            this.f313440f = c77130d3;
            this.f313441g = c77130d4;
            this.f313442h = C77133g.this.m242168B1();
            this.f313443i = C77133g.this.m242170D1();
            this.f313444j = C77133g.this.m242169C1();
            this.f313445k = C77133g.this.m242167A1();
            this.f313451q = i15;
        }

        /* renamed from: b */
        public void m242141b(C77131e c77131e) {
            if (this.f313435a == 0) {
                int iM242127n2 = C77133g.this.m242127n2(c77131e, this.f313451q);
                if (c77131e.m241943A() == C77131e.b.MATCH_CONSTRAINT) {
                    this.f313450p++;
                    iM242127n2 = 0;
                }
                this.f313446l += iM242127n2 + (c77131e.m241989X() != 8 ? C77133g.this.f313422m1 : 0);
                int iM242126m2 = C77133g.this.m242126m2(c77131e, this.f313451q);
                if (this.f313436b == null || this.f313437c < iM242126m2) {
                    this.f313436b = c77131e;
                    this.f313437c = iM242126m2;
                    this.f313447m = iM242126m2;
                }
            } else {
                int iM242127n22 = C77133g.this.m242127n2(c77131e, this.f313451q);
                int iM242126m22 = C77133g.this.m242126m2(c77131e, this.f313451q);
                if (c77131e.m241985V() == C77131e.b.MATCH_CONSTRAINT) {
                    this.f313450p++;
                    iM242126m22 = 0;
                }
                this.f313447m += iM242126m22 + (c77131e.m241989X() != 8 ? C77133g.this.f313423n1 : 0);
                if (this.f313436b == null || this.f313437c < iM242127n22) {
                    this.f313436b = c77131e;
                    this.f313437c = iM242127n22;
                    this.f313446l = iM242127n22;
                }
            }
            this.f313449o++;
        }

        /* renamed from: c */
        public void m242142c() {
            this.f313437c = 0;
            this.f313436b = null;
            this.f313446l = 0;
            this.f313447m = 0;
            this.f313448n = 0;
            this.f313449o = 0;
            this.f313450p = 0;
        }

        /* renamed from: d */
        public void m242143d(boolean z14, int i14, boolean z15) {
            C77131e c77131e;
            int i15;
            char c14;
            float f14;
            float f15;
            int i16 = this.f313449o;
            for (int i17 = 0; i17 < i16 && this.f313448n + i17 < C77133g.this.f313434y1; i17++) {
                C77131e c77131e2 = C77133g.this.f313433x1[this.f313448n + i17];
                if (c77131e2 != null) {
                    c77131e2.m242052w0();
                }
            }
            if (i16 == 0 || this.f313436b == null) {
                return;
            }
            boolean z16 = z15 && i14 == 0;
            int i18 = -1;
            int i19 = -1;
            for (int i24 = 0; i24 < i16; i24++) {
                int i25 = z14 ? (i16 - 1) - i24 : i24;
                if (this.f313448n + i25 >= C77133g.this.f313434y1) {
                    break;
                }
                C77131e c77131e3 = C77133g.this.f313433x1[this.f313448n + i25];
                if (c77131e3 != null && c77131e3.m241989X() == 0) {
                    if (i18 == -1) {
                        i18 = i24;
                    }
                    i19 = i24;
                }
            }
            C77131e c77131e4 = null;
            if (this.f313435a != 0) {
                C77131e c77131e5 = this.f313436b;
                c77131e5.m241974P0(C77133g.this.f313410a1);
                int i26 = this.f313442h;
                if (i14 > 0) {
                    i26 += C77133g.this.f313422m1;
                }
                if (z14) {
                    c77131e5.f313311Q.m241922a(this.f313440f, i26);
                    if (z15) {
                        c77131e5.f313309O.m241922a(this.f313438d, this.f313444j);
                    }
                    if (i14 > 0) {
                        this.f313440f.f313267d.f313309O.m241922a(c77131e5.f313311Q, 0);
                    }
                } else {
                    c77131e5.f313309O.m241922a(this.f313438d, i26);
                    if (z15) {
                        c77131e5.f313311Q.m241922a(this.f313440f, this.f313444j);
                    }
                    if (i14 > 0) {
                        this.f313438d.f313267d.f313311Q.m241922a(c77131e5.f313309O, 0);
                    }
                }
                for (int i27 = 0; i27 < i16 && this.f313448n + i27 < C77133g.this.f313434y1; i27++) {
                    C77131e c77131e6 = C77133g.this.f313433x1[this.f313448n + i27];
                    if (c77131e6 != null) {
                        if (i27 == 0) {
                            c77131e6.m242020k(c77131e6.f313310P, this.f313439e, this.f313443i);
                            int i28 = C77133g.this.f313411b1;
                            float f16 = C77133g.this.f313417h1;
                            if (this.f313448n == 0 && C77133g.this.f313413d1 != -1) {
                                i28 = C77133g.this.f313413d1;
                                f16 = C77133g.this.f313419j1;
                            } else if (z15 && C77133g.this.f313415f1 != -1) {
                                i28 = C77133g.this.f313415f1;
                                f16 = C77133g.this.f313421l1;
                            }
                            c77131e6.m242011g1(i28);
                            c77131e6.m242009f1(f16);
                        }
                        if (i27 == i16 - 1) {
                            c77131e6.m242020k(c77131e6.f313312R, this.f313441g, this.f313445k);
                        }
                        if (c77131e4 != null) {
                            c77131e6.f313310P.m241922a(c77131e4.f313312R, C77133g.this.f313423n1);
                            if (i27 == i18) {
                                c77131e6.f313310P.m241942u(this.f313443i);
                            }
                            c77131e4.f313312R.m241922a(c77131e6.f313310P, 0);
                            if (i27 == i19 + 1) {
                                c77131e4.f313312R.m241942u(this.f313445k);
                            }
                        }
                        if (c77131e6 == c77131e5) {
                            c77131e4 = c77131e6;
                        } else if (z14) {
                            int i29 = C77133g.this.f313424o1;
                            if (i29 == 0) {
                                c77131e6.f313311Q.m241922a(c77131e5.f313311Q, 0);
                            } else if (i29 == 1) {
                                c77131e6.f313309O.m241922a(c77131e5.f313309O, 0);
                            } else if (i29 == 2) {
                                c77131e6.f313309O.m241922a(c77131e5.f313309O, 0);
                                c77131e6.f313311Q.m241922a(c77131e5.f313311Q, 0);
                            }
                            c77131e4 = c77131e6;
                        } else {
                            int i34 = C77133g.this.f313424o1;
                            if (i34 == 0) {
                                c77131e6.f313309O.m241922a(c77131e5.f313309O, 0);
                            } else if (i34 == 1) {
                                c77131e6.f313311Q.m241922a(c77131e5.f313311Q, 0);
                            } else if (i34 == 2) {
                                if (z16) {
                                    c77131e6.f313309O.m241922a(this.f313438d, this.f313442h);
                                    c77131e6.f313311Q.m241922a(this.f313440f, this.f313444j);
                                } else {
                                    c77131e6.f313309O.m241922a(c77131e5.f313309O, 0);
                                    c77131e6.f313311Q.m241922a(c77131e5.f313311Q, 0);
                                }
                            }
                            c77131e4 = c77131e6;
                        }
                    }
                }
                return;
            }
            C77131e c77131e7 = this.f313436b;
            c77131e7.m242011g1(C77133g.this.f313411b1);
            int i35 = this.f313443i;
            if (i14 > 0) {
                i35 += C77133g.this.f313423n1;
            }
            c77131e7.f313310P.m241922a(this.f313439e, i35);
            if (z15) {
                c77131e7.f313312R.m241922a(this.f313441g, this.f313445k);
            }
            if (i14 > 0) {
                this.f313439e.f313267d.f313312R.m241922a(c77131e7.f313310P, 0);
            }
            char c15 = 3;
            if (C77133g.this.f313425p1 != 3 || c77131e7.m241997b0()) {
                c77131e = c77131e7;
            } else {
                for (int i36 = 0; i36 < i16; i36++) {
                    int i37 = z14 ? (i16 - 1) - i36 : i36;
                    if (this.f313448n + i37 >= C77133g.this.f313434y1) {
                        break;
                    }
                    c77131e = C77133g.this.f313433x1[this.f313448n + i37];
                    if (c77131e.m241997b0()) {
                        break;
                    }
                }
                c77131e = c77131e7;
            }
            int i38 = 0;
            while (i38 < i16) {
                int i39 = z14 ? (i16 - 1) - i38 : i38;
                if (this.f313448n + i39 >= C77133g.this.f313434y1) {
                    return;
                }
                C77131e c77131e8 = C77133g.this.f313433x1[this.f313448n + i39];
                if (c77131e8 == null) {
                    c77131e8 = c77131e4;
                    c14 = c15;
                } else {
                    if (i38 == 0) {
                        i15 = 1;
                        c77131e8.m242020k(c77131e8.f313309O, this.f313438d, this.f313442h);
                    } else {
                        i15 = 1;
                    }
                    if (i39 == 0) {
                        int i44 = C77133g.this.f313410a1;
                        float f17 = C77133g.this.f313416g1;
                        if (z14) {
                            f17 = 1.0f - f17;
                        }
                        if (this.f313448n != 0 || C77133g.this.f313412c1 == -1) {
                            if (z15 && C77133g.this.f313414e1 != -1) {
                                i44 = C77133g.this.f313414e1;
                                if (z14) {
                                    f15 = C77133g.this.f313420k1;
                                    f14 = 1.0f - f15;
                                    f17 = f14;
                                } else {
                                    f14 = C77133g.this.f313420k1;
                                    f17 = f14;
                                }
                            }
                            c77131e8.m241974P0(i44);
                            c77131e8.m241972O0(f17);
                        } else {
                            i44 = C77133g.this.f313412c1;
                            if (z14) {
                                f15 = C77133g.this.f313418i1;
                                f14 = 1.0f - f15;
                                f17 = f14;
                                c77131e8.m241974P0(i44);
                                c77131e8.m241972O0(f17);
                            } else {
                                f14 = C77133g.this.f313418i1;
                                f17 = f14;
                                c77131e8.m241974P0(i44);
                                c77131e8.m241972O0(f17);
                            }
                        }
                    }
                    if (i38 == i16 - 1) {
                        c77131e8.m242020k(c77131e8.f313311Q, this.f313440f, this.f313444j);
                    }
                    if (c77131e4 != null) {
                        c77131e8.f313309O.m241922a(c77131e4.f313311Q, C77133g.this.f313422m1);
                        if (i38 == i18) {
                            c77131e8.f313309O.m241942u(this.f313442h);
                        }
                        c77131e4.f313311Q.m241922a(c77131e8.f313309O, 0);
                        if (i38 == i19 + 1) {
                            c77131e4.f313311Q.m241942u(this.f313444j);
                        }
                    }
                    if (c77131e8 != c77131e7) {
                        c14 = 3;
                        if (C77133g.this.f313425p1 == 3 && c77131e.m241997b0() && c77131e8 != c77131e && c77131e8.m241997b0()) {
                            c77131e8.f313313S.m241922a(c77131e.f313313S, 0);
                        } else {
                            int i45 = C77133g.this.f313425p1;
                            if (i45 == 0) {
                                c77131e8.f313310P.m241922a(c77131e7.f313310P, 0);
                            } else if (i45 == i15) {
                                c77131e8.f313312R.m241922a(c77131e7.f313312R, 0);
                            } else if (z16) {
                                c77131e8.f313310P.m241922a(this.f313439e, this.f313443i);
                                c77131e8.f313312R.m241922a(this.f313441g, this.f313445k);
                            } else {
                                c77131e8.f313310P.m241922a(c77131e7.f313310P, 0);
                                c77131e8.f313312R.m241922a(c77131e7.f313312R, 0);
                            }
                        }
                    } else {
                        c14 = 3;
                    }
                }
                i38++;
                c15 = c14;
                c77131e4 = c77131e8;
            }
        }

        /* renamed from: e */
        public int m242144e() {
            return this.f313435a == 1 ? this.f313447m - C77133g.this.f313423n1 : this.f313447m;
        }

        /* renamed from: f */
        public int m242145f() {
            return this.f313435a == 0 ? this.f313446l - C77133g.this.f313422m1 : this.f313446l;
        }

        /* renamed from: g */
        public void m242146g(int i14) {
            int i15 = this.f313450p;
            if (i15 == 0) {
                return;
            }
            int i16 = this.f313449o;
            int i17 = i14 / i15;
            for (int i18 = 0; i18 < i16 && this.f313448n + i18 < C77133g.this.f313434y1; i18++) {
                C77131e c77131e = C77133g.this.f313433x1[this.f313448n + i18];
                if (this.f313435a == 0) {
                    if (c77131e != null && c77131e.m241943A() == C77131e.b.MATCH_CONSTRAINT && c77131e.f313365w == 0) {
                        C77133g.this.m242171F1(c77131e, C77131e.b.FIXED, i17, c77131e.m241985V(), c77131e.m242053x());
                    }
                } else if (c77131e != null && c77131e.m241985V() == C77131e.b.MATCH_CONSTRAINT && c77131e.f313367x == 0) {
                    int i19 = i17;
                    C77133g.this.m242171F1(c77131e, c77131e.m241943A(), c77131e.m241991Y(), C77131e.b.FIXED, i19);
                    i17 = i19;
                }
            }
            m242147h();
        }

        /* renamed from: h */
        public final void m242147h() {
            this.f313446l = 0;
            this.f313447m = 0;
            this.f313436b = null;
            this.f313437c = 0;
            int i14 = this.f313449o;
            for (int i15 = 0; i15 < i14 && this.f313448n + i15 < C77133g.this.f313434y1; i15++) {
                C77131e c77131e = C77133g.this.f313433x1[this.f313448n + i15];
                if (this.f313435a == 0) {
                    int iM241991Y = c77131e.m241991Y();
                    int i16 = C77133g.this.f313422m1;
                    if (c77131e.m241989X() == 8) {
                        i16 = 0;
                    }
                    this.f313446l += iM241991Y + i16;
                    int iM242126m2 = C77133g.this.m242126m2(c77131e, this.f313451q);
                    if (this.f313436b == null || this.f313437c < iM242126m2) {
                        this.f313436b = c77131e;
                        this.f313437c = iM242126m2;
                        this.f313447m = iM242126m2;
                    }
                } else {
                    int iM242127n2 = C77133g.this.m242127n2(c77131e, this.f313451q);
                    int iM242126m22 = C77133g.this.m242126m2(c77131e, this.f313451q);
                    int i17 = C77133g.this.f313423n1;
                    if (c77131e.m241989X() == 8) {
                        i17 = 0;
                    }
                    this.f313447m += iM242126m22 + i17;
                    if (this.f313436b == null || this.f313437c < iM242127n2) {
                        this.f313436b = c77131e;
                        this.f313437c = iM242127n2;
                        this.f313446l = iM242127n2;
                    }
                }
            }
        }

        /* renamed from: i */
        public void m242148i(int i14) {
            this.f313448n = i14;
        }

        /* renamed from: j */
        public void m242149j(int i14, C77130d c77130d, C77130d c77130d2, C77130d c77130d3, C77130d c77130d4, int i15, int i16, int i17, int i18, int i19) {
            this.f313435a = i14;
            this.f313438d = c77130d;
            this.f313439e = c77130d2;
            this.f313440f = c77130d3;
            this.f313441g = c77130d4;
            this.f313442h = i15;
            this.f313443i = i16;
            this.f313444j = i17;
            this.f313445k = i18;
            this.f313451q = i19;
        }
    }

    /* renamed from: A2 */
    public void m242113A2(float f14) {
        this.f313420k1 = f14;
    }

    /* renamed from: B2 */
    public void m242114B2(int i14) {
        this.f313414e1 = i14;
    }

    /* renamed from: C2 */
    public void m242115C2(float f14) {
        this.f313421l1 = f14;
    }

    /* renamed from: D2 */
    public void m242116D2(int i14) {
        this.f313415f1 = i14;
    }

    @Override // p660v2.C77138l
    /* renamed from: E1 */
    public void mo242117E1(int i14, int i15, int i16, int i17) {
        int i18;
        C77131e[] c77131eArr;
        if (this.f313463M0 > 0 && !m242172G1()) {
            m242175J1(0, 0);
            m242174I1(false);
            return;
        }
        int iM242168B1 = m242168B1();
        int iM242169C1 = m242169C1();
        int iM242170D1 = m242170D1();
        int iM242167A1 = m242167A1();
        int[] iArr = new int[2];
        int i19 = (i15 - iM242168B1) - iM242169C1;
        int i24 = this.f313428s1;
        if (i24 == 1) {
            i19 = (i17 - iM242170D1) - iM242167A1;
        }
        int i25 = i19;
        if (i24 == 0) {
            if (this.f313410a1 == -1) {
                this.f313410a1 = 0;
            }
            if (this.f313411b1 == -1) {
                this.f313411b1 = 0;
            }
        } else {
            if (this.f313410a1 == -1) {
                this.f313410a1 = 0;
            }
            if (this.f313411b1 == -1) {
                this.f313411b1 = 0;
            }
        }
        C77131e[] c77131eArr2 = this.f313462L0;
        int i26 = 0;
        int i27 = 0;
        while (true) {
            i18 = this.f313463M0;
            if (i26 >= i18) {
                break;
            }
            if (this.f313462L0[i26].m241989X() == 8) {
                i27++;
            }
            i26++;
        }
        if (i27 > 0) {
            C77131e[] c77131eArr3 = new C77131e[i18 - i27];
            int i28 = 0;
            i18 = 0;
            while (i28 < this.f313463M0) {
                C77131e c77131e = this.f313462L0[i28];
                C77131e[] c77131eArr4 = c77131eArr3;
                if (c77131e.m241989X() != 8) {
                    c77131eArr4[i18] = c77131e;
                    i18++;
                }
                i28++;
                c77131eArr3 = c77131eArr4;
            }
            c77131eArr = c77131eArr3;
        } else {
            c77131eArr = c77131eArr2;
        }
        int i29 = i18;
        this.f313433x1 = c77131eArr;
        this.f313434y1 = i29;
        int i34 = this.f313426q1;
        if (i34 == 0) {
            m242131r2(c77131eArr, i29, this.f313428s1, i25, iArr);
        } else if (i34 == 1) {
            m242129p2(c77131eArr, i29, this.f313428s1, i25, iArr);
        } else if (i34 == 2) {
            m242128o2(c77131eArr, i29, this.f313428s1, i25, iArr);
        } else if (i34 == 3) {
            m242130q2(c77131eArr, i29, this.f313428s1, i25, iArr);
        }
        int iMin = iArr[0] + iM242168B1 + iM242169C1;
        int iMin2 = iArr[1] + iM242170D1 + iM242167A1;
        if (i14 == 1073741824) {
            iMin = i15;
        } else if (i14 == Integer.MIN_VALUE) {
            iMin = Math.min(iMin, i15);
        } else if (i14 != 0) {
            iMin = 0;
        }
        if (i16 == 1073741824) {
            iMin2 = i17;
        } else if (i16 == Integer.MIN_VALUE) {
            iMin2 = Math.min(iMin2, i17);
        } else if (i16 != 0) {
            iMin2 = 0;
        }
        m242175J1(iMin, iMin2);
        m242028m1(iMin);
        m241970N0(iMin2);
        m242174I1(this.f313463M0 > 0);
    }

    /* renamed from: E2 */
    public void m242118E2(int i14) {
        this.f313427r1 = i14;
    }

    /* renamed from: F2 */
    public void m242119F2(int i14) {
        this.f313428s1 = i14;
    }

    /* renamed from: G2 */
    public void m242120G2(int i14) {
        this.f313425p1 = i14;
    }

    /* renamed from: H2 */
    public void m242121H2(float f14) {
        this.f313417h1 = f14;
    }

    /* renamed from: I2 */
    public void m242122I2(int i14) {
        this.f313423n1 = i14;
    }

    /* renamed from: J2 */
    public void m242123J2(int i14) {
        this.f313411b1 = i14;
    }

    /* renamed from: K2 */
    public void m242124K2(int i14) {
        this.f313426q1 = i14;
    }

    @Override // p660v2.C77131e
    /* renamed from: g */
    public void mo241908g(C59327d c59327d, boolean z14) {
        super.mo241908g(c59327d, z14);
        boolean z15 = m241965L() != null && ((C77132f) m241965L()).m242078S1();
        int i14 = this.f313426q1;
        if (i14 != 0) {
            if (i14 == 1) {
                int size = this.f313429t1.size();
                int i15 = 0;
                while (i15 < size) {
                    this.f313429t1.get(i15).m242143d(z15, i15, i15 == size + (-1));
                    i15++;
                }
            } else if (i14 == 2) {
                m242125l2(z15);
            } else if (i14 == 3) {
                int size2 = this.f313429t1.size();
                int i16 = 0;
                while (i16 < size2) {
                    this.f313429t1.get(i16).m242143d(z15, i16, i16 == size2 + (-1));
                    i16++;
                }
            }
        } else if (this.f313429t1.size() > 0) {
            this.f313429t1.get(0).m242143d(z15, 0, true);
        }
        m242174I1(false);
    }

    /* renamed from: l2 */
    public final void m242125l2(boolean z14) {
        C77131e c77131e;
        float f14;
        int i14;
        if (this.f313432w1 == null || this.f313431v1 == null || this.f313430u1 == null) {
            return;
        }
        for (int i15 = 0; i15 < this.f313434y1; i15++) {
            this.f313433x1[i15].m242052w0();
        }
        int[] iArr = this.f313432w1;
        int i16 = iArr[0];
        int i17 = iArr[1];
        float f15 = this.f313416g1;
        C77131e c77131e2 = null;
        int i18 = 0;
        while (i18 < i16) {
            if (z14) {
                i14 = (i16 - i18) - 1;
                f14 = 1.0f - this.f313416g1;
            } else {
                f14 = f15;
                i14 = i18;
            }
            C77131e c77131e3 = this.f313431v1[i14];
            if (c77131e3 != null && c77131e3.m241989X() != 8) {
                if (i18 == 0) {
                    c77131e3.m242020k(c77131e3.f313309O, this.f313309O, m242168B1());
                    c77131e3.m241974P0(this.f313410a1);
                    c77131e3.m241972O0(f14);
                }
                if (i18 == i16 - 1) {
                    c77131e3.m242020k(c77131e3.f313311Q, this.f313311Q, m242169C1());
                }
                if (i18 > 0 && c77131e2 != null) {
                    c77131e3.m242020k(c77131e3.f313309O, c77131e2.f313311Q, this.f313422m1);
                    c77131e2.m242020k(c77131e2.f313311Q, c77131e3.f313309O, 0);
                }
                c77131e2 = c77131e3;
            }
            i18++;
            f15 = f14;
        }
        for (int i19 = 0; i19 < i17; i19++) {
            C77131e c77131e4 = this.f313430u1[i19];
            if (c77131e4 != null && c77131e4.m241989X() != 8) {
                if (i19 == 0) {
                    c77131e4.m242020k(c77131e4.f313310P, this.f313310P, m242170D1());
                    c77131e4.m242011g1(this.f313411b1);
                    c77131e4.m242009f1(this.f313417h1);
                }
                if (i19 == i17 - 1) {
                    c77131e4.m242020k(c77131e4.f313312R, this.f313312R, m242167A1());
                }
                if (i19 > 0 && c77131e2 != null) {
                    c77131e4.m242020k(c77131e4.f313310P, c77131e2.f313312R, this.f313423n1);
                    c77131e2.m242020k(c77131e2.f313312R, c77131e4.f313310P, 0);
                }
                c77131e2 = c77131e4;
            }
        }
        for (int i24 = 0; i24 < i16; i24++) {
            for (int i25 = 0; i25 < i17; i25++) {
                int i26 = (i25 * i16) + i24;
                if (this.f313428s1 == 1) {
                    i26 = (i24 * i17) + i25;
                }
                C77131e[] c77131eArr = this.f313433x1;
                if (i26 < c77131eArr.length && (c77131e = c77131eArr[i26]) != null && c77131e.m241989X() != 8) {
                    C77131e c77131e5 = this.f313431v1[i24];
                    C77131e c77131e6 = this.f313430u1[i25];
                    if (c77131e != c77131e5) {
                        c77131e.m242020k(c77131e.f313309O, c77131e5.f313309O, 0);
                        c77131e.m242020k(c77131e.f313311Q, c77131e5.f313311Q, 0);
                    }
                    if (c77131e != c77131e6) {
                        c77131e.m242020k(c77131e.f313310P, c77131e6.f313310P, 0);
                        c77131e.m242020k(c77131e.f313312R, c77131e6.f313312R, 0);
                    }
                }
            }
        }
    }

    /* renamed from: m2 */
    public final int m242126m2(C77131e c77131e, int i14) {
        C77131e c77131e2;
        if (c77131e == null) {
            return 0;
        }
        if (c77131e.m241985V() == C77131e.b.MATCH_CONSTRAINT) {
            int i15 = c77131e.f313367x;
            if (i15 == 0) {
                return 0;
            }
            if (i15 == 2) {
                int i16 = (int) (c77131e.f313293E * i14);
                if (i16 != c77131e.m242053x()) {
                    c77131e.m241996a1(true);
                    m242171F1(c77131e, c77131e.m241943A(), c77131e.m241991Y(), C77131e.b.FIXED, i16);
                }
                return i16;
            }
            c77131e2 = c77131e;
            if (i15 == 1) {
                return c77131e2.m242053x();
            }
            if (i15 == 3) {
                return (int) ((c77131e2.m241991Y() * c77131e2.f313328d0) + 0.5f);
            }
        } else {
            c77131e2 = c77131e;
        }
        return c77131e2.m242053x();
    }

    /* renamed from: n2 */
    public final int m242127n2(C77131e c77131e, int i14) {
        C77131e c77131e2;
        if (c77131e == null) {
            return 0;
        }
        if (c77131e.m241943A() == C77131e.b.MATCH_CONSTRAINT) {
            int i15 = c77131e.f313365w;
            if (i15 == 0) {
                return 0;
            }
            if (i15 == 2) {
                int i16 = (int) (c77131e.f313287B * i14);
                if (i16 != c77131e.m241991Y()) {
                    c77131e.m241996a1(true);
                    m242171F1(c77131e, C77131e.b.FIXED, i16, c77131e.m241985V(), c77131e.m242053x());
                }
                return i16;
            }
            c77131e2 = c77131e;
            if (i15 == 1) {
                return c77131e2.m241991Y();
            }
            if (i15 == 3) {
                return (int) ((c77131e2.m242053x() * c77131e2.f313328d0) + 0.5f);
            }
        } else {
            c77131e2 = c77131e;
        }
        return c77131e2.m241991Y();
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x005e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:105:0x010d -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:106:0x010f -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x0115 -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:109:0x0117 -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* renamed from: o2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m242128o2(p660v2.C77131e[] r11, int r12, int r13, int r14, int[] r15) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p660v2.C77133g.m242128o2(v2.e[], int, int, int, int[]):void");
    }

    /* renamed from: p2 */
    public final void m242129p2(C77131e[] c77131eArr, int i14, int i15, int i16, int[] iArr) {
        int i17;
        C77133g c77133g;
        int i18;
        C77130d c77130d;
        int i19;
        C77133g c77133g2 = this;
        if (i14 == 0) {
            return;
        }
        c77133g2.f313429t1.clear();
        int i24 = i16;
        a aVar = c77133g2.new a(i15, c77133g2.f313309O, c77133g2.f313310P, c77133g2.f313311Q, c77133g2.f313312R, i24);
        c77133g2.f313429t1.add(aVar);
        if (i15 == 0) {
            i17 = 0;
            int i25 = 0;
            int i26 = 0;
            while (i26 < i14) {
                C77131e c77131e = c77131eArr[i26];
                int iM242127n2 = c77133g2.m242127n2(c77131e, i24);
                if (c77131e.m241943A() == C77131e.b.MATCH_CONSTRAINT) {
                    i17++;
                }
                int i27 = i17;
                boolean z14 = (i25 == i24 || (c77133g2.f313422m1 + i25) + iM242127n2 > i24) && aVar.f313436b != null;
                if (!z14 && i26 > 0 && (i19 = c77133g2.f313427r1) > 0 && i26 % i19 == 0) {
                    z14 = true;
                }
                if (z14) {
                    aVar = c77133g2.new a(i15, c77133g2.f313309O, c77133g2.f313310P, c77133g2.f313311Q, c77133g2.f313312R, i24);
                    aVar.m242148i(i26);
                    c77133g2.f313429t1.add(aVar);
                } else {
                    if (i26 > 0) {
                        i25 += c77133g2.f313422m1 + iM242127n2;
                    }
                    aVar.m242141b(c77131e);
                    i26++;
                    i17 = i27;
                }
                i25 = iM242127n2;
                aVar.m242141b(c77131e);
                i26++;
                i17 = i27;
            }
        } else {
            i17 = 0;
            int i28 = 0;
            int i29 = 0;
            while (i29 < i14) {
                C77131e c77131e2 = c77131eArr[i29];
                int iM242126m2 = c77133g2.m242126m2(c77131e2, i24);
                if (c77131e2.m241985V() == C77131e.b.MATCH_CONSTRAINT) {
                    i17++;
                }
                int i34 = i17;
                boolean z15 = (i28 == i24 || (c77133g2.f313423n1 + i28) + iM242126m2 > i24) && aVar.f313436b != null;
                if (!z15 && i29 > 0 && (i18 = c77133g2.f313427r1) > 0 && i29 % i18 == 0) {
                    z15 = true;
                }
                if (z15) {
                    aVar = c77133g2.new a(i15, c77133g2.f313309O, c77133g2.f313310P, c77133g2.f313311Q, c77133g2.f313312R, i24);
                    c77133g = c77133g2;
                    aVar.m242148i(i29);
                    c77133g.f313429t1.add(aVar);
                } else {
                    c77133g = c77133g2;
                    if (i29 > 0) {
                        i28 += c77133g.f313423n1 + iM242126m2;
                    }
                    aVar.m242141b(c77131e2);
                    i29++;
                    i24 = i16;
                    i17 = i34;
                    c77133g2 = c77133g;
                }
                i28 = iM242126m2;
                aVar.m242141b(c77131e2);
                i29++;
                i24 = i16;
                i17 = i34;
                c77133g2 = c77133g;
            }
        }
        C77133g c77133g3 = c77133g2;
        int size = c77133g3.f313429t1.size();
        C77130d c77130d2 = c77133g3.f313309O;
        C77130d c77130d3 = c77133g3.f313310P;
        C77130d c77130d4 = c77133g3.f313311Q;
        C77130d c77130d5 = c77133g3.f313312R;
        int iM242168B1 = c77133g3.m242168B1();
        int iM242170D1 = c77133g3.m242170D1();
        int iM242169C1 = c77133g3.m242169C1();
        int iM242167A1 = c77133g3.m242167A1();
        C77131e.b bVarM241943A = c77133g3.m241943A();
        C77131e.b bVar = C77131e.b.WRAP_CONTENT;
        boolean z16 = bVarM241943A == bVar || c77133g3.m241985V() == bVar;
        if (i17 > 0 && z16) {
            for (int i35 = 0; i35 < size; i35++) {
                a aVar2 = c77133g3.f313429t1.get(i35);
                if (i15 == 0) {
                    aVar2.m242146g(i16 - aVar2.m242145f());
                } else {
                    aVar2.m242146g(i16 - aVar2.m242144e());
                }
            }
        }
        C77130d c77130d6 = c77130d2;
        int iM242167A12 = iM242167A1;
        int i36 = 0;
        int iM242169C12 = iM242169C1;
        int i37 = iM242170D1;
        int i38 = iM242168B1;
        C77130d c77130d7 = c77130d5;
        C77130d c77130d8 = c77130d4;
        C77130d c77130d9 = c77130d3;
        int i39 = 0;
        for (int i44 = 0; i44 < size; i44++) {
            a aVar3 = c77133g3.f313429t1.get(i44);
            if (i15 == 0) {
                if (i44 < size - 1) {
                    c77130d7 = c77133g3.f313429t1.get(i44 + 1).f313436b.f313310P;
                    iM242167A12 = 0;
                } else {
                    c77130d7 = c77133g3.f313312R;
                    iM242167A12 = c77133g3.m242167A1();
                }
                C77130d c77130d10 = aVar3.f313436b.f313312R;
                int i45 = i39;
                aVar3.m242149j(i15, c77130d6, c77130d9, c77130d8, c77130d7, i38, i37, iM242169C12, iM242167A12, i16);
                int iMax = Math.max(i36, aVar3.m242145f());
                int iM242144e = aVar3.m242144e() + i45;
                if (i44 > 0) {
                    iM242144e += c77133g3.f313423n1;
                }
                i39 = iM242144e;
                i36 = iMax;
                c77130d9 = c77130d10;
                i37 = 0;
            } else {
                int i46 = i36;
                int i47 = i39;
                if (i44 < size - 1) {
                    c77130d = c77133g3.f313429t1.get(i44 + 1).f313436b.f313309O;
                    iM242169C12 = 0;
                } else {
                    c77130d = c77133g3.f313311Q;
                    iM242169C12 = c77133g3.m242169C1();
                }
                c77130d8 = c77130d;
                C77130d c77130d11 = aVar3.f313436b.f313311Q;
                aVar3.m242149j(i15, c77130d6, c77130d9, c77130d8, c77130d7, i38, i37, iM242169C12, iM242167A12, i16);
                int iM242145f = aVar3.m242145f() + i46;
                int iMax2 = Math.max(i47, aVar3.m242144e());
                if (i44 > 0) {
                    iM242145f += c77133g3.f313422m1;
                }
                int i48 = iM242145f;
                i39 = iMax2;
                i36 = i48;
                i38 = 0;
                c77130d6 = c77130d11;
            }
        }
        iArr[0] = i36;
        iArr[1] = i39;
    }

    /* renamed from: q2 */
    public final void m242130q2(C77131e[] c77131eArr, int i14, int i15, int i16, int[] iArr) {
        int i17;
        C77133g c77133g;
        int i18;
        boolean z14;
        C77130d c77130d;
        int i19;
        C77133g c77133g2 = this;
        if (i14 == 0) {
            return;
        }
        c77133g2.f313429t1.clear();
        int i24 = i16;
        a aVar = c77133g2.new a(i15, c77133g2.f313309O, c77133g2.f313310P, c77133g2.f313311Q, c77133g2.f313312R, i24);
        c77133g2.f313429t1.add(aVar);
        boolean z15 = true;
        if (i15 == 0) {
            int i25 = 0;
            i17 = 0;
            int i26 = 0;
            int i27 = 0;
            while (i27 < i14) {
                int i28 = i25 + 1;
                C77131e c77131e = c77131eArr[i27];
                int iM242127n2 = c77133g2.m242127n2(c77131e, i24);
                if (c77131e.m241943A() == C77131e.b.MATCH_CONSTRAINT) {
                    i17++;
                }
                int i29 = i17;
                boolean z16 = (i26 == i24 || (c77133g2.f313422m1 + i26) + iM242127n2 > i24) && aVar.f313436b != null;
                if (!z16 && i27 > 0 && (i19 = c77133g2.f313427r1) > 0 && i28 > i19) {
                    z16 = true;
                }
                if (z16) {
                    aVar = c77133g2.new a(i15, c77133g2.f313309O, c77133g2.f313310P, c77133g2.f313311Q, c77133g2.f313312R, i24);
                    aVar.m242148i(i27);
                    c77133g2.f313429t1.add(aVar);
                    i25 = i28;
                    i26 = iM242127n2;
                } else {
                    i26 = i27 > 0 ? i26 + c77133g2.f313422m1 + iM242127n2 : iM242127n2;
                    i25 = 0;
                }
                aVar.m242141b(c77131e);
                i27++;
                i17 = i29;
            }
        } else {
            int i34 = 0;
            i17 = 0;
            int i35 = 0;
            while (i35 < i14) {
                C77131e c77131e2 = c77131eArr[i35];
                int iM242126m2 = c77133g2.m242126m2(c77131e2, i24);
                if (c77131e2.m241985V() == C77131e.b.MATCH_CONSTRAINT) {
                    i17++;
                }
                int i36 = i17;
                boolean z17 = (i34 == i24 || (c77133g2.f313423n1 + i34) + iM242126m2 > i24) && aVar.f313436b != null;
                if (!z17 && i35 > 0 && (i18 = c77133g2.f313427r1) > 0 && i18 < 0) {
                    z17 = true;
                }
                if (z17) {
                    aVar = c77133g2.new a(i15, c77133g2.f313309O, c77133g2.f313310P, c77133g2.f313311Q, c77133g2.f313312R, i24);
                    c77133g = c77133g2;
                    aVar.m242148i(i35);
                    c77133g.f313429t1.add(aVar);
                } else {
                    c77133g = c77133g2;
                    if (i35 > 0) {
                        i34 += c77133g.f313423n1 + iM242126m2;
                    }
                    aVar.m242141b(c77131e2);
                    i35++;
                    i24 = i16;
                    i17 = i36;
                    c77133g2 = c77133g;
                }
                i34 = iM242126m2;
                aVar.m242141b(c77131e2);
                i35++;
                i24 = i16;
                i17 = i36;
                c77133g2 = c77133g;
            }
        }
        C77133g c77133g3 = c77133g2;
        int size = c77133g3.f313429t1.size();
        C77130d c77130d2 = c77133g3.f313309O;
        C77130d c77130d3 = c77133g3.f313310P;
        C77130d c77130d4 = c77133g3.f313311Q;
        C77130d c77130d5 = c77133g3.f313312R;
        int iM242168B1 = c77133g3.m242168B1();
        int iM242170D1 = c77133g3.m242170D1();
        int iM242169C1 = c77133g3.m242169C1();
        int iM242167A1 = c77133g3.m242167A1();
        C77131e.b bVarM241943A = c77133g3.m241943A();
        C77131e.b bVar = C77131e.b.WRAP_CONTENT;
        boolean z18 = bVarM241943A == bVar || c77133g3.m241985V() == bVar;
        if (i17 > 0 && z18) {
            for (int i37 = 0; i37 < size; i37++) {
                a aVar2 = c77133g3.f313429t1.get(i37);
                if (i15 == 0) {
                    aVar2.m242146g(i16 - aVar2.m242145f());
                } else {
                    aVar2.m242146g(i16 - aVar2.m242144e());
                }
            }
        }
        C77130d c77130d6 = c77130d3;
        int iM242167A12 = iM242167A1;
        int i38 = 0;
        int i39 = 0;
        int iM242169C12 = iM242169C1;
        int i44 = iM242170D1;
        int i45 = iM242168B1;
        C77130d c77130d7 = c77130d5;
        C77130d c77130d8 = c77130d4;
        C77130d c77130d9 = c77130d2;
        int i46 = 0;
        while (i39 < size) {
            a aVar3 = c77133g3.f313429t1.get(i39);
            if (i15 == 0) {
                if (i39 < size - 1) {
                    c77130d7 = c77133g3.f313429t1.get(i39 + 1).f313436b.f313310P;
                    iM242167A12 = 0;
                } else {
                    c77130d7 = c77133g3.f313312R;
                    iM242167A12 = c77133g3.m242167A1();
                }
                z14 = z15;
                C77130d c77130d10 = aVar3.f313436b.f313312R;
                int i47 = i38;
                aVar3.m242149j(i15, c77130d9, c77130d6, c77130d8, c77130d7, i45, i44, iM242169C12, iM242167A12, i16);
                int iMax = Math.max(i46, aVar3.m242145f());
                int iM242144e = aVar3.m242144e() + i47;
                if (i39 > 0) {
                    iM242144e += c77133g3.f313423n1;
                }
                i38 = iM242144e;
                i46 = iMax;
                c77130d6 = c77130d10;
                i44 = 0;
            } else {
                int i48 = i46;
                z14 = z15;
                int i49 = i38;
                if (i39 < size - 1) {
                    c77130d = c77133g3.f313429t1.get(i39 + 1).f313436b.f313309O;
                    iM242169C12 = 0;
                } else {
                    c77130d = c77133g3.f313311Q;
                    iM242169C12 = c77133g3.m242169C1();
                }
                c77130d8 = c77130d;
                C77130d c77130d11 = aVar3.f313436b.f313311Q;
                aVar3.m242149j(i15, c77130d9, c77130d6, c77130d8, c77130d7, i45, i44, iM242169C12, iM242167A12, i16);
                int iM242145f = aVar3.m242145f() + i48;
                int iMax2 = Math.max(i49, aVar3.m242144e());
                if (i39 > 0) {
                    iM242145f += c77133g3.f313422m1;
                }
                int i54 = iM242145f;
                i38 = iMax2;
                i46 = i54;
                i45 = 0;
                c77130d9 = c77130d11;
            }
            i39++;
            z15 = z14;
        }
        iArr[0] = i46;
        iArr[z15 ? 1 : 0] = i38;
    }

    /* renamed from: r2 */
    public final void m242131r2(C77131e[] c77131eArr, int i14, int i15, int i16, int[] iArr) {
        a aVar;
        if (i14 == 0) {
            return;
        }
        if (this.f313429t1.size() == 0) {
            aVar = new a(i15, this.f313309O, this.f313310P, this.f313311Q, this.f313312R, i16);
            this.f313429t1.add(aVar);
        } else {
            a aVar2 = this.f313429t1.get(0);
            aVar2.m242142c();
            aVar2.m242149j(i15, this.f313309O, this.f313310P, this.f313311Q, this.f313312R, m242168B1(), m242170D1(), m242169C1(), m242167A1(), i16);
            aVar = aVar2;
        }
        for (int i17 = 0; i17 < i14; i17++) {
            aVar.m242141b(c77131eArr[i17]);
        }
        iArr[0] = aVar.m242145f();
        iArr[1] = aVar.m242144e();
    }

    /* renamed from: s2 */
    public void m242132s2(float f14) {
        this.f313418i1 = f14;
    }

    /* renamed from: t2 */
    public void m242133t2(int i14) {
        this.f313412c1 = i14;
    }

    /* renamed from: u2 */
    public void m242134u2(float f14) {
        this.f313419j1 = f14;
    }

    /* renamed from: v2 */
    public void m242135v2(int i14) {
        this.f313413d1 = i14;
    }

    /* renamed from: w2 */
    public void m242136w2(int i14) {
        this.f313424o1 = i14;
    }

    /* renamed from: x2 */
    public void m242137x2(float f14) {
        this.f313416g1 = f14;
    }

    /* renamed from: y2 */
    public void m242138y2(int i14) {
        this.f313422m1 = i14;
    }

    /* renamed from: z2 */
    public void m242139z2(int i14) {
        this.f313410a1 = i14;
    }
}
