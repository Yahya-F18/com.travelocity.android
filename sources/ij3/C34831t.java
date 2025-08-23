package ij3;

import ak3.C1263h;
import bj3.AbstractC6655f;
import bj3.AbstractC6657h;
import bj3.AbstractC6660k;
import bj3.C6654e;
import bj3.EnumC6659j;
import bj3.InterfaceC6652c;
import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.JsonMappingException;
import dj3.C22213a;
import dj3.C22214b;
import java.io.IOException;
import java.io.Serializable;
import java.util.concurrent.ConcurrentHashMap;
import lj3.AbstractC44139l;

/* compiled from: ObjectReader.java */
/* renamed from: ij3.t */
/* loaded from: classes10.dex */
public class C34831t extends AbstractC6660k implements Serializable {
    private static final long serialVersionUID = 2;

    /* renamed from: d */
    public final C34817f f132471d;

    /* renamed from: e */
    public final AbstractC44139l f132472e;

    /* renamed from: f */
    public final C6654e f132473f;

    /* renamed from: g */
    public final boolean f132474g;

    /* renamed from: h */
    public final C22214b f132475h;

    /* renamed from: i */
    public final AbstractC34821j f132476i;

    /* renamed from: j */
    public final AbstractC34822k<Object> f132477j;

    /* renamed from: k */
    public final Object f132478k;

    /* renamed from: l */
    public final ConcurrentHashMap<AbstractC34821j, AbstractC34822k<Object>> f132479l;

    public C34831t(C34830s c34830s, C34817f c34817f, AbstractC34821j abstractC34821j, Object obj, InterfaceC6652c interfaceC6652c, AbstractC34820i abstractC34820i) {
        this.f132471d = c34817f;
        this.f132472e = c34830s.f132467n;
        this.f132479l = c34830s.f132469p;
        this.f132473f = c34830s.f132457d;
        this.f132476i = abstractC34821j;
        this.f132478k = obj;
        this.f132474g = c34817f.m103930s0();
        this.f132477j = m104150h(abstractC34821j);
        this.f132475h = null;
    }

    @Override // bj3.AbstractC6660k
    /* renamed from: a */
    public void mo28964a(AbstractC6655f abstractC6655f, Object obj) throws IOException {
        throw new UnsupportedOperationException("Not implemented for ObjectReader");
    }

    /* renamed from: b */
    public final void m104144b(String str, Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException(String.format("argument \"%s\" is null", str));
        }
    }

    /* renamed from: c */
    public Object m104145c(AbstractC6657h abstractC6657h) throws IOException {
        Object objM138880b1;
        try {
            AbstractC44139l abstractC44139lM104153l = m104153l(abstractC6657h);
            EnumC6659j enumC6659jM104148f = m104148f(abstractC44139lM104153l, abstractC6657h);
            if (enumC6659jM104148f == EnumC6659j.VALUE_NULL) {
                objM138880b1 = this.f132478k;
                if (objM138880b1 == null) {
                    objM138880b1 = m104147e(abstractC44139lM104153l).getNullValue(abstractC44139lM104153l);
                }
            } else {
                objM138880b1 = (enumC6659jM104148f == EnumC6659j.END_ARRAY || enumC6659jM104148f == EnumC6659j.END_OBJECT) ? this.f132478k : abstractC44139lM104153l.m138880b1(abstractC6657h, this.f132476i, m104147e(abstractC44139lM104153l), this.f132478k);
            }
            if (this.f132471d.m103929r0(EnumC34819h.FAIL_ON_TRAILING_TOKENS)) {
                m104151i(abstractC6657h, abstractC44139lM104153l, this.f132476i);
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

    /* renamed from: d */
    public AbstractC6657h m104146d(AbstractC6657h abstractC6657h, boolean z14) {
        return (this.f132475h == null || C22213a.class.isInstance(abstractC6657h)) ? abstractC6657h : new C22213a(abstractC6657h, this.f132475h, C22214b.a.ONLY_INCLUDE_ALL, z14);
    }

    /* renamed from: e */
    public AbstractC34822k<Object> m104147e(AbstractC34818g abstractC34818g) throws DatabindException {
        AbstractC34822k<Object> abstractC34822k = this.f132477j;
        if (abstractC34822k != null) {
            return abstractC34822k;
        }
        AbstractC34821j abstractC34821j = this.f132476i;
        if (abstractC34821j == null) {
            abstractC34818g.mo103769q(null, "No value type configured for ObjectReader");
        }
        AbstractC34822k<Object> abstractC34822k2 = this.f132479l.get(abstractC34821j);
        if (abstractC34822k2 != null) {
            return abstractC34822k2;
        }
        AbstractC34822k<Object> abstractC34822kM103960N = abstractC34818g.m103960N(abstractC34821j);
        if (abstractC34822kM103960N == null) {
            abstractC34818g.mo103769q(abstractC34821j, "Cannot find a deserializer for type " + abstractC34821j);
        }
        this.f132479l.put(abstractC34821j, abstractC34822kM103960N);
        return abstractC34822kM103960N;
    }

    /* renamed from: f */
    public EnumC6659j m104148f(AbstractC34818g abstractC34818g, AbstractC6657h abstractC6657h) throws IOException {
        this.f132471d.m103925n0(abstractC6657h, null);
        EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
        if (enumC6659jMo28929g != null) {
            return enumC6659jMo28929g;
        }
        EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
        if (enumC6659jMo4128l1 == null) {
            abstractC34818g.m103945F0(this.f132476i, "No content to map due to end-of-input", new Object[0]);
        }
        return enumC6659jMo4128l1;
    }

    /* renamed from: g */
    public C34831t m104149g(C34831t c34831t, C34817f c34817f) {
        return new C34831t(c34831t, c34817f);
    }

    /* renamed from: h */
    public AbstractC34822k<Object> m104150h(AbstractC34821j abstractC34821j) {
        if (abstractC34821j == null || !this.f132471d.m103929r0(EnumC34819h.EAGER_DESERIALIZER_FETCH)) {
            return null;
        }
        AbstractC34822k<Object> abstractC34822kM103960N = this.f132479l.get(abstractC34821j);
        if (abstractC34822kM103960N == null) {
            try {
                abstractC34822kM103960N = m104154m().m103960N(abstractC34821j);
                if (abstractC34822kM103960N != null) {
                    this.f132479l.put(abstractC34821j, abstractC34822kM103960N);
                }
            } catch (JacksonException unused) {
            }
        }
        return abstractC34822kM103960N;
    }

    /* renamed from: i */
    public final void m104151i(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, AbstractC34821j abstractC34821j) throws IOException {
        Object obj;
        EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
        if (enumC6659jMo4128l1 != null) {
            Class<?> clsM3887d0 = C1263h.m3887d0(abstractC34821j);
            if (clsM3887d0 == null && (obj = this.f132478k) != null) {
                clsM3887d0 = obj.getClass();
            }
            abstractC34818g.m103955K0(clsM3887d0, abstractC6657h, enumC6659jMo4128l1);
        }
    }

    /* renamed from: j */
    public C34831t m104152j(C34817f c34817f) {
        return c34817f == this.f132471d ? this : m104149g(this, c34817f);
    }

    /* renamed from: l */
    public AbstractC44139l m104153l(AbstractC6657h abstractC6657h) {
        return this.f132472e.mo138878Z0(this.f132471d, abstractC6657h, null);
    }

    /* renamed from: m */
    public AbstractC44139l m104154m() {
        return this.f132472e.mo138877Y0(this.f132471d);
    }

    /* renamed from: n */
    public AbstractC6657h m104155n(String str) throws IOException {
        m104144b("content", str);
        return this.f132471d.m103925n0(this.f132473f.m28873v(str), null);
    }

    /* renamed from: o */
    public AbstractC6657h m104156o(byte[] bArr) throws IOException {
        m104144b("content", bArr);
        return this.f132471d.m103925n0(this.f132473f.m28874w(bArr), null);
    }

    /* renamed from: p */
    public <T> T m104157p(String str) throws JsonProcessingException {
        try {
            return (T) m104145c(m104146d(m104155n(str), false));
        } catch (JsonProcessingException e14) {
            throw e14;
        } catch (IOException e15) {
            throw JsonMappingException.m49478n(e15);
        }
    }

    /* renamed from: q */
    public <T> T m104158q(byte[] bArr) throws IOException {
        return (T) m104145c(m104146d(m104156o(bArr), false));
    }

    /* renamed from: r */
    public C34831t m104159r(Object obj, Object obj2) {
        return m104152j(this.f132471d.m122032b0(obj, obj2));
    }

    public C34831t(C34831t c34831t, C34817f c34817f) {
        this.f132471d = c34817f;
        this.f132472e = c34831t.f132472e;
        this.f132479l = c34831t.f132479l;
        this.f132473f = c34831t.f132473f;
        this.f132476i = c34831t.f132476i;
        this.f132477j = c34831t.f132477j;
        this.f132478k = c34831t.f132478k;
        this.f132474g = c34817f.m103930s0();
        this.f132475h = c34831t.f132475h;
    }
}
