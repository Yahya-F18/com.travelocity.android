package lj3;

import ak3.C1257b0;
import ak3.C1263h;
import ak3.InterfaceC1256b;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.AbstractC34822k;
import ij3.C34817f;
import ij3.C34833v;
import ij3.C34834w;
import java.io.IOException;
import java.io.Serializable;
import mj3.C52356h;
import mj3.C52365q;
import pj3.AbstractC60351j;
import pj3.AbstractC60362t;
import pj3.AbstractC60365w;
import pj3.C60338c0;
import sj3.AbstractC68909e;

/* compiled from: SettableBeanProperty.java */
/* renamed from: lj3.u */
/* loaded from: classes10.dex */
public abstract class AbstractC44148u extends AbstractC60365w implements Serializable {

    /* renamed from: q */
    public static final AbstractC34822k<Object> f177019q = new C52356h("No _valueDeserializer assigned");

    /* renamed from: f */
    public final C34834w f177020f;

    /* renamed from: g */
    public final AbstractC34821j f177021g;

    /* renamed from: h */
    public final C34834w f177022h;

    /* renamed from: i */
    public final transient InterfaceC1256b f177023i;

    /* renamed from: j */
    public final AbstractC34822k<Object> f177024j;

    /* renamed from: k */
    public final AbstractC68909e f177025k;

    /* renamed from: l */
    public final InterfaceC44145r f177026l;

    /* renamed from: m */
    public String f177027m;

    /* renamed from: n */
    public C60338c0 f177028n;

    /* renamed from: o */
    public C1257b0 f177029o;

    /* renamed from: p */
    public int f177030p;

    /* compiled from: SettableBeanProperty.java */
    /* renamed from: lj3.u$a */
    public static abstract class a extends AbstractC44148u {

        /* renamed from: r */
        public final AbstractC44148u f177031r;

        public a(AbstractC44148u abstractC44148u) {
            super(abstractC44148u);
            this.f177031r = abstractC44148u;
        }

        @Override // lj3.AbstractC44148u
        /* renamed from: A */
        public boolean mo138930A() {
            return this.f177031r.mo138930A();
        }

        @Override // lj3.AbstractC44148u
        /* renamed from: C */
        public boolean mo138860C() {
            return this.f177031r.mo138860C();
        }

        @Override // lj3.AbstractC44148u
        /* renamed from: E */
        public void mo138862E(Object obj, Object obj2) throws IOException {
            this.f177031r.mo138862E(obj, obj2);
        }

        @Override // lj3.AbstractC44148u
        /* renamed from: F */
        public Object mo138863F(Object obj, Object obj2) throws IOException {
            return this.f177031r.mo138863F(obj, obj2);
        }

        @Override // lj3.AbstractC44148u
        /* renamed from: J */
        public boolean mo138934J(Class<?> cls) {
            return this.f177031r.mo138934J(cls);
        }

        @Override // lj3.AbstractC44148u
        /* renamed from: K */
        public AbstractC44148u mo138864K(C34834w c34834w) {
            return m138950O(this.f177031r.mo138864K(c34834w));
        }

        @Override // lj3.AbstractC44148u
        /* renamed from: L */
        public AbstractC44148u mo138865L(InterfaceC44145r interfaceC44145r) {
            return m138950O(this.f177031r.mo138865L(interfaceC44145r));
        }

        @Override // lj3.AbstractC44148u
        /* renamed from: N */
        public AbstractC44148u mo138866N(AbstractC34822k<?> abstractC34822k) {
            return m138950O(this.f177031r.mo138866N(abstractC34822k));
        }

        /* renamed from: O */
        public AbstractC44148u m138950O(AbstractC44148u abstractC44148u) {
            return abstractC44148u == this.f177031r ? this : mo138951P(abstractC44148u);
        }

        /* renamed from: P */
        public abstract AbstractC44148u mo138951P(AbstractC44148u abstractC44148u);

        @Override // lj3.AbstractC44148u, ij3.InterfaceC34815d
        /* renamed from: a */
        public AbstractC60351j mo103893a() {
            return this.f177031r.mo103893a();
        }

        @Override // lj3.AbstractC44148u
        /* renamed from: h */
        public void mo138939h(int i14) {
            this.f177031r.mo138939h(i14);
        }

        @Override // lj3.AbstractC44148u
        /* renamed from: p */
        public void mo138872p(C34817f c34817f) {
            this.f177031r.mo138872p(c34817f);
        }

        @Override // lj3.AbstractC44148u
        /* renamed from: q */
        public int mo138873q() {
            return this.f177031r.mo138873q();
        }

        @Override // lj3.AbstractC44148u
        /* renamed from: r */
        public Class<?> mo138942r() {
            return this.f177031r.mo138942r();
        }

        @Override // lj3.AbstractC44148u
        /* renamed from: s */
        public Object mo138874s() {
            return this.f177031r.mo138874s();
        }

        @Override // lj3.AbstractC44148u
        /* renamed from: t */
        public String mo138943t() {
            return this.f177031r.mo138943t();
        }

        @Override // lj3.AbstractC44148u
        /* renamed from: v */
        public C60338c0 mo138945v() {
            return this.f177031r.mo138945v();
        }

        @Override // lj3.AbstractC44148u
        /* renamed from: w */
        public AbstractC34822k<Object> mo138946w() {
            return this.f177031r.mo138946w();
        }

        @Override // lj3.AbstractC44148u
        /* renamed from: x */
        public AbstractC68909e mo138947x() {
            return this.f177031r.mo138947x();
        }

        @Override // lj3.AbstractC44148u
        /* renamed from: y */
        public boolean mo138948y() {
            return this.f177031r.mo138948y();
        }

        @Override // lj3.AbstractC44148u
        /* renamed from: z */
        public boolean mo138949z() {
            return this.f177031r.mo138949z();
        }
    }

    public AbstractC44148u(AbstractC60362t abstractC60362t, AbstractC34821j abstractC34821j, AbstractC68909e abstractC68909e, InterfaceC1256b interfaceC1256b) {
        this(abstractC60362t.mo4012l(), abstractC34821j, abstractC60362t.mo4005F(), abstractC68909e, interfaceC1256b, abstractC60362t.getMetadata());
    }

    /* renamed from: A */
    public boolean mo138930A() {
        return this.f177029o != null;
    }

    /* renamed from: B */
    public boolean mo138859B() {
        return false;
    }

    /* renamed from: C */
    public boolean mo138860C() {
        return false;
    }

    /* renamed from: E */
    public abstract void mo138862E(Object obj, Object obj2) throws IOException;

    /* renamed from: F */
    public abstract Object mo138863F(Object obj, Object obj2) throws IOException;

    /* renamed from: G */
    public void m138931G(String str) {
        this.f177027m = str;
    }

    /* renamed from: H */
    public void m138932H(C60338c0 c60338c0) {
        this.f177028n = c60338c0;
    }

    /* renamed from: I */
    public void m138933I(Class<?>[] clsArr) {
        if (clsArr == null) {
            this.f177029o = null;
        } else {
            this.f177029o = C1257b0.m3831a(clsArr);
        }
    }

    /* renamed from: J */
    public boolean mo138934J(Class<?> cls) {
        C1257b0 c1257b0 = this.f177029o;
        return c1257b0 == null || c1257b0.mo3832b(cls);
    }

    /* renamed from: K */
    public abstract AbstractC44148u mo138864K(C34834w c34834w);

    /* renamed from: L */
    public abstract AbstractC44148u mo138865L(InterfaceC44145r interfaceC44145r);

    /* renamed from: M */
    public AbstractC44148u m138935M(String str) {
        C34834w c34834w = this.f177020f;
        C34834w c34834w2 = c34834w == null ? new C34834w(str) : c34834w.m104195j(str);
        return c34834w2 == this.f177020f ? this : mo138864K(c34834w2);
    }

    /* renamed from: N */
    public abstract AbstractC44148u mo138866N(AbstractC34822k<?> abstractC34822k);

    @Override // ij3.InterfaceC34815d
    /* renamed from: a */
    public abstract AbstractC60351j mo103893a();

    /* renamed from: e */
    public IOException m138936e(AbstractC6657h abstractC6657h, Exception exc) throws IOException {
        C1263h.m3897i0(exc);
        C1263h.m3899j0(exc);
        Throwable thM3859F = C1263h.m3859F(exc);
        throw JsonMappingException.m49476l(abstractC6657h, C1263h.m3908o(thM3859F), thM3859F);
    }

    /* renamed from: f */
    public void m138937f(AbstractC6657h abstractC6657h, Exception exc, Object obj) throws IOException {
        if (!(exc instanceof IllegalArgumentException)) {
            m138936e(abstractC6657h, exc);
            return;
        }
        String strM3894h = C1263h.m3894h(obj);
        StringBuilder sb4 = new StringBuilder("Problem deserializing property '");
        sb4.append(getName());
        sb4.append("' (expected type: ");
        sb4.append(getType());
        sb4.append("; actual type: ");
        sb4.append(strM3894h);
        sb4.append(")");
        String strM3908o = C1263h.m3908o(exc);
        if (strM3908o != null) {
            sb4.append(", problem: ");
            sb4.append(strM3908o);
        } else {
            sb4.append(" (no error message provided)");
        }
        throw JsonMappingException.m49476l(abstractC6657h, sb4.toString(), exc);
    }

    /* renamed from: g */
    public void m138938g(Exception exc, Object obj) throws IOException {
        m138937f(null, exc, obj);
    }

    @Override // ij3.InterfaceC34815d, ak3.InterfaceC1273r
    public final String getName() {
        return this.f177020f.m104188c();
    }

    @Override // ij3.InterfaceC34815d
    public AbstractC34821j getType() {
        return this.f177021g;
    }

    /* renamed from: h */
    public void mo138939h(int i14) {
        if (this.f177030p == -1) {
            this.f177030p = i14;
            return;
        }
        throw new IllegalStateException("Property '" + getName() + "' already had index (" + this.f177030p + "), trying to assign " + i14);
    }

    /* renamed from: j */
    public final Object m138940j(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        if (abstractC6657h.mo28923b1(EnumC6659j.VALUE_NULL)) {
            return this.f177026l.getNullValue(abstractC34818g);
        }
        AbstractC68909e abstractC68909e = this.f177025k;
        if (abstractC68909e != null) {
            return this.f177024j.deserializeWithType(abstractC6657h, abstractC34818g, abstractC68909e);
        }
        Object objDeserialize = this.f177024j.deserialize(abstractC6657h, abstractC34818g);
        return objDeserialize == null ? this.f177026l.getNullValue(abstractC34818g) : objDeserialize;
    }

    @Override // ij3.InterfaceC34815d
    /* renamed from: l */
    public C34834w mo103896l() {
        return this.f177020f;
    }

    /* renamed from: m */
    public abstract void mo138870m(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj) throws IOException;

    /* renamed from: n */
    public abstract Object mo138871n(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj) throws IOException;

    /* renamed from: o */
    public final Object m138941o(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj) throws IOException {
        if (!abstractC6657h.mo28923b1(EnumC6659j.VALUE_NULL)) {
            if (this.f177025k != null) {
                abstractC34818g.mo103769q(getType(), String.format("Cannot merge polymorphic property '%s'", getName()));
            }
            Object objDeserialize = this.f177024j.deserialize(abstractC6657h, abstractC34818g, obj);
            if (objDeserialize != null) {
                return objDeserialize;
            }
            if (!C52365q.m164704b(this.f177026l)) {
                return this.f177026l.getNullValue(abstractC34818g);
            }
        } else if (!C52365q.m164704b(this.f177026l)) {
            return this.f177026l.getNullValue(abstractC34818g);
        }
        return obj;
    }

    /* renamed from: q */
    public int mo138873q() {
        throw new IllegalStateException(String.format("Internal error: no creator index for property '%s' (of type %s)", getName(), getClass().getName()));
    }

    /* renamed from: r */
    public Class<?> mo138942r() {
        return mo103893a().mo188377l();
    }

    /* renamed from: s */
    public Object mo138874s() {
        return null;
    }

    /* renamed from: t */
    public String mo138943t() {
        return this.f177027m;
    }

    public String toString() {
        return "[property '" + getName() + "']";
    }

    /* renamed from: u */
    public InterfaceC44145r m138944u() {
        return this.f177026l;
    }

    /* renamed from: v */
    public C60338c0 mo138945v() {
        return this.f177028n;
    }

    /* renamed from: w */
    public AbstractC34822k<Object> mo138946w() {
        AbstractC34822k<Object> abstractC34822k = this.f177024j;
        if (abstractC34822k == f177019q) {
            return null;
        }
        return abstractC34822k;
    }

    /* renamed from: x */
    public AbstractC68909e mo138947x() {
        return this.f177025k;
    }

    /* renamed from: y */
    public boolean mo138948y() {
        AbstractC34822k<Object> abstractC34822k = this.f177024j;
        return (abstractC34822k == null || abstractC34822k == f177019q) ? false : true;
    }

    /* renamed from: z */
    public boolean mo138949z() {
        return this.f177025k != null;
    }

    public AbstractC44148u(C34834w c34834w, AbstractC34821j abstractC34821j, C34834w c34834w2, AbstractC68909e abstractC68909e, InterfaceC1256b interfaceC1256b, C34833v c34833v) {
        super(c34833v);
        this.f177030p = -1;
        if (c34834w == null) {
            this.f177020f = C34834w.f132507h;
        } else {
            this.f177020f = c34834w.m104192g();
        }
        this.f177021g = abstractC34821j;
        this.f177022h = c34834w2;
        this.f177023i = interfaceC1256b;
        this.f177029o = null;
        this.f177025k = abstractC68909e != null ? abstractC68909e.mo215298g(this) : abstractC68909e;
        AbstractC34822k<Object> abstractC34822k = f177019q;
        this.f177024j = abstractC34822k;
        this.f177026l = abstractC34822k;
    }

    public AbstractC44148u(C34834w c34834w, AbstractC34821j abstractC34821j, C34833v c34833v, AbstractC34822k<Object> abstractC34822k) {
        super(c34833v);
        this.f177030p = -1;
        if (c34834w == null) {
            this.f177020f = C34834w.f132507h;
        } else {
            this.f177020f = c34834w.m104192g();
        }
        this.f177021g = abstractC34821j;
        this.f177022h = null;
        this.f177023i = null;
        this.f177029o = null;
        this.f177025k = null;
        this.f177024j = abstractC34822k;
        this.f177026l = abstractC34822k;
    }

    /* renamed from: D */
    public void mo138861D() {
    }

    /* renamed from: p */
    public void mo138872p(C34817f c34817f) {
    }

    public AbstractC44148u(AbstractC44148u abstractC44148u) {
        super(abstractC44148u);
        this.f177030p = -1;
        this.f177020f = abstractC44148u.f177020f;
        this.f177021g = abstractC44148u.f177021g;
        this.f177022h = abstractC44148u.f177022h;
        this.f177023i = abstractC44148u.f177023i;
        this.f177024j = abstractC44148u.f177024j;
        this.f177025k = abstractC44148u.f177025k;
        this.f177027m = abstractC44148u.f177027m;
        this.f177030p = abstractC44148u.f177030p;
        this.f177029o = abstractC44148u.f177029o;
        this.f177026l = abstractC44148u.f177026l;
    }

    public AbstractC44148u(AbstractC44148u abstractC44148u, AbstractC34822k<?> abstractC34822k, InterfaceC44145r interfaceC44145r) {
        super(abstractC44148u);
        this.f177030p = -1;
        this.f177020f = abstractC44148u.f177020f;
        this.f177021g = abstractC44148u.f177021g;
        this.f177022h = abstractC44148u.f177022h;
        this.f177023i = abstractC44148u.f177023i;
        this.f177025k = abstractC44148u.f177025k;
        this.f177027m = abstractC44148u.f177027m;
        this.f177030p = abstractC44148u.f177030p;
        if (abstractC34822k == null) {
            this.f177024j = f177019q;
        } else {
            this.f177024j = abstractC34822k;
        }
        this.f177029o = abstractC44148u.f177029o;
        this.f177026l = interfaceC44145r == f177019q ? this.f177024j : interfaceC44145r;
    }

    public AbstractC44148u(AbstractC44148u abstractC44148u, C34834w c34834w) {
        super(abstractC44148u);
        this.f177030p = -1;
        this.f177020f = c34834w;
        this.f177021g = abstractC44148u.f177021g;
        this.f177022h = abstractC44148u.f177022h;
        this.f177023i = abstractC44148u.f177023i;
        this.f177024j = abstractC44148u.f177024j;
        this.f177025k = abstractC44148u.f177025k;
        this.f177027m = abstractC44148u.f177027m;
        this.f177030p = abstractC44148u.f177030p;
        this.f177029o = abstractC44148u.f177029o;
        this.f177026l = abstractC44148u.f177026l;
    }
}
