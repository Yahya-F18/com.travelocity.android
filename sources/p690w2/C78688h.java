package p690w2;

import java.util.ArrayList;
import java.util.Iterator;
import p660v2.C77127a;
import p660v2.C77130d;
import p660v2.C77131e;
import p660v2.C77132f;
import p660v2.C77134h;
import p690w2.C78682b;

/* compiled from: Direct.java */
/* renamed from: w2.h */
/* loaded from: classes.dex */
public class C78688h {

    /* renamed from: a */
    public static C78682b.a f322655a = new C78682b.a();

    /* renamed from: b */
    public static int f322656b = 0;

    /* renamed from: c */
    public static int f322657c = 0;

    /* renamed from: a */
    public static boolean m247067a(int i14, C77131e c77131e) {
        C77131e.b bVar;
        C77131e.b bVar2;
        C77131e.b bVarM241943A = c77131e.m241943A();
        C77131e.b bVarM241985V = c77131e.m241985V();
        C77132f c77132f = c77131e.m241965L() != null ? (C77132f) c77131e.m241965L() : null;
        if (c77132f != null) {
            c77132f.m241943A();
            C77131e.b bVar3 = C77131e.b.FIXED;
        }
        if (c77132f != null) {
            c77132f.m241985V();
            C77131e.b bVar4 = C77131e.b.FIXED;
        }
        C77131e.b bVar5 = C77131e.b.FIXED;
        boolean z14 = bVarM241943A == bVar5 || c77131e.mo241910p0() || bVarM241943A == C77131e.b.WRAP_CONTENT || (bVarM241943A == (bVar2 = C77131e.b.MATCH_CONSTRAINT) && c77131e.f313365w == 0 && c77131e.f313328d0 == 0.0f && c77131e.m241999c0(0)) || (bVarM241943A == bVar2 && c77131e.f313365w == 1 && c77131e.m242008f0(0, c77131e.m241991Y()));
        boolean z15 = bVarM241985V == bVar5 || c77131e.mo241911q0() || bVarM241985V == C77131e.b.WRAP_CONTENT || (bVarM241985V == (bVar = C77131e.b.MATCH_CONSTRAINT) && c77131e.f313367x == 0 && c77131e.f313328d0 == 0.0f && c77131e.m241999c0(1)) || (bVarM241985V == bVar && c77131e.f313367x == 1 && c77131e.m242008f0(1, c77131e.m242053x()));
        if (c77131e.f313328d0 <= 0.0f || !(z14 || z15)) {
            return z14 && z15;
        }
        return true;
    }

    /* renamed from: b */
    public static void m247068b(int i14, C77131e c77131e, C78682b.b bVar, boolean z14) {
        C77130d c77130d;
        C77130d c77130d2;
        boolean z15;
        C77130d c77130d3;
        C77130d c77130d4;
        if (c77131e.m242015i0()) {
            return;
        }
        boolean z16 = true;
        f322656b++;
        if (!(c77131e instanceof C77132f) && c77131e.m242033o0()) {
            int i15 = i14 + 1;
            if (m247067a(i15, c77131e)) {
                C77132f.m242059V1(i15, c77131e, bVar, new C78682b.a(), C78682b.a.f322609k);
            }
        }
        C77130d c77130dMo242032o = c77131e.mo242032o(C77130d.b.LEFT);
        C77130d c77130dMo242032o2 = c77131e.mo242032o(C77130d.b.RIGHT);
        int iM241926e = c77130dMo242032o.m241926e();
        int iM241926e2 = c77130dMo242032o2.m241926e();
        if (c77130dMo242032o.m241925d() != null && c77130dMo242032o.m241935n()) {
            Iterator<C77130d> it = c77130dMo242032o.m241925d().iterator();
            while (it.hasNext()) {
                C77130d next = it.next();
                C77131e c77131e2 = next.f313267d;
                int i16 = i14 + 1;
                boolean zM247067a = m247067a(i16, c77131e2);
                if (c77131e2.m242033o0() && zM247067a) {
                    z15 = z16;
                    C77132f.m242059V1(i16, c77131e2, bVar, new C78682b.a(), C78682b.a.f322609k);
                } else {
                    z15 = z16;
                }
                boolean z17 = ((next == c77131e2.f313309O && (c77130d4 = c77131e2.f313311Q.f313269f) != null && c77130d4.m241935n()) || (next == c77131e2.f313311Q && (c77130d3 = c77131e2.f313309O.f313269f) != null && c77130d3.m241935n())) ? z15 : false;
                C77131e.b bVarM241943A = c77131e2.m241943A();
                C77131e.b bVar2 = C77131e.b.MATCH_CONSTRAINT;
                if (bVarM241943A != bVar2 || zM247067a) {
                    if (!c77131e2.m242033o0()) {
                        C77130d c77130d5 = c77131e2.f313309O;
                        if (next == c77130d5 && c77131e2.f313311Q.f313269f == null) {
                            int iM241927f = c77130d5.m241927f() + iM241926e;
                            c77131e2.m241958H0(iM241927f, c77131e2.m241991Y() + iM241927f);
                            m247068b(i16, c77131e2, bVar, z14);
                        } else {
                            C77130d c77130d6 = c77131e2.f313311Q;
                            if (next == c77130d6 && c77130d5.f313269f == null) {
                                int iM241927f2 = iM241926e - c77130d6.m241927f();
                                c77131e2.m241958H0(iM241927f2 - c77131e2.m241991Y(), iM241927f2);
                                m247068b(i16, c77131e2, bVar, z14);
                            } else if (z17 && !c77131e2.m242021k0()) {
                                m247070d(i16, bVar, c77131e2, z14);
                            }
                        }
                    }
                } else if (c77131e2.m241943A() == bVar2 && c77131e2.f313285A >= 0 && c77131e2.f313371z >= 0 && ((c77131e2.m241989X() == 8 || (c77131e2.f313365w == 0 && c77131e2.m242049v() == 0.0f)) && !c77131e2.m242021k0() && !c77131e2.m242030n0() && z17 && !c77131e2.m242021k0())) {
                    m247071e(i16, c77131e, bVar, c77131e2, z14);
                }
                z16 = z15;
            }
        }
        boolean z18 = z16;
        if (c77131e instanceof C77134h) {
            return;
        }
        if (c77130dMo242032o2.m241925d() != null && c77130dMo242032o2.m241935n()) {
            Iterator<C77130d> it4 = c77130dMo242032o2.m241925d().iterator();
            while (it4.hasNext()) {
                C77130d next2 = it4.next();
                C77131e c77131e3 = next2.f313267d;
                int i17 = i14 + 1;
                boolean zM247067a2 = m247067a(i17, c77131e3);
                if (c77131e3.m242033o0() && zM247067a2) {
                    C77132f.m242059V1(i17, c77131e3, bVar, new C78682b.a(), C78682b.a.f322609k);
                }
                boolean z19 = ((next2 == c77131e3.f313309O && (c77130d2 = c77131e3.f313311Q.f313269f) != null && c77130d2.m241935n()) || (next2 == c77131e3.f313311Q && (c77130d = c77131e3.f313309O.f313269f) != null && c77130d.m241935n())) ? z18 : false;
                C77131e.b bVarM241943A2 = c77131e3.m241943A();
                C77131e.b bVar3 = C77131e.b.MATCH_CONSTRAINT;
                if (bVarM241943A2 != bVar3 || zM247067a2) {
                    if (!c77131e3.m242033o0()) {
                        C77130d c77130d7 = c77131e3.f313309O;
                        if (next2 == c77130d7 && c77131e3.f313311Q.f313269f == null) {
                            int iM241927f3 = c77130d7.m241927f() + iM241926e2;
                            c77131e3.m241958H0(iM241927f3, c77131e3.m241991Y() + iM241927f3);
                            m247068b(i17, c77131e3, bVar, z14);
                        } else {
                            C77130d c77130d8 = c77131e3.f313311Q;
                            if (next2 == c77130d8 && c77130d7.f313269f == null) {
                                int iM241927f4 = iM241926e2 - c77130d8.m241927f();
                                c77131e3.m241958H0(iM241927f4 - c77131e3.m241991Y(), iM241927f4);
                                m247068b(i17, c77131e3, bVar, z14);
                            } else if (z19 && !c77131e3.m242021k0()) {
                                m247070d(i17, bVar, c77131e3, z14);
                            }
                        }
                    }
                } else if (c77131e3.m241943A() == bVar3 && c77131e3.f313285A >= 0 && c77131e3.f313371z >= 0 && (c77131e3.m241989X() == 8 || (c77131e3.f313365w == 0 && c77131e3.m242049v() == 0.0f))) {
                    if (!c77131e3.m242021k0() && !c77131e3.m242030n0() && z19 && !c77131e3.m242021k0()) {
                        m247071e(i17, c77131e, bVar, c77131e3, z14);
                    }
                }
            }
        }
        c77131e.m242043s0();
    }

    /* renamed from: c */
    public static void m247069c(int i14, C77127a c77127a, C78682b.b bVar, int i15, boolean z14) {
        if (c77127a.m241912v1()) {
            if (i15 == 0) {
                m247068b(i14 + 1, c77127a, bVar, z14);
            } else {
                m247075i(i14 + 1, c77127a, bVar);
            }
        }
    }

    /* renamed from: d */
    public static void m247070d(int i14, C78682b.b bVar, C77131e c77131e, boolean z14) {
        float fM242055y = c77131e.m242055y();
        int iM241926e = c77131e.f313309O.f313269f.m241926e();
        int iM241926e2 = c77131e.f313311Q.f313269f.m241926e();
        int iM241927f = c77131e.f313309O.m241927f() + iM241926e;
        int iM241927f2 = iM241926e2 - c77131e.f313311Q.m241927f();
        if (iM241926e == iM241926e2) {
            fM242055y = 0.5f;
        } else {
            iM241926e = iM241927f;
            iM241926e2 = iM241927f2;
        }
        int iM241991Y = c77131e.m241991Y();
        int i15 = (iM241926e2 - iM241926e) - iM241991Y;
        if (iM241926e > iM241926e2) {
            i15 = (iM241926e - iM241926e2) - iM241991Y;
        }
        int i16 = ((int) (i15 > 0 ? (fM242055y * i15) + 0.5f : fM242055y * i15)) + iM241926e;
        int i17 = i16 + iM241991Y;
        if (iM241926e > iM241926e2) {
            i17 = i16 - iM241991Y;
        }
        c77131e.m241958H0(i16, i17);
        m247068b(i14 + 1, c77131e, bVar, z14);
    }

    /* renamed from: e */
    public static void m247071e(int i14, C77131e c77131e, C78682b.b bVar, C77131e c77131e2, boolean z14) {
        float fM242055y = c77131e2.m242055y();
        int iM241926e = c77131e2.f313309O.f313269f.m241926e() + c77131e2.f313309O.m241927f();
        int iM241926e2 = c77131e2.f313311Q.f313269f.m241926e() - c77131e2.f313311Q.m241927f();
        if (iM241926e2 >= iM241926e) {
            int iM241991Y = c77131e2.m241991Y();
            if (c77131e2.m241989X() != 8) {
                int i15 = c77131e2.f313365w;
                if (i15 == 2) {
                    iM241991Y = (int) (c77131e2.m242055y() * 0.5f * (c77131e instanceof C77132f ? c77131e.m241991Y() : c77131e.m241965L().m241991Y()));
                } else if (i15 == 0) {
                    iM241991Y = iM241926e2 - iM241926e;
                }
                iM241991Y = Math.max(c77131e2.f313371z, iM241991Y);
                int i16 = c77131e2.f313285A;
                if (i16 > 0) {
                    iM241991Y = Math.min(i16, iM241991Y);
                }
            }
            int i17 = iM241926e + ((int) ((fM242055y * ((iM241926e2 - iM241926e) - iM241991Y)) + 0.5f));
            c77131e2.m241958H0(i17, iM241991Y + i17);
            m247068b(i14 + 1, c77131e2, bVar, z14);
        }
    }

    /* renamed from: f */
    public static void m247072f(int i14, C78682b.b bVar, C77131e c77131e) {
        float fM241981T = c77131e.m241981T();
        int iM241926e = c77131e.f313310P.f313269f.m241926e();
        int iM241926e2 = c77131e.f313312R.f313269f.m241926e();
        int iM241927f = c77131e.f313310P.m241927f() + iM241926e;
        int iM241927f2 = iM241926e2 - c77131e.f313312R.m241927f();
        if (iM241926e == iM241926e2) {
            fM241981T = 0.5f;
        } else {
            iM241926e = iM241927f;
            iM241926e2 = iM241927f2;
        }
        int iM242053x = c77131e.m242053x();
        int i15 = (iM241926e2 - iM241926e) - iM242053x;
        if (iM241926e > iM241926e2) {
            i15 = (iM241926e - iM241926e2) - iM242053x;
        }
        int i16 = (int) (i15 > 0 ? (fM241981T * i15) + 0.5f : fM241981T * i15);
        int i17 = iM241926e + i16;
        int i18 = i17 + iM242053x;
        if (iM241926e > iM241926e2) {
            i17 = iM241926e - i16;
            i18 = i17 - iM242053x;
        }
        c77131e.m241964K0(i17, i18);
        m247075i(i14 + 1, c77131e, bVar);
    }

    /* renamed from: g */
    public static void m247073g(int i14, C77131e c77131e, C78682b.b bVar, C77131e c77131e2) {
        float fM241981T = c77131e2.m241981T();
        int iM241926e = c77131e2.f313310P.f313269f.m241926e() + c77131e2.f313310P.m241927f();
        int iM241926e2 = c77131e2.f313312R.f313269f.m241926e() - c77131e2.f313312R.m241927f();
        if (iM241926e2 >= iM241926e) {
            int iM242053x = c77131e2.m242053x();
            if (c77131e2.m241989X() != 8) {
                int i15 = c77131e2.f313367x;
                if (i15 == 2) {
                    iM242053x = (int) (fM241981T * 0.5f * (c77131e instanceof C77132f ? c77131e.m242053x() : c77131e.m241965L().m242053x()));
                } else if (i15 == 0) {
                    iM242053x = iM241926e2 - iM241926e;
                }
                iM242053x = Math.max(c77131e2.f313289C, iM242053x);
                int i16 = c77131e2.f313291D;
                if (i16 > 0) {
                    iM242053x = Math.min(i16, iM242053x);
                }
            }
            int i17 = iM241926e + ((int) ((fM241981T * ((iM241926e2 - iM241926e) - iM242053x)) + 0.5f));
            c77131e2.m241964K0(i17, iM242053x + i17);
            m247075i(i14 + 1, c77131e2, bVar);
        }
    }

    /* renamed from: h */
    public static void m247074h(C77132f c77132f, C78682b.b bVar) {
        C77131e.b bVarM241943A = c77132f.m241943A();
        C77131e.b bVarM241985V = c77132f.m241985V();
        f322656b = 0;
        f322657c = 0;
        c77132f.m242054x0();
        ArrayList<C77131e> arrayListM242189t1 = c77132f.m242189t1();
        int size = arrayListM242189t1.size();
        for (int i14 = 0; i14 < size; i14++) {
            arrayListM242189t1.get(i14).m242054x0();
        }
        boolean zM242078S1 = c77132f.m242078S1();
        if (bVarM241943A == C77131e.b.FIXED) {
            c77132f.m241958H0(0, c77132f.m241991Y());
        } else {
            c77132f.m241960I0(0);
        }
        boolean z14 = false;
        boolean z15 = false;
        for (int i15 = 0; i15 < size; i15++) {
            C77131e c77131e = arrayListM242189t1.get(i15);
            if (c77131e instanceof C77134h) {
                C77134h c77134h = (C77134h) c77131e;
                if (c77134h.m242154u1() == 1) {
                    if (c77134h.m242155v1() != -1) {
                        c77134h.m242158y1(c77134h.m242155v1());
                    } else if (c77134h.m242156w1() != -1 && c77132f.mo241910p0()) {
                        c77134h.m242158y1(c77132f.m241991Y() - c77134h.m242156w1());
                    } else if (c77132f.mo241910p0()) {
                        c77134h.m242158y1((int) ((c77134h.m242157x1() * c77132f.m241991Y()) + 0.5f));
                    }
                    z14 = true;
                }
            } else if ((c77131e instanceof C77127a) && ((C77127a) c77131e).m241916z1() == 0) {
                z15 = true;
            }
        }
        if (z14) {
            for (int i16 = 0; i16 < size; i16++) {
                C77131e c77131e2 = arrayListM242189t1.get(i16);
                if (c77131e2 instanceof C77134h) {
                    C77134h c77134h2 = (C77134h) c77131e2;
                    if (c77134h2.m242154u1() == 1) {
                        m247068b(0, c77134h2, bVar, zM242078S1);
                    }
                }
            }
        }
        m247068b(0, c77132f, bVar, zM242078S1);
        if (z15) {
            for (int i17 = 0; i17 < size; i17++) {
                C77131e c77131e3 = arrayListM242189t1.get(i17);
                if (c77131e3 instanceof C77127a) {
                    C77127a c77127a = (C77127a) c77131e3;
                    if (c77127a.m241916z1() == 0) {
                        m247069c(0, c77127a, bVar, 0, zM242078S1);
                    }
                }
            }
        }
        if (bVarM241985V == C77131e.b.FIXED) {
            c77132f.m241964K0(0, c77132f.m242053x());
        } else {
            c77132f.m241962J0(0);
        }
        boolean z16 = false;
        boolean z17 = false;
        for (int i18 = 0; i18 < size; i18++) {
            C77131e c77131e4 = arrayListM242189t1.get(i18);
            if (c77131e4 instanceof C77134h) {
                C77134h c77134h3 = (C77134h) c77131e4;
                if (c77134h3.m242154u1() == 0) {
                    if (c77134h3.m242155v1() != -1) {
                        c77134h3.m242158y1(c77134h3.m242155v1());
                    } else if (c77134h3.m242156w1() != -1 && c77132f.mo241911q0()) {
                        c77134h3.m242158y1(c77132f.m242053x() - c77134h3.m242156w1());
                    } else if (c77132f.mo241911q0()) {
                        c77134h3.m242158y1((int) ((c77134h3.m242157x1() * c77132f.m242053x()) + 0.5f));
                    }
                    z16 = true;
                }
            } else if ((c77131e4 instanceof C77127a) && ((C77127a) c77131e4).m241916z1() == 1) {
                z17 = true;
            }
        }
        if (z16) {
            for (int i19 = 0; i19 < size; i19++) {
                C77131e c77131e5 = arrayListM242189t1.get(i19);
                if (c77131e5 instanceof C77134h) {
                    C77134h c77134h4 = (C77134h) c77131e5;
                    if (c77134h4.m242154u1() == 0) {
                        m247075i(1, c77134h4, bVar);
                    }
                }
            }
        }
        m247075i(0, c77132f, bVar);
        if (z17) {
            for (int i24 = 0; i24 < size; i24++) {
                C77131e c77131e6 = arrayListM242189t1.get(i24);
                if (c77131e6 instanceof C77127a) {
                    C77127a c77127a2 = (C77127a) c77131e6;
                    if (c77127a2.m241916z1() == 1) {
                        m247069c(0, c77127a2, bVar, 1, zM242078S1);
                    }
                }
            }
        }
        for (int i25 = 0; i25 < size; i25++) {
            C77131e c77131e7 = arrayListM242189t1.get(i25);
            if (c77131e7.m242033o0() && m247067a(0, c77131e7)) {
                C77132f.m242059V1(0, c77131e7, bVar, f322655a, C78682b.a.f322609k);
                if (!(c77131e7 instanceof C77134h)) {
                    m247068b(0, c77131e7, bVar, zM242078S1);
                    m247075i(0, c77131e7, bVar);
                } else if (((C77134h) c77131e7).m242154u1() == 0) {
                    m247075i(0, c77131e7, bVar);
                } else {
                    m247068b(0, c77131e7, bVar, zM242078S1);
                }
            }
        }
    }

    /* renamed from: i */
    public static void m247075i(int i14, C77131e c77131e, C78682b.b bVar) {
        C77130d c77130d;
        C77130d c77130d2;
        C77130d c77130d3;
        C77130d c77130d4;
        if (c77131e.m242040r0()) {
            return;
        }
        boolean z14 = true;
        f322657c++;
        if (!(c77131e instanceof C77132f) && c77131e.m242033o0()) {
            int i15 = i14 + 1;
            if (m247067a(i15, c77131e)) {
                C77132f.m242059V1(i15, c77131e, bVar, new C78682b.a(), C78682b.a.f322609k);
            }
        }
        C77130d c77130dMo242032o = c77131e.mo242032o(C77130d.b.TOP);
        C77130d c77130dMo242032o2 = c77131e.mo242032o(C77130d.b.BOTTOM);
        int iM241926e = c77130dMo242032o.m241926e();
        int iM241926e2 = c77130dMo242032o2.m241926e();
        if (c77130dMo242032o.m241925d() != null && c77130dMo242032o.m241935n()) {
            Iterator<C77130d> it = c77130dMo242032o.m241925d().iterator();
            while (it.hasNext()) {
                C77130d next = it.next();
                C77131e c77131e2 = next.f313267d;
                int i16 = i14 + 1;
                boolean zM247067a = m247067a(i16, c77131e2);
                if (c77131e2.m242033o0() && zM247067a) {
                    C77132f.m242059V1(i16, c77131e2, bVar, new C78682b.a(), C78682b.a.f322609k);
                }
                boolean z15 = ((next == c77131e2.f313310P && (c77130d4 = c77131e2.f313312R.f313269f) != null && c77130d4.m241935n()) || (next == c77131e2.f313312R && (c77130d3 = c77131e2.f313310P.f313269f) != null && c77130d3.m241935n())) ? z14 : false;
                C77131e.b bVarM241985V = c77131e2.m241985V();
                boolean z16 = z14;
                C77131e.b bVar2 = C77131e.b.MATCH_CONSTRAINT;
                if (bVarM241985V != bVar2 || zM247067a) {
                    if (!c77131e2.m242033o0()) {
                        C77130d c77130d5 = c77131e2.f313310P;
                        if (next == c77130d5 && c77131e2.f313312R.f313269f == null) {
                            int iM241927f = c77130d5.m241927f() + iM241926e;
                            c77131e2.m241964K0(iM241927f, c77131e2.m242053x() + iM241927f);
                            m247075i(i16, c77131e2, bVar);
                        } else {
                            C77130d c77130d6 = c77131e2.f313312R;
                            if (next == c77130d6 && c77130d5.f313269f == null) {
                                int iM241927f2 = iM241926e - c77130d6.m241927f();
                                c77131e2.m241964K0(iM241927f2 - c77131e2.m242053x(), iM241927f2);
                                m247075i(i16, c77131e2, bVar);
                            } else if (z15 && !c77131e2.m242027m0()) {
                                m247072f(i16, bVar, c77131e2);
                            }
                        }
                    }
                } else if (c77131e2.m241985V() == bVar2 && c77131e2.f313291D >= 0 && c77131e2.f313289C >= 0 && ((c77131e2.m241989X() == 8 || (c77131e2.f313367x == 0 && c77131e2.m242049v() == 0.0f)) && !c77131e2.m242027m0() && !c77131e2.m242030n0() && z15 && !c77131e2.m242027m0())) {
                    m247073g(i16, c77131e, bVar, c77131e2);
                }
                z14 = z16;
            }
        }
        boolean z17 = z14;
        if (c77131e instanceof C77134h) {
            return;
        }
        if (c77130dMo242032o2.m241925d() != null && c77130dMo242032o2.m241935n()) {
            Iterator<C77130d> it4 = c77130dMo242032o2.m241925d().iterator();
            while (it4.hasNext()) {
                C77130d next2 = it4.next();
                C77131e c77131e3 = next2.f313267d;
                int i17 = i14 + 1;
                boolean zM247067a2 = m247067a(i17, c77131e3);
                if (c77131e3.m242033o0() && zM247067a2) {
                    C77132f.m242059V1(i17, c77131e3, bVar, new C78682b.a(), C78682b.a.f322609k);
                }
                boolean z18 = ((next2 == c77131e3.f313310P && (c77130d2 = c77131e3.f313312R.f313269f) != null && c77130d2.m241935n()) || (next2 == c77131e3.f313312R && (c77130d = c77131e3.f313310P.f313269f) != null && c77130d.m241935n())) ? z17 : false;
                C77131e.b bVarM241985V2 = c77131e3.m241985V();
                C77131e.b bVar3 = C77131e.b.MATCH_CONSTRAINT;
                if (bVarM241985V2 != bVar3 || zM247067a2) {
                    if (!c77131e3.m242033o0()) {
                        C77130d c77130d7 = c77131e3.f313310P;
                        if (next2 == c77130d7 && c77131e3.f313312R.f313269f == null) {
                            int iM241927f3 = c77130d7.m241927f() + iM241926e2;
                            c77131e3.m241964K0(iM241927f3, c77131e3.m242053x() + iM241927f3);
                            m247075i(i17, c77131e3, bVar);
                        } else {
                            C77130d c77130d8 = c77131e3.f313312R;
                            if (next2 == c77130d8 && c77130d7.f313269f == null) {
                                int iM241927f4 = iM241926e2 - c77130d8.m241927f();
                                c77131e3.m241964K0(iM241927f4 - c77131e3.m242053x(), iM241927f4);
                                m247075i(i17, c77131e3, bVar);
                            } else if (z18 && !c77131e3.m242027m0()) {
                                m247072f(i17, bVar, c77131e3);
                            }
                        }
                    }
                } else if (c77131e3.m241985V() == bVar3 && c77131e3.f313291D >= 0 && c77131e3.f313289C >= 0 && (c77131e3.m241989X() == 8 || (c77131e3.f313367x == 0 && c77131e3.m242049v() == 0.0f))) {
                    if (!c77131e3.m242027m0() && !c77131e3.m242030n0() && z18 && !c77131e3.m242027m0()) {
                        m247073g(i17, c77131e, bVar, c77131e3);
                    }
                }
            }
        }
        C77130d c77130dMo242032o3 = c77131e.mo242032o(C77130d.b.BASELINE);
        if (c77130dMo242032o3.m241925d() != null && c77130dMo242032o3.m241935n()) {
            int iM241926e3 = c77130dMo242032o3.m241926e();
            Iterator<C77130d> it5 = c77130dMo242032o3.m241925d().iterator();
            while (it5.hasNext()) {
                C77130d next3 = it5.next();
                C77131e c77131e4 = next3.f313267d;
                int i18 = i14 + 1;
                boolean zM247067a3 = m247067a(i18, c77131e4);
                if (c77131e4.m242033o0() && zM247067a3) {
                    C77132f.m242059V1(i18, c77131e4, bVar, new C78682b.a(), C78682b.a.f322609k);
                }
                if (c77131e4.m241985V() != C77131e.b.MATCH_CONSTRAINT || zM247067a3) {
                    if (!c77131e4.m242033o0() && next3 == c77131e4.f313313S) {
                        c77131e4.m241956G0(next3.m241927f() + iM241926e3);
                        m247075i(i18, c77131e4, bVar);
                    }
                }
            }
        }
        c77131e.m242046t0();
    }
}
