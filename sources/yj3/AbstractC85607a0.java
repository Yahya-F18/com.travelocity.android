package yj3;

import aj3.InterfaceC1160r;
import ak3.AbstractC1272q;
import ak3.C1258c;
import ak3.C1260e;
import bj3.AbstractC6655f;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.RuntimeJsonMappingException;
import ij3.AbstractC34812a0;
import ij3.AbstractC34813b;
import ij3.AbstractC34821j;
import ij3.AbstractC34825n;
import ij3.EnumC34827p;
import ij3.InterfaceC34815d;
import java.io.IOException;
import jj3.InterfaceC37010f;
import sj3.AbstractC68912h;
import wj3.InterfaceC79581i;
import xj3.AbstractC83057k;
import zj3.C87923j;

/* compiled from: ReferenceTypeSerializer.java */
/* renamed from: yj3.a0 */
/* loaded from: classes10.dex */
public abstract class AbstractC85607a0<T> extends AbstractC85625j0<T> implements InterfaceC79581i {

    /* renamed from: n */
    public static final Object f353157n = InterfaceC1160r.a.NON_EMPTY;
    private static final long serialVersionUID = 1;

    /* renamed from: f */
    public final AbstractC34821j f353158f;

    /* renamed from: g */
    public final InterfaceC34815d f353159g;

    /* renamed from: h */
    public final AbstractC68912h f353160h;

    /* renamed from: i */
    public final AbstractC34825n<Object> f353161i;

    /* renamed from: j */
    public final AbstractC1272q f353162j;

    /* renamed from: k */
    public transient AbstractC83057k f353163k;

    /* renamed from: l */
    public final Object f353164l;

    /* renamed from: m */
    public final boolean f353165m;

    /* compiled from: ReferenceTypeSerializer.java */
    /* renamed from: yj3.a0$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f353166a;

        static {
            int[] iArr = new int[InterfaceC1160r.a.values().length];
            f353166a = iArr;
            try {
                iArr[InterfaceC1160r.a.NON_DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f353166a[InterfaceC1160r.a.NON_ABSENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f353166a[InterfaceC1160r.a.NON_EMPTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f353166a[InterfaceC1160r.a.CUSTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f353166a[InterfaceC1160r.a.NON_NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f353166a[InterfaceC1160r.a.ALWAYS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public AbstractC85607a0(C87923j c87923j, boolean z14, AbstractC68912h abstractC68912h, AbstractC34825n<Object> abstractC34825n) {
        super(c87923j);
        this.f353158f = c87923j.mo49468a();
        this.f353159g = null;
        this.f353160h = abstractC68912h;
        this.f353161i = abstractC34825n;
        this.f353162j = null;
        this.f353164l = null;
        this.f353165m = false;
        this.f353163k = AbstractC83057k.m262241c();
    }

    /* renamed from: A */
    public abstract boolean mo268911A(T t14);

    /* renamed from: B */
    public boolean m268912B(AbstractC34812a0 abstractC34812a0, InterfaceC34815d interfaceC34815d, AbstractC34821j abstractC34821j) {
        if (abstractC34821j.m104027J()) {
            return false;
        }
        if (abstractC34821j.m104025H() || abstractC34821j.m104035R()) {
            return true;
        }
        AbstractC34813b abstractC34813bM103748Y = abstractC34812a0.m103748Y();
        if (abstractC34813bM103748Y != null && interfaceC34815d != null && interfaceC34815d.mo103893a() != null) {
            InterfaceC37010f.b bVarMo103809Y = abstractC34813bM103748Y.mo103809Y(interfaceC34815d.mo103893a());
            if (bVarMo103809Y == InterfaceC37010f.b.STATIC) {
                return true;
            }
            if (bVarMo103809Y == InterfaceC37010f.b.DYNAMIC) {
                return false;
            }
        }
        return abstractC34812a0.m103766n0(EnumC34827p.USE_STATIC_TYPING);
    }

    /* renamed from: C */
    public abstract AbstractC85607a0<T> mo268913C(Object obj, boolean z14);

    /* renamed from: D */
    public abstract AbstractC85607a0<T> mo268914D(InterfaceC34815d interfaceC34815d, AbstractC68912h abstractC68912h, AbstractC34825n<?> abstractC34825n, AbstractC1272q abstractC1272q);

    @Override // wj3.InterfaceC79581i
    /* renamed from: a */
    public AbstractC34825n<?> mo74321a(AbstractC34812a0 abstractC34812a0, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        InterfaceC1160r.b bVarMo103894b;
        InterfaceC1160r.a aVarM3703f;
        Object objM3851b;
        AbstractC68912h abstractC68912hMo215319a = this.f353160h;
        if (abstractC68912hMo215319a != null) {
            abstractC68912hMo215319a = abstractC68912hMo215319a.mo215319a(interfaceC34815d);
        }
        AbstractC34825n<?> abstractC34825nM268986m = m268986m(abstractC34812a0, interfaceC34815d);
        if (abstractC34825nM268986m == null) {
            abstractC34825nM268986m = this.f353161i;
            if (abstractC34825nM268986m != null) {
                abstractC34825nM268986m = abstractC34812a0.m103759j0(abstractC34825nM268986m, interfaceC34815d);
            } else if (m268912B(abstractC34812a0, interfaceC34815d, this.f353158f)) {
                abstractC34825nM268986m = m268916x(abstractC34812a0, this.f353158f, interfaceC34815d);
            }
        }
        AbstractC85607a0<T> abstractC85607a0Mo268914D = (this.f353159g == interfaceC34815d && this.f353160h == abstractC68912hMo215319a && this.f353161i == abstractC34825nM268986m) ? this : mo268914D(interfaceC34815d, abstractC68912hMo215319a, abstractC34825nM268986m, this.f353162j);
        if (interfaceC34815d != null && (bVarMo103894b = interfaceC34815d.mo103894b(abstractC34812a0.mo103761l(), mo104078c())) != null && (aVarM3703f = bVarMo103894b.m3703f()) != InterfaceC1160r.a.USE_DEFAULTS) {
            int i14 = a.f353166a[aVarM3703f.ordinal()];
            boolean zMo103764m0 = true;
            if (i14 != 1) {
                objM3851b = null;
                if (i14 != 2) {
                    if (i14 == 3) {
                        objM3851b = f353157n;
                    } else if (i14 == 4) {
                        objM3851b = abstractC34812a0.mo103762l0(null, bVarMo103894b.m3702e());
                        if (objM3851b != null) {
                            zMo103764m0 = abstractC34812a0.mo103764m0(objM3851b);
                        }
                    } else if (i14 != 5) {
                        zMo103764m0 = false;
                    }
                } else if (this.f353158f.mo49469b()) {
                    objM3851b = f353157n;
                }
            } else {
                objM3851b = C1260e.m3851b(this.f353158f);
                if (objM3851b != null && objM3851b.getClass().isArray()) {
                    objM3851b = C1258c.m3833a(objM3851b);
                }
            }
            if (this.f353164l != objM3851b || this.f353165m != zMo103764m0) {
                return abstractC85607a0Mo268914D.mo268913C(objM3851b, zMo103764m0);
            }
        }
        return abstractC85607a0Mo268914D;
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: d */
    public boolean mo104079d(AbstractC34812a0 abstractC34812a0, T t14) {
        if (!mo268911A(t14)) {
            return true;
        }
        Object objMo268917y = mo268917y(t14);
        if (objMo268917y == null) {
            return this.f353165m;
        }
        if (this.f353164l == null) {
            return false;
        }
        AbstractC34825n<Object> abstractC34825nM268915w = this.f353161i;
        if (abstractC34825nM268915w == null) {
            try {
                abstractC34825nM268915w = m268915w(abstractC34812a0, objMo268917y.getClass());
            } catch (JsonMappingException e14) {
                throw new RuntimeJsonMappingException(e14);
            }
        }
        Object obj = this.f353164l;
        return obj == f353157n ? abstractC34825nM268915w.mo104079d(abstractC34812a0, objMo268917y) : obj.equals(objMo268917y);
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: e */
    public boolean mo104080e() {
        return this.f353162j != null;
    }

    @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
    /* renamed from: f */
    public void mo74322f(T t14, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        Object objMo268918z = mo268918z(t14);
        if (objMo268918z == null) {
            if (this.f353162j == null) {
                abstractC34812a0.m103730G(abstractC6655f);
                return;
            }
            return;
        }
        AbstractC34825n<Object> abstractC34825nM268915w = this.f353161i;
        if (abstractC34825nM268915w == null) {
            abstractC34825nM268915w = m268915w(abstractC34812a0, objMo268918z.getClass());
        }
        AbstractC68912h abstractC68912h = this.f353160h;
        if (abstractC68912h != null) {
            abstractC34825nM268915w.mo74331g(objMo268918z, abstractC6655f, abstractC34812a0, abstractC68912h);
        } else {
            abstractC34825nM268915w.mo74322f(objMo268918z, abstractC6655f, abstractC34812a0);
        }
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: g */
    public void mo74331g(T t14, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h) throws IOException {
        Object objMo268918z = mo268918z(t14);
        if (objMo268918z == null) {
            if (this.f353162j == null) {
                abstractC34812a0.m103730G(abstractC6655f);
            }
        } else {
            AbstractC34825n<Object> abstractC34825nM268915w = this.f353161i;
            if (abstractC34825nM268915w == null) {
                abstractC34825nM268915w = m268915w(abstractC34812a0, objMo268918z.getClass());
            }
            abstractC34825nM268915w.mo74331g(objMo268918z, abstractC6655f, abstractC34812a0, abstractC68912h);
        }
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: h */
    public AbstractC34825n<T> mo104081h(AbstractC1272q abstractC1272q) {
        AbstractC34825n<?> abstractC34825nMo104081h = this.f353161i;
        if (abstractC34825nMo104081h == null || (abstractC34825nMo104081h = abstractC34825nMo104081h.mo104081h(abstractC1272q)) != this.f353161i) {
            AbstractC1272q abstractC1272q2 = this.f353162j;
            if (abstractC1272q2 != null) {
                abstractC1272q = AbstractC1272q.m3970a(abstractC1272q, abstractC1272q2);
            }
            if (this.f353161i != abstractC34825nMo104081h || this.f353162j != abstractC1272q) {
                return mo268914D(this.f353159g, this.f353160h, abstractC34825nMo104081h, abstractC1272q);
            }
        }
        return this;
    }

    /* renamed from: w */
    public final AbstractC34825n<Object> m268915w(AbstractC34812a0 abstractC34812a0, Class<?> cls) throws JsonMappingException {
        AbstractC34825n<Object> abstractC34825nMo262250j = this.f353163k.mo262250j(cls);
        if (abstractC34825nMo262250j != null) {
            return abstractC34825nMo262250j;
        }
        AbstractC34825n<Object> abstractC34825nM103739P = this.f353158f.mo104060x() ? abstractC34812a0.m103739P(abstractC34812a0.m103726C(this.f353158f, cls), this.f353159g) : abstractC34812a0.m103740Q(cls, this.f353159g);
        AbstractC1272q abstractC1272q = this.f353162j;
        if (abstractC1272q != null) {
            abstractC34825nM103739P = abstractC34825nM103739P.mo104081h(abstractC1272q);
        }
        this.f353163k = this.f353163k.mo262249i(cls, abstractC34825nM103739P);
        return abstractC34825nM103739P;
    }

    /* renamed from: x */
    public final AbstractC34825n<Object> m268916x(AbstractC34812a0 abstractC34812a0, AbstractC34821j abstractC34821j, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        return abstractC34812a0.m103739P(abstractC34821j, interfaceC34815d);
    }

    /* renamed from: y */
    public abstract Object mo268917y(T t14);

    /* renamed from: z */
    public abstract Object mo268918z(T t14);

    public AbstractC85607a0(AbstractC85607a0<?> abstractC85607a0, InterfaceC34815d interfaceC34815d, AbstractC68912h abstractC68912h, AbstractC34825n<?> abstractC34825n, AbstractC1272q abstractC1272q, Object obj, boolean z14) {
        super(abstractC85607a0);
        this.f353158f = abstractC85607a0.f353158f;
        this.f353163k = AbstractC83057k.m262241c();
        this.f353159g = interfaceC34815d;
        this.f353160h = abstractC68912h;
        this.f353161i = abstractC34825n;
        this.f353162j = abstractC1272q;
        this.f353164l = obj;
        this.f353165m = z14;
    }
}
