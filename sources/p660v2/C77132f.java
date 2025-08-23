package p660v2;

import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import p502p2.C59327d;
import p502p2.C59328e;
import p502p2.C59332i;
import p660v2.C77131e;
import p690w2.C78682b;
import p690w2.C78685e;

/* compiled from: ConstraintWidgetContainer.java */
/* renamed from: v2.f */
/* loaded from: classes.dex */
public class C77132f extends C77139m {

    /* renamed from: M0 */
    public C78682b f313380M0;

    /* renamed from: N0 */
    public C78685e f313381N0;

    /* renamed from: O0 */
    public int f313382O0;

    /* renamed from: P0 */
    public C78682b.b f313383P0;

    /* renamed from: Q0 */
    public boolean f313384Q0;

    /* renamed from: R0 */
    public C59327d f313385R0;

    /* renamed from: S0 */
    public int f313386S0;

    /* renamed from: T0 */
    public int f313387T0;

    /* renamed from: U0 */
    public int f313388U0;

    /* renamed from: V0 */
    public int f313389V0;

    /* renamed from: W0 */
    public int f313390W0;

    /* renamed from: X0 */
    public int f313391X0;

    /* renamed from: Y0 */
    public C77129c[] f313392Y0;

    /* renamed from: Z0 */
    public C77129c[] f313393Z0;

    /* renamed from: a1 */
    public boolean f313394a1;

    /* renamed from: b1 */
    public boolean f313395b1;

    /* renamed from: c1 */
    public boolean f313396c1;

    /* renamed from: d1 */
    public int f313397d1;

    /* renamed from: e1 */
    public int f313398e1;

    /* renamed from: f1 */
    public int f313399f1;

    /* renamed from: g1 */
    public boolean f313400g1;

    /* renamed from: h1 */
    public boolean f313401h1;

    /* renamed from: i1 */
    public boolean f313402i1;

    /* renamed from: j1 */
    public int f313403j1;

    /* renamed from: k1 */
    public WeakReference<C77130d> f313404k1;

    /* renamed from: l1 */
    public WeakReference<C77130d> f313405l1;

    /* renamed from: m1 */
    public WeakReference<C77130d> f313406m1;

    /* renamed from: n1 */
    public WeakReference<C77130d> f313407n1;

    /* renamed from: o1 */
    public HashSet<C77131e> f313408o1;

    /* renamed from: p1 */
    public C78682b.a f313409p1;

    public C77132f() {
        this.f313380M0 = new C78682b(this);
        this.f313381N0 = new C78685e(this);
        this.f313383P0 = null;
        this.f313384Q0 = false;
        this.f313385R0 = new C59327d();
        this.f313390W0 = 0;
        this.f313391X0 = 0;
        this.f313392Y0 = new C77129c[4];
        this.f313393Z0 = new C77129c[4];
        this.f313394a1 = false;
        this.f313395b1 = false;
        this.f313396c1 = false;
        this.f313397d1 = 0;
        this.f313398e1 = 0;
        this.f313399f1 = 257;
        this.f313400g1 = false;
        this.f313401h1 = false;
        this.f313402i1 = false;
        this.f313403j1 = 0;
        this.f313404k1 = null;
        this.f313405l1 = null;
        this.f313406m1 = null;
        this.f313407n1 = null;
        this.f313408o1 = new HashSet<>();
        this.f313409p1 = new C78682b.a();
    }

    /* renamed from: V1 */
    public static boolean m242059V1(int i14, C77131e c77131e, C78682b.b bVar, C78682b.a aVar, int i15) {
        int i16;
        int i17;
        if (bVar == null) {
            return false;
        }
        if (c77131e.m241989X() == 8 || (c77131e instanceof C77134h) || (c77131e instanceof C77127a)) {
            aVar.f322616e = 0;
            aVar.f322617f = 0;
            return false;
        }
        aVar.f322612a = c77131e.m241943A();
        aVar.f322613b = c77131e.m241985V();
        aVar.f322614c = c77131e.m241991Y();
        aVar.f322615d = c77131e.m242053x();
        aVar.f322620i = false;
        aVar.f322621j = i15;
        C77131e.b bVar2 = aVar.f322612a;
        C77131e.b bVar3 = C77131e.b.MATCH_CONSTRAINT;
        boolean z14 = bVar2 == bVar3;
        boolean z15 = aVar.f322613b == bVar3;
        boolean z16 = z14 && c77131e.f313328d0 > 0.0f;
        boolean z17 = z15 && c77131e.f313328d0 > 0.0f;
        if (z14 && c77131e.m241999c0(0) && c77131e.f313365w == 0 && !z16) {
            aVar.f322612a = C77131e.b.WRAP_CONTENT;
            if (z15 && c77131e.f313367x == 0) {
                aVar.f322612a = C77131e.b.FIXED;
            }
            z14 = false;
        }
        if (z15 && c77131e.m241999c0(1) && c77131e.f313367x == 0 && !z17) {
            aVar.f322613b = C77131e.b.WRAP_CONTENT;
            if (z14 && c77131e.f313365w == 0) {
                aVar.f322613b = C77131e.b.FIXED;
            }
            z15 = false;
        }
        if (c77131e.mo241910p0()) {
            aVar.f322612a = C77131e.b.FIXED;
            z14 = false;
        }
        if (c77131e.mo241911q0()) {
            aVar.f322613b = C77131e.b.FIXED;
            z15 = false;
        }
        if (z16) {
            if (c77131e.f313369y[0] == 4) {
                aVar.f322612a = C77131e.b.FIXED;
            } else if (!z15) {
                C77131e.b bVar4 = aVar.f322613b;
                C77131e.b bVar5 = C77131e.b.FIXED;
                if (bVar4 == bVar5) {
                    i17 = aVar.f322615d;
                } else {
                    aVar.f322612a = C77131e.b.WRAP_CONTENT;
                    bVar.mo15710b(c77131e, aVar);
                    i17 = aVar.f322617f;
                }
                aVar.f322612a = bVar5;
                aVar.f322614c = (int) (c77131e.m242049v() * i17);
            }
        }
        if (z17) {
            if (c77131e.f313369y[1] == 4) {
                aVar.f322613b = C77131e.b.FIXED;
            } else if (!z14) {
                C77131e.b bVar6 = aVar.f322612a;
                C77131e.b bVar7 = C77131e.b.FIXED;
                if (bVar6 == bVar7) {
                    i16 = aVar.f322614c;
                } else {
                    aVar.f322613b = C77131e.b.WRAP_CONTENT;
                    bVar.mo15710b(c77131e, aVar);
                    i16 = aVar.f322616e;
                }
                aVar.f322613b = bVar7;
                if (c77131e.m242051w() == -1) {
                    aVar.f322615d = (int) (i16 / c77131e.m242049v());
                } else {
                    aVar.f322615d = (int) (c77131e.m242049v() * i16);
                }
            }
        }
        bVar.mo15710b(c77131e, aVar);
        c77131e.m242028m1(aVar.f322616e);
        c77131e.m241970N0(aVar.f322617f);
        c77131e.m241968M0(aVar.f322619h);
        c77131e.m241948C0(aVar.f322618g);
        aVar.f322621j = C78682b.a.f322609k;
        return aVar.f322620i;
    }

    /* renamed from: A1 */
    public void m242060A1(C77130d c77130d) {
        WeakReference<C77130d> weakReference = this.f313407n1;
        if (weakReference == null || weakReference.get() == null || c77130d.m241926e() > this.f313407n1.get().m241926e()) {
            this.f313407n1 = new WeakReference<>(c77130d);
        }
    }

    /* renamed from: B1 */
    public void m242061B1(C77130d c77130d) {
        WeakReference<C77130d> weakReference = this.f313405l1;
        if (weakReference == null || weakReference.get() == null || c77130d.m241926e() > this.f313405l1.get().m241926e()) {
            this.f313405l1 = new WeakReference<>(c77130d);
        }
    }

    /* renamed from: C1 */
    public final void m242062C1(C77130d c77130d, C59332i c59332i) {
        this.f313385R0.m185612h(c59332i, this.f313385R0.m185621q(c77130d), 0, 5);
    }

    /* renamed from: D1 */
    public final void m242063D1(C77130d c77130d, C59332i c59332i) {
        this.f313385R0.m185612h(this.f313385R0.m185621q(c77130d), c59332i, 0, 5);
    }

    /* renamed from: E1 */
    public final void m242064E1(C77131e c77131e) {
        int i14 = this.f313391X0 + 1;
        C77129c[] c77129cArr = this.f313392Y0;
        if (i14 >= c77129cArr.length) {
            this.f313392Y0 = (C77129c[]) Arrays.copyOf(c77129cArr, c77129cArr.length * 2);
        }
        this.f313392Y0[this.f313391X0] = new C77129c(c77131e, 1, m242078S1());
        this.f313391X0++;
    }

    /* renamed from: F1 */
    public void m242065F1(C77130d c77130d) {
        WeakReference<C77130d> weakReference = this.f313406m1;
        if (weakReference == null || weakReference.get() == null || c77130d.m241926e() > this.f313406m1.get().m241926e()) {
            this.f313406m1 = new WeakReference<>(c77130d);
        }
    }

    /* renamed from: G1 */
    public void m242066G1(C77130d c77130d) {
        WeakReference<C77130d> weakReference = this.f313404k1;
        if (weakReference == null || weakReference.get() == null || c77130d.m241926e() > this.f313404k1.get().m241926e()) {
            this.f313404k1 = new WeakReference<>(c77130d);
        }
    }

    /* renamed from: H1 */
    public boolean m242067H1(boolean z14) {
        return this.f313381N0.m247055f(z14);
    }

    /* renamed from: I1 */
    public boolean m242068I1(boolean z14) {
        return this.f313381N0.m247056g(z14);
    }

    /* renamed from: J1 */
    public boolean m242069J1(boolean z14, int i14) {
        return this.f313381N0.m247057h(z14, i14);
    }

    /* renamed from: K1 */
    public void m242070K1(C59328e c59328e) {
        this.f313385R0.m185625v(c59328e);
    }

    /* renamed from: L1 */
    public C78682b.b m242071L1() {
        return this.f313383P0;
    }

    /* renamed from: M1 */
    public int m242072M1() {
        return this.f313399f1;
    }

    /* renamed from: N1 */
    public C59327d m242073N1() {
        return this.f313385R0;
    }

    /* renamed from: O1 */
    public boolean m242074O1() {
        return false;
    }

    @Override // p660v2.C77131e
    /* renamed from: P */
    public void mo241973P(StringBuilder sb4) {
        sb4.append(this.f313349o + ":{\n");
        sb4.append("  actualWidth:" + this.f313324b0);
        sb4.append("\n");
        sb4.append("  actualHeight:" + this.f313326c0);
        sb4.append("\n");
        Iterator<C77131e> it = m242189t1().iterator();
        while (it.hasNext()) {
            it.next().mo241973P(sb4);
            sb4.append(",\n");
        }
        sb4.append("}");
    }

    /* renamed from: P1 */
    public void m242075P1() {
        this.f313381N0.m247059j();
    }

    /* renamed from: Q1 */
    public void m242076Q1() {
        this.f313381N0.m247060k();
    }

    /* renamed from: R1 */
    public boolean m242077R1() {
        return this.f313402i1;
    }

    /* renamed from: S1 */
    public boolean m242078S1() {
        return this.f313384Q0;
    }

    /* renamed from: T1 */
    public boolean m242079T1() {
        return this.f313401h1;
    }

    /* renamed from: U1 */
    public long m242080U1(int i14, int i15, int i16, int i17, int i18, int i19, int i24, int i25, int i26) {
        this.f313386S0 = i25;
        this.f313387T0 = i26;
        return this.f313380M0.m247039d(this, i14, i25, i26, i15, i16, i17, i18, i19, i24);
    }

    /* renamed from: W1 */
    public boolean m242081W1(int i14) {
        return (this.f313399f1 & i14) == i14;
    }

    /* renamed from: X1 */
    public final void m242082X1() {
        this.f313390W0 = 0;
        this.f313391X0 = 0;
    }

    /* renamed from: Y1 */
    public void m242083Y1(C78682b.b bVar) {
        this.f313383P0 = bVar;
        this.f313381N0.m247063n(bVar);
    }

    /* renamed from: Z1 */
    public void m242084Z1(int i14) {
        this.f313399f1 = i14;
        C59327d.f235736r = m242081W1(512);
    }

    /* renamed from: a2 */
    public void m242085a2(int i14) {
        this.f313382O0 = i14;
    }

    /* renamed from: b2 */
    public void m242086b2(boolean z14) {
        this.f313384Q0 = z14;
    }

    /* renamed from: c2 */
    public boolean m242087c2(C59327d c59327d, boolean[] zArr) {
        zArr[2] = false;
        boolean zM242081W1 = m242081W1(64);
        mo242044s1(c59327d, zM242081W1);
        int size = this.f313478L0.size();
        boolean z14 = false;
        for (int i14 = 0; i14 < size; i14++) {
            C77131e c77131e = this.f313478L0.get(i14);
            c77131e.mo242044s1(c59327d, zM242081W1);
            if (c77131e.m242005e0()) {
                z14 = true;
            }
        }
        return z14;
    }

    /* renamed from: d2 */
    public void m242088d2() {
        this.f313380M0.m247040e(this);
    }

    @Override // p660v2.C77131e
    /* renamed from: r1 */
    public void mo242041r1(boolean z14, boolean z15) {
        super.mo242041r1(z14, z15);
        int size = this.f313478L0.size();
        for (int i14 = 0; i14 < size; i14++) {
            this.f313478L0.get(i14).mo242041r1(z14, z15);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x023c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0329 A[PHI: r13 r19
  0x0329: PHI (r13v9 boolean) = (r13v8 boolean), (r13v11 boolean), (r13v11 boolean), (r13v11 boolean) binds: [B:150:0x02e5, B:159:0x030e, B:160:0x0310, B:162:0x0316] A[DONT_GENERATE, DONT_INLINE]
  0x0329: PHI (r19v4 boolean) = (r19v3 boolean), (r19v6 boolean), (r19v6 boolean), (r19v6 boolean) binds: [B:150:0x02e5, B:159:0x030e, B:160:0x0310, B:162:0x0316] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0330  */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v10 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [boolean] */
    @Override // p660v2.C77139m
    /* renamed from: u1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo242089u1() {
        /*
            Method dump skipped, instructions count: 850
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p660v2.C77132f.mo242089u1():void");
    }

    @Override // p660v2.C77139m, p660v2.C77131e
    /* renamed from: v0 */
    public void mo242050v0() {
        this.f313385R0.m185604E();
        this.f313386S0 = 0;
        this.f313388U0 = 0;
        this.f313387T0 = 0;
        this.f313389V0 = 0;
        this.f313400g1 = false;
        super.mo242050v0();
    }

    /* renamed from: x1 */
    public void m242090x1(C77131e c77131e, int i14) {
        if (i14 == 0) {
            m242092z1(c77131e);
        } else if (i14 == 1) {
            m242064E1(c77131e);
        }
    }

    /* renamed from: y1 */
    public boolean m242091y1(C59327d c59327d) {
        C77132f c77132f;
        C59327d c59327d2;
        boolean zM242081W1 = m242081W1(64);
        mo241908g(c59327d, zM242081W1);
        int size = this.f313478L0.size();
        boolean z14 = false;
        for (int i14 = 0; i14 < size; i14++) {
            C77131e c77131e = this.f313478L0.get(i14);
            c77131e.m241984U0(0, false);
            c77131e.m241984U0(1, false);
            if (c77131e instanceof C77127a) {
                z14 = true;
            }
        }
        if (z14) {
            for (int i15 = 0; i15 < size; i15++) {
                C77131e c77131e2 = this.f313478L0.get(i15);
                if (c77131e2 instanceof C77127a) {
                    ((C77127a) c77131e2).m241904A1();
                }
            }
        }
        this.f313408o1.clear();
        for (int i16 = 0; i16 < size; i16++) {
            C77131e c77131e3 = this.f313478L0.get(i16);
            if (c77131e3.m242007f()) {
                if (c77131e3 instanceof C77138l) {
                    this.f313408o1.add(c77131e3);
                } else {
                    c77131e3.mo241908g(c59327d, zM242081W1);
                }
            }
        }
        while (this.f313408o1.size() > 0) {
            int size2 = this.f313408o1.size();
            Iterator<C77131e> it = this.f313408o1.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C77138l c77138l = (C77138l) it.next();
                if (c77138l.m242185x1(this.f313408o1)) {
                    c77138l.mo241908g(c59327d, zM242081W1);
                    this.f313408o1.remove(c77138l);
                    break;
                }
            }
            if (size2 == this.f313408o1.size()) {
                Iterator<C77131e> it4 = this.f313408o1.iterator();
                while (it4.hasNext()) {
                    it4.next().mo241908g(c59327d, zM242081W1);
                }
                this.f313408o1.clear();
            }
        }
        if (C59327d.f235736r) {
            HashSet<C77131e> hashSet = new HashSet<>();
            for (int i17 = 0; i17 < size; i17++) {
                C77131e c77131e4 = this.f313478L0.get(i17);
                if (!c77131e4.m242007f()) {
                    hashSet.add(c77131e4);
                }
            }
            c77132f = this;
            c59327d2 = c59327d;
            c77132f.m242004e(this, c59327d2, hashSet, m241943A() == C77131e.b.WRAP_CONTENT ? 0 : 1, false);
            Iterator<C77131e> it5 = hashSet.iterator();
            while (it5.hasNext()) {
                C77131e next = it5.next();
                C77137k.m242165a(c77132f, c59327d2, next);
                next.mo241908g(c59327d2, zM242081W1);
            }
        } else {
            c77132f = this;
            c59327d2 = c59327d;
            for (int i18 = 0; i18 < size; i18++) {
                C77131e c77131e5 = c77132f.f313478L0.get(i18);
                if (c77131e5 instanceof C77132f) {
                    C77131e.b[] bVarArr = c77131e5.f313320Z;
                    C77131e.b bVar = bVarArr[0];
                    C77131e.b bVar2 = bVarArr[1];
                    C77131e.b bVar3 = C77131e.b.WRAP_CONTENT;
                    if (bVar == bVar3) {
                        c77131e5.m241978R0(C77131e.b.FIXED);
                    }
                    if (bVar2 == bVar3) {
                        c77131e5.m242016i1(C77131e.b.FIXED);
                    }
                    c77131e5.mo241908g(c59327d2, zM242081W1);
                    if (bVar == bVar3) {
                        c77131e5.m241978R0(bVar);
                    }
                    if (bVar2 == bVar3) {
                        c77131e5.m242016i1(bVar2);
                    }
                } else {
                    C77137k.m242165a(c77132f, c59327d2, c77131e5);
                    if (!c77131e5.m242007f()) {
                        c77131e5.mo241908g(c59327d2, zM242081W1);
                    }
                }
            }
        }
        if (c77132f.f313390W0 > 0) {
            C77128b.m241918b(c77132f, c59327d2, null, 0);
        }
        if (c77132f.f313391X0 > 0) {
            C77128b.m241918b(c77132f, c59327d2, null, 1);
        }
        return true;
    }

    /* renamed from: z1 */
    public final void m242092z1(C77131e c77131e) {
        int i14 = this.f313390W0 + 1;
        C77129c[] c77129cArr = this.f313393Z0;
        if (i14 >= c77129cArr.length) {
            this.f313393Z0 = (C77129c[]) Arrays.copyOf(c77129cArr, c77129cArr.length * 2);
        }
        this.f313393Z0[this.f313390W0] = new C77129c(c77131e, 0, m242078S1());
        this.f313390W0++;
    }

    public C77132f(int i14, int i15) {
        super(i14, i15);
        this.f313380M0 = new C78682b(this);
        this.f313381N0 = new C78685e(this);
        this.f313383P0 = null;
        this.f313384Q0 = false;
        this.f313385R0 = new C59327d();
        this.f313390W0 = 0;
        this.f313391X0 = 0;
        this.f313392Y0 = new C77129c[4];
        this.f313393Z0 = new C77129c[4];
        this.f313394a1 = false;
        this.f313395b1 = false;
        this.f313396c1 = false;
        this.f313397d1 = 0;
        this.f313398e1 = 0;
        this.f313399f1 = 257;
        this.f313400g1 = false;
        this.f313401h1 = false;
        this.f313402i1 = false;
        this.f313403j1 = 0;
        this.f313404k1 = null;
        this.f313405l1 = null;
        this.f313406m1 = null;
        this.f313407n1 = null;
        this.f313408o1 = new HashSet<>();
        this.f313409p1 = new C78682b.a();
    }
}
