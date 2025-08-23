package lj3;

import aj3.AbstractC1147k0;
import aj3.InterfaceC1155o0;
import ak3.C1263h;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.UnresolvedForwardReference;
import ij3.AbstractC34818g;
import ij3.AbstractC34820i;
import ij3.AbstractC34821j;
import ij3.AbstractC34822k;
import ij3.AbstractC34826o;
import ij3.C34817f;
import ij3.EnumC34819h;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import mj3.C52374z;
import pj3.AbstractC60335b;

/* compiled from: DefaultDeserializationContext.java */
/* renamed from: lj3.l */
/* loaded from: classes10.dex */
public abstract class AbstractC44139l extends AbstractC34818g implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: p */
    public transient LinkedHashMap<AbstractC1147k0.a, C52374z> f177003p;

    /* renamed from: q */
    public List<InterfaceC1155o0> f177004q;

    /* compiled from: DefaultDeserializationContext.java */
    /* renamed from: lj3.l$a */
    public static final class a extends AbstractC44139l {
        private static final long serialVersionUID = 1;

        public a(AbstractC44142o abstractC44142o) {
            super(abstractC44142o, (C44141n) null);
        }

        @Override // lj3.AbstractC44139l
        /* renamed from: Y0 */
        public AbstractC44139l mo138877Y0(C34817f c34817f) {
            return new a(this, c34817f);
        }

        @Override // lj3.AbstractC44139l
        /* renamed from: Z0 */
        public AbstractC44139l mo138878Z0(C34817f c34817f, AbstractC6657h abstractC6657h, AbstractC34820i abstractC34820i) {
            return new a(this, c34817f, abstractC6657h, abstractC34820i);
        }

        @Override // lj3.AbstractC44139l
        /* renamed from: d1 */
        public AbstractC44139l mo138882d1(AbstractC44142o abstractC44142o) {
            return new a(this, abstractC44142o);
        }

        public a(a aVar, C34817f c34817f, AbstractC6657h abstractC6657h, AbstractC34820i abstractC34820i) {
            super(aVar, c34817f, abstractC6657h, abstractC34820i);
        }

        public a(a aVar, AbstractC44142o abstractC44142o) {
            super(aVar, abstractC44142o);
        }

        public a(a aVar, C34817f c34817f) {
            super(aVar, c34817f);
        }
    }

    public AbstractC44139l(AbstractC44142o abstractC44142o, C44141n c44141n) {
        super(abstractC44142o, c44141n);
    }

    @Override // ij3.AbstractC34818g
    /* renamed from: D */
    public AbstractC34822k<Object> mo103940D(AbstractC60335b abstractC60335b, Object obj) throws JsonMappingException {
        AbstractC34822k<Object> abstractC34822k;
        if (obj == null) {
            return null;
        }
        if (obj instanceof AbstractC34822k) {
            abstractC34822k = (AbstractC34822k) obj;
        } else {
            if (!(obj instanceof Class)) {
                throw new IllegalStateException("AnnotationIntrospector returned deserializer definition of type " + obj.getClass().getName() + "; expected type JsonDeserializer or Class<JsonDeserializer> instead");
            }
            Class cls = (Class) obj;
            if (cls == AbstractC34822k.a.class || C1263h.m3863J(cls)) {
                return null;
            }
            if (!AbstractC34822k.class.isAssignableFrom(cls)) {
                throw new IllegalStateException("AnnotationIntrospector returned Class " + cls.getName() + "; expected Class<JsonDeserializer>");
            }
            this.f132373f.m122011v();
            abstractC34822k = (AbstractC34822k) C1263h.m3902l(cls, this.f132373f.m121993b());
        }
        if (abstractC34822k instanceof InterfaceC44146s) {
            ((InterfaceC44146s) abstractC34822k).mo138787b(this);
        }
        return abstractC34822k;
    }

    @Override // ij3.AbstractC34818g
    /* renamed from: M */
    public C52374z mo103958M(Object obj, AbstractC1147k0<?> abstractC1147k0, InterfaceC1155o0 interfaceC1155o0) {
        InterfaceC1155o0 interfaceC1155o0Mo3679b = null;
        if (obj == null) {
            return null;
        }
        AbstractC1147k0.a aVarMo3675f = abstractC1147k0.mo3675f(obj);
        LinkedHashMap<AbstractC1147k0.a, C52374z> linkedHashMap = this.f177003p;
        if (linkedHashMap == null) {
            this.f177003p = new LinkedHashMap<>();
        } else {
            C52374z c52374z = linkedHashMap.get(aVarMo3675f);
            if (c52374z != null) {
                return c52374z;
            }
        }
        List<InterfaceC1155o0> list = this.f177004q;
        if (list != null) {
            Iterator<InterfaceC1155o0> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                InterfaceC1155o0 next = it.next();
                if (next.mo3678a(interfaceC1155o0)) {
                    interfaceC1155o0Mo3679b = next;
                    break;
                }
            }
        } else {
            this.f177004q = new ArrayList(8);
        }
        if (interfaceC1155o0Mo3679b == null) {
            interfaceC1155o0Mo3679b = interfaceC1155o0.mo3679b(this);
            this.f177004q.add(interfaceC1155o0Mo3679b);
        }
        C52374z c52374zM138879a1 = m138879a1(aVarMo3675f);
        c52374zM138879a1.m164740g(interfaceC1155o0Mo3679b);
        this.f177003p.put(aVarMo3675f, c52374zM138879a1);
        return c52374zM138879a1;
    }

    /* renamed from: W0 */
    public Object m138875W0(AbstractC6657h abstractC6657h, AbstractC34821j abstractC34821j, AbstractC34822k<Object> abstractC34822k, Object obj) throws IOException {
        String strM104188c = this.f132373f.m122016L(abstractC34821j).m104188c();
        EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
        EnumC6659j enumC6659j = EnumC6659j.START_OBJECT;
        if (enumC6659jMo28929g != enumC6659j) {
            m103959M0(abstractC34821j, enumC6659j, "Current token not START_OBJECT (needed to unwrap root name %s), but %s", C1263h.m3875V(strM104188c), abstractC6657h.mo28929g());
        }
        EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
        EnumC6659j enumC6659j2 = EnumC6659j.FIELD_NAME;
        if (enumC6659jMo4128l1 != enumC6659j2) {
            m103959M0(abstractC34821j, enumC6659j2, "Current token not FIELD_NAME (to contain expected root name %s), but %s", C1263h.m3875V(strM104188c), abstractC6657h.mo28929g());
        }
        String strMo4122f = abstractC6657h.mo4122f();
        if (!strM104188c.equals(strMo4122f)) {
            m103951I0(abstractC34821j, strMo4122f, "Root name (%s) does not match expected (%s) for type %s", C1263h.m3875V(strMo4122f), C1263h.m3875V(strM104188c), C1263h.m3860G(abstractC34821j));
        }
        abstractC6657h.mo4128l1();
        Object objDeserialize = obj == null ? abstractC34822k.deserialize(abstractC6657h, this) : abstractC34822k.deserialize(abstractC6657h, this, obj);
        EnumC6659j enumC6659jMo4128l12 = abstractC6657h.mo4128l1();
        EnumC6659j enumC6659j3 = EnumC6659j.END_OBJECT;
        if (enumC6659jMo4128l12 != enumC6659j3) {
            m103959M0(abstractC34821j, enumC6659j3, "Current token not END_OBJECT (to match wrapper object with root name %s), but %s", C1263h.m3875V(strM104188c), abstractC6657h.mo28929g());
        }
        return objDeserialize;
    }

    /* renamed from: X0 */
    public void m138876X0() throws UnresolvedForwardReference {
        if (this.f177003p != null && m104002t0(EnumC34819h.FAIL_ON_UNRESOLVED_OBJECT_IDS)) {
            Iterator<Map.Entry<AbstractC1147k0.a, C52374z>> it = this.f177003p.entrySet().iterator();
            UnresolvedForwardReference unresolvedForwardReference = null;
            while (it.hasNext()) {
                C52374z value = it.next().getValue();
                if (value.m164737d() && !m138881c1(value)) {
                    if (unresolvedForwardReference == null) {
                        unresolvedForwardReference = new UnresolvedForwardReference(m103980Y(), "Unresolved forward references for: ");
                    }
                    Object obj = value.m164736c().f5924f;
                    Iterator<C52374z.a> itM164738e = value.m164738e();
                    while (itM164738e.hasNext()) {
                        C52374z.a next = itM164738e.next();
                        unresolvedForwardReference.m49488u(obj, next.m164742a(), next.m164743b());
                    }
                }
            }
            if (unresolvedForwardReference != null) {
                throw unresolvedForwardReference;
            }
        }
    }

    /* renamed from: Y0 */
    public abstract AbstractC44139l mo138877Y0(C34817f c34817f);

    /* renamed from: Z0 */
    public abstract AbstractC44139l mo138878Z0(C34817f c34817f, AbstractC6657h abstractC6657h, AbstractC34820i abstractC34820i);

    /* renamed from: a1 */
    public C52374z m138879a1(AbstractC1147k0.a aVar) {
        return new C52374z(aVar);
    }

    /* renamed from: b1 */
    public Object m138880b1(AbstractC6657h abstractC6657h, AbstractC34821j abstractC34821j, AbstractC34822k<Object> abstractC34822k, Object obj) throws IOException {
        return this.f132373f.m103930s0() ? m138875W0(abstractC6657h, abstractC34821j, abstractC34822k, obj) : obj == null ? abstractC34822k.deserialize(abstractC6657h, this) : abstractC34822k.deserialize(abstractC6657h, this, obj);
    }

    /* renamed from: c1 */
    public boolean m138881c1(C52374z c52374z) {
        return c52374z.m164741h(this);
    }

    /* renamed from: d1 */
    public abstract AbstractC44139l mo138882d1(AbstractC44142o abstractC44142o);

    @Override // ij3.AbstractC34818g
    /* renamed from: v0 */
    public final AbstractC34826o mo104006v0(AbstractC60335b abstractC60335b, Object obj) throws JsonMappingException {
        AbstractC34826o abstractC34826o;
        if (obj == null) {
            return null;
        }
        if (obj instanceof AbstractC34826o) {
            abstractC34826o = (AbstractC34826o) obj;
        } else {
            if (!(obj instanceof Class)) {
                throw new IllegalStateException("AnnotationIntrospector returned key deserializer definition of type " + obj.getClass().getName() + "; expected type KeyDeserializer or Class<KeyDeserializer> instead");
            }
            Class cls = (Class) obj;
            if (cls == AbstractC34826o.a.class || C1263h.m3863J(cls)) {
                return null;
            }
            if (!AbstractC34826o.class.isAssignableFrom(cls)) {
                throw new IllegalStateException("AnnotationIntrospector returned Class " + cls.getName() + "; expected Class<KeyDeserializer>");
            }
            this.f132373f.m122011v();
            abstractC34826o = (AbstractC34826o) C1263h.m3902l(cls, this.f132373f.m121993b());
        }
        if (abstractC34826o instanceof InterfaceC44146s) {
            ((InterfaceC44146s) abstractC34826o).mo138787b(this);
        }
        return abstractC34826o;
    }

    public AbstractC44139l(AbstractC44139l abstractC44139l, C34817f c34817f, AbstractC6657h abstractC6657h, AbstractC34820i abstractC34820i) {
        super(abstractC44139l, c34817f, abstractC6657h, abstractC34820i);
    }

    public AbstractC44139l(AbstractC44139l abstractC44139l, C34817f c34817f) {
        super(abstractC44139l, c34817f);
    }

    public AbstractC44139l(AbstractC44139l abstractC44139l, AbstractC44142o abstractC44142o) {
        super(abstractC44139l, abstractC44142o);
    }
}
