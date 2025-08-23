package p690w2;

import p660v2.C77130d;
import p660v2.C77131e;
import p660v2.InterfaceC77135i;
import p690w2.AbstractC78696p;
import p690w2.C78686f;

/* compiled from: HorizontalWidgetRun.java */
/* renamed from: w2.l */
/* loaded from: classes.dex */
public class C78692l extends AbstractC78696p {

    /* renamed from: k */
    public static int[] f322658k = new int[2];

    /* compiled from: HorizontalWidgetRun.java */
    /* renamed from: w2.l$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f322659a;

        static {
            int[] iArr = new int[AbstractC78696p.b.values().length];
            f322659a = iArr;
            try {
                iArr[AbstractC78696p.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f322659a[AbstractC78696p.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f322659a[AbstractC78696p.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C78692l(C77131e c77131e) {
        super(c77131e);
        this.f322693h.f322637e = C78686f.a.LEFT;
        this.f322694i.f322637e = C78686f.a.RIGHT;
        this.f322691f = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x02ca  */
    @Override // p690w2.AbstractC78696p, p690w2.InterfaceC78684d
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo247041a(p690w2.InterfaceC78684d r14) {
        /*
            Method dump skipped, instructions count: 1067
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p690w2.C78692l.mo247041a(w2.d):void");
    }

    @Override // p690w2.AbstractC78696p
    /* renamed from: d */
    public void mo247042d() {
        C77131e c77131eM241965L;
        C77131e c77131eM241965L2;
        C77131e c77131e = this.f322687b;
        if (c77131e.f313321a) {
            this.f322690e.mo247066d(c77131e.m241991Y());
        }
        if (this.f322690e.f322642j) {
            C77131e.b bVar = this.f322689d;
            C77131e.b bVar2 = C77131e.b.MATCH_PARENT;
            if (bVar == bVar2 && (c77131eM241965L = this.f322687b.m241965L()) != null && (c77131eM241965L.m241943A() == C77131e.b.FIXED || c77131eM241965L.m241943A() == bVar2)) {
                m247099b(this.f322693h, c77131eM241965L.f313329e.f322693h, this.f322687b.f313309O.m241927f());
                m247099b(this.f322694i, c77131eM241965L.f313329e.f322694i, -this.f322687b.f313311Q.m241927f());
                return;
            }
        } else {
            C77131e.b bVarM241943A = this.f322687b.m241943A();
            this.f322689d = bVarM241943A;
            if (bVarM241943A != C77131e.b.MATCH_CONSTRAINT) {
                C77131e.b bVar3 = C77131e.b.MATCH_PARENT;
                if (bVarM241943A == bVar3 && (c77131eM241965L2 = this.f322687b.m241965L()) != null && (c77131eM241965L2.m241943A() == C77131e.b.FIXED || c77131eM241965L2.m241943A() == bVar3)) {
                    int iM241991Y = (c77131eM241965L2.m241991Y() - this.f322687b.f313309O.m241927f()) - this.f322687b.f313311Q.m241927f();
                    m247099b(this.f322693h, c77131eM241965L2.f313329e.f322693h, this.f322687b.f313309O.m241927f());
                    m247099b(this.f322694i, c77131eM241965L2.f313329e.f322694i, -this.f322687b.f313311Q.m241927f());
                    this.f322690e.mo247066d(iM241991Y);
                    return;
                }
                if (this.f322689d == C77131e.b.FIXED) {
                    this.f322690e.mo247066d(this.f322687b.m241991Y());
                }
            }
        }
        C78687g c78687g = this.f322690e;
        if (c78687g.f322642j) {
            C77131e c77131e2 = this.f322687b;
            if (c77131e2.f313321a) {
                C77130d[] c77130dArr = c77131e2.f313317W;
                C77130d c77130d = c77130dArr[0];
                C77130d c77130d2 = c77130d.f313269f;
                if (c77130d2 != null && c77130dArr[1].f313269f != null) {
                    if (c77131e2.m242021k0()) {
                        this.f322693h.f322638f = this.f322687b.f313317W[0].m241927f();
                        this.f322694i.f322638f = -this.f322687b.f313317W[1].m241927f();
                        return;
                    }
                    C78686f c78686fM247102h = m247102h(this.f322687b.f313317W[0]);
                    if (c78686fM247102h != null) {
                        m247099b(this.f322693h, c78686fM247102h, this.f322687b.f313317W[0].m241927f());
                    }
                    C78686f c78686fM247102h2 = m247102h(this.f322687b.f313317W[1]);
                    if (c78686fM247102h2 != null) {
                        m247099b(this.f322694i, c78686fM247102h2, -this.f322687b.f313317W[1].m241927f());
                    }
                    this.f322693h.f322634b = true;
                    this.f322694i.f322634b = true;
                    return;
                }
                if (c77130d2 != null) {
                    C78686f c78686fM247102h3 = m247102h(c77130d);
                    if (c78686fM247102h3 != null) {
                        m247099b(this.f322693h, c78686fM247102h3, this.f322687b.f313317W[0].m241927f());
                        m247099b(this.f322694i, this.f322693h, this.f322690e.f322639g);
                        return;
                    }
                    return;
                }
                C77130d c77130d3 = c77130dArr[1];
                if (c77130d3.f313269f != null) {
                    C78686f c78686fM247102h4 = m247102h(c77130d3);
                    if (c78686fM247102h4 != null) {
                        m247099b(this.f322694i, c78686fM247102h4, -this.f322687b.f313317W[1].m241927f());
                        m247099b(this.f322693h, this.f322694i, -this.f322690e.f322639g);
                        return;
                    }
                    return;
                }
                if ((c77131e2 instanceof InterfaceC77135i) || c77131e2.m241965L() == null || this.f322687b.mo242032o(C77130d.b.CENTER).f313269f != null) {
                    return;
                }
                m247099b(this.f322693h, this.f322687b.m241965L().f313329e.f322693h, this.f322687b.m241993Z());
                m247099b(this.f322694i, this.f322693h, this.f322690e.f322639g);
                return;
            }
        }
        if (this.f322689d == C77131e.b.MATCH_CONSTRAINT) {
            C77131e c77131e3 = this.f322687b;
            int i14 = c77131e3.f313365w;
            if (i14 == 2) {
                C77131e c77131eM241965L3 = c77131e3.m241965L();
                if (c77131eM241965L3 != null) {
                    C78687g c78687g2 = c77131eM241965L3.f313331f.f322690e;
                    this.f322690e.f322644l.add(c78687g2);
                    c78687g2.f322643k.add(this.f322690e);
                    C78687g c78687g3 = this.f322690e;
                    c78687g3.f322634b = true;
                    c78687g3.f322643k.add(this.f322693h);
                    this.f322690e.f322643k.add(this.f322694i);
                }
            } else if (i14 == 3) {
                if (c77131e3.f313367x == 3) {
                    this.f322693h.f322633a = this;
                    this.f322694i.f322633a = this;
                    C78694n c78694n = c77131e3.f313331f;
                    c78694n.f322693h.f322633a = this;
                    c78694n.f322694i.f322633a = this;
                    c78687g.f322633a = this;
                    if (c77131e3.m242027m0()) {
                        this.f322690e.f322644l.add(this.f322687b.f313331f.f322690e);
                        this.f322687b.f313331f.f322690e.f322643k.add(this.f322690e);
                        C78694n c78694n2 = this.f322687b.f313331f;
                        c78694n2.f322690e.f322633a = this;
                        this.f322690e.f322644l.add(c78694n2.f322693h);
                        this.f322690e.f322644l.add(this.f322687b.f313331f.f322694i);
                        this.f322687b.f313331f.f322693h.f322643k.add(this.f322690e);
                        this.f322687b.f313331f.f322694i.f322643k.add(this.f322690e);
                    } else if (this.f322687b.m242021k0()) {
                        this.f322687b.f313331f.f322690e.f322644l.add(this.f322690e);
                        this.f322690e.f322643k.add(this.f322687b.f313331f.f322690e);
                    } else {
                        this.f322687b.f313331f.f322690e.f322644l.add(this.f322690e);
                    }
                } else {
                    C78687g c78687g4 = c77131e3.f313331f.f322690e;
                    c78687g.f322644l.add(c78687g4);
                    c78687g4.f322643k.add(this.f322690e);
                    this.f322687b.f313331f.f322693h.f322643k.add(this.f322690e);
                    this.f322687b.f313331f.f322694i.f322643k.add(this.f322690e);
                    C78687g c78687g5 = this.f322690e;
                    c78687g5.f322634b = true;
                    c78687g5.f322643k.add(this.f322693h);
                    this.f322690e.f322643k.add(this.f322694i);
                    this.f322693h.f322644l.add(this.f322690e);
                    this.f322694i.f322644l.add(this.f322690e);
                }
            }
        }
        C77131e c77131e4 = this.f322687b;
        C77130d[] c77130dArr2 = c77131e4.f313317W;
        C77130d c77130d4 = c77130dArr2[0];
        C77130d c77130d5 = c77130d4.f313269f;
        if (c77130d5 != null && c77130dArr2[1].f313269f != null) {
            if (c77131e4.m242021k0()) {
                this.f322693h.f322638f = this.f322687b.f313317W[0].m241927f();
                this.f322694i.f322638f = -this.f322687b.f313317W[1].m241927f();
                return;
            }
            C78686f c78686fM247102h5 = m247102h(this.f322687b.f313317W[0]);
            C78686f c78686fM247102h6 = m247102h(this.f322687b.f313317W[1]);
            if (c78686fM247102h5 != null) {
                c78686fM247102h5.m247064b(this);
            }
            if (c78686fM247102h6 != null) {
                c78686fM247102h6.m247064b(this);
            }
            this.f322695j = AbstractC78696p.b.CENTER;
            return;
        }
        if (c77130d5 != null) {
            C78686f c78686fM247102h7 = m247102h(c77130d4);
            if (c78686fM247102h7 != null) {
                m247099b(this.f322693h, c78686fM247102h7, this.f322687b.f313317W[0].m241927f());
                m247100c(this.f322694i, this.f322693h, 1, this.f322690e);
                return;
            }
            return;
        }
        C77130d c77130d6 = c77130dArr2[1];
        if (c77130d6.f313269f != null) {
            C78686f c78686fM247102h8 = m247102h(c77130d6);
            if (c78686fM247102h8 != null) {
                m247099b(this.f322694i, c78686fM247102h8, -this.f322687b.f313317W[1].m241927f());
                m247100c(this.f322693h, this.f322694i, -1, this.f322690e);
                return;
            }
            return;
        }
        if ((c77131e4 instanceof InterfaceC77135i) || c77131e4.m241965L() == null) {
            return;
        }
        m247099b(this.f322693h, this.f322687b.m241965L().f313329e.f322693h, this.f322687b.m241993Z());
        m247100c(this.f322694i, this.f322693h, 1, this.f322690e);
    }

    @Override // p690w2.AbstractC78696p
    /* renamed from: e */
    public void mo247043e() {
        C78686f c78686f = this.f322693h;
        if (c78686f.f322642j) {
            this.f322687b.m242034o1(c78686f.f322639g);
        }
    }

    @Override // p690w2.AbstractC78696p
    /* renamed from: f */
    public void mo247044f() {
        this.f322688c = null;
        this.f322693h.m247065c();
        this.f322694i.m247065c();
        this.f322690e.m247065c();
        this.f322692g = false;
    }

    @Override // p690w2.AbstractC78696p
    /* renamed from: m */
    public boolean mo247046m() {
        return this.f322689d != C77131e.b.MATCH_CONSTRAINT || this.f322687b.f313365w == 0;
    }

    /* renamed from: q */
    public final void m247082q(int[] iArr, int i14, int i15, int i16, int i17, float f14, int i18) {
        int i19 = i15 - i14;
        int i24 = i17 - i16;
        if (i18 != -1) {
            if (i18 == 0) {
                iArr[0] = (int) ((i24 * f14) + 0.5f);
                iArr[1] = i24;
                return;
            } else {
                if (i18 != 1) {
                    return;
                }
                iArr[0] = i19;
                iArr[1] = (int) ((i19 * f14) + 0.5f);
                return;
            }
        }
        int i25 = (int) ((i24 * f14) + 0.5f);
        int i26 = (int) ((i19 / f14) + 0.5f);
        if (i25 <= i19) {
            iArr[0] = i25;
            iArr[1] = i24;
        } else if (i26 <= i24) {
            iArr[0] = i19;
            iArr[1] = i26;
        }
    }

    /* renamed from: r */
    public void m247083r() {
        this.f322692g = false;
        this.f322693h.m247065c();
        this.f322693h.f322642j = false;
        this.f322694i.m247065c();
        this.f322694i.f322642j = false;
        this.f322690e.f322642j = false;
    }

    public String toString() {
        return "HorizontalRun " + this.f322687b.m242045t();
    }
}
