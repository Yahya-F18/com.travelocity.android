package kj3;

import aj3.InterfaceC1129b0;
import aj3.InterfaceC1136f;
import aj3.InterfaceC1146k;
import aj3.InterfaceC1156p;
import aj3.InterfaceC1160r;
import aj3.InterfaceC1162s;
import ak3.C1263h;
import ak3.C1277v;
import ij3.AbstractC34813b;
import ij3.AbstractC34821j;
import ij3.C34834w;
import ij3.C34835x;
import ij3.EnumC34827p;
import java.io.Serializable;
import java.text.DateFormat;
import kj3.AbstractC40608n;
import kj3.InterfaceC40600f;
import pj3.C60339d;
import pj3.C60346g0;
import pj3.InterfaceC60352j0;
import sj3.AbstractC68908d;

/* compiled from: MapperConfigBase.java */
/* renamed from: kj3.n */
/* loaded from: classes10.dex */
public abstract class AbstractC40608n<CFG extends InterfaceC40600f, T extends AbstractC40608n<CFG, T>> extends AbstractC40607m<T> implements Serializable {

    /* renamed from: o */
    public static final AbstractC40601g f158089o = AbstractC40601g.m121943a();

    /* renamed from: p */
    public static final long f158090p = EnumC34827p.m104083i();

    /* renamed from: q */
    public static final long f158091q = (((EnumC34827p.AUTO_DETECT_FIELDS.m104085m() | EnumC34827p.AUTO_DETECT_GETTERS.m104085m()) | EnumC34827p.AUTO_DETECT_IS_GETTERS.m104085m()) | EnumC34827p.AUTO_DETECT_SETTERS.m104085m()) | EnumC34827p.AUTO_DETECT_CREATORS.m104085m();

    /* renamed from: h */
    public final C60346g0 f158092h;

    /* renamed from: i */
    public final AbstractC68908d f158093i;

    /* renamed from: j */
    public final C34834w f158094j;

    /* renamed from: k */
    public final Class<?> f158095k;

    /* renamed from: l */
    public final AbstractC40604j f158096l;

    /* renamed from: m */
    public final C1277v f158097m;

    /* renamed from: n */
    public final C40602h f158098n;

    public AbstractC40608n(C40595a c40595a, AbstractC68908d abstractC68908d, C60346g0 c60346g0, C1277v c1277v, C40602h c40602h) {
        super(c40595a, f158090p);
        this.f158092h = c60346g0;
        this.f158093i = abstractC68908d;
        this.f158097m = c1277v;
        this.f158094j = null;
        this.f158095k = null;
        this.f158096l = AbstractC40604j.m121963b();
        this.f158098n = c40602h;
    }

    /* renamed from: J */
    public abstract T mo103912J(C40595a c40595a);

    /* renamed from: K */
    public abstract T mo103913K(long j14);

    /* renamed from: L */
    public C34834w m122016L(AbstractC34821j abstractC34821j) {
        C34834w c34834w = this.f158094j;
        return c34834w != null ? c34834w : this.f158097m.m3996a(abstractC34821j, this);
    }

    /* renamed from: M */
    public C34834w m122017M(Class<?> cls) {
        C34834w c34834w = this.f158094j;
        return c34834w != null ? c34834w : this.f158097m.m3997b(cls, this);
    }

    /* renamed from: N */
    public final Class<?> m122018N() {
        return this.f158095k;
    }

    /* renamed from: O */
    public final AbstractC40604j m122019O() {
        return this.f158096l;
    }

    /* renamed from: P */
    public Boolean m122020P(Class<?> cls) {
        Boolean boolM121949g;
        AbstractC40601g abstractC40601gM121953b = this.f158098n.m121953b(cls);
        return (abstractC40601gM121953b == null || (boolM121949g = abstractC40601gM121953b.m121949g()) == null) ? this.f158098n.m121955d() : boolM121949g;
    }

    /* renamed from: Q */
    public final InterfaceC1156p.a m122021Q(Class<?> cls) {
        InterfaceC1156p.a aVarM121945c;
        AbstractC40601g abstractC40601gM121953b = this.f158098n.m121953b(cls);
        if (abstractC40601gM121953b == null || (aVarM121945c = abstractC40601gM121953b.m121945c()) == null) {
            return null;
        }
        return aVarM121945c;
    }

    /* renamed from: R */
    public final InterfaceC1156p.a m122022R(Class<?> cls, C60339d c60339d) {
        AbstractC34813b abstractC34813bM121997g = m121997g();
        return InterfaceC1156p.a.m3689l(abstractC34813bM121997g == null ? null : abstractC34813bM121997g.mo103796L(this, c60339d), m122021Q(cls));
    }

    /* renamed from: S */
    public final InterfaceC1160r.b m122023S() {
        return this.f158098n.m121954c();
    }

    /* renamed from: T */
    public final InterfaceC1162s.a m122024T(Class<?> cls, C60339d c60339d) {
        AbstractC34813b abstractC34813bM121997g = m121997g();
        if (abstractC34813bM121997g == null) {
            return null;
        }
        return abstractC34813bM121997g.mo103799O(this, c60339d);
    }

    /* renamed from: U */
    public final InterfaceC60352j0<?> m122025U() {
        InterfaceC60352j0<?> interfaceC60352j0M121957f = this.f158098n.m121957f();
        long j14 = this.f158087d;
        long j15 = f158091q;
        if ((j14 & j15) != j15) {
            if (!m121989F(EnumC34827p.AUTO_DETECT_FIELDS)) {
                interfaceC60352j0M121957f = interfaceC60352j0M121957f.mo188490j(InterfaceC1136f.c.NONE);
            }
            if (!m121989F(EnumC34827p.AUTO_DETECT_GETTERS)) {
                interfaceC60352j0M121957f = interfaceC60352j0M121957f.mo188486f(InterfaceC1136f.c.NONE);
            }
            if (!m121989F(EnumC34827p.AUTO_DETECT_IS_GETTERS)) {
                interfaceC60352j0M121957f = interfaceC60352j0M121957f.mo188483c(InterfaceC1136f.c.NONE);
            }
            if (!m121989F(EnumC34827p.AUTO_DETECT_SETTERS)) {
                interfaceC60352j0M121957f = interfaceC60352j0M121957f.mo188482b(InterfaceC1136f.c.NONE);
            }
            if (!m121989F(EnumC34827p.AUTO_DETECT_CREATORS)) {
                return interfaceC60352j0M121957f.mo188484d(InterfaceC1136f.c.NONE);
            }
        }
        return interfaceC60352j0M121957f;
    }

    /* renamed from: V */
    public final C34834w m122026V() {
        return this.f158094j;
    }

    /* renamed from: W */
    public final AbstractC68908d m122027W() {
        return this.f158093i;
    }

    /* renamed from: X */
    public final T m122028X(C34835x c34835x) {
        return (T) mo103912J(this.f158088e.m121937r(c34835x));
    }

    /* renamed from: Y */
    public T m122029Y(DateFormat dateFormat) {
        return (T) mo103912J(this.f158088e.m121936q(dateFormat));
    }

    /* renamed from: Z */
    public abstract T mo103914Z(AbstractC40604j abstractC40604j);

    @Override // pj3.AbstractC60363u.a
    /* renamed from: a */
    public final Class<?> mo122030a(Class<?> cls) {
        return this.f158092h.mo122030a(cls);
    }

    /* renamed from: a0 */
    public final T m122031a0(EnumC34827p... enumC34827pArr) {
        long jM104085m = this.f158087d;
        for (EnumC34827p enumC34827p : enumC34827pArr) {
            jM104085m |= enumC34827p.m104085m();
        }
        return jM104085m == this.f158087d ? this : (T) mo103913K(jM104085m);
    }

    /* renamed from: b0 */
    public T m122032b0(Object obj, Object obj2) {
        return (T) mo103914Z(m122019O().mo121966d(obj, obj2));
    }

    /* renamed from: c0 */
    public final T m122033c0(EnumC34827p... enumC34827pArr) {
        long j14 = this.f158087d;
        for (EnumC34827p enumC34827p : enumC34827pArr) {
            j14 &= ~enumC34827p.m104085m();
        }
        return j14 == this.f158087d ? this : (T) mo103913K(j14);
    }

    @Override // kj3.AbstractC40607m
    /* renamed from: j */
    public final AbstractC40601g mo122000j(Class<?> cls) {
        AbstractC40601g abstractC40601gM121953b = this.f158098n.m121953b(cls);
        return abstractC40601gM121953b == null ? f158089o : abstractC40601gM121953b;
    }

    @Override // kj3.AbstractC40607m
    /* renamed from: m */
    public final InterfaceC1160r.b mo122002m(Class<?> cls, Class<?> cls2) {
        InterfaceC1160r.b bVarM121947e = mo122000j(cls2).m121947e();
        InterfaceC1160r.b bVarMo122006q = mo122006q(cls);
        return bVarMo122006q == null ? bVarM121947e : bVarMo122006q.m3708n(bVarM121947e);
    }

    @Override // kj3.AbstractC40607m
    /* renamed from: o */
    public Boolean mo122004o() {
        return this.f158098n.m121955d();
    }

    @Override // kj3.AbstractC40607m
    /* renamed from: p */
    public final InterfaceC1146k.d mo122005p(Class<?> cls) {
        return this.f158098n.m121952a(cls);
    }

    @Override // kj3.AbstractC40607m
    /* renamed from: q */
    public final InterfaceC1160r.b mo122006q(Class<?> cls) {
        InterfaceC1160r.b bVarM121946d = mo122000j(cls).m121946d();
        InterfaceC1160r.b bVarM122023S = m122023S();
        return bVarM122023S == null ? bVarM121946d : bVarM122023S.m3708n(bVarM121946d);
    }

    @Override // kj3.AbstractC40607m
    /* renamed from: s */
    public final InterfaceC1129b0.a mo122008s() {
        return this.f158098n.m121956e();
    }

    @Override // kj3.AbstractC40607m
    /* renamed from: u */
    public final InterfaceC60352j0<?> mo122010u(Class<?> cls, C60339d c60339d) {
        InterfaceC60352j0<?> interfaceC60352j0M188493p = C1263h.m3866M(cls) ? InterfaceC60352j0.a.m188493p() : m122025U();
        AbstractC34813b abstractC34813bM121997g = m121997g();
        if (abstractC34813bM121997g != null) {
            interfaceC60352j0M188493p = abstractC34813bM121997g.mo103819e(c60339d, interfaceC60352j0M188493p);
        }
        AbstractC40601g abstractC40601gM121953b = this.f158098n.m121953b(cls);
        return abstractC40601gM121953b != null ? interfaceC60352j0M188493p.mo188491l(abstractC40601gM121953b.m121951i()) : interfaceC60352j0M188493p;
    }

    public AbstractC40608n(AbstractC40608n<CFG, T> abstractC40608n, C40595a c40595a) {
        super(abstractC40608n, c40595a);
        this.f158092h = abstractC40608n.f158092h;
        this.f158093i = abstractC40608n.f158093i;
        this.f158097m = abstractC40608n.f158097m;
        this.f158094j = abstractC40608n.f158094j;
        this.f158095k = abstractC40608n.f158095k;
        this.f158096l = abstractC40608n.f158096l;
        this.f158098n = abstractC40608n.f158098n;
    }

    public AbstractC40608n(AbstractC40608n<CFG, T> abstractC40608n, long j14) {
        super(abstractC40608n, j14);
        this.f158092h = abstractC40608n.f158092h;
        this.f158093i = abstractC40608n.f158093i;
        this.f158097m = abstractC40608n.f158097m;
        this.f158094j = abstractC40608n.f158094j;
        this.f158095k = abstractC40608n.f158095k;
        this.f158096l = abstractC40608n.f158096l;
        this.f158098n = abstractC40608n.f158098n;
    }

    public AbstractC40608n(AbstractC40608n<CFG, T> abstractC40608n, AbstractC40604j abstractC40604j) {
        super(abstractC40608n);
        this.f158092h = abstractC40608n.f158092h;
        this.f158093i = abstractC40608n.f158093i;
        this.f158097m = abstractC40608n.f158097m;
        this.f158094j = abstractC40608n.f158094j;
        this.f158095k = abstractC40608n.f158095k;
        this.f158096l = abstractC40604j;
        this.f158098n = abstractC40608n.f158098n;
    }
}
