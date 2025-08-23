package ij3;

import ak3.C1263h;
import ak3.C1277v;
import ak3.C1279x;
import ak3.C1280y;
import bj3.AbstractC6655f;
import bj3.AbstractC6657h;
import bj3.AbstractC6660k;
import bj3.C6651b;
import bj3.C6654e;
import bj3.EnumC6653d;
import bj3.EnumC6659j;
import bj3.InterfaceC6652c;
import bj3.InterfaceC6667r;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.AbstractC18755b;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.exc.MismatchedInputException;
import hj3.C32259c;
import ij3.AbstractC34829r;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.text.DateFormat;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kj3.C40595a;
import kj3.C40598d;
import kj3.C40602h;
import lj3.AbstractC44134g;
import lj3.AbstractC44139l;
import lj3.AbstractC44142o;
import lj3.C44133f;
import lj3.InterfaceC44143p;
import lj3.InterfaceC44144q;
import lj3.InterfaceC44151x;
import pj3.AbstractC60363u;
import pj3.C60346g0;
import pj3.C60361s;
import pj3.C60366x;
import pj3.C60367y;
import sj3.AbstractC68908d;
import sj3.C68906b;
import tj3.C72731l;
import tj3.C72733n;
import vj3.C77863a;
import vj3.C77874l;
import vj3.C77882t;
import vj3.C77884v;
import wj3.AbstractC79579g;
import wj3.AbstractC79582j;
import wj3.AbstractC79589q;
import wj3.C79578f;
import wj3.InterfaceC79590r;
import zj3.C87928o;

/* compiled from: ObjectMapper.java */
/* renamed from: ij3.s */
/* loaded from: classes10.dex */
public class C34830s extends AbstractC6660k implements Serializable {

    /* renamed from: q */
    public static final AbstractC34813b f132455q;

    /* renamed from: r */
    public static final C40595a f132456r;
    private static final long serialVersionUID = 2;

    /* renamed from: d */
    public final C6654e f132457d;

    /* renamed from: e */
    public C87928o f132458e;

    /* renamed from: f */
    public AbstractC68908d f132459f;

    /* renamed from: g */
    public final C40602h f132460g;

    /* renamed from: h */
    public final C40598d f132461h;

    /* renamed from: i */
    public C60346g0 f132462i;

    /* renamed from: j */
    public C34836y f132463j;

    /* renamed from: k */
    public AbstractC79582j f132464k;

    /* renamed from: l */
    public AbstractC79589q f132465l;

    /* renamed from: m */
    public C34817f f132466m;

    /* renamed from: n */
    public AbstractC44139l f132467n;

    /* renamed from: o */
    public Set<Object> f132468o;

    /* renamed from: p */
    public final ConcurrentHashMap<AbstractC34821j, AbstractC34822k<Object>> f132469p;

    /* compiled from: ObjectMapper.java */
    /* renamed from: ij3.s$a */
    public class a implements AbstractC34829r.a {
        public a() {
        }

        @Override // ij3.AbstractC34829r.a
        /* renamed from: a */
        public void mo104091a(C68906b... c68906bArr) {
            C34830s.this.m104112L(c68906bArr);
        }

        @Override // ij3.AbstractC34829r.a
        /* renamed from: b */
        public void mo104092b(InterfaceC79590r interfaceC79590r) {
            C34830s c34830s = C34830s.this;
            c34830s.f132465l = c34830s.f132465l.mo250773e(interfaceC79590r);
        }

        @Override // ij3.AbstractC34829r.a
        /* renamed from: c */
        public void mo104093c(C34835x c34835x) {
            C34830s.this.m104114N(c34835x);
        }

        @Override // ij3.AbstractC34829r.a
        /* renamed from: d */
        public void mo104094d(AbstractC44134g abstractC44134g) {
            AbstractC44142o abstractC44142oMo138715q = C34830s.this.f132467n.f132372e.mo138715q(abstractC44134g);
            C34830s c34830s = C34830s.this;
            c34830s.f132467n = c34830s.f132467n.mo138882d1(abstractC44142oMo138715q);
        }

        @Override // ij3.AbstractC34829r.a
        /* renamed from: e */
        public void mo104095e(InterfaceC44143p interfaceC44143p) {
            AbstractC44142o abstractC44142oMo138713o = C34830s.this.f132467n.f132372e.mo138713o(interfaceC44143p);
            C34830s c34830s = C34830s.this;
            c34830s.f132467n = c34830s.f132467n.mo138882d1(abstractC44142oMo138713o);
        }

        @Override // ij3.AbstractC34829r.a
        /* renamed from: f */
        public void mo104096f(InterfaceC44144q interfaceC44144q) {
            AbstractC44142o abstractC44142oMo138714p = C34830s.this.f132467n.f132372e.mo138714p(interfaceC44144q);
            C34830s c34830s = C34830s.this;
            c34830s.f132467n = c34830s.f132467n.mo138882d1(abstractC44142oMo138714p);
        }

        @Override // ij3.AbstractC34829r.a
        /* renamed from: g */
        public void mo104097g(AbstractC79579g abstractC79579g) {
            C34830s c34830s = C34830s.this;
            c34830s.f132465l = c34830s.f132465l.mo250774f(abstractC79579g);
        }

        @Override // ij3.AbstractC34829r.a
        /* renamed from: h */
        public void mo104098h(Class<?> cls, Class<?> cls2) {
            C34830s.this.m104133p(cls, cls2);
        }

        @Override // ij3.AbstractC34829r.a
        /* renamed from: i */
        public void mo104099i(InterfaceC79590r interfaceC79590r) {
            C34830s c34830s = C34830s.this;
            c34830s.f132465l = c34830s.f132465l.mo250772d(interfaceC79590r);
        }

        @Override // ij3.AbstractC34829r.a
        /* renamed from: j */
        public void mo104100j(InterfaceC44151x interfaceC44151x) {
            AbstractC44142o abstractC44142oMo138716r = C34830s.this.f132467n.f132372e.mo138716r(interfaceC44151x);
            C34830s c34830s = C34830s.this;
            c34830s.f132467n = c34830s.f132467n.mo138882d1(abstractC44142oMo138716r);
        }
    }

    static {
        C60367y c60367y = new C60367y();
        f132455q = c60367y;
        f132456r = new C40595a(null, c60367y, null, C87928o.m276582K(), null, C1279x.f6474p, null, Locale.getDefault(), null, C6651b.m28847a(), C72731l.f293630d, new C60366x.b());
    }

    public C34830s() {
        this(null, null, null);
    }

    /* renamed from: A */
    public C34817f m104101A() {
        return this.f132466m;
    }

    /* renamed from: B */
    public C77874l m104102B() {
        return this.f132466m.m103922k0();
    }

    /* renamed from: C */
    public C34836y m104103C() {
        return this.f132463j;
    }

    /* renamed from: D */
    public AbstractC68908d m104104D() {
        return this.f132459f;
    }

    /* renamed from: E */
    public boolean m104105E(EnumC34819h enumC34819h) {
        return this.f132466m.m103929r0(enumC34819h);
    }

    /* renamed from: F */
    public boolean m104106F(EnumC34827p enumC34827p) {
        return this.f132463j.m121989F(enumC34827p);
    }

    /* renamed from: G */
    public <T extends InterfaceC6667r> T m104107G(AbstractC6657h abstractC6657h) throws IOException {
        m104120b("p", abstractC6657h);
        C34817f c34817fM104101A = m104101A();
        if (abstractC6657h.mo28929g() == null && abstractC6657h.mo4128l1() == null) {
            return null;
        }
        AbstractC34823l abstractC34823l = (AbstractC34823l) m104127i(c34817fM104101A, abstractC6657h, m104136s(AbstractC34823l.class));
        return abstractC34823l == null ? m104102B().m244826d() : abstractC34823l;
    }

    /* renamed from: H */
    public <T> T m104108H(AbstractC6657h abstractC6657h, Class<T> cls) throws IOException {
        m104120b("p", abstractC6657h);
        return (T) m104127i(m104101A(), abstractC6657h, this.f132458e.m276593J(cls));
    }

    /* renamed from: I */
    public <T> T m104109I(InputStream inputStream, AbstractC18755b<T> abstractC18755b) throws IOException {
        m104120b("src", inputStream);
        return (T) m104126h(this.f132457d.m28871t(inputStream), this.f132458e.m276592I(abstractC18755b));
    }

    /* renamed from: J */
    public C34831t m104110J(Class<?> cls) {
        return m104124f(m104101A(), this.f132458e.m276593J(cls), null, null, null);
    }

    /* renamed from: K */
    public C34830s m104111K(AbstractC34829r abstractC34829r) {
        Object objMo104089c;
        m104120b("module", abstractC34829r);
        if (abstractC34829r.mo104088b() == null) {
            throw new IllegalArgumentException("Module without defined name");
        }
        if (abstractC34829r.mo104090e() == null) {
            throw new IllegalArgumentException("Module without defined version");
        }
        Iterator<? extends AbstractC34829r> it = abstractC34829r.m104087a().iterator();
        while (it.hasNext()) {
            m104111K(it.next());
        }
        if (m104106F(EnumC34827p.IGNORE_DUPLICATE_MODULE_REGISTRATIONS) && (objMo104089c = abstractC34829r.mo104089c()) != null) {
            if (this.f132468o == null) {
                this.f132468o = new LinkedHashSet();
            }
            if (!this.f132468o.add(objMo104089c)) {
                return this;
            }
        }
        abstractC34829r.mo29008d(new a());
        return this;
    }

    /* renamed from: L */
    public void m104112L(C68906b... c68906bArr) {
        m104104D().mo215291e(c68906bArr);
    }

    /* renamed from: M */
    public C34830s m104113M(DateFormat dateFormat) {
        this.f132466m = this.f132466m.m122029Y(dateFormat);
        this.f132463j = this.f132463j.m104211m0(dateFormat);
        return this;
    }

    /* renamed from: N */
    public C34830s m104114N(C34835x c34835x) {
        this.f132463j = this.f132463j.m122028X(c34835x);
        this.f132466m = this.f132466m.m122028X(c34835x);
        return this;
    }

    /* renamed from: O */
    public AbstractC6657h m104115O(InterfaceC6667r interfaceC6667r) {
        m104120b("n", interfaceC6667r);
        return new C77884v((AbstractC34823l) interfaceC6667r, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: P */
    public <T> T m104116P(InterfaceC6667r interfaceC6667r, Class<T> cls) throws JsonProcessingException, IllegalArgumentException {
        T t14;
        if (interfaceC6667r == 0) {
            return null;
        }
        try {
            return (InterfaceC6667r.class.isAssignableFrom(cls) && cls.isAssignableFrom(interfaceC6667r.getClass())) ? interfaceC6667r : (interfaceC6667r.mo28983i() == EnumC6659j.VALUE_EMBEDDED_OBJECT && (interfaceC6667r instanceof C77882t) && ((t14 = (T) ((C77882t) interfaceC6667r).m244851F()) == null || cls.isInstance(t14))) ? t14 : (T) m104108H(m104115O(interfaceC6667r), cls);
        } catch (JsonProcessingException e14) {
            throw e14;
        } catch (IOException e15) {
            throw new IllegalArgumentException(e15.getMessage(), e15);
        }
    }

    /* renamed from: Q */
    public void m104117Q(OutputStream outputStream, Object obj) throws IOException {
        m104132o(m104140w(outputStream, EnumC6653d.UTF8), obj);
    }

    /* renamed from: R */
    public byte[] m104118R(Object obj) throws JsonProcessingException {
        try {
            C32259c c32259c = new C32259c(this.f132457d.m28866o());
            try {
                m104132o(m104140w(c32259c, EnumC6653d.UTF8), obj);
                byte[] bArrM95550v = c32259c.m95550v();
                c32259c.release();
                c32259c.close();
                return bArrM95550v;
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    try {
                        c32259c.close();
                    } catch (Throwable th6) {
                        th4.addSuppressed(th6);
                    }
                    throw th5;
                }
            }
        } catch (JsonProcessingException e14) {
            throw e14;
        } catch (IOException e15) {
            throw JsonMappingException.m49478n(e15);
        }
    }

    /* renamed from: S */
    public C34832u m104119S() {
        return m104125g(m104103C());
    }

    @Override // bj3.AbstractC6660k
    /* renamed from: a */
    public void mo28964a(AbstractC6655f abstractC6655f, Object obj) throws IOException {
        m104120b("g", abstractC6655f);
        C34836y c34836yM104103C = m104103C();
        if (c34836yM104103C.m104209k0(EnumC34837z.INDENT_OUTPUT) && abstractC6655f.m28900s() == null) {
            abstractC6655f.m28883J(c34836yM104103C.m104204f0());
        }
        if (c34836yM104103C.m104209k0(EnumC34837z.CLOSE_CLOSEABLE) && (obj instanceof Closeable)) {
            m104131n(abstractC6655f, obj, c34836yM104103C);
            return;
        }
        m104128j(c34836yM104103C).m250875E0(abstractC6655f, obj);
        if (c34836yM104103C.m104209k0(EnumC34837z.FLUSH_AFTER_WRITE_VALUE)) {
            abstractC6655f.flush();
        }
    }

    /* renamed from: b */
    public final void m104120b(String str, Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException(String.format("argument \"%s\" is null", str));
        }
    }

    /* renamed from: c */
    public Object m104121c(Object obj, AbstractC34821j abstractC34821j) throws IllegalArgumentException {
        Object objDeserialize;
        AbstractC79582j abstractC79582jM104128j = m104128j(m104103C().m104213o0(EnumC34837z.WRAP_ROOT_VALUE));
        C1280y c1280yM103724A = abstractC79582jM104128j.m103724A(this);
        if (m104105E(EnumC34819h.USE_BIG_DECIMAL_FOR_FLOATS)) {
            c1280yM103724A = c1280yM103724A.m4064Q1(true);
        }
        try {
            abstractC79582jM104128j.m250875E0(c1280yM103724A, obj);
            AbstractC6657h abstractC6657hM4054J1 = c1280yM103724A.m4054J1();
            C34817f c34817fM104101A = m104101A();
            EnumC6659j enumC6659jM104123e = m104123e(abstractC6657hM4054J1, abstractC34821j);
            if (enumC6659jM104123e == EnumC6659j.VALUE_NULL) {
                AbstractC44139l abstractC44139lM104139v = m104139v(abstractC6657hM4054J1, c34817fM104101A);
                objDeserialize = m104122d(abstractC44139lM104139v, abstractC34821j).getNullValue(abstractC44139lM104139v);
            } else if (enumC6659jM104123e == EnumC6659j.END_ARRAY || enumC6659jM104123e == EnumC6659j.END_OBJECT) {
                objDeserialize = null;
            } else {
                AbstractC44139l abstractC44139lM104139v2 = m104139v(abstractC6657hM4054J1, c34817fM104101A);
                objDeserialize = m104122d(abstractC44139lM104139v2, abstractC34821j).deserialize(abstractC6657hM4054J1, abstractC44139lM104139v2);
            }
            abstractC6657hM4054J1.close();
            return objDeserialize;
        } catch (IOException e14) {
            throw new IllegalArgumentException(e14.getMessage(), e14);
        }
    }

    /* renamed from: d */
    public AbstractC34822k<Object> m104122d(AbstractC34818g abstractC34818g, AbstractC34821j abstractC34821j) throws DatabindException {
        AbstractC34822k<Object> abstractC34822k = this.f132469p.get(abstractC34821j);
        if (abstractC34822k != null) {
            return abstractC34822k;
        }
        AbstractC34822k<Object> abstractC34822kM103960N = abstractC34818g.m103960N(abstractC34821j);
        if (abstractC34822kM103960N != null) {
            this.f132469p.put(abstractC34821j, abstractC34822kM103960N);
            return abstractC34822kM103960N;
        }
        return (AbstractC34822k) abstractC34818g.mo103769q(abstractC34821j, "Cannot find a deserializer for type " + abstractC34821j);
    }

    /* renamed from: e */
    public EnumC6659j m104123e(AbstractC6657h abstractC6657h, AbstractC34821j abstractC34821j) throws IOException {
        this.f132466m.m103924m0(abstractC6657h);
        EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
        if (enumC6659jMo28929g != null) {
            return enumC6659jMo28929g;
        }
        EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
        if (enumC6659jMo4128l1 != null) {
            return enumC6659jMo4128l1;
        }
        throw MismatchedInputException.m49499u(abstractC6657h, abstractC34821j, "No content to map due to end-of-input");
    }

    /* renamed from: f */
    public C34831t m104124f(C34817f c34817f, AbstractC34821j abstractC34821j, Object obj, InterfaceC6652c interfaceC6652c, AbstractC34820i abstractC34820i) {
        return new C34831t(this, c34817f, abstractC34821j, obj, interfaceC6652c, abstractC34820i);
    }

    /* renamed from: g */
    public C34832u m104125g(C34836y c34836y) {
        return new C34832u(this, c34836y);
    }

    /* renamed from: h */
    public Object m104126h(AbstractC6657h abstractC6657h, AbstractC34821j abstractC34821j) throws IOException {
        Object objM138880b1;
        try {
            C34817f c34817fM104101A = m104101A();
            AbstractC44139l abstractC44139lM104139v = m104139v(abstractC6657h, c34817fM104101A);
            EnumC6659j enumC6659jM104123e = m104123e(abstractC6657h, abstractC34821j);
            if (enumC6659jM104123e == EnumC6659j.VALUE_NULL) {
                objM138880b1 = m104122d(abstractC44139lM104139v, abstractC34821j).getNullValue(abstractC44139lM104139v);
            } else if (enumC6659jM104123e == EnumC6659j.END_ARRAY || enumC6659jM104123e == EnumC6659j.END_OBJECT) {
                objM138880b1 = null;
            } else {
                objM138880b1 = abstractC44139lM104139v.m138880b1(abstractC6657h, abstractC34821j, m104122d(abstractC44139lM104139v, abstractC34821j), null);
                abstractC44139lM104139v.m138876X0();
            }
            if (c34817fM104101A.m103929r0(EnumC34819h.FAIL_ON_TRAILING_TOKENS)) {
                m104129l(abstractC6657h, abstractC44139lM104139v, abstractC34821j);
            }
            if (abstractC6657h != null) {
                abstractC6657h.close();
            }
            return objM138880b1;
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                if (abstractC6657h != null) {
                    try {
                        abstractC6657h.close();
                    } catch (Throwable th6) {
                        th4.addSuppressed(th6);
                    }
                }
                throw th5;
            }
        }
    }

    /* renamed from: i */
    public Object m104127i(C34817f c34817f, AbstractC6657h abstractC6657h, AbstractC34821j abstractC34821j) throws IOException {
        EnumC6659j enumC6659jM104123e = m104123e(abstractC6657h, abstractC34821j);
        AbstractC44139l abstractC44139lM104139v = m104139v(abstractC6657h, c34817f);
        Object nullValue = enumC6659jM104123e == EnumC6659j.VALUE_NULL ? m104122d(abstractC44139lM104139v, abstractC34821j).getNullValue(abstractC44139lM104139v) : (enumC6659jM104123e == EnumC6659j.END_ARRAY || enumC6659jM104123e == EnumC6659j.END_OBJECT) ? null : abstractC44139lM104139v.m138880b1(abstractC6657h, abstractC34821j, m104122d(abstractC44139lM104139v, abstractC34821j), null);
        abstractC6657h.mo28926e();
        if (c34817f.m103929r0(EnumC34819h.FAIL_ON_TRAILING_TOKENS)) {
            m104129l(abstractC6657h, abstractC44139lM104139v, abstractC34821j);
        }
        return nullValue;
    }

    /* renamed from: j */
    public AbstractC79582j m104128j(C34836y c34836y) {
        return this.f132464k.mo250873C0(c34836y, this.f132465l);
    }

    /* renamed from: l */
    public final void m104129l(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, AbstractC34821j abstractC34821j) throws IOException {
        EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
        if (enumC6659jMo4128l1 != null) {
            abstractC34818g.m103955K0(C1263h.m3887d0(abstractC34821j), abstractC6657h, enumC6659jMo4128l1);
        }
    }

    /* renamed from: m */
    public final void m104130m(AbstractC6655f abstractC6655f, Object obj, C34836y c34836y) throws IOException {
        Closeable closeable = (Closeable) obj;
        try {
            m104128j(c34836y).m250875E0(abstractC6655f, obj);
        } catch (Exception e14) {
            e = e14;
        }
        try {
            closeable.close();
            abstractC6655f.close();
        } catch (Exception e15) {
            e = e15;
            closeable = null;
            C1263h.m3898j(abstractC6655f, closeable, e);
        }
    }

    /* renamed from: n */
    public final void m104131n(AbstractC6655f abstractC6655f, Object obj, C34836y c34836y) throws IOException {
        Closeable closeable = (Closeable) obj;
        try {
            m104128j(c34836y).m250875E0(abstractC6655f, obj);
            if (c34836y.m104209k0(EnumC34837z.FLUSH_AFTER_WRITE_VALUE)) {
                abstractC6655f.flush();
            }
            closeable.close();
        } catch (Exception e14) {
            C1263h.m3898j(null, closeable, e14);
        }
    }

    /* renamed from: o */
    public final void m104132o(AbstractC6655f abstractC6655f, Object obj) throws IOException {
        C34836y c34836yM104103C = m104103C();
        if (c34836yM104103C.m104209k0(EnumC34837z.CLOSE_CLOSEABLE) && (obj instanceof Closeable)) {
            m104130m(abstractC6655f, obj, c34836yM104103C);
            return;
        }
        try {
            m104128j(c34836yM104103C).m250875E0(abstractC6655f, obj);
            abstractC6655f.close();
        } catch (Exception e14) {
            C1263h.m3900k(abstractC6655f, e14);
        }
    }

    /* renamed from: p */
    public C34830s m104133p(Class<?> cls, Class<?> cls2) {
        this.f132462i.m188465b(cls, cls2);
        return this;
    }

    /* renamed from: q */
    public C34830s m104134q(EnumC34819h enumC34819h, boolean z14) {
        this.f132466m = z14 ? this.f132466m.m103931t0(enumC34819h) : this.f132466m.m103933v0(enumC34819h);
        return this;
    }

    @Deprecated
    /* renamed from: r */
    public C34830s m104135r(EnumC34827p enumC34827p, boolean z14) {
        this.f132463j = z14 ? this.f132463j.m122031a0(enumC34827p) : this.f132463j.m122033c0(enumC34827p);
        this.f132466m = z14 ? this.f132466m.m122031a0(enumC34827p) : this.f132466m.m122033c0(enumC34827p);
        return this;
    }

    /* renamed from: s */
    public AbstractC34821j m104136s(Type type) {
        m104120b("t", type);
        return this.f132458e.m276593J(type);
    }

    /* renamed from: t */
    public <T> T m104137t(Object obj, Class<T> cls) throws IllegalArgumentException {
        return (T) m104121c(obj, this.f132458e.m276593J(cls));
    }

    /* renamed from: u */
    public C77863a m104138u() {
        return this.f132466m.m103922k0().m244823a();
    }

    /* renamed from: v */
    public AbstractC44139l m104139v(AbstractC6657h abstractC6657h, C34817f c34817f) {
        return this.f132467n.mo138878Z0(c34817f, abstractC6657h, null);
    }

    /* renamed from: w */
    public AbstractC6655f m104140w(OutputStream outputStream, EnumC6653d enumC6653d) throws IOException {
        m104120b("out", outputStream);
        AbstractC6655f abstractC6655fM28869r = this.f132457d.m28869r(outputStream, enumC6653d);
        this.f132463j.m104207i0(abstractC6655fM28869r);
        return abstractC6655fM28869r;
    }

    /* renamed from: x */
    public AbstractC60363u m104141x() {
        return new C60361s();
    }

    /* renamed from: y */
    public C34830s m104142y(EnumC34819h enumC34819h) {
        this.f132466m = this.f132466m.m103933v0(enumC34819h);
        return this;
    }

    /* renamed from: z */
    public C34830s m104143z(EnumC34837z enumC34837z) {
        this.f132463j = this.f132463j.m104213o0(enumC34837z);
        return this;
    }

    public C34830s(C6654e c6654e) {
        this(c6654e, null, null);
    }

    public C34830s(C6654e c6654e, AbstractC79582j abstractC79582j, AbstractC44139l abstractC44139l) {
        this.f132469p = new ConcurrentHashMap<>(64, 0.6f, 2);
        if (c6654e == null) {
            this.f132457d = new C34828q(this);
        } else {
            this.f132457d = c6654e;
            if (c6654e.mo28875x() == null) {
                c6654e.m28877z(this);
            }
        }
        this.f132459f = new C72733n();
        C1277v c1277v = new C1277v();
        this.f132458e = C87928o.m276582K();
        C60346g0 c60346g0 = new C60346g0(null);
        this.f132462i = c60346g0;
        C40595a c40595aM121935p = f132456r.m121935p(m104141x());
        C40602h c40602h = new C40602h();
        this.f132460g = c40602h;
        C40598d c40598d = new C40598d();
        this.f132461h = c40598d;
        this.f132463j = new C34836y(c40595aM121935p, this.f132459f, c60346g0, c1277v, c40602h);
        this.f132466m = new C34817f(c40595aM121935p, this.f132459f, c60346g0, c1277v, c40602h, c40598d);
        boolean zM28876y = this.f132457d.m28876y();
        C34836y c34836y = this.f132463j;
        EnumC34827p enumC34827p = EnumC34827p.SORT_PROPERTIES_ALPHABETICALLY;
        if (c34836y.m121989F(enumC34827p) ^ zM28876y) {
            m104135r(enumC34827p, zM28876y);
        }
        this.f132464k = abstractC79582j == null ? new AbstractC79582j.a() : abstractC79582j;
        this.f132467n = abstractC44139l == null ? new AbstractC44139l.a(C44133f.f176994n) : abstractC44139l;
        this.f132465l = C79578f.f328421g;
    }
}
