package wj3;

import aj3.AbstractC1147k0;
import ak3.C1263h;
import bj3.AbstractC6655f;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34812a0;
import ij3.AbstractC34821j;
import ij3.AbstractC34825n;
import ij3.C34834w;
import ij3.C34836y;
import ij3.EnumC34837z;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;
import pj3.AbstractC60335b;
import pj3.AbstractC60362t;
import sj3.AbstractC68912h;
import xj3.C83066t;

/* compiled from: DefaultSerializerProvider.java */
/* renamed from: wj3.j */
/* loaded from: classes10.dex */
public abstract class AbstractC79582j extends AbstractC34812a0 implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: r */
    public transient Map<Object, C83066t> f328422r;

    /* renamed from: s */
    public transient ArrayList<AbstractC1147k0<?>> f328423s;

    /* renamed from: t */
    public transient AbstractC6655f f328424t;

    /* compiled from: DefaultSerializerProvider.java */
    /* renamed from: wj3.j$a */
    public static final class a extends AbstractC79582j {
        private static final long serialVersionUID = 1;

        public a() {
        }

        @Override // wj3.AbstractC79582j
        /* renamed from: H0, reason: merged with bridge method [inline-methods] */
        public a mo250873C0(C34836y c34836y, AbstractC79589q abstractC79589q) {
            return new a(this, c34836y, abstractC79589q);
        }

        public a(AbstractC34812a0 abstractC34812a0, C34836y c34836y, AbstractC79589q abstractC79589q) {
            super(abstractC34812a0, c34836y, abstractC79589q);
        }
    }

    public AbstractC79582j() {
    }

    /* renamed from: A0 */
    public void m250871A0(AbstractC6655f abstractC6655f) throws IOException {
        try {
            m103751b0().mo74322f(null, abstractC6655f, this);
        } catch (Exception e14) {
            throw m250872B0(abstractC6655f, e14);
        }
    }

    /* renamed from: B0 */
    public final IOException m250872B0(AbstractC6655f abstractC6655f, Exception exc) {
        if (exc instanceof IOException) {
            return (IOException) exc;
        }
        String strM3908o = C1263h.m3908o(exc);
        if (strM3908o == null) {
            strM3908o = "[no message for " + exc.getClass().getName() + "]";
        }
        return new JsonMappingException(abstractC6655f, strM3908o, exc);
    }

    /* renamed from: C0 */
    public abstract AbstractC79582j mo250873C0(C34836y c34836y, AbstractC79589q abstractC79589q);

    /* renamed from: D0 */
    public void m250874D0(AbstractC6655f abstractC6655f, Object obj, AbstractC34821j abstractC34821j, AbstractC34825n<Object> abstractC34825n, AbstractC68912h abstractC68912h) throws IOException {
        boolean zM104209k0;
        this.f328424t = abstractC6655f;
        if (obj == null) {
            m250871A0(abstractC6655f);
            return;
        }
        if (abstractC34821j != null && !abstractC34821j.m104054r().isAssignableFrom(obj.getClass())) {
            m103783z(obj, abstractC34821j);
        }
        if (abstractC34825n == null) {
            abstractC34825n = (abstractC34821j == null || !abstractC34821j.mo104022E()) ? m103746W(obj.getClass(), null) : m103744U(abstractC34821j, null);
        }
        C34834w c34834wM122026V = this.f132336d.m122026V();
        if (c34834wM122026V == null) {
            zM104209k0 = this.f132336d.m104209k0(EnumC34837z.WRAP_ROOT_VALUE);
            if (zM104209k0) {
                abstractC6655f.mo4088o1();
                abstractC6655f.mo4100y0(this.f132336d.m122017M(obj.getClass()).m104194i(this.f132336d));
            }
        } else if (c34834wM122026V.m104193h()) {
            zM104209k0 = false;
        } else {
            abstractC6655f.mo4088o1();
            abstractC6655f.mo4102z0(c34834wM122026V.m104188c());
            zM104209k0 = true;
        }
        try {
            abstractC34825n.mo74331g(obj, abstractC6655f, this, abstractC68912h);
            if (zM104209k0) {
                abstractC6655f.mo4095t0();
            }
        } catch (Exception e14) {
            throw m250872B0(abstractC6655f, e14);
        }
    }

    /* renamed from: E0 */
    public void m250875E0(AbstractC6655f abstractC6655f, Object obj) throws IOException {
        this.f328424t = abstractC6655f;
        if (obj == null) {
            m250871A0(abstractC6655f);
            return;
        }
        Class<?> cls = obj.getClass();
        AbstractC34825n<Object> abstractC34825nM103742S = m103742S(cls, true, null);
        C34834w c34834wM122026V = this.f132336d.m122026V();
        if (c34834wM122026V == null) {
            if (this.f132336d.m104209k0(EnumC34837z.WRAP_ROOT_VALUE)) {
                m250880z0(abstractC6655f, obj, abstractC34825nM103742S, this.f132336d.m122017M(cls));
                return;
            }
        } else if (!c34834wM122026V.m104193h()) {
            m250880z0(abstractC6655f, obj, abstractC34825nM103742S, c34834wM122026V);
            return;
        }
        m250879y0(abstractC6655f, obj, abstractC34825nM103742S);
    }

    /* renamed from: F0 */
    public void m250876F0(AbstractC6655f abstractC6655f, Object obj, AbstractC34821j abstractC34821j) throws IOException {
        this.f328424t = abstractC6655f;
        if (obj == null) {
            m250871A0(abstractC6655f);
            return;
        }
        if (!abstractC34821j.m104054r().isAssignableFrom(obj.getClass())) {
            m103783z(obj, abstractC34821j);
        }
        AbstractC34825n<Object> abstractC34825nM103741R = m103741R(abstractC34821j, true, null);
        C34834w c34834wM122026V = this.f132336d.m122026V();
        if (c34834wM122026V == null) {
            if (this.f132336d.m104209k0(EnumC34837z.WRAP_ROOT_VALUE)) {
                m250880z0(abstractC6655f, obj, abstractC34825nM103741R, this.f132336d.m122016L(abstractC34821j));
                return;
            }
        } else if (!c34834wM122026V.m104193h()) {
            m250880z0(abstractC6655f, obj, abstractC34825nM103741R, c34834wM122026V);
            return;
        }
        m250879y0(abstractC6655f, obj, abstractC34825nM103741R);
    }

    /* renamed from: G0 */
    public void m250877G0(AbstractC6655f abstractC6655f, Object obj, AbstractC34821j abstractC34821j, AbstractC34825n<Object> abstractC34825n) throws IOException {
        this.f328424t = abstractC6655f;
        if (obj == null) {
            m250871A0(abstractC6655f);
            return;
        }
        if (abstractC34821j != null && !abstractC34821j.m104054r().isAssignableFrom(obj.getClass())) {
            m103783z(obj, abstractC34821j);
        }
        if (abstractC34825n == null) {
            abstractC34825n = m103741R(abstractC34821j, true, null);
        }
        C34834w c34834wM122026V = this.f132336d.m122026V();
        if (c34834wM122026V == null) {
            if (this.f132336d.m104209k0(EnumC34837z.WRAP_ROOT_VALUE)) {
                m250880z0(abstractC6655f, obj, abstractC34825n, abstractC34821j == null ? this.f132336d.m122017M(obj.getClass()) : this.f132336d.m122016L(abstractC34821j));
                return;
            }
        } else if (!c34834wM122026V.m104193h()) {
            m250880z0(abstractC6655f, obj, abstractC34825n, c34834wM122026V);
            return;
        }
        m250879y0(abstractC6655f, obj, abstractC34825n);
    }

    @Override // ij3.AbstractC34812a0
    /* renamed from: O */
    public C83066t mo103738O(Object obj, AbstractC1147k0<?> abstractC1147k0) {
        AbstractC1147k0<?> abstractC1147k0Mo3677h;
        Map<Object, C83066t> map = this.f328422r;
        if (map == null) {
            this.f328422r = m250878x0();
        } else {
            C83066t c83066t = map.get(obj);
            if (c83066t != null) {
                return c83066t;
            }
        }
        ArrayList<AbstractC1147k0<?>> arrayList = this.f328423s;
        if (arrayList == null) {
            this.f328423s = new ArrayList<>(8);
        } else {
            int size = arrayList.size();
            for (int i14 = 0; i14 < size; i14++) {
                abstractC1147k0Mo3677h = this.f328423s.get(i14);
                if (abstractC1147k0Mo3677h.mo3670a(abstractC1147k0)) {
                    break;
                }
            }
        }
        abstractC1147k0Mo3677h = null;
        if (abstractC1147k0Mo3677h == null) {
            abstractC1147k0Mo3677h = abstractC1147k0.mo3677h(this);
            this.f328423s.add(abstractC1147k0Mo3677h);
        }
        C83066t c83066t2 = new C83066t(abstractC1147k0Mo3677h);
        this.f328422r.put(obj, c83066t2);
        return c83066t2;
    }

    @Override // ij3.AbstractC34812a0
    /* renamed from: f0 */
    public AbstractC6655f mo103755f0() {
        return this.f328424t;
    }

    @Override // ij3.AbstractC34812a0
    /* renamed from: l0 */
    public Object mo103762l0(AbstractC60362t abstractC60362t, Class<?> cls) {
        if (cls == null) {
            return null;
        }
        this.f132336d.m122011v();
        return C1263h.m3902l(cls, this.f132336d.m121993b());
    }

    @Override // ij3.AbstractC34812a0
    /* renamed from: m0 */
    public boolean mo103764m0(Object obj) throws JsonMappingException {
        if (obj == null) {
            return true;
        }
        try {
            return obj.equals(null);
        } catch (Throwable th4) {
            this.m103770q0(obj.getClass(), String.format("Problem determining whether filter of type '%s' should filter out `null` values: (%s) %s", obj.getClass().getName(), th4.getClass().getName(), C1263h.m3908o(th4)), th4);
            return false;
        }
    }

    @Override // ij3.AbstractC34812a0
    /* renamed from: v0 */
    public AbstractC34825n<Object> mo103778v0(AbstractC60335b abstractC60335b, Object obj) throws JsonMappingException {
        AbstractC34825n<?> abstractC34825n;
        if (obj == null) {
            return null;
        }
        if (obj instanceof AbstractC34825n) {
            abstractC34825n = (AbstractC34825n) obj;
        } else {
            if (!(obj instanceof Class)) {
                mo103769q(abstractC60335b.mo188297f(), "AnnotationIntrospector returned serializer definition of type " + obj.getClass().getName() + "; expected type JsonSerializer or Class<JsonSerializer> instead");
            }
            Class cls = (Class) obj;
            if (cls == AbstractC34825n.a.class || C1263h.m3863J(cls)) {
                return null;
            }
            if (!AbstractC34825n.class.isAssignableFrom(cls)) {
                mo103769q(abstractC60335b.mo188297f(), "AnnotationIntrospector returned Class " + cls.getName() + "; expected Class<JsonSerializer>");
            }
            this.f132336d.m122011v();
            abstractC34825n = (AbstractC34825n) C1263h.m3902l(cls, this.f132336d.m121993b());
        }
        return m103782y(abstractC34825n);
    }

    /* renamed from: x0 */
    public Map<Object, C83066t> m250878x0() {
        return m103767o0(EnumC34837z.USE_EQUALITY_FOR_OBJECT_ID) ? new HashMap() : new IdentityHashMap();
    }

    /* renamed from: y0 */
    public final void m250879y0(AbstractC6655f abstractC6655f, Object obj, AbstractC34825n<Object> abstractC34825n) throws IOException {
        try {
            abstractC34825n.mo74322f(obj, abstractC6655f, this);
        } catch (Exception e14) {
            throw m250872B0(abstractC6655f, e14);
        }
    }

    /* renamed from: z0 */
    public final void m250880z0(AbstractC6655f abstractC6655f, Object obj, AbstractC34825n<Object> abstractC34825n, C34834w c34834w) throws IOException {
        try {
            abstractC6655f.mo4088o1();
            abstractC6655f.mo4100y0(c34834w.m104194i(this.f132336d));
            abstractC34825n.mo74322f(obj, abstractC6655f, this);
            abstractC6655f.mo4095t0();
        } catch (Exception e14) {
            throw m250872B0(abstractC6655f, e14);
        }
    }

    public AbstractC79582j(AbstractC34812a0 abstractC34812a0, C34836y c34836y, AbstractC79589q abstractC79589q) {
        super(abstractC34812a0, c34836y, abstractC79589q);
    }
}
