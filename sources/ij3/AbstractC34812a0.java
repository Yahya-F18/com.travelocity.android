package ij3;

import aj3.AbstractC1147k0;
import aj3.InterfaceC1146k;
import aj3.InterfaceC1160r;
import ak3.C1263h;
import ak3.C1280y;
import bj3.AbstractC6655f;
import bj3.AbstractC6660k;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.exc.InvalidDefinitionException;
import com.fasterxml.jackson.databind.exc.InvalidTypeIdException;
import java.io.IOException;
import java.text.DateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kj3.AbstractC40604j;
import pj3.AbstractC60335b;
import pj3.AbstractC60362t;
import sj3.AbstractC68912h;
import wj3.AbstractC79583k;
import wj3.AbstractC79589q;
import wj3.C79588p;
import wj3.InterfaceC79581i;
import wj3.InterfaceC79587o;
import xj3.C83049c;
import xj3.C83058l;
import xj3.C83061o;
import xj3.C83062p;
import xj3.C83066t;
import yj3.C85644v;
import zj3.C87928o;

/* compiled from: SerializerProvider.java */
/* renamed from: ij3.a0 */
/* loaded from: classes10.dex */
public abstract class AbstractC34812a0 extends AbstractC34816e {

    /* renamed from: p */
    public static final AbstractC34825n<Object> f132334p = new C83049c("Null key for a Map not allowed in JSON (use a converting NullKeySerializer?)");

    /* renamed from: q */
    public static final AbstractC34825n<Object> f132335q = new C83062p();

    /* renamed from: d */
    public final C34836y f132336d;

    /* renamed from: e */
    public final Class<?> f132337e;

    /* renamed from: f */
    public final AbstractC79589q f132338f;

    /* renamed from: g */
    public final C79588p f132339g;

    /* renamed from: h */
    public transient AbstractC40604j f132340h;

    /* renamed from: i */
    public AbstractC34825n<Object> f132341i;

    /* renamed from: j */
    public AbstractC34825n<Object> f132342j;

    /* renamed from: k */
    public AbstractC34825n<Object> f132343k;

    /* renamed from: l */
    public AbstractC34825n<Object> f132344l;

    /* renamed from: m */
    public final C83058l f132345m;

    /* renamed from: n */
    public DateFormat f132346n;

    /* renamed from: o */
    public final boolean f132347o;

    public AbstractC34812a0() {
        this.f132341i = f132335q;
        this.f132343k = C85644v.f353251f;
        this.f132344l = f132334p;
        this.f132336d = null;
        this.f132338f = null;
        this.f132339g = new C79588p();
        this.f132345m = null;
        this.f132337e = null;
        this.f132340h = null;
        this.f132347o = true;
    }

    /* renamed from: A */
    public C1280y m103724A(AbstractC6660k abstractC6660k) {
        return new C1280y(abstractC6660k, false);
    }

    /* renamed from: B */
    public final boolean m103725B() {
        return this.f132336d.m121993b();
    }

    /* renamed from: C */
    public AbstractC34821j m103726C(AbstractC34821j abstractC34821j, Class<?> cls) throws IllegalArgumentException {
        return abstractC34821j.m104062z(cls) ? abstractC34821j : mo103761l().m121984A().m276591H(abstractC34821j, cls, true);
    }

    /* renamed from: D */
    public void m103727D(long j14, AbstractC6655f abstractC6655f) throws IOException {
        if (m103767o0(EnumC34837z.WRITE_DATE_KEYS_AS_TIMESTAMPS)) {
            abstractC6655f.mo4102z0(String.valueOf(j14));
        } else {
            abstractC6655f.mo4102z0(m103779w().format(new Date(j14)));
        }
    }

    /* renamed from: E */
    public void m103728E(Date date, AbstractC6655f abstractC6655f) throws IOException {
        if (m103767o0(EnumC34837z.WRITE_DATE_KEYS_AS_TIMESTAMPS)) {
            abstractC6655f.mo4102z0(String.valueOf(date.getTime()));
        } else {
            abstractC6655f.mo4102z0(m103779w().format(date));
        }
    }

    /* renamed from: F */
    public final void m103729F(Date date, AbstractC6655f abstractC6655f) throws IOException {
        if (m103767o0(EnumC34837z.WRITE_DATES_AS_TIMESTAMPS)) {
            abstractC6655f.mo4057L0(date.getTime());
        } else {
            abstractC6655f.mo4094s1(m103779w().format(date));
        }
    }

    /* renamed from: G */
    public final void m103730G(AbstractC6655f abstractC6655f) throws IOException {
        if (this.f132347o) {
            abstractC6655f.mo4044C0();
        } else {
            this.f132343k.mo74322f(null, abstractC6655f, this);
        }
    }

    /* renamed from: H */
    public final void m103731H(Object obj, AbstractC6655f abstractC6655f) throws IOException {
        if (obj != null) {
            m103742S(obj.getClass(), true, null).mo74322f(obj, abstractC6655f, this);
        } else if (this.f132347o) {
            abstractC6655f.mo4044C0();
        } else {
            this.f132343k.mo74322f(null, abstractC6655f, this);
        }
    }

    /* renamed from: I */
    public AbstractC34825n<Object> m103732I(AbstractC34821j abstractC34821j, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        AbstractC34825n<Object> abstractC34825nM262255e = this.f132345m.m262255e(abstractC34821j);
        return (abstractC34825nM262255e == null && (abstractC34825nM262255e = this.f132339g.m250897i(abstractC34821j)) == null && (abstractC34825nM262255e = m103773t(abstractC34821j)) == null) ? m103758i0(abstractC34821j.m104054r()) : m103760k0(abstractC34825nM262255e, interfaceC34815d);
    }

    /* renamed from: J */
    public AbstractC34825n<Object> m103733J(Class<?> cls, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        AbstractC34825n<Object> abstractC34825nM262256f = this.f132345m.m262256f(cls);
        return (abstractC34825nM262256f == null && (abstractC34825nM262256f = this.f132339g.m250898j(cls)) == null && (abstractC34825nM262256f = this.f132339g.m250897i(this.f132336d.m121995e(cls))) == null && (abstractC34825nM262256f = m103775u(cls)) == null) ? m103758i0(cls) : m103760k0(abstractC34825nM262256f, interfaceC34815d);
    }

    /* renamed from: K */
    public AbstractC34825n<Object> m103734K(AbstractC34821j abstractC34821j, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        return m103781x(this.f132338f.mo250770a(this, abstractC34821j, this.f132342j), interfaceC34815d);
    }

    /* renamed from: L */
    public AbstractC34825n<Object> m103735L(Class<?> cls, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        return m103734K(this.f132336d.m121995e(cls), interfaceC34815d);
    }

    /* renamed from: M */
    public AbstractC34825n<Object> m103736M(AbstractC34821j abstractC34821j, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        return this.f132344l;
    }

    /* renamed from: N */
    public AbstractC34825n<Object> m103737N(InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        return this.f132343k;
    }

    /* renamed from: O */
    public abstract C83066t mo103738O(Object obj, AbstractC1147k0<?> abstractC1147k0);

    /* renamed from: P */
    public AbstractC34825n<Object> m103739P(AbstractC34821j abstractC34821j, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        AbstractC34825n<Object> abstractC34825nM262255e = this.f132345m.m262255e(abstractC34821j);
        return (abstractC34825nM262255e == null && (abstractC34825nM262255e = this.f132339g.m250897i(abstractC34821j)) == null && (abstractC34825nM262255e = m103773t(abstractC34821j)) == null) ? m103758i0(abstractC34821j.m104054r()) : m103759j0(abstractC34825nM262255e, interfaceC34815d);
    }

    /* renamed from: Q */
    public AbstractC34825n<Object> m103740Q(Class<?> cls, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        AbstractC34825n<Object> abstractC34825nM262256f = this.f132345m.m262256f(cls);
        return (abstractC34825nM262256f == null && (abstractC34825nM262256f = this.f132339g.m250898j(cls)) == null && (abstractC34825nM262256f = this.f132339g.m250897i(this.f132336d.m121995e(cls))) == null && (abstractC34825nM262256f = m103775u(cls)) == null) ? m103758i0(cls) : m103759j0(abstractC34825nM262256f, interfaceC34815d);
    }

    /* renamed from: R */
    public AbstractC34825n<Object> m103741R(AbstractC34821j abstractC34821j, boolean z14, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        AbstractC34825n<Object> abstractC34825nM262253c = this.f132345m.m262253c(abstractC34821j);
        if (abstractC34825nM262253c != null) {
            return abstractC34825nM262253c;
        }
        AbstractC34825n<Object> abstractC34825nM250895g = this.f132339g.m250895g(abstractC34821j);
        if (abstractC34825nM250895g != null) {
            return abstractC34825nM250895g;
        }
        AbstractC34825n<Object> abstractC34825nM103744U = m103744U(abstractC34821j, interfaceC34815d);
        AbstractC68912h abstractC68912hMo250771c = this.f132338f.mo250771c(this.f132336d, abstractC34821j);
        if (abstractC68912hMo250771c != null) {
            abstractC34825nM103744U = new C83061o(abstractC68912hMo250771c.mo215319a(interfaceC34815d), abstractC34825nM103744U);
        }
        if (z14) {
            this.f132339g.m250892d(abstractC34821j, abstractC34825nM103744U);
        }
        return abstractC34825nM103744U;
    }

    /* renamed from: S */
    public AbstractC34825n<Object> m103742S(Class<?> cls, boolean z14, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        AbstractC34825n<Object> abstractC34825nM262254d = this.f132345m.m262254d(cls);
        if (abstractC34825nM262254d != null) {
            return abstractC34825nM262254d;
        }
        AbstractC34825n<Object> abstractC34825nM250896h = this.f132339g.m250896h(cls);
        if (abstractC34825nM250896h != null) {
            return abstractC34825nM250896h;
        }
        AbstractC34825n<Object> abstractC34825nM103746W = m103746W(cls, interfaceC34815d);
        AbstractC79589q abstractC79589q = this.f132338f;
        C34836y c34836y = this.f132336d;
        AbstractC68912h abstractC68912hMo250771c = abstractC79589q.mo250771c(c34836y, c34836y.m121995e(cls));
        if (abstractC68912hMo250771c != null) {
            abstractC34825nM103746W = new C83061o(abstractC68912hMo250771c.mo215319a(interfaceC34815d), abstractC34825nM103746W);
        }
        if (z14) {
            this.f132339g.m250893e(cls, abstractC34825nM103746W);
        }
        return abstractC34825nM103746W;
    }

    /* renamed from: T */
    public AbstractC34825n<Object> m103743T(AbstractC34821j abstractC34821j) throws JsonMappingException {
        AbstractC34825n<Object> abstractC34825nM262255e = this.f132345m.m262255e(abstractC34821j);
        return (abstractC34825nM262255e == null && (abstractC34825nM262255e = this.f132339g.m250897i(abstractC34821j)) == null && (abstractC34825nM262255e = m103773t(abstractC34821j)) == null) ? m103758i0(abstractC34821j.m104054r()) : abstractC34825nM262255e;
    }

    /* renamed from: U */
    public AbstractC34825n<Object> m103744U(AbstractC34821j abstractC34821j, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        if (abstractC34821j == null) {
            m103774t0("Null passed for `valueType` of `findValueSerializer()`", new Object[0]);
        }
        AbstractC34825n<Object> abstractC34825nM262255e = this.f132345m.m262255e(abstractC34821j);
        return (abstractC34825nM262255e == null && (abstractC34825nM262255e = this.f132339g.m250897i(abstractC34821j)) == null && (abstractC34825nM262255e = m103773t(abstractC34821j)) == null) ? m103758i0(abstractC34821j.m104054r()) : m103760k0(abstractC34825nM262255e, interfaceC34815d);
    }

    /* renamed from: V */
    public AbstractC34825n<Object> m103745V(Class<?> cls) throws JsonMappingException {
        AbstractC34825n<Object> abstractC34825nM262256f = this.f132345m.m262256f(cls);
        return (abstractC34825nM262256f == null && (abstractC34825nM262256f = this.f132339g.m250898j(cls)) == null && (abstractC34825nM262256f = this.f132339g.m250897i(this.f132336d.m121995e(cls))) == null && (abstractC34825nM262256f = m103775u(cls)) == null) ? m103758i0(cls) : abstractC34825nM262256f;
    }

    /* renamed from: W */
    public AbstractC34825n<Object> m103746W(Class<?> cls, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        AbstractC34825n<Object> abstractC34825nM262256f = this.f132345m.m262256f(cls);
        return (abstractC34825nM262256f == null && (abstractC34825nM262256f = this.f132339g.m250898j(cls)) == null && (abstractC34825nM262256f = this.f132339g.m250897i(this.f132336d.m121995e(cls))) == null && (abstractC34825nM262256f = m103775u(cls)) == null) ? m103758i0(cls) : m103760k0(abstractC34825nM262256f, interfaceC34815d);
    }

    /* renamed from: X */
    public final Class<?> m103747X() {
        return this.f132337e;
    }

    /* renamed from: Y */
    public final AbstractC34813b m103748Y() {
        return this.f132336d.m121997g();
    }

    /* renamed from: Z */
    public Object m103749Z(Object obj) {
        return this.f132340h.mo121964a(obj);
    }

    @Override // ij3.AbstractC34816e
    /* renamed from: a0, reason: merged with bridge method [inline-methods] */
    public final C34836y mo103761l() {
        return this.f132336d;
    }

    /* renamed from: b0 */
    public AbstractC34825n<Object> m103751b0() {
        return this.f132343k;
    }

    /* renamed from: c0 */
    public final InterfaceC1146k.d m103752c0(Class<?> cls) {
        return this.f132336d.mo122005p(cls);
    }

    /* renamed from: d0 */
    public final InterfaceC1160r.b m103753d0(Class<?> cls) {
        return this.f132336d.mo122006q(cls);
    }

    /* renamed from: e0 */
    public final AbstractC79583k m103754e0() {
        this.f132336d.m104206h0();
        return null;
    }

    /* renamed from: f0 */
    public abstract AbstractC6655f mo103755f0();

    /* renamed from: g0 */
    public Locale m103756g0() {
        return this.f132336d.m122012w();
    }

    /* renamed from: h0 */
    public TimeZone m103757h0() {
        return this.f132336d.m122015z();
    }

    /* renamed from: i0 */
    public AbstractC34825n<Object> m103758i0(Class<?> cls) {
        return cls == Object.class ? this.f132341i : new C83062p(cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j0 */
    public AbstractC34825n<?> m103759j0(AbstractC34825n<?> abstractC34825n, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        return (abstractC34825n == 0 || !(abstractC34825n instanceof InterfaceC79581i)) ? abstractC34825n : ((InterfaceC79581i) abstractC34825n).mo74321a(this, interfaceC34815d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: k0 */
    public AbstractC34825n<?> m103760k0(AbstractC34825n<?> abstractC34825n, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        return (abstractC34825n == 0 || !(abstractC34825n instanceof InterfaceC79581i)) ? abstractC34825n : ((InterfaceC79581i) abstractC34825n).mo74321a(this, interfaceC34815d);
    }

    /* renamed from: l0 */
    public abstract Object mo103762l0(AbstractC60362t abstractC60362t, Class<?> cls) throws JsonMappingException;

    @Override // ij3.AbstractC34816e
    /* renamed from: m */
    public final C87928o mo103763m() {
        return this.f132336d.m121984A();
    }

    /* renamed from: m0 */
    public abstract boolean mo103764m0(Object obj) throws JsonMappingException;

    @Override // ij3.AbstractC34816e
    /* renamed from: n */
    public JsonMappingException mo103765n(AbstractC34821j abstractC34821j, String str, String str2) {
        return InvalidTypeIdException.m49498x(null, m103898a(String.format("Could not resolve type id '%s' as a subtype of %s", str, C1263h.m3860G(abstractC34821j)), str2), abstractC34821j, str);
    }

    /* renamed from: n0 */
    public final boolean m103766n0(EnumC34827p enumC34827p) {
        return this.f132336d.m121989F(enumC34827p);
    }

    /* renamed from: o0 */
    public final boolean m103767o0(EnumC34837z enumC34837z) {
        return this.f132336d.m104209k0(enumC34837z);
    }

    @Deprecated
    /* renamed from: p0 */
    public JsonMappingException m103768p0(String str, Object... objArr) {
        return JsonMappingException.m49473h(mo103755f0(), m103899b(str, objArr));
    }

    @Override // ij3.AbstractC34816e
    /* renamed from: q */
    public <T> T mo103769q(AbstractC34821j abstractC34821j, String str) throws JsonMappingException {
        throw InvalidDefinitionException.m49493v(mo103755f0(), str, abstractC34821j);
    }

    /* renamed from: q0 */
    public <T> T m103770q0(Class<?> cls, String str, Throwable th4) throws JsonMappingException {
        throw InvalidDefinitionException.m49493v(mo103755f0(), str, m103906i(cls)).m49486q(th4);
    }

    /* renamed from: r0 */
    public <T> T m103771r0(AbstractC34814c abstractC34814c, AbstractC60362t abstractC60362t, String str, Object... objArr) throws JsonMappingException {
        throw InvalidDefinitionException.m49492u(mo103755f0(), String.format("Invalid definition for property %s (of type %s): %s", abstractC60362t != null ? m103900c(abstractC60362t.getName()) : "N/A", abstractC34814c != null ? C1263h.m3877X(abstractC34814c.m103883q()) : "N/A", m103899b(str, objArr)), abstractC34814c, abstractC60362t);
    }

    /* renamed from: s0 */
    public <T> T m103772s0(AbstractC34814c abstractC34814c, String str, Object... objArr) throws JsonMappingException {
        throw InvalidDefinitionException.m49492u(mo103755f0(), String.format("Invalid type definition for type %s: %s", abstractC34814c != null ? C1263h.m3877X(abstractC34814c.m103883q()) : "N/A", m103899b(str, objArr)), abstractC34814c, null);
    }

    /* renamed from: t */
    public AbstractC34825n<Object> m103773t(AbstractC34821j abstractC34821j) throws JsonMappingException {
        AbstractC34825n<Object> abstractC34825nM103777v;
        try {
            abstractC34825nM103777v = m103777v(abstractC34821j);
        } catch (IllegalArgumentException e14) {
            m103776u0(e14, C1263h.m3908o(e14), new Object[0]);
            abstractC34825nM103777v = null;
        }
        if (abstractC34825nM103777v != null) {
            this.f132339g.m250890b(abstractC34821j, abstractC34825nM103777v, this);
        }
        return abstractC34825nM103777v;
    }

    /* renamed from: t0 */
    public void m103774t0(String str, Object... objArr) throws JsonMappingException {
        throw m103768p0(str, objArr);
    }

    /* renamed from: u */
    public AbstractC34825n<Object> m103775u(Class<?> cls) throws JsonMappingException {
        AbstractC34825n<Object> abstractC34825nM103777v;
        AbstractC34821j abstractC34821jM121995e = this.f132336d.m121995e(cls);
        try {
            abstractC34825nM103777v = m103777v(abstractC34821jM121995e);
        } catch (IllegalArgumentException e14) {
            mo103769q(abstractC34821jM121995e, C1263h.m3908o(e14));
            abstractC34825nM103777v = null;
        }
        if (abstractC34825nM103777v != null) {
            this.f132339g.m250891c(cls, abstractC34821jM121995e, abstractC34825nM103777v, this);
        }
        return abstractC34825nM103777v;
    }

    /* renamed from: u0 */
    public void m103776u0(Throwable th4, String str, Object... objArr) throws JsonMappingException {
        throw JsonMappingException.m49474i(mo103755f0(), m103899b(str, objArr), th4);
    }

    /* renamed from: v */
    public AbstractC34825n<Object> m103777v(AbstractC34821j abstractC34821j) throws JsonMappingException {
        return this.f132338f.mo250853b(this, abstractC34821j);
    }

    /* renamed from: v0 */
    public abstract AbstractC34825n<Object> mo103778v0(AbstractC60335b abstractC60335b, Object obj) throws JsonMappingException;

    /* renamed from: w */
    public final DateFormat m103779w() {
        DateFormat dateFormat = this.f132346n;
        if (dateFormat != null) {
            return dateFormat;
        }
        DateFormat dateFormat2 = (DateFormat) this.f132336d.m122001l().clone();
        this.f132346n = dateFormat2;
        return dateFormat2;
    }

    /* renamed from: w0 */
    public AbstractC34812a0 m103780w0(Object obj, Object obj2) {
        this.f132340h = this.f132340h.mo121965c(obj, obj2);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: x */
    public AbstractC34825n<Object> m103781x(AbstractC34825n<?> abstractC34825n, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        if (abstractC34825n instanceof InterfaceC79587o) {
            ((InterfaceC79587o) abstractC34825n).mo250888b(this);
        }
        return m103760k0(abstractC34825n, interfaceC34815d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: y */
    public AbstractC34825n<Object> m103782y(AbstractC34825n<?> abstractC34825n) throws JsonMappingException {
        if (abstractC34825n instanceof InterfaceC79587o) {
            ((InterfaceC79587o) abstractC34825n).mo250888b(this);
        }
        return abstractC34825n;
    }

    /* renamed from: z */
    public void m103783z(Object obj, AbstractC34821j abstractC34821j) throws IOException {
        if (abstractC34821j.m104029L() && C1263h.m3909o0(abstractC34821j.m104054r()).isAssignableFrom(obj.getClass())) {
            return;
        }
        mo103769q(abstractC34821j, String.format("Incompatible types: declared root type (%s) vs %s", abstractC34821j, C1263h.m3894h(obj)));
    }

    public AbstractC34812a0(AbstractC34812a0 abstractC34812a0, C34836y c34836y, AbstractC79589q abstractC79589q) {
        this.f132341i = f132335q;
        this.f132343k = C85644v.f353251f;
        AbstractC34825n<Object> abstractC34825n = f132334p;
        this.f132344l = abstractC34825n;
        this.f132338f = abstractC79589q;
        this.f132336d = c34836y;
        C79588p c79588p = abstractC34812a0.f132339g;
        this.f132339g = c79588p;
        this.f132341i = abstractC34812a0.f132341i;
        this.f132342j = abstractC34812a0.f132342j;
        AbstractC34825n<Object> abstractC34825n2 = abstractC34812a0.f132343k;
        this.f132343k = abstractC34825n2;
        this.f132344l = abstractC34812a0.f132344l;
        this.f132347o = abstractC34825n2 == abstractC34825n;
        this.f132337e = c34836y.m122018N();
        this.f132340h = c34836y.m122019O();
        this.f132345m = c79588p.m250894f();
    }
}
