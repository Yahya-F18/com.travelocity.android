package p690w2;

import p660v2.C77130d;
import p660v2.C77131e;

/* compiled from: WidgetRun.java */
/* renamed from: w2.p */
/* loaded from: classes.dex */
public abstract class AbstractC78696p implements InterfaceC78684d {

    /* renamed from: a */
    public int f322686a;

    /* renamed from: b */
    public C77131e f322687b;

    /* renamed from: c */
    public C78693m f322688c;

    /* renamed from: d */
    public C77131e.b f322689d;

    /* renamed from: e */
    public C78687g f322690e = new C78687g(this);

    /* renamed from: f */
    public int f322691f = 0;

    /* renamed from: g */
    public boolean f322692g = false;

    /* renamed from: h */
    public C78686f f322693h = new C78686f(this);

    /* renamed from: i */
    public C78686f f322694i = new C78686f(this);

    /* renamed from: j */
    public b f322695j = b.NONE;

    /* compiled from: WidgetRun.java */
    /* renamed from: w2.p$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f322696a;

        static {
            int[] iArr = new int[C77130d.b.values().length];
            f322696a = iArr;
            try {
                iArr[C77130d.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f322696a[C77130d.b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f322696a[C77130d.b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f322696a[C77130d.b.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f322696a[C77130d.b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: WidgetRun.java */
    /* renamed from: w2.p$b */
    public enum b {
        NONE,
        START,
        END,
        CENTER
    }

    public AbstractC78696p(C77131e c77131e) {
        this.f322687b = c77131e;
    }

    /* renamed from: b */
    public final void m247099b(C78686f c78686f, C78686f c78686f2, int i14) {
        c78686f.f322644l.add(c78686f2);
        c78686f.f322638f = i14;
        c78686f2.f322643k.add(c78686f);
    }

    /* renamed from: c */
    public final void m247100c(C78686f c78686f, C78686f c78686f2, int i14, C78687g c78687g) {
        c78686f.f322644l.add(c78686f2);
        c78686f.f322644l.add(this.f322690e);
        c78686f.f322640h = i14;
        c78686f.f322641i = c78687g;
        c78686f2.f322643k.add(c78686f);
        c78687g.f322643k.add(c78686f);
    }

    /* renamed from: d */
    public abstract void mo247042d();

    /* renamed from: e */
    public abstract void mo247043e();

    /* renamed from: f */
    public abstract void mo247044f();

    /* renamed from: g */
    public final int m247101g(int i14, int i15) {
        if (i15 == 0) {
            C77131e c77131e = this.f322687b;
            int i16 = c77131e.f313285A;
            int iMax = Math.max(c77131e.f313371z, i14);
            if (i16 > 0) {
                iMax = Math.min(i16, i14);
            }
            if (iMax != i14) {
                return iMax;
            }
        } else {
            C77131e c77131e2 = this.f322687b;
            int i17 = c77131e2.f313291D;
            int iMax2 = Math.max(c77131e2.f313289C, i14);
            if (i17 > 0) {
                iMax2 = Math.min(i17, i14);
            }
            if (iMax2 != i14) {
                return iMax2;
            }
        }
        return i14;
    }

    /* renamed from: h */
    public final C78686f m247102h(C77130d c77130d) {
        C77130d c77130d2 = c77130d.f313269f;
        if (c77130d2 == null) {
            return null;
        }
        C77131e c77131e = c77130d2.f313267d;
        int i14 = a.f322696a[c77130d2.f313268e.ordinal()];
        if (i14 == 1) {
            return c77131e.f313329e.f322693h;
        }
        if (i14 == 2) {
            return c77131e.f313329e.f322694i;
        }
        if (i14 == 3) {
            return c77131e.f313331f.f322693h;
        }
        if (i14 == 4) {
            return c77131e.f313331f.f322668k;
        }
        if (i14 != 5) {
            return null;
        }
        return c77131e.f313331f.f322694i;
    }

    /* renamed from: i */
    public final C78686f m247103i(C77130d c77130d, int i14) {
        C77130d c77130d2 = c77130d.f313269f;
        if (c77130d2 == null) {
            return null;
        }
        C77131e c77131e = c77130d2.f313267d;
        AbstractC78696p abstractC78696p = i14 == 0 ? c77131e.f313329e : c77131e.f313331f;
        int i15 = a.f322696a[c77130d2.f313268e.ordinal()];
        if (i15 != 1) {
            if (i15 != 2) {
                if (i15 != 3) {
                    if (i15 != 5) {
                        return null;
                    }
                }
            }
            return abstractC78696p.f322694i;
        }
        return abstractC78696p.f322693h;
    }

    /* renamed from: j */
    public long mo247045j() {
        if (this.f322690e.f322642j) {
            return r2.f322639g;
        }
        return 0L;
    }

    /* renamed from: k */
    public boolean m247104k() {
        return this.f322692g;
    }

    /* renamed from: l */
    public final void m247105l(int i14, int i15) {
        int i16 = this.f322686a;
        if (i16 == 0) {
            this.f322690e.mo247066d(m247101g(i15, i14));
            return;
        }
        if (i16 == 1) {
            this.f322690e.mo247066d(Math.min(m247101g(this.f322690e.f322654m, i14), i15));
            return;
        }
        if (i16 == 2) {
            C77131e c77131eM241965L = this.f322687b.m241965L();
            if (c77131eM241965L != null) {
                if ((i14 == 0 ? c77131eM241965L.f313329e : c77131eM241965L.f313331f).f322690e.f322642j) {
                    C77131e c77131e = this.f322687b;
                    this.f322690e.mo247066d(m247101g((int) ((r9.f322639g * (i14 == 0 ? c77131e.f313287B : c77131e.f313293E)) + 0.5f), i14));
                    return;
                }
                return;
            }
            return;
        }
        if (i16 != 3) {
            return;
        }
        C77131e c77131e2 = this.f322687b;
        AbstractC78696p abstractC78696p = c77131e2.f313329e;
        C77131e.b bVar = abstractC78696p.f322689d;
        C77131e.b bVar2 = C77131e.b.MATCH_CONSTRAINT;
        if (bVar == bVar2 && abstractC78696p.f322686a == 3) {
            C78694n c78694n = c77131e2.f313331f;
            if (c78694n.f322689d == bVar2 && c78694n.f322686a == 3) {
                return;
            }
        }
        if (i14 == 0) {
            abstractC78696p = c77131e2.f313331f;
        }
        if (abstractC78696p.f322690e.f322642j) {
            float fM242049v = c77131e2.m242049v();
            this.f322690e.mo247066d(i14 == 1 ? (int) ((abstractC78696p.f322690e.f322639g / fM242049v) + 0.5f) : (int) ((fM242049v * abstractC78696p.f322690e.f322639g) + 0.5f));
        }
    }

    /* renamed from: m */
    public abstract boolean mo247046m();

    /* renamed from: n */
    public void m247106n(InterfaceC78684d interfaceC78684d, C77130d c77130d, C77130d c77130d2, int i14) {
        C78686f c78686fM247102h = m247102h(c77130d);
        C78686f c78686fM247102h2 = m247102h(c77130d2);
        if (c78686fM247102h.f322642j && c78686fM247102h2.f322642j) {
            int iM241927f = c78686fM247102h.f322639g + c77130d.m241927f();
            int iM241927f2 = c78686fM247102h2.f322639g - c77130d2.m241927f();
            int i15 = iM241927f2 - iM241927f;
            if (!this.f322690e.f322642j && this.f322689d == C77131e.b.MATCH_CONSTRAINT) {
                m247105l(i14, i15);
            }
            C78687g c78687g = this.f322690e;
            if (c78687g.f322642j) {
                if (c78687g.f322639g == i15) {
                    this.f322693h.mo247066d(iM241927f);
                    this.f322694i.mo247066d(iM241927f2);
                    return;
                }
                C77131e c77131e = this.f322687b;
                float fM242055y = i14 == 0 ? c77131e.m242055y() : c77131e.m241981T();
                if (c78686fM247102h == c78686fM247102h2) {
                    iM241927f = c78686fM247102h.f322639g;
                    iM241927f2 = c78686fM247102h2.f322639g;
                    fM242055y = 0.5f;
                }
                this.f322693h.mo247066d((int) (iM241927f + 0.5f + (((iM241927f2 - iM241927f) - this.f322690e.f322639g) * fM242055y)));
                this.f322694i.mo247066d(this.f322693h.f322639g + this.f322690e.f322639g);
            }
        }
    }

    @Override // p690w2.InterfaceC78684d
    /* renamed from: a */
    public void mo247041a(InterfaceC78684d interfaceC78684d) {
    }

    /* renamed from: o */
    public void m247107o(InterfaceC78684d interfaceC78684d) {
    }

    /* renamed from: p */
    public void m247108p(InterfaceC78684d interfaceC78684d) {
    }
}
