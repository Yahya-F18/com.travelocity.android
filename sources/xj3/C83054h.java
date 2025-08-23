package xj3;

import aj3.InterfaceC1160r;
import ak3.C1258c;
import ak3.C1260e;
import bj3.AbstractC6655f;
import bj3.EnumC6659j;
import com.fasterxml.jackson.core.type.C18756c;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34812a0;
import ij3.AbstractC34813b;
import ij3.AbstractC34821j;
import ij3.AbstractC34825n;
import ij3.InterfaceC34815d;
import java.io.IOException;
import java.util.Map;
import jj3.InterfaceC37005a;
import pj3.AbstractC60351j;
import sj3.AbstractC68912h;
import wj3.AbstractC79580h;
import wj3.InterfaceC79581i;
import xj3.AbstractC83057k;

/* compiled from: MapEntrySerializer.java */
@InterfaceC37005a
/* renamed from: xj3.h */
/* loaded from: classes10.dex */
public class C83054h extends AbstractC79580h<Map.Entry<?, ?>> implements InterfaceC79581i {

    /* renamed from: q */
    public static final Object f342729q = InterfaceC1160r.a.NON_EMPTY;

    /* renamed from: f */
    public final InterfaceC34815d f342730f;

    /* renamed from: g */
    public final boolean f342731g;

    /* renamed from: h */
    public final AbstractC34821j f342732h;

    /* renamed from: i */
    public final AbstractC34821j f342733i;

    /* renamed from: j */
    public final AbstractC34821j f342734j;

    /* renamed from: k */
    public AbstractC34825n<Object> f342735k;

    /* renamed from: l */
    public AbstractC34825n<Object> f342736l;

    /* renamed from: m */
    public final AbstractC68912h f342737m;

    /* renamed from: n */
    public AbstractC83057k f342738n;

    /* renamed from: o */
    public final Object f342739o;

    /* renamed from: p */
    public final boolean f342740p;

    /* compiled from: MapEntrySerializer.java */
    /* renamed from: xj3.h$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f342741a;

        static {
            int[] iArr = new int[InterfaceC1160r.a.values().length];
            f342741a = iArr;
            try {
                iArr[InterfaceC1160r.a.NON_DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f342741a[InterfaceC1160r.a.NON_ABSENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f342741a[InterfaceC1160r.a.NON_EMPTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f342741a[InterfaceC1160r.a.CUSTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f342741a[InterfaceC1160r.a.NON_NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f342741a[InterfaceC1160r.a.ALWAYS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public C83054h(AbstractC34821j abstractC34821j, AbstractC34821j abstractC34821j2, AbstractC34821j abstractC34821j3, boolean z14, AbstractC68912h abstractC68912h, InterfaceC34815d interfaceC34815d) {
        super(abstractC34821j);
        this.f342732h = abstractC34821j;
        this.f342733i = abstractC34821j2;
        this.f342734j = abstractC34821j3;
        this.f342731g = z14;
        this.f342737m = abstractC68912h;
        this.f342730f = interfaceC34815d;
        this.f342738n = AbstractC83057k.m262241c();
        this.f342739o = null;
        this.f342740p = false;
    }

    /* renamed from: A */
    public AbstractC34821j m262229A() {
        return this.f342734j;
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public boolean mo104079d(AbstractC34812a0 abstractC34812a0, Map.Entry<?, ?> entry) {
        Object value = entry.getValue();
        if (value == null) {
            return this.f342740p;
        }
        if (this.f342739o == null) {
            return false;
        }
        AbstractC34825n<Object> abstractC34825nM262237z = this.f342736l;
        if (abstractC34825nM262237z == null) {
            Class<?> cls = value.getClass();
            AbstractC34825n<Object> abstractC34825nMo262250j = this.f342738n.mo262250j(cls);
            if (abstractC34825nMo262250j == null) {
                try {
                    abstractC34825nM262237z = m262237z(this.f342738n, cls, abstractC34812a0);
                } catch (JsonMappingException unused) {
                    return false;
                }
            } else {
                abstractC34825nM262237z = abstractC34825nMo262250j;
            }
        }
        Object obj = this.f342739o;
        return obj == f342729q ? abstractC34825nM262237z.mo104079d(abstractC34812a0, value) : obj.equals(value);
    }

    @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public void mo74322f(Map.Entry<?, ?> entry, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        abstractC6655f.mo4089p1(entry);
        m262232D(entry, abstractC6655f, abstractC34812a0);
        abstractC6655f.mo4095t0();
    }

    /* renamed from: D */
    public void m262232D(Map.Entry<?, ?> entry, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        AbstractC34825n<Object> abstractC34825nM262236y;
        AbstractC68912h abstractC68912h = this.f342737m;
        Object key = entry.getKey();
        AbstractC34825n<Object> abstractC34825nM103736M = key == null ? abstractC34812a0.m103736M(this.f342733i, this.f342730f) : this.f342735k;
        Object value = entry.getValue();
        if (value != null) {
            abstractC34825nM262236y = this.f342736l;
            if (abstractC34825nM262236y == null) {
                Class<?> cls = value.getClass();
                AbstractC34825n<Object> abstractC34825nMo262250j = this.f342738n.mo262250j(cls);
                abstractC34825nM262236y = abstractC34825nMo262250j == null ? this.f342734j.mo104060x() ? m262236y(this.f342738n, abstractC34812a0.m103726C(this.f342734j, cls), abstractC34812a0) : m262237z(this.f342738n, cls, abstractC34812a0) : abstractC34825nMo262250j;
            }
            Object obj = this.f342739o;
            if (obj != null && ((obj == f342729q && abstractC34825nM262236y.mo104079d(abstractC34812a0, value)) || this.f342739o.equals(value))) {
                return;
            }
        } else if (this.f342740p) {
            return;
        } else {
            abstractC34825nM262236y = abstractC34812a0.m103751b0();
        }
        abstractC34825nM103736M.mo74322f(key, abstractC6655f, abstractC34812a0);
        try {
            if (abstractC68912h == null) {
                abstractC34825nM262236y.mo74322f(value, abstractC6655f, abstractC34812a0);
            } else {
                abstractC34825nM262236y.mo74331g(value, abstractC6655f, abstractC34812a0, abstractC68912h);
            }
        } catch (Exception e14) {
            m268995v(abstractC34812a0, e14, entry, "" + key);
        }
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public void mo74331g(Map.Entry<?, ?> entry, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h) throws IOException {
        abstractC6655f.mo28906z(entry);
        C18756c c18756cMo215325g = abstractC68912h.mo215325g(abstractC6655f, abstractC68912h.m215322d(entry, EnumC6659j.START_OBJECT));
        m262232D(entry, abstractC6655f, abstractC34812a0);
        abstractC68912h.mo215326h(abstractC6655f, c18756cMo215325g);
    }

    /* renamed from: F */
    public C83054h m262234F(Object obj, boolean z14) {
        return (this.f342739o == obj && this.f342740p == z14) ? this : new C83054h(this, this.f342730f, this.f342737m, this.f342735k, this.f342736l, obj, z14);
    }

    /* renamed from: G */
    public C83054h m262235G(InterfaceC34815d interfaceC34815d, AbstractC34825n<?> abstractC34825n, AbstractC34825n<?> abstractC34825n2, Object obj, boolean z14) {
        return new C83054h(this, interfaceC34815d, this.f342737m, abstractC34825n, abstractC34825n2, obj, z14);
    }

    @Override // wj3.InterfaceC79581i
    /* renamed from: a */
    public AbstractC34825n<?> mo74321a(AbstractC34812a0 abstractC34812a0, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        AbstractC34825n<Object> abstractC34825nMo103778v0;
        AbstractC34825n<?> abstractC34825nMo103778v02;
        C83054h c83054h;
        InterfaceC34815d interfaceC34815d2;
        Object obj;
        InterfaceC1160r.b bVarMo103894b;
        InterfaceC1160r.a aVarM3703f;
        AbstractC34813b abstractC34813bM103748Y = abstractC34812a0.m103748Y();
        Object objM3851b = null;
        AbstractC60351j abstractC60351jMo103893a = interfaceC34815d == null ? null : interfaceC34815d.mo103893a();
        if (abstractC60351jMo103893a == null || abstractC34813bM103748Y == null) {
            abstractC34825nMo103778v0 = null;
            abstractC34825nMo103778v02 = null;
        } else {
            Object objMo103853w = abstractC34813bM103748Y.mo103853w(abstractC60351jMo103893a);
            abstractC34825nMo103778v02 = objMo103853w != null ? abstractC34812a0.mo103778v0(abstractC60351jMo103893a, objMo103853w) : null;
            Object objMo103823g = abstractC34813bM103748Y.mo103823g(abstractC60351jMo103893a);
            abstractC34825nMo103778v0 = objMo103823g != null ? abstractC34812a0.mo103778v0(abstractC60351jMo103893a, objMo103823g) : null;
        }
        if (abstractC34825nMo103778v0 == null) {
            abstractC34825nMo103778v0 = this.f342736l;
        }
        AbstractC34825n<?> abstractC34825nM268987n = m268987n(abstractC34812a0, interfaceC34815d, abstractC34825nMo103778v0);
        if (abstractC34825nM268987n == null && this.f342731g && !this.f342734j.m104027J()) {
            abstractC34825nM268987n = abstractC34812a0.m103732I(this.f342734j, interfaceC34815d);
        }
        AbstractC34825n<?> abstractC34825n = abstractC34825nM268987n;
        if (abstractC34825nMo103778v02 == null) {
            abstractC34825nMo103778v02 = this.f342735k;
        }
        AbstractC34825n<?> abstractC34825nM103734K = abstractC34825nMo103778v02 == null ? abstractC34812a0.m103734K(this.f342733i, interfaceC34815d) : abstractC34812a0.m103760k0(abstractC34825nMo103778v02, interfaceC34815d);
        Object obj2 = this.f342739o;
        boolean zMo103764m0 = this.f342740p;
        if (interfaceC34815d == null || (bVarMo103894b = interfaceC34815d.mo103894b(abstractC34812a0.mo103761l(), null)) == null || (aVarM3703f = bVarMo103894b.m3703f()) == InterfaceC1160r.a.USE_DEFAULTS) {
            c83054h = this;
            interfaceC34815d2 = interfaceC34815d;
            obj = obj2;
        } else {
            int i14 = a.f342741a[aVarM3703f.ordinal()];
            zMo103764m0 = true;
            if (i14 == 1) {
                objM3851b = C1260e.m3851b(this.f342734j);
                if (objM3851b != null && objM3851b.getClass().isArray()) {
                    objM3851b = C1258c.m3833a(objM3851b);
                }
            } else if (i14 != 2) {
                if (i14 == 3) {
                    objM3851b = f342729q;
                } else if (i14 == 4) {
                    objM3851b = abstractC34812a0.mo103762l0(null, bVarMo103894b.m3702e());
                    if (objM3851b != null) {
                        zMo103764m0 = abstractC34812a0.mo103764m0(objM3851b);
                    }
                } else if (i14 != 5) {
                    zMo103764m0 = false;
                }
            } else if (this.f342734j.mo49469b()) {
                objM3851b = f342729q;
            }
            c83054h = this;
            interfaceC34815d2 = interfaceC34815d;
            obj = objM3851b;
        }
        return c83054h.m262235G(interfaceC34815d2, abstractC34825nM103734K, abstractC34825n, obj, zMo103764m0);
    }

    @Override // wj3.AbstractC79580h
    /* renamed from: w */
    public AbstractC79580h<?> mo250869w(AbstractC68912h abstractC68912h) {
        return new C83054h(this, this.f342730f, abstractC68912h, this.f342735k, this.f342736l, this.f342739o, this.f342740p);
    }

    /* renamed from: y */
    public final AbstractC34825n<Object> m262236y(AbstractC83057k abstractC83057k, AbstractC34821j abstractC34821j, AbstractC34812a0 abstractC34812a0) throws JsonMappingException {
        AbstractC83057k.d dVarM262247g = abstractC83057k.m262247g(abstractC34821j, abstractC34812a0, this.f342730f);
        AbstractC83057k abstractC83057k2 = dVarM262247g.f342757b;
        if (abstractC83057k != abstractC83057k2) {
            this.f342738n = abstractC83057k2;
        }
        return dVarM262247g.f342756a;
    }

    /* renamed from: z */
    public final AbstractC34825n<Object> m262237z(AbstractC83057k abstractC83057k, Class<?> cls, AbstractC34812a0 abstractC34812a0) throws JsonMappingException {
        AbstractC83057k.d dVarM262248h = abstractC83057k.m262248h(cls, abstractC34812a0, this.f342730f);
        AbstractC83057k abstractC83057k2 = dVarM262248h.f342757b;
        if (abstractC83057k != abstractC83057k2) {
            this.f342738n = abstractC83057k2;
        }
        return dVarM262248h.f342756a;
    }

    public C83054h(C83054h c83054h, InterfaceC34815d interfaceC34815d, AbstractC68912h abstractC68912h, AbstractC34825n<?> abstractC34825n, AbstractC34825n<?> abstractC34825n2, Object obj, boolean z14) {
        super(Map.class, false);
        this.f342732h = c83054h.f342732h;
        this.f342733i = c83054h.f342733i;
        this.f342734j = c83054h.f342734j;
        this.f342731g = c83054h.f342731g;
        this.f342737m = c83054h.f342737m;
        this.f342735k = abstractC34825n;
        this.f342736l = abstractC34825n2;
        this.f342738n = AbstractC83057k.m262241c();
        this.f342730f = c83054h.f342730f;
        this.f342739o = obj;
        this.f342740p = z14;
    }
}
