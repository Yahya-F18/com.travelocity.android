package p690w2;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p660v2.C77131e;
import p660v2.C77132f;
import p660v2.C77134h;
import p660v2.C77136j;
import p690w2.C78682b;

/* compiled from: DependencyGraph.java */
/* renamed from: w2.e */
/* loaded from: classes.dex */
public class C78685e {

    /* renamed from: a */
    public C77132f f322624a;

    /* renamed from: d */
    public C77132f f322627d;

    /* renamed from: b */
    public boolean f322625b = true;

    /* renamed from: c */
    public boolean f322626c = true;

    /* renamed from: e */
    public ArrayList<AbstractC78696p> f322628e = new ArrayList<>();

    /* renamed from: f */
    public ArrayList<C78693m> f322629f = new ArrayList<>();

    /* renamed from: g */
    public C78682b.b f322630g = null;

    /* renamed from: h */
    public C78682b.a f322631h = new C78682b.a();

    /* renamed from: i */
    public ArrayList<C78693m> f322632i = new ArrayList<>();

    public C78685e(C77132f c77132f) {
        this.f322624a = c77132f;
        this.f322627d = c77132f;
    }

    /* renamed from: a */
    public final void m247050a(C78686f c78686f, int i14, int i15, C78686f c78686f2, ArrayList<C78693m> arrayList, C78693m c78693m) {
        C78685e c78685e;
        int i16;
        C78686f c78686f3;
        ArrayList<C78693m> arrayList2;
        AbstractC78696p abstractC78696p = c78686f.f322636d;
        if (abstractC78696p.f322688c == null) {
            C77132f c77132f = this.f322624a;
            if (abstractC78696p == c77132f.f313329e || abstractC78696p == c77132f.f313331f) {
                return;
            }
            if (c78693m == null) {
                c78693m = new C78693m(abstractC78696p, i15);
                arrayList.add(c78693m);
            }
            C78693m c78693m2 = c78693m;
            abstractC78696p.f322688c = c78693m2;
            c78693m2.m247084a(abstractC78696p);
            for (InterfaceC78684d interfaceC78684d : abstractC78696p.f322693h.f322643k) {
                if (interfaceC78684d instanceof C78686f) {
                    c78685e = this;
                    i16 = i14;
                    c78686f3 = c78686f2;
                    arrayList2 = arrayList;
                    c78685e.m247050a((C78686f) interfaceC78684d, i16, 0, c78686f3, arrayList2, c78693m2);
                } else {
                    c78685e = this;
                    i16 = i14;
                    c78686f3 = c78686f2;
                    arrayList2 = arrayList;
                }
                this = c78685e;
                i14 = i16;
                c78686f2 = c78686f3;
                arrayList = arrayList2;
            }
            C78685e c78685e2 = this;
            int i17 = i14;
            C78686f c78686f4 = c78686f2;
            ArrayList<C78693m> arrayList3 = arrayList;
            for (InterfaceC78684d interfaceC78684d2 : abstractC78696p.f322694i.f322643k) {
                if (interfaceC78684d2 instanceof C78686f) {
                    c78685e2.m247050a((C78686f) interfaceC78684d2, i17, 1, c78686f4, arrayList3, c78693m2);
                }
            }
            if (i17 == 1 && (abstractC78696p instanceof C78694n)) {
                for (InterfaceC78684d interfaceC78684d3 : ((C78694n) abstractC78696p).f322668k.f322643k) {
                    if (interfaceC78684d3 instanceof C78686f) {
                        c78685e2.m247050a((C78686f) interfaceC78684d3, i17, 2, c78686f4, arrayList3, c78693m2);
                    }
                }
            }
            for (C78686f c78686f5 : abstractC78696p.f322693h.f322644l) {
                if (c78686f5 == c78686f4) {
                    c78693m2.f322662b = true;
                }
                c78685e2.m247050a(c78686f5, i17, 0, c78686f4, arrayList3, c78693m2);
            }
            for (C78686f c78686f6 : abstractC78696p.f322694i.f322644l) {
                if (c78686f6 == c78686f4) {
                    c78693m2.f322662b = true;
                }
                c78685e2.m247050a(c78686f6, i17, 1, c78686f4, arrayList3, c78693m2);
            }
            if (i17 == 1 && (abstractC78696p instanceof C78694n)) {
                Iterator<C78686f> it = ((C78694n) abstractC78696p).f322668k.f322644l.iterator();
                while (it.hasNext()) {
                    c78685e2.m247050a(it.next(), i17, 2, c78686f4, arrayList3, c78693m2);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:169:0x0284 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0008 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m247051b(p660v2.C77132f r20) {
        /*
            Method dump skipped, instructions count: 833
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p690w2.C78685e.m247051b(v2.f):boolean");
    }

    /* renamed from: c */
    public void m247052c() {
        m247053d(this.f322628e);
        this.f322632i.clear();
        C78693m.f322660h = 0;
        m247058i(this.f322624a.f313329e, 0, this.f322632i);
        m247058i(this.f322624a.f313331f, 1, this.f322632i);
        this.f322625b = false;
    }

    /* renamed from: d */
    public void m247053d(ArrayList<AbstractC78696p> arrayList) {
        arrayList.clear();
        this.f322627d.f313329e.mo247044f();
        this.f322627d.f313331f.mo247044f();
        arrayList.add(this.f322627d.f313329e);
        arrayList.add(this.f322627d.f313331f);
        Iterator<C77131e> it = this.f322627d.f313478L0.iterator();
        HashSet hashSet = null;
        while (it.hasNext()) {
            C77131e next = it.next();
            if (next instanceof C77134h) {
                arrayList.add(new C78690j(next));
            } else {
                if (next.m242021k0()) {
                    if (next.f313325c == null) {
                        next.f313325c = new C78683c(next, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(next.f313325c);
                } else {
                    arrayList.add(next.f313329e);
                }
                if (next.m242027m0()) {
                    if (next.f313327d == null) {
                        next.f313327d = new C78683c(next, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(next.f313327d);
                } else {
                    arrayList.add(next.f313331f);
                }
                if (next instanceof C77136j) {
                    arrayList.add(new C78691k(next));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator<AbstractC78696p> it4 = arrayList.iterator();
        while (it4.hasNext()) {
            it4.next().mo247044f();
        }
        Iterator<AbstractC78696p> it5 = arrayList.iterator();
        while (it5.hasNext()) {
            AbstractC78696p next2 = it5.next();
            if (next2.f322687b != this.f322627d) {
                next2.mo247042d();
            }
        }
    }

    /* renamed from: e */
    public final int m247054e(C77132f c77132f, int i14) {
        int size = this.f322632i.size();
        long jMax = 0;
        for (int i15 = 0; i15 < size; i15++) {
            jMax = Math.max(jMax, this.f322632i.get(i15).m247085b(c77132f, i14));
        }
        return (int) jMax;
    }

    /* renamed from: f */
    public boolean m247055f(boolean z14) {
        boolean z15;
        boolean z16 = false;
        if (this.f322625b || this.f322626c) {
            Iterator<C77131e> it = this.f322624a.f313478L0.iterator();
            while (it.hasNext()) {
                C77131e next = it.next();
                next.m242029n();
                next.f313321a = false;
                next.f313329e.m247083r();
                next.f313331f.m247088q();
            }
            this.f322624a.m242029n();
            C77132f c77132f = this.f322624a;
            c77132f.f313321a = false;
            c77132f.f313329e.m247083r();
            this.f322624a.f313331f.m247088q();
            this.f322626c = false;
        }
        if (m247051b(this.f322627d)) {
            return false;
        }
        this.f322624a.m242034o1(0);
        this.f322624a.m242036p1(0);
        C77131e.b bVarM242047u = this.f322624a.m242047u(0);
        C77131e.b bVarM242047u2 = this.f322624a.m242047u(1);
        if (this.f322625b) {
            m247052c();
        }
        int iM241993Z = this.f322624a.m241993Z();
        int iM241995a0 = this.f322624a.m241995a0();
        this.f322624a.f313329e.f322693h.mo247066d(iM241993Z);
        this.f322624a.f313331f.f322693h.mo247066d(iM241995a0);
        m247062m();
        C77131e.b bVar = C77131e.b.WRAP_CONTENT;
        if (bVarM242047u == bVar || bVarM242047u2 == bVar) {
            if (z14) {
                Iterator<AbstractC78696p> it4 = this.f322628e.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        break;
                    }
                    if (!it4.next().mo247046m()) {
                        z14 = false;
                        break;
                    }
                }
            }
            if (z14 && bVarM242047u == C77131e.b.WRAP_CONTENT) {
                this.f322624a.m241978R0(C77131e.b.FIXED);
                C77132f c77132f2 = this.f322624a;
                c77132f2.m242028m1(m247054e(c77132f2, 0));
                C77132f c77132f3 = this.f322624a;
                c77132f3.f313329e.f322690e.mo247066d(c77132f3.m241991Y());
            }
            if (z14 && bVarM242047u2 == C77131e.b.WRAP_CONTENT) {
                this.f322624a.m242016i1(C77131e.b.FIXED);
                C77132f c77132f4 = this.f322624a;
                c77132f4.m241970N0(m247054e(c77132f4, 1));
                C77132f c77132f5 = this.f322624a;
                c77132f5.f313331f.f322690e.mo247066d(c77132f5.m242053x());
            }
        }
        C77132f c77132f6 = this.f322624a;
        C77131e.b bVar2 = c77132f6.f313320Z[0];
        C77131e.b bVar3 = C77131e.b.FIXED;
        if (bVar2 == bVar3 || bVar2 == C77131e.b.MATCH_PARENT) {
            int iM241991Y = c77132f6.m241991Y() + iM241993Z;
            this.f322624a.f313329e.f322694i.mo247066d(iM241991Y);
            this.f322624a.f313329e.f322690e.mo247066d(iM241991Y - iM241993Z);
            m247062m();
            C77132f c77132f7 = this.f322624a;
            C77131e.b bVar4 = c77132f7.f313320Z[1];
            if (bVar4 == bVar3 || bVar4 == C77131e.b.MATCH_PARENT) {
                int iM242053x = c77132f7.m242053x() + iM241995a0;
                this.f322624a.f313331f.f322694i.mo247066d(iM242053x);
                this.f322624a.f313331f.f322690e.mo247066d(iM242053x - iM241995a0);
            }
            m247062m();
            z15 = true;
        } else {
            z15 = false;
        }
        Iterator<AbstractC78696p> it5 = this.f322628e.iterator();
        while (it5.hasNext()) {
            AbstractC78696p next2 = it5.next();
            if (next2.f322687b != this.f322624a || next2.f322692g) {
                next2.mo247043e();
            }
        }
        Iterator<AbstractC78696p> it6 = this.f322628e.iterator();
        while (true) {
            if (!it6.hasNext()) {
                z16 = true;
                break;
            }
            AbstractC78696p next3 = it6.next();
            if (z15 || next3.f322687b != this.f322624a) {
                if (!next3.f322693h.f322642j || ((!next3.f322694i.f322642j && !(next3 instanceof C78690j)) || (!next3.f322690e.f322642j && !(next3 instanceof C78683c) && !(next3 instanceof C78690j)))) {
                    break;
                }
            }
        }
        this.f322624a.m241978R0(bVarM242047u);
        this.f322624a.m242016i1(bVarM242047u2);
        return z16;
    }

    /* renamed from: g */
    public boolean m247056g(boolean z14) {
        if (this.f322625b) {
            Iterator<C77131e> it = this.f322624a.f313478L0.iterator();
            while (it.hasNext()) {
                C77131e next = it.next();
                next.m242029n();
                next.f313321a = false;
                C78692l c78692l = next.f313329e;
                c78692l.f322690e.f322642j = false;
                c78692l.f322692g = false;
                c78692l.m247083r();
                C78694n c78694n = next.f313331f;
                c78694n.f322690e.f322642j = false;
                c78694n.f322692g = false;
                c78694n.m247088q();
            }
            this.f322624a.m242029n();
            C77132f c77132f = this.f322624a;
            c77132f.f313321a = false;
            C78692l c78692l2 = c77132f.f313329e;
            c78692l2.f322690e.f322642j = false;
            c78692l2.f322692g = false;
            c78692l2.m247083r();
            C78694n c78694n2 = this.f322624a.f313331f;
            c78694n2.f322690e.f322642j = false;
            c78694n2.f322692g = false;
            c78694n2.m247088q();
            m247052c();
        }
        if (m247051b(this.f322627d)) {
            return false;
        }
        this.f322624a.m242034o1(0);
        this.f322624a.m242036p1(0);
        this.f322624a.f313329e.f322693h.mo247066d(0);
        this.f322624a.f313331f.f322693h.mo247066d(0);
        return true;
    }

    /* renamed from: h */
    public boolean m247057h(boolean z14, int i14) {
        boolean z15;
        C77131e.b bVar;
        boolean z16 = false;
        C77131e.b bVarM242047u = this.f322624a.m242047u(0);
        C77131e.b bVarM242047u2 = this.f322624a.m242047u(1);
        int iM241993Z = this.f322624a.m241993Z();
        int iM241995a0 = this.f322624a.m241995a0();
        if (z14 && (bVarM242047u == (bVar = C77131e.b.WRAP_CONTENT) || bVarM242047u2 == bVar)) {
            Iterator<AbstractC78696p> it = this.f322628e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                AbstractC78696p next = it.next();
                if (next.f322691f == i14 && !next.mo247046m()) {
                    z14 = false;
                    break;
                }
            }
            if (i14 == 0) {
                if (z14 && bVarM242047u == C77131e.b.WRAP_CONTENT) {
                    this.f322624a.m241978R0(C77131e.b.FIXED);
                    C77132f c77132f = this.f322624a;
                    c77132f.m242028m1(m247054e(c77132f, 0));
                    C77132f c77132f2 = this.f322624a;
                    c77132f2.f313329e.f322690e.mo247066d(c77132f2.m241991Y());
                }
            } else if (z14 && bVarM242047u2 == C77131e.b.WRAP_CONTENT) {
                this.f322624a.m242016i1(C77131e.b.FIXED);
                C77132f c77132f3 = this.f322624a;
                c77132f3.m241970N0(m247054e(c77132f3, 1));
                C77132f c77132f4 = this.f322624a;
                c77132f4.f313331f.f322690e.mo247066d(c77132f4.m242053x());
            }
        }
        if (i14 == 0) {
            C77132f c77132f5 = this.f322624a;
            C77131e.b bVar2 = c77132f5.f313320Z[0];
            if (bVar2 == C77131e.b.FIXED || bVar2 == C77131e.b.MATCH_PARENT) {
                int iM241991Y = c77132f5.m241991Y() + iM241993Z;
                this.f322624a.f313329e.f322694i.mo247066d(iM241991Y);
                this.f322624a.f313329e.f322690e.mo247066d(iM241991Y - iM241993Z);
                z15 = true;
            }
            z15 = false;
        } else {
            C77132f c77132f6 = this.f322624a;
            C77131e.b bVar3 = c77132f6.f313320Z[1];
            if (bVar3 == C77131e.b.FIXED || bVar3 == C77131e.b.MATCH_PARENT) {
                int iM242053x = c77132f6.m242053x() + iM241995a0;
                this.f322624a.f313331f.f322694i.mo247066d(iM242053x);
                this.f322624a.f313331f.f322690e.mo247066d(iM242053x - iM241995a0);
                z15 = true;
            }
            z15 = false;
        }
        m247062m();
        Iterator<AbstractC78696p> it4 = this.f322628e.iterator();
        while (it4.hasNext()) {
            AbstractC78696p next2 = it4.next();
            if (next2.f322691f == i14 && (next2.f322687b != this.f322624a || next2.f322692g)) {
                next2.mo247043e();
            }
        }
        Iterator<AbstractC78696p> it5 = this.f322628e.iterator();
        while (true) {
            if (!it5.hasNext()) {
                z16 = true;
                break;
            }
            AbstractC78696p next3 = it5.next();
            if (next3.f322691f == i14 && (z15 || next3.f322687b != this.f322624a)) {
                if (!next3.f322693h.f322642j || !next3.f322694i.f322642j || (!(next3 instanceof C78683c) && !next3.f322690e.f322642j)) {
                    break;
                }
            }
        }
        this.f322624a.m241978R0(bVarM242047u);
        this.f322624a.m242016i1(bVarM242047u2);
        return z16;
    }

    /* renamed from: i */
    public final void m247058i(AbstractC78696p abstractC78696p, int i14, ArrayList<C78693m> arrayList) {
        for (InterfaceC78684d interfaceC78684d : abstractC78696p.f322693h.f322643k) {
            if (interfaceC78684d instanceof C78686f) {
                m247050a((C78686f) interfaceC78684d, i14, 0, abstractC78696p.f322694i, arrayList, null);
            } else if (interfaceC78684d instanceof AbstractC78696p) {
                m247050a(((AbstractC78696p) interfaceC78684d).f322693h, i14, 0, abstractC78696p.f322694i, arrayList, null);
            }
        }
        for (InterfaceC78684d interfaceC78684d2 : abstractC78696p.f322694i.f322643k) {
            if (interfaceC78684d2 instanceof C78686f) {
                m247050a((C78686f) interfaceC78684d2, i14, 1, abstractC78696p.f322693h, arrayList, null);
            } else if (interfaceC78684d2 instanceof AbstractC78696p) {
                m247050a(((AbstractC78696p) interfaceC78684d2).f322694i, i14, 1, abstractC78696p.f322693h, arrayList, null);
            }
        }
        int i15 = i14;
        if (i15 == 1) {
            for (InterfaceC78684d interfaceC78684d3 : ((C78694n) abstractC78696p).f322668k.f322643k) {
                if (interfaceC78684d3 instanceof C78686f) {
                    m247050a((C78686f) interfaceC78684d3, i15, 2, null, arrayList, null);
                }
                i15 = i14;
            }
        }
    }

    /* renamed from: j */
    public void m247059j() {
        this.f322625b = true;
    }

    /* renamed from: k */
    public void m247060k() {
        this.f322626c = true;
    }

    /* renamed from: l */
    public final void m247061l(C77131e c77131e, C77131e.b bVar, int i14, C77131e.b bVar2, int i15) {
        C78682b.a aVar = this.f322631h;
        aVar.f322612a = bVar;
        aVar.f322613b = bVar2;
        aVar.f322614c = i14;
        aVar.f322615d = i15;
        this.f322630g.mo15710b(c77131e, aVar);
        c77131e.m242028m1(this.f322631h.f322616e);
        c77131e.m241970N0(this.f322631h.f322617f);
        c77131e.m241968M0(this.f322631h.f322619h);
        c77131e.m241948C0(this.f322631h.f322618g);
    }

    /* renamed from: m */
    public void m247062m() {
        C78685e c78685e;
        C78687g c78687g;
        Iterator<C77131e> it = this.f322624a.f313478L0.iterator();
        while (it.hasNext()) {
            C77131e next = it.next();
            if (!next.f313321a) {
                C77131e.b[] bVarArr = next.f313320Z;
                boolean z14 = false;
                C77131e.b bVar = bVarArr[0];
                C77131e.b bVar2 = bVarArr[1];
                int i14 = next.f313365w;
                int i15 = next.f313367x;
                C77131e.b bVar3 = C77131e.b.WRAP_CONTENT;
                boolean z15 = bVar == bVar3 || (bVar == C77131e.b.MATCH_CONSTRAINT && i14 == 1);
                if (bVar2 == bVar3 || (bVar2 == C77131e.b.MATCH_CONSTRAINT && i15 == 1)) {
                    z14 = true;
                }
                C78687g c78687g2 = next.f313329e.f322690e;
                boolean z16 = c78687g2.f322642j;
                C78687g c78687g3 = next.f313331f.f322690e;
                boolean z17 = c78687g3.f322642j;
                if (z16 && z17) {
                    C77131e.b bVar4 = C77131e.b.FIXED;
                    c78685e = this;
                    c78685e.m247061l(next, bVar4, c78687g2.f322639g, bVar4, c78687g3.f322639g);
                    next.f313321a = true;
                } else if (z16 && z14) {
                    c78685e = this;
                    c78685e.m247061l(next, C77131e.b.FIXED, c78687g2.f322639g, bVar3, c78687g3.f322639g);
                    if (bVar2 == C77131e.b.MATCH_CONSTRAINT) {
                        next.f313331f.f322690e.f322654m = next.m242053x();
                    } else {
                        next.f313331f.f322690e.mo247066d(next.m242053x());
                        next.f313321a = true;
                    }
                } else {
                    c78685e = this;
                    if (z17 && z15) {
                        c78685e.m247061l(next, bVar3, c78687g2.f322639g, C77131e.b.FIXED, c78687g3.f322639g);
                        if (bVar == C77131e.b.MATCH_CONSTRAINT) {
                            next.f313329e.f322690e.f322654m = next.m241991Y();
                        } else {
                            next.f313329e.f322690e.mo247066d(next.m241991Y());
                            next.f313321a = true;
                        }
                    }
                }
                if (next.f313321a && (c78687g = next.f313331f.f322669l) != null) {
                    c78687g.mo247066d(next.m242035p());
                }
                this = c78685e;
            }
        }
    }

    /* renamed from: n */
    public void m247063n(C78682b.b bVar) {
        this.f322630g = bVar;
    }
}
