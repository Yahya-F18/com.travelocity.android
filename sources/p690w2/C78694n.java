package p690w2;

import p660v2.C77130d;
import p660v2.C77131e;
import p660v2.InterfaceC77135i;
import p690w2.AbstractC78696p;
import p690w2.C78686f;

/* compiled from: VerticalWidgetRun.java */
/* renamed from: w2.n */
/* loaded from: classes.dex */
public class C78694n extends AbstractC78696p {

    /* renamed from: k */
    public C78686f f322668k;

    /* renamed from: l */
    public C78687g f322669l;

    /* compiled from: VerticalWidgetRun.java */
    /* renamed from: w2.n$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f322670a;

        static {
            int[] iArr = new int[AbstractC78696p.b.values().length];
            f322670a = iArr;
            try {
                iArr[AbstractC78696p.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f322670a[AbstractC78696p.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f322670a[AbstractC78696p.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C78694n(C77131e c77131e) {
        super(c77131e);
        C78686f c78686f = new C78686f(this);
        this.f322668k = c78686f;
        this.f322669l = null;
        this.f322693h.f322637e = C78686f.a.TOP;
        this.f322694i.f322637e = C78686f.a.BOTTOM;
        c78686f.f322637e = C78686f.a.BASELINE;
        this.f322691f = 1;
    }

    @Override // p690w2.AbstractC78696p, p690w2.InterfaceC78684d
    /* renamed from: a */
    public void mo247041a(InterfaceC78684d interfaceC78684d) {
        float f14;
        float fM242049v;
        float fM242049v2;
        int i14;
        int i15 = a.f322670a[this.f322695j.ordinal()];
        if (i15 == 1) {
            m247108p(interfaceC78684d);
        } else if (i15 == 2) {
            m247107o(interfaceC78684d);
        } else if (i15 == 3) {
            C77131e c77131e = this.f322687b;
            m247106n(interfaceC78684d, c77131e.f313310P, c77131e.f313312R, 1);
            return;
        }
        C78687g c78687g = this.f322690e;
        if (c78687g.f322635c && !c78687g.f322642j && this.f322689d == C77131e.b.MATCH_CONSTRAINT) {
            C77131e c77131e2 = this.f322687b;
            int i16 = c77131e2.f313367x;
            if (i16 == 2) {
                C77131e c77131eM241965L = c77131e2.m241965L();
                if (c77131eM241965L != null) {
                    if (c77131eM241965L.f313331f.f322690e.f322642j) {
                        this.f322690e.mo247066d((int) ((r7.f322639g * this.f322687b.f313293E) + 0.5f));
                    }
                }
            } else if (i16 == 3 && c77131e2.f313329e.f322690e.f322642j) {
                int iM242051w = c77131e2.m242051w();
                if (iM242051w == -1) {
                    C77131e c77131e3 = this.f322687b;
                    f14 = c77131e3.f313329e.f322690e.f322639g;
                    fM242049v = c77131e3.m242049v();
                } else if (iM242051w == 0) {
                    fM242049v2 = r7.f313329e.f322690e.f322639g * this.f322687b.m242049v();
                    i14 = (int) (fM242049v2 + 0.5f);
                    this.f322690e.mo247066d(i14);
                } else if (iM242051w != 1) {
                    i14 = 0;
                    this.f322690e.mo247066d(i14);
                } else {
                    C77131e c77131e4 = this.f322687b;
                    f14 = c77131e4.f313329e.f322690e.f322639g;
                    fM242049v = c77131e4.m242049v();
                }
                fM242049v2 = f14 / fM242049v;
                i14 = (int) (fM242049v2 + 0.5f);
                this.f322690e.mo247066d(i14);
            }
        }
        C78686f c78686f = this.f322693h;
        if (c78686f.f322635c) {
            C78686f c78686f2 = this.f322694i;
            if (c78686f2.f322635c) {
                if (c78686f.f322642j && c78686f2.f322642j && this.f322690e.f322642j) {
                    return;
                }
                if (!this.f322690e.f322642j && this.f322689d == C77131e.b.MATCH_CONSTRAINT) {
                    C77131e c77131e5 = this.f322687b;
                    if (c77131e5.f313365w == 0 && !c77131e5.m242027m0()) {
                        C78686f c78686f3 = this.f322693h.f322644l.get(0);
                        C78686f c78686f4 = this.f322694i.f322644l.get(0);
                        int i17 = c78686f3.f322639g;
                        C78686f c78686f5 = this.f322693h;
                        int i18 = i17 + c78686f5.f322638f;
                        int i19 = c78686f4.f322639g + this.f322694i.f322638f;
                        c78686f5.mo247066d(i18);
                        this.f322694i.mo247066d(i19);
                        this.f322690e.mo247066d(i19 - i18);
                        return;
                    }
                }
                if (!this.f322690e.f322642j && this.f322689d == C77131e.b.MATCH_CONSTRAINT && this.f322686a == 1 && this.f322693h.f322644l.size() > 0 && this.f322694i.f322644l.size() > 0) {
                    C78686f c78686f6 = this.f322693h.f322644l.get(0);
                    int i24 = (this.f322694i.f322644l.get(0).f322639g + this.f322694i.f322638f) - (c78686f6.f322639g + this.f322693h.f322638f);
                    C78687g c78687g2 = this.f322690e;
                    int i25 = c78687g2.f322654m;
                    if (i24 < i25) {
                        c78687g2.mo247066d(i24);
                    } else {
                        c78687g2.mo247066d(i25);
                    }
                }
                if (this.f322690e.f322642j && this.f322693h.f322644l.size() > 0 && this.f322694i.f322644l.size() > 0) {
                    C78686f c78686f7 = this.f322693h.f322644l.get(0);
                    C78686f c78686f8 = this.f322694i.f322644l.get(0);
                    int i26 = c78686f7.f322639g + this.f322693h.f322638f;
                    int i27 = c78686f8.f322639g + this.f322694i.f322638f;
                    float fM241981T = this.f322687b.m241981T();
                    if (c78686f7 == c78686f8) {
                        i26 = c78686f7.f322639g;
                        i27 = c78686f8.f322639g;
                        fM241981T = 0.5f;
                    }
                    this.f322693h.mo247066d((int) (i26 + 0.5f + (((i27 - i26) - this.f322690e.f322639g) * fM241981T)));
                    this.f322694i.mo247066d(this.f322693h.f322639g + this.f322690e.f322639g);
                }
            }
        }
    }

    @Override // p690w2.AbstractC78696p
    /* renamed from: d */
    public void mo247042d() {
        C77131e c77131eM241965L;
        C77131e c77131eM241965L2;
        C77131e c77131e = this.f322687b;
        if (c77131e.f313321a) {
            this.f322690e.mo247066d(c77131e.m242053x());
        }
        if (!this.f322690e.f322642j) {
            this.f322689d = this.f322687b.m241985V();
            if (this.f322687b.m241997b0()) {
                this.f322669l = new C78681a(this);
            }
            C77131e.b bVar = this.f322689d;
            if (bVar != C77131e.b.MATCH_CONSTRAINT) {
                if (bVar == C77131e.b.MATCH_PARENT && (c77131eM241965L2 = this.f322687b.m241965L()) != null && c77131eM241965L2.m241985V() == C77131e.b.FIXED) {
                    int iM242053x = (c77131eM241965L2.m242053x() - this.f322687b.f313310P.m241927f()) - this.f322687b.f313312R.m241927f();
                    m247099b(this.f322693h, c77131eM241965L2.f313331f.f322693h, this.f322687b.f313310P.m241927f());
                    m247099b(this.f322694i, c77131eM241965L2.f313331f.f322694i, -this.f322687b.f313312R.m241927f());
                    this.f322690e.mo247066d(iM242053x);
                    return;
                }
                if (this.f322689d == C77131e.b.FIXED) {
                    this.f322690e.mo247066d(this.f322687b.m242053x());
                }
            }
        } else if (this.f322689d == C77131e.b.MATCH_PARENT && (c77131eM241965L = this.f322687b.m241965L()) != null && c77131eM241965L.m241985V() == C77131e.b.FIXED) {
            m247099b(this.f322693h, c77131eM241965L.f313331f.f322693h, this.f322687b.f313310P.m241927f());
            m247099b(this.f322694i, c77131eM241965L.f313331f.f322694i, -this.f322687b.f313312R.m241927f());
            return;
        }
        C78687g c78687g = this.f322690e;
        boolean z14 = c78687g.f322642j;
        if (z14) {
            C77131e c77131e2 = this.f322687b;
            if (c77131e2.f313321a) {
                C77130d[] c77130dArr = c77131e2.f313317W;
                C77130d c77130d = c77130dArr[2];
                C77130d c77130d2 = c77130d.f313269f;
                if (c77130d2 != null && c77130dArr[3].f313269f != null) {
                    if (c77131e2.m242027m0()) {
                        this.f322693h.f322638f = this.f322687b.f313317W[2].m241927f();
                        this.f322694i.f322638f = -this.f322687b.f313317W[3].m241927f();
                    } else {
                        C78686f c78686fM247102h = m247102h(this.f322687b.f313317W[2]);
                        if (c78686fM247102h != null) {
                            m247099b(this.f322693h, c78686fM247102h, this.f322687b.f313317W[2].m241927f());
                        }
                        C78686f c78686fM247102h2 = m247102h(this.f322687b.f313317W[3]);
                        if (c78686fM247102h2 != null) {
                            m247099b(this.f322694i, c78686fM247102h2, -this.f322687b.f313317W[3].m241927f());
                        }
                        this.f322693h.f322634b = true;
                        this.f322694i.f322634b = true;
                    }
                    if (this.f322687b.m241997b0()) {
                        m247099b(this.f322668k, this.f322693h, this.f322687b.m242035p());
                        return;
                    }
                    return;
                }
                if (c77130d2 != null) {
                    C78686f c78686fM247102h3 = m247102h(c77130d);
                    if (c78686fM247102h3 != null) {
                        m247099b(this.f322693h, c78686fM247102h3, this.f322687b.f313317W[2].m241927f());
                        m247099b(this.f322694i, this.f322693h, this.f322690e.f322639g);
                        if (this.f322687b.m241997b0()) {
                            m247099b(this.f322668k, this.f322693h, this.f322687b.m242035p());
                            return;
                        }
                        return;
                    }
                    return;
                }
                C77130d c77130d3 = c77130dArr[3];
                if (c77130d3.f313269f != null) {
                    C78686f c78686fM247102h4 = m247102h(c77130d3);
                    if (c78686fM247102h4 != null) {
                        m247099b(this.f322694i, c78686fM247102h4, -this.f322687b.f313317W[3].m241927f());
                        m247099b(this.f322693h, this.f322694i, -this.f322690e.f322639g);
                    }
                    if (this.f322687b.m241997b0()) {
                        m247099b(this.f322668k, this.f322693h, this.f322687b.m242035p());
                        return;
                    }
                    return;
                }
                C77130d c77130d4 = c77130dArr[4];
                if (c77130d4.f313269f != null) {
                    C78686f c78686fM247102h5 = m247102h(c77130d4);
                    if (c78686fM247102h5 != null) {
                        m247099b(this.f322668k, c78686fM247102h5, 0);
                        m247099b(this.f322693h, this.f322668k, -this.f322687b.m242035p());
                        m247099b(this.f322694i, this.f322693h, this.f322690e.f322639g);
                        return;
                    }
                    return;
                }
                if ((c77131e2 instanceof InterfaceC77135i) || c77131e2.m241965L() == null || this.f322687b.mo242032o(C77130d.b.CENTER).f313269f != null) {
                    return;
                }
                m247099b(this.f322693h, this.f322687b.m241965L().f313331f.f322693h, this.f322687b.m241995a0());
                m247099b(this.f322694i, this.f322693h, this.f322690e.f322639g);
                if (this.f322687b.m241997b0()) {
                    m247099b(this.f322668k, this.f322693h, this.f322687b.m242035p());
                    return;
                }
                return;
            }
        }
        if (z14 || this.f322689d != C77131e.b.MATCH_CONSTRAINT) {
            c78687g.m247064b(this);
        } else {
            C77131e c77131e3 = this.f322687b;
            int i14 = c77131e3.f313367x;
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
            } else if (i14 == 3 && !c77131e3.m242027m0()) {
                C77131e c77131e4 = this.f322687b;
                if (c77131e4.f313365w != 3) {
                    C78687g c78687g4 = c77131e4.f313329e.f322690e;
                    this.f322690e.f322644l.add(c78687g4);
                    c78687g4.f322643k.add(this.f322690e);
                    C78687g c78687g5 = this.f322690e;
                    c78687g5.f322634b = true;
                    c78687g5.f322643k.add(this.f322693h);
                    this.f322690e.f322643k.add(this.f322694i);
                }
            }
        }
        C77131e c77131e5 = this.f322687b;
        C77130d[] c77130dArr2 = c77131e5.f313317W;
        C77130d c77130d5 = c77130dArr2[2];
        C77130d c77130d6 = c77130d5.f313269f;
        if (c77130d6 != null && c77130dArr2[3].f313269f != null) {
            if (c77131e5.m242027m0()) {
                this.f322693h.f322638f = this.f322687b.f313317W[2].m241927f();
                this.f322694i.f322638f = -this.f322687b.f313317W[3].m241927f();
            } else {
                C78686f c78686fM247102h6 = m247102h(this.f322687b.f313317W[2]);
                C78686f c78686fM247102h7 = m247102h(this.f322687b.f313317W[3]);
                if (c78686fM247102h6 != null) {
                    c78686fM247102h6.m247064b(this);
                }
                if (c78686fM247102h7 != null) {
                    c78686fM247102h7.m247064b(this);
                }
                this.f322695j = AbstractC78696p.b.CENTER;
            }
            if (this.f322687b.m241997b0()) {
                m247100c(this.f322668k, this.f322693h, 1, this.f322669l);
            }
        } else if (c77130d6 != null) {
            C78686f c78686fM247102h8 = m247102h(c77130d5);
            if (c78686fM247102h8 != null) {
                m247099b(this.f322693h, c78686fM247102h8, this.f322687b.f313317W[2].m241927f());
                m247100c(this.f322694i, this.f322693h, 1, this.f322690e);
                if (this.f322687b.m241997b0()) {
                    m247100c(this.f322668k, this.f322693h, 1, this.f322669l);
                }
                C77131e.b bVar2 = this.f322689d;
                C77131e.b bVar3 = C77131e.b.MATCH_CONSTRAINT;
                if (bVar2 == bVar3 && this.f322687b.m242049v() > 0.0f) {
                    C78692l c78692l = this.f322687b.f313329e;
                    if (c78692l.f322689d == bVar3) {
                        c78692l.f322690e.f322643k.add(this.f322690e);
                        this.f322690e.f322644l.add(this.f322687b.f313329e.f322690e);
                        this.f322690e.f322633a = this;
                    }
                }
            }
        } else {
            C77130d c77130d7 = c77130dArr2[3];
            if (c77130d7.f313269f != null) {
                C78686f c78686fM247102h9 = m247102h(c77130d7);
                if (c78686fM247102h9 != null) {
                    m247099b(this.f322694i, c78686fM247102h9, -this.f322687b.f313317W[3].m241927f());
                    m247100c(this.f322693h, this.f322694i, -1, this.f322690e);
                    if (this.f322687b.m241997b0()) {
                        m247100c(this.f322668k, this.f322693h, 1, this.f322669l);
                    }
                }
            } else {
                C77130d c77130d8 = c77130dArr2[4];
                if (c77130d8.f313269f != null) {
                    C78686f c78686fM247102h10 = m247102h(c77130d8);
                    if (c78686fM247102h10 != null) {
                        m247099b(this.f322668k, c78686fM247102h10, 0);
                        m247100c(this.f322693h, this.f322668k, -1, this.f322669l);
                        m247100c(this.f322694i, this.f322693h, 1, this.f322690e);
                    }
                } else if (!(c77131e5 instanceof InterfaceC77135i) && c77131e5.m241965L() != null) {
                    m247099b(this.f322693h, this.f322687b.m241965L().f313331f.f322693h, this.f322687b.m241995a0());
                    m247100c(this.f322694i, this.f322693h, 1, this.f322690e);
                    if (this.f322687b.m241997b0()) {
                        m247100c(this.f322668k, this.f322693h, 1, this.f322669l);
                    }
                    C77131e.b bVar4 = this.f322689d;
                    C77131e.b bVar5 = C77131e.b.MATCH_CONSTRAINT;
                    if (bVar4 == bVar5 && this.f322687b.m242049v() > 0.0f) {
                        C78692l c78692l2 = this.f322687b.f313329e;
                        if (c78692l2.f322689d == bVar5) {
                            c78692l2.f322690e.f322643k.add(this.f322690e);
                            this.f322690e.f322644l.add(this.f322687b.f313329e.f322690e);
                            this.f322690e.f322633a = this;
                        }
                    }
                }
            }
        }
        if (this.f322690e.f322644l.size() == 0) {
            this.f322690e.f322635c = true;
        }
    }

    @Override // p690w2.AbstractC78696p
    /* renamed from: e */
    public void mo247043e() {
        C78686f c78686f = this.f322693h;
        if (c78686f.f322642j) {
            this.f322687b.m242036p1(c78686f.f322639g);
        }
    }

    @Override // p690w2.AbstractC78696p
    /* renamed from: f */
    public void mo247044f() {
        this.f322688c = null;
        this.f322693h.m247065c();
        this.f322694i.m247065c();
        this.f322668k.m247065c();
        this.f322690e.m247065c();
        this.f322692g = false;
    }

    @Override // p690w2.AbstractC78696p
    /* renamed from: m */
    public boolean mo247046m() {
        return this.f322689d != C77131e.b.MATCH_CONSTRAINT || this.f322687b.f313367x == 0;
    }

    /* renamed from: q */
    public void m247088q() {
        this.f322692g = false;
        this.f322693h.m247065c();
        this.f322693h.f322642j = false;
        this.f322694i.m247065c();
        this.f322694i.f322642j = false;
        this.f322668k.m247065c();
        this.f322668k.f322642j = false;
        this.f322690e.f322642j = false;
    }

    public String toString() {
        return "VerticalRun " + this.f322687b.m242045t();
    }
}
