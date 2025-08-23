package p660v2;

import p502p2.C59327d;
import p502p2.C59332i;
import p660v2.C77130d;
import p660v2.C77131e;

/* compiled from: Barrier.java */
/* renamed from: v2.a */
/* loaded from: classes.dex */
public class C77127a extends C77136j {

    /* renamed from: N0 */
    public int f313238N0 = 0;

    /* renamed from: O0 */
    public boolean f313239O0 = true;

    /* renamed from: P0 */
    public int f313240P0 = 0;

    /* renamed from: Q0 */
    public boolean f313241Q0 = false;

    /* renamed from: A1 */
    public void m241904A1() {
        for (int i14 = 0; i14 < this.f313463M0; i14++) {
            C77131e c77131e = this.f313462L0[i14];
            if (this.f313239O0 || c77131e.mo241909h()) {
                int i15 = this.f313238N0;
                if (i15 == 0 || i15 == 1) {
                    c77131e.m241984U0(0, true);
                } else if (i15 == 2 || i15 == 3) {
                    c77131e.m241984U0(1, true);
                }
            }
        }
    }

    /* renamed from: B1 */
    public void m241905B1(boolean z14) {
        this.f313239O0 = z14;
    }

    /* renamed from: C1 */
    public void m241906C1(int i14) {
        this.f313238N0 = i14;
    }

    /* renamed from: D1 */
    public void m241907D1(int i14) {
        this.f313240P0 = i14;
    }

    @Override // p660v2.C77131e
    /* renamed from: g */
    public void mo241908g(C59327d c59327d, boolean z14) {
        C77130d[] c77130dArr;
        boolean z15;
        int i14;
        int i15;
        int i16;
        C77130d[] c77130dArr2 = this.f313317W;
        c77130dArr2[0] = this.f313309O;
        c77130dArr2[2] = this.f313310P;
        c77130dArr2[1] = this.f313311Q;
        c77130dArr2[3] = this.f313312R;
        int i17 = 0;
        while (true) {
            c77130dArr = this.f313317W;
            if (i17 >= c77130dArr.length) {
                break;
            }
            C77130d c77130d = c77130dArr[i17];
            c77130d.f313272i = c59327d.m185621q(c77130d);
            i17++;
        }
        int i18 = this.f313238N0;
        if (i18 < 0 || i18 >= 4) {
            return;
        }
        C77130d c77130d2 = c77130dArr[i18];
        if (!this.f313241Q0) {
            m241912v1();
        }
        if (this.f313241Q0) {
            this.f313241Q0 = false;
            int i19 = this.f313238N0;
            if (i19 == 0 || i19 == 1) {
                c59327d.m185610f(this.f313309O.f313272i, this.f313332f0);
                c59327d.m185610f(this.f313311Q.f313272i, this.f313332f0);
                return;
            } else {
                if (i19 == 2 || i19 == 3) {
                    c59327d.m185610f(this.f313310P.f313272i, this.f313334g0);
                    c59327d.m185610f(this.f313312R.f313272i, this.f313334g0);
                    return;
                }
                return;
            }
        }
        for (int i24 = 0; i24 < this.f313463M0; i24++) {
            C77131e c77131e = this.f313462L0[i24];
            if ((this.f313239O0 || c77131e.mo241909h()) && ((((i15 = this.f313238N0) == 0 || i15 == 1) && c77131e.m241943A() == C77131e.b.MATCH_CONSTRAINT && c77131e.f313309O.f313269f != null && c77131e.f313311Q.f313269f != null) || (((i16 = this.f313238N0) == 2 || i16 == 3) && c77131e.m241985V() == C77131e.b.MATCH_CONSTRAINT && c77131e.f313310P.f313269f != null && c77131e.f313312R.f313269f != null))) {
                z15 = true;
                break;
            }
        }
        z15 = false;
        boolean z16 = this.f313309O.m241933l() || this.f313311Q.m241933l();
        boolean z17 = this.f313310P.m241933l() || this.f313312R.m241933l();
        int i25 = !(!z15 && (((i14 = this.f313238N0) == 0 && z16) || ((i14 == 2 && z17) || ((i14 == 1 && z16) || (i14 == 3 && z17))))) ? 4 : 5;
        for (int i26 = 0; i26 < this.f313463M0; i26++) {
            C77131e c77131e2 = this.f313462L0[i26];
            if (this.f313239O0 || c77131e2.mo241909h()) {
                C59332i c59332iM185621q = c59327d.m185621q(c77131e2.f313317W[this.f313238N0]);
                C77130d[] c77130dArr3 = c77131e2.f313317W;
                int i27 = this.f313238N0;
                C77130d c77130d3 = c77130dArr3[i27];
                c77130d3.f313272i = c59332iM185621q;
                C77130d c77130d4 = c77130d3.f313269f;
                int i28 = (c77130d4 == null || c77130d4.f313267d != this) ? 0 : c77130d3.f313270g;
                if (i27 == 0 || i27 == 2) {
                    c59327d.m185613i(c77130d2.f313272i, c59332iM185621q, this.f313240P0 - i28, z15);
                } else {
                    c59327d.m185611g(c77130d2.f313272i, c59332iM185621q, this.f313240P0 + i28, z15);
                }
                c59327d.m185609e(c77130d2.f313272i, c59332iM185621q, this.f313240P0 + i28, i25);
            }
        }
        int i29 = this.f313238N0;
        if (i29 == 0) {
            c59327d.m185609e(this.f313311Q.f313272i, this.f313309O.f313272i, 0, 8);
            c59327d.m185609e(this.f313309O.f313272i, this.f313322a0.f313311Q.f313272i, 0, 4);
            c59327d.m185609e(this.f313309O.f313272i, this.f313322a0.f313309O.f313272i, 0, 0);
            return;
        }
        if (i29 == 1) {
            c59327d.m185609e(this.f313309O.f313272i, this.f313311Q.f313272i, 0, 8);
            c59327d.m185609e(this.f313309O.f313272i, this.f313322a0.f313309O.f313272i, 0, 4);
            c59327d.m185609e(this.f313309O.f313272i, this.f313322a0.f313311Q.f313272i, 0, 0);
        } else if (i29 == 2) {
            c59327d.m185609e(this.f313312R.f313272i, this.f313310P.f313272i, 0, 8);
            c59327d.m185609e(this.f313310P.f313272i, this.f313322a0.f313312R.f313272i, 0, 4);
            c59327d.m185609e(this.f313310P.f313272i, this.f313322a0.f313310P.f313272i, 0, 0);
        } else if (i29 == 3) {
            c59327d.m185609e(this.f313310P.f313272i, this.f313312R.f313272i, 0, 8);
            c59327d.m185609e(this.f313310P.f313272i, this.f313322a0.f313310P.f313272i, 0, 4);
            c59327d.m185609e(this.f313310P.f313272i, this.f313322a0.f313312R.f313272i, 0, 0);
        }
    }

    @Override // p660v2.C77131e
    /* renamed from: h */
    public boolean mo241909h() {
        return true;
    }

    @Override // p660v2.C77131e
    /* renamed from: p0 */
    public boolean mo241910p0() {
        return this.f313241Q0;
    }

    @Override // p660v2.C77131e
    /* renamed from: q0 */
    public boolean mo241911q0() {
        return this.f313241Q0;
    }

    @Override // p660v2.C77131e
    public String toString() {
        String str = "[Barrier] " + m242045t() + " {";
        for (int i14 = 0; i14 < this.f313463M0; i14++) {
            C77131e c77131e = this.f313462L0[i14];
            if (i14 > 0) {
                str = str + ", ";
            }
            str = str + c77131e.m242045t();
        }
        return str + "}";
    }

    /* renamed from: v1 */
    public boolean m241912v1() {
        int i14;
        int i15;
        int i16;
        boolean z14 = true;
        int i17 = 0;
        while (true) {
            i14 = this.f313463M0;
            if (i17 >= i14) {
                break;
            }
            C77131e c77131e = this.f313462L0[i17];
            if ((this.f313239O0 || c77131e.mo241909h()) && ((((i15 = this.f313238N0) == 0 || i15 == 1) && !c77131e.mo241910p0()) || (((i16 = this.f313238N0) == 2 || i16 == 3) && !c77131e.mo241911q0()))) {
                z14 = false;
            }
            i17++;
        }
        if (!z14 || i14 <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z15 = false;
        for (int i18 = 0; i18 < this.f313463M0; i18++) {
            C77131e c77131e2 = this.f313462L0[i18];
            if (this.f313239O0 || c77131e2.mo241909h()) {
                if (!z15) {
                    int i19 = this.f313238N0;
                    if (i19 == 0) {
                        iMax = c77131e2.mo242032o(C77130d.b.LEFT).m241926e();
                    } else if (i19 == 1) {
                        iMax = c77131e2.mo242032o(C77130d.b.RIGHT).m241926e();
                    } else if (i19 == 2) {
                        iMax = c77131e2.mo242032o(C77130d.b.TOP).m241926e();
                    } else if (i19 == 3) {
                        iMax = c77131e2.mo242032o(C77130d.b.BOTTOM).m241926e();
                    }
                    z15 = true;
                }
                int i24 = this.f313238N0;
                if (i24 == 0) {
                    iMax = Math.min(iMax, c77131e2.mo242032o(C77130d.b.LEFT).m241926e());
                } else if (i24 == 1) {
                    iMax = Math.max(iMax, c77131e2.mo242032o(C77130d.b.RIGHT).m241926e());
                } else if (i24 == 2) {
                    iMax = Math.min(iMax, c77131e2.mo242032o(C77130d.b.TOP).m241926e());
                } else if (i24 == 3) {
                    iMax = Math.max(iMax, c77131e2.mo242032o(C77130d.b.BOTTOM).m241926e());
                }
            }
        }
        int i25 = iMax + this.f313240P0;
        int i26 = this.f313238N0;
        if (i26 == 0 || i26 == 1) {
            m241958H0(i25, i25);
        } else {
            m241964K0(i25, i25);
        }
        this.f313241Q0 = true;
        return true;
    }

    /* renamed from: w1 */
    public boolean m241913w1() {
        return this.f313239O0;
    }

    /* renamed from: x1 */
    public int m241914x1() {
        return this.f313238N0;
    }

    /* renamed from: y1 */
    public int m241915y1() {
        return this.f313240P0;
    }

    /* renamed from: z1 */
    public int m241916z1() {
        int i14 = this.f313238N0;
        if (i14 == 0 || i14 == 1) {
            return 0;
        }
        return (i14 == 2 || i14 == 3) ? 1 : -1;
    }
}
