package p690w2;

import java.util.ArrayList;
import p502p2.C59327d;
import p660v2.C77130d;
import p660v2.C77131e;
import p660v2.C77132f;
import p660v2.C77134h;
import p660v2.C77137k;
import p660v2.C77138l;
import p660v2.InterfaceC77135i;

/* compiled from: BasicMeasure.java */
/* renamed from: w2.b */
/* loaded from: classes.dex */
public class C78682b {

    /* renamed from: a */
    public final ArrayList<C77131e> f322606a = new ArrayList<>();

    /* renamed from: b */
    public a f322607b = new a();

    /* renamed from: c */
    public C77132f f322608c;

    /* compiled from: BasicMeasure.java */
    /* renamed from: w2.b$a */
    public static class a {

        /* renamed from: k */
        public static int f322609k = 0;

        /* renamed from: l */
        public static int f322610l = 1;

        /* renamed from: m */
        public static int f322611m = 2;

        /* renamed from: a */
        public C77131e.b f322612a;

        /* renamed from: b */
        public C77131e.b f322613b;

        /* renamed from: c */
        public int f322614c;

        /* renamed from: d */
        public int f322615d;

        /* renamed from: e */
        public int f322616e;

        /* renamed from: f */
        public int f322617f;

        /* renamed from: g */
        public int f322618g;

        /* renamed from: h */
        public boolean f322619h;

        /* renamed from: i */
        public boolean f322620i;

        /* renamed from: j */
        public int f322621j;
    }

    /* compiled from: BasicMeasure.java */
    /* renamed from: w2.b$b */
    public interface b {
        /* renamed from: a */
        void mo15709a();

        /* renamed from: b */
        void mo15710b(C77131e c77131e, a aVar);
    }

    public C78682b(C77132f c77132f) {
        this.f322608c = c77132f;
    }

    /* renamed from: a */
    public final boolean m247036a(b bVar, C77131e c77131e, int i14) {
        this.f322607b.f322612a = c77131e.m241943A();
        this.f322607b.f322613b = c77131e.m241985V();
        this.f322607b.f322614c = c77131e.m241991Y();
        this.f322607b.f322615d = c77131e.m242053x();
        a aVar = this.f322607b;
        aVar.f322620i = false;
        aVar.f322621j = i14;
        C77131e.b bVar2 = aVar.f322612a;
        C77131e.b bVar3 = C77131e.b.MATCH_CONSTRAINT;
        boolean z14 = bVar2 == bVar3;
        boolean z15 = aVar.f322613b == bVar3;
        boolean z16 = z14 && c77131e.f313328d0 > 0.0f;
        boolean z17 = z15 && c77131e.f313328d0 > 0.0f;
        if (z16 && c77131e.f313369y[0] == 4) {
            aVar.f322612a = C77131e.b.FIXED;
        }
        if (z17 && c77131e.f313369y[1] == 4) {
            aVar.f322613b = C77131e.b.FIXED;
        }
        bVar.mo15710b(c77131e, aVar);
        c77131e.m242028m1(this.f322607b.f322616e);
        c77131e.m241970N0(this.f322607b.f322617f);
        c77131e.m241968M0(this.f322607b.f322619h);
        c77131e.m241948C0(this.f322607b.f322618g);
        a aVar2 = this.f322607b;
        aVar2.f322621j = a.f322609k;
        return aVar2.f322620i;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0097 A[PHI: r10
  0x0097: PHI (r10v2 boolean) = (r10v1 boolean), (r10v1 boolean), (r10v1 boolean), (r10v4 boolean), (r10v4 boolean) binds: [B:32:0x0061, B:34:0x0067, B:36:0x006b, B:54:0x0094, B:52:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00a0 A[SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m247037b(p660v2.C77132f r13) {
        /*
            r12 = this;
            java.util.ArrayList<v2.e> r0 = r13.f313478L0
            int r0 = r0.size()
            r1 = 64
            boolean r1 = r13.m242081W1(r1)
            w2.b$b r2 = r13.m242071L1()
            r3 = 0
            r4 = r3
        L12:
            if (r4 >= r0) goto La4
            java.util.ArrayList<v2.e> r5 = r13.f313478L0
            java.lang.Object r5 = r5.get(r4)
            v2.e r5 = (p660v2.C77131e) r5
            boolean r6 = r5 instanceof p660v2.C77134h
            if (r6 == 0) goto L22
            goto La0
        L22:
            boolean r6 = r5 instanceof p660v2.C77127a
            if (r6 == 0) goto L28
            goto La0
        L28:
            boolean r6 = r5.m242030n0()
            if (r6 == 0) goto L30
            goto La0
        L30:
            if (r1 == 0) goto L47
            w2.l r6 = r5.f313329e
            if (r6 == 0) goto L47
            w2.n r7 = r5.f313331f
            if (r7 == 0) goto L47
            w2.g r6 = r6.f322690e
            boolean r6 = r6.f322642j
            if (r6 == 0) goto L47
            w2.g r6 = r7.f322690e
            boolean r6 = r6.f322642j
            if (r6 == 0) goto L47
            goto La0
        L47:
            v2.e$b r6 = r5.m242047u(r3)
            r7 = 1
            v2.e$b r8 = r5.m242047u(r7)
            v2.e$b r9 = p660v2.C77131e.b.MATCH_CONSTRAINT
            if (r6 != r9) goto L60
            int r10 = r5.f313365w
            if (r10 == r7) goto L60
            if (r8 != r9) goto L60
            int r10 = r5.f313367x
            if (r10 == r7) goto L60
            r10 = r7
            goto L61
        L60:
            r10 = r3
        L61:
            if (r10 != 0) goto L97
            boolean r11 = r13.m242081W1(r7)
            if (r11 == 0) goto L97
            boolean r11 = r5 instanceof p660v2.C77138l
            if (r11 != 0) goto L97
            if (r6 != r9) goto L7c
            int r11 = r5.f313365w
            if (r11 != 0) goto L7c
            if (r8 == r9) goto L7c
            boolean r11 = r5.m242021k0()
            if (r11 != 0) goto L7c
            r10 = r7
        L7c:
            if (r8 != r9) goto L8b
            int r11 = r5.f313367x
            if (r11 != 0) goto L8b
            if (r6 == r9) goto L8b
            boolean r11 = r5.m242021k0()
            if (r11 != 0) goto L8b
            r10 = r7
        L8b:
            if (r6 == r9) goto L8f
            if (r8 != r9) goto L97
        L8f:
            float r6 = r5.f313328d0
            r8 = 0
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 <= 0) goto L97
            goto L98
        L97:
            r7 = r10
        L98:
            if (r7 == 0) goto L9b
            goto La0
        L9b:
            int r6 = p690w2.C78682b.a.f322609k
            r12.m247036a(r2, r5, r6)
        La0:
            int r4 = r4 + 1
            goto L12
        La4:
            r2.mo15709a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p690w2.C78682b.m247037b(v2.f):void");
    }

    /* renamed from: c */
    public final void m247038c(C77132f c77132f, String str, int i14, int i15, int i16) {
        int iM241961J = c77132f.m241961J();
        int iM241959I = c77132f.m241959I();
        c77132f.m242000c1(0);
        c77132f.m241998b1(0);
        c77132f.m242028m1(i15);
        c77132f.m241970N0(i16);
        c77132f.m242000c1(iM241961J);
        c77132f.m241998b1(iM241959I);
        this.f322608c.m242085a2(i14);
        this.f322608c.mo242089u1();
    }

    /* renamed from: d */
    public long m247039d(C77132f c77132f, int i14, int i15, int i16, int i17, int i18, int i19, int i24, int i25, int i26) {
        boolean zM242069J1;
        int i27;
        int i28;
        int i29;
        C77132f c77132f2;
        long j14;
        int i34;
        int i35;
        boolean z14;
        C78682b c78682b = this;
        b bVarM242071L1 = c77132f.m242071L1();
        int size = c77132f.f313478L0.size();
        int iM241991Y = c77132f.m241991Y();
        int iM242053x = c77132f.m242053x();
        boolean zM242166b = C77137k.m242166b(i14, 128);
        boolean z15 = zM242166b || C77137k.m242166b(i14, 64);
        if (z15) {
            for (int i36 = 0; i36 < size; i36++) {
                C77131e c77131e = c77132f.f313478L0.get(i36);
                C77131e.b bVarM241943A = c77131e.m241943A();
                C77131e.b bVar = C77131e.b.MATCH_CONSTRAINT;
                boolean z16 = (bVarM241943A == bVar) && (c77131e.m241985V() == bVar) && c77131e.m242049v() > 0.0f;
                if ((c77131e.m242021k0() && z16) || ((c77131e.m242027m0() && z16) || (c77131e instanceof C77138l) || c77131e.m242021k0() || c77131e.m242027m0())) {
                    z15 = false;
                    break;
                }
            }
        }
        if (z15) {
            boolean z17 = C59327d.f235736r;
        }
        boolean z18 = z15 & ((i17 == 1073741824 && i19 == 1073741824) || zM242166b);
        int i37 = 2;
        if (z18) {
            int iMin = Math.min(c77132f.m241957H(), i18);
            int iMin2 = Math.min(c77132f.m241955G(), i24);
            if (i17 == 1073741824 && c77132f.m241991Y() != iMin) {
                c77132f.m242028m1(iMin);
                c77132f.m242075P1();
            }
            if (i19 == 1073741824 && c77132f.m242053x() != iMin2) {
                c77132f.m241970N0(iMin2);
                c77132f.m242075P1();
            }
            if (i17 == 1073741824 && i19 == 1073741824) {
                zM242069J1 = c77132f.m242067H1(zM242166b);
                i27 = 2;
            } else {
                boolean zM242068I1 = c77132f.m242068I1(zM242166b);
                if (i17 == 1073741824) {
                    zM242068I1 &= c77132f.m242069J1(zM242166b, 0);
                    i27 = 1;
                } else {
                    i27 = 0;
                }
                if (i19 == 1073741824) {
                    zM242069J1 = c77132f.m242069J1(zM242166b, 1) & zM242068I1;
                    i27++;
                } else {
                    zM242069J1 = zM242068I1;
                }
            }
            if (zM242069J1) {
                c77132f.mo242041r1(i17 == 1073741824, i19 == 1073741824);
            }
        } else {
            zM242069J1 = false;
            i27 = 0;
        }
        long j15 = 0;
        if (zM242069J1 && i27 == 2) {
            return 0L;
        }
        int iM242072M1 = c77132f.m242072M1();
        if (size > 0) {
            m247037b(c77132f);
        }
        m247040e(c77132f);
        int size2 = c78682b.f322606a.size();
        if (size > 0) {
            c78682b.m247038c(c77132f, "First pass", 0, iM241991Y, iM242053x);
            i28 = iM241991Y;
            i29 = iM242053x;
        } else {
            i28 = iM241991Y;
            i29 = iM242053x;
        }
        if (size2 > 0) {
            C77131e.b bVarM241943A2 = c77132f.m241943A();
            C77131e.b bVar2 = C77131e.b.WRAP_CONTENT;
            boolean z19 = bVarM241943A2 == bVar2;
            boolean z24 = c77132f.m241985V() == bVar2;
            int iMax = Math.max(c77132f.m241991Y(), c78682b.f322608c.m241961J());
            int iMax2 = Math.max(c77132f.m242053x(), c78682b.f322608c.m241959I());
            int i38 = 0;
            boolean zM242173H1 = false;
            while (i38 < size2) {
                long j16 = j15;
                C77131e c77131e2 = c78682b.f322606a.get(i38);
                if (c77131e2 instanceof C77138l) {
                    int iM241991Y2 = c77131e2.m241991Y();
                    int iM242053x2 = c77131e2.m242053x();
                    boolean zM247036a = zM242173H1 | c78682b.m247036a(bVarM242071L1, c77131e2, a.f322610l);
                    i35 = i28;
                    int iM241991Y3 = c77131e2.m241991Y();
                    z14 = z18;
                    int iM242053x3 = c77131e2.m242053x();
                    if (iM241991Y3 != iM241991Y2) {
                        c77131e2.m242028m1(iM241991Y3);
                        if (z19 && c77131e2.m241969N() > iMax) {
                            iMax = Math.max(iMax, c77131e2.m241969N() + c77131e2.mo242032o(C77130d.b.RIGHT).m241927f());
                        }
                        zM247036a = true;
                    }
                    if (iM242053x3 != iM242053x2) {
                        c77131e2.m241970N0(iM242053x3);
                        if (z24 && c77131e2.m242039r() > iMax2) {
                            iMax2 = Math.max(iMax2, c77131e2.m242039r() + c77131e2.mo242032o(C77130d.b.BOTTOM).m241927f());
                        }
                        zM247036a = true;
                    }
                    zM242173H1 = zM247036a | ((C77138l) c77131e2).m242173H1();
                } else {
                    i35 = i28;
                    z14 = z18;
                }
                i38++;
                i28 = i35;
                j15 = j16;
                z18 = z14;
                i37 = 2;
            }
            int i39 = i28;
            boolean z25 = z18;
            j14 = j15;
            int i44 = i37;
            int i45 = 0;
            while (i45 < i44) {
                int i46 = 0;
                while (i46 < size2) {
                    C77131e c77131e3 = c78682b.f322606a.get(i46);
                    if (((c77131e3 instanceof InterfaceC77135i) && !(c77131e3 instanceof C77138l)) || (c77131e3 instanceof C77134h) || c77131e3.m241989X() == 8 || ((z25 && c77131e3.f313329e.f322690e.f322642j && c77131e3.f313331f.f322690e.f322642j) || (c77131e3 instanceof C77138l))) {
                        i34 = i45;
                    } else {
                        int iM241991Y4 = c77131e3.m241991Y();
                        int iM242053x4 = c77131e3.m242053x();
                        int iM242035p = c77131e3.m242035p();
                        int i47 = a.f322610l;
                        if (i45 == 1) {
                            i47 = a.f322611m;
                        }
                        boolean zM247036a2 = zM242173H1 | c78682b.m247036a(bVarM242071L1, c77131e3, i47);
                        int iM241991Y5 = c77131e3.m241991Y();
                        i34 = i45;
                        int iM242053x5 = c77131e3.m242053x();
                        if (iM241991Y5 != iM241991Y4) {
                            c77131e3.m242028m1(iM241991Y5);
                            if (z19 && c77131e3.m241969N() > iMax) {
                                iMax = Math.max(iMax, c77131e3.m241969N() + c77131e3.mo242032o(C77130d.b.RIGHT).m241927f());
                            }
                            zM247036a2 = true;
                        }
                        if (iM242053x5 != iM242053x4) {
                            c77131e3.m241970N0(iM242053x5);
                            if (z24 && c77131e3.m242039r() > iMax2) {
                                iMax2 = Math.max(iMax2, c77131e3.m242039r() + c77131e3.mo242032o(C77130d.b.BOTTOM).m241927f());
                            }
                            zM247036a2 = true;
                        }
                        zM242173H1 = (!c77131e3.m241997b0() || iM242035p == c77131e3.m242035p()) ? zM247036a2 : true;
                    }
                    i46++;
                    c78682b = this;
                    i45 = i34;
                }
                int i48 = i45;
                if (!zM242173H1) {
                    break;
                }
                i45 = i48 + 1;
                m247038c(c77132f, "intermediate pass", i45, i39, i29);
                i44 = 2;
                zM242173H1 = false;
                c78682b = this;
            }
            c77132f2 = c77132f;
        } else {
            c77132f2 = c77132f;
            j14 = 0;
        }
        c77132f2.m242084Z1(iM242072M1);
        return j14;
    }

    /* renamed from: e */
    public void m247040e(C77132f c77132f) {
        this.f322606a.clear();
        int size = c77132f.f313478L0.size();
        for (int i14 = 0; i14 < size; i14++) {
            C77131e c77131e = c77132f.f313478L0.get(i14);
            C77131e.b bVarM241943A = c77131e.m241943A();
            C77131e.b bVar = C77131e.b.MATCH_CONSTRAINT;
            if (bVarM241943A == bVar || c77131e.m241985V() == bVar) {
                this.f322606a.add(c77131e);
            }
        }
        c77132f.m242075P1();
    }
}
