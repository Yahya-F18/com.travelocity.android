package nj3;

import ak3.C1263h;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.UnresolvedForwardReference;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.AbstractC34822k;
import ij3.EnumC34819h;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import jj3.InterfaceC37005a;
import kj3.EnumC40596b;
import kj3.EnumC40599e;
import lj3.AbstractC44150w;
import lj3.InterfaceC44136i;
import lj3.InterfaceC44145r;
import mj3.C52374z;
import sj3.AbstractC68909e;
import zj3.EnumC87919f;

/* compiled from: CollectionDeserializer.java */
@InterfaceC37005a
/* renamed from: nj3.h */
/* loaded from: classes10.dex */
public class C55326h extends AbstractC55328i<Collection<Object>> implements InterfaceC44136i {
    private static final long serialVersionUID = -1;

    /* renamed from: l */
    public final AbstractC34822k<Object> f219053l;

    /* renamed from: m */
    public final AbstractC68909e f219054m;

    /* renamed from: n */
    public final AbstractC44150w f219055n;

    /* renamed from: o */
    public final AbstractC34822k<Object> f219056o;

    /* compiled from: CollectionDeserializer.java */
    /* renamed from: nj3.h$a */
    public static final class a extends C52374z.a {

        /* renamed from: c */
        public final b f219057c;

        /* renamed from: d */
        public final List<Object> f219058d;

        public a(b bVar, UnresolvedForwardReference unresolvedForwardReference, Class<?> cls) {
            super(unresolvedForwardReference, cls);
            this.f219058d = new ArrayList();
            this.f219057c = bVar;
        }

        @Override // mj3.C52374z.a
        /* renamed from: c */
        public void mo138762c(Object obj, Object obj2) throws IOException {
            this.f219057c.m172246c(obj, obj2);
        }
    }

    /* compiled from: CollectionDeserializer.java */
    /* renamed from: nj3.h$b */
    public static class b {

        /* renamed from: a */
        public final Class<?> f219059a;

        /* renamed from: b */
        public final Collection<Object> f219060b;

        /* renamed from: c */
        public List<a> f219061c = new ArrayList();

        public b(Class<?> cls, Collection<Object> collection) {
            this.f219059a = cls;
            this.f219060b = collection;
        }

        /* renamed from: a */
        public void m172244a(Object obj) {
            if (this.f219061c.isEmpty()) {
                this.f219060b.add(obj);
            } else {
                this.f219061c.get(r1.size() - 1).f219058d.add(obj);
            }
        }

        /* renamed from: b */
        public C52374z.a m172245b(UnresolvedForwardReference unresolvedForwardReference) {
            a aVar = new a(this, unresolvedForwardReference, this.f219059a);
            this.f219061c.add(aVar);
            return aVar;
        }

        /* renamed from: c */
        public void m172246c(Object obj, Object obj2) throws IOException {
            Iterator<a> it = this.f219061c.iterator();
            Collection collection = this.f219060b;
            while (it.hasNext()) {
                a next = it.next();
                if (next.m164744d(obj)) {
                    it.remove();
                    collection.add(obj2);
                    collection.addAll(next.f219058d);
                    return;
                }
                collection = next.f219058d;
            }
            throw new IllegalArgumentException("Trying to resolve a forward reference with id [" + obj + "] that wasn't previously seen as unresolved.");
        }
    }

    public C55326h(AbstractC34821j abstractC34821j, AbstractC34822k<Object> abstractC34822k, AbstractC68909e abstractC68909e, AbstractC44150w abstractC44150w) {
        this(abstractC34821j, abstractC34822k, abstractC68909e, abstractC44150w, null, null, null);
    }

    @Override // ij3.AbstractC34822k
    /* renamed from: A0, reason: merged with bridge method [inline-methods] */
    public Collection<Object> deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        AbstractC34822k<Object> abstractC34822k = this.f219056o;
        return abstractC34822k != null ? (Collection) this.f219055n.mo138983z(abstractC34818g, abstractC34822k.deserialize(abstractC6657h, abstractC34818g)) : abstractC6657h.mo28928f1() ? mo172112v0(abstractC6657h, abstractC34818g, mo172113z0(abstractC34818g)) : abstractC6657h.mo28923b1(EnumC6659j.VALUE_STRING) ? m172241w0(abstractC6657h, abstractC34818g, abstractC6657h.mo4132q0()) : m172239C0(abstractC6657h, abstractC34818g, mo172113z0(abstractC34818g));
    }

    @Override // ij3.AbstractC34822k
    /* renamed from: B0, reason: merged with bridge method [inline-methods] */
    public Collection<Object> deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Collection<Object> collection) throws IOException {
        return abstractC6657h.mo28928f1() ? mo172112v0(abstractC6657h, abstractC34818g, collection) : m172239C0(abstractC6657h, abstractC34818g, collection);
    }

    /* renamed from: C0 */
    public final Collection<Object> m172239C0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Collection<Object> collection) throws IOException {
        Object objDeserialize;
        Boolean bool = this.f219071k;
        if (bool != Boolean.TRUE && (bool != null || !abstractC34818g.m104002t0(EnumC34819h.ACCEPT_SINGLE_VALUE_AS_ARRAY))) {
            return (Collection) abstractC34818g.m103988g0(this.f219068h, abstractC6657h);
        }
        AbstractC34822k<Object> abstractC34822k = this.f219053l;
        AbstractC68909e abstractC68909e = this.f219054m;
        try {
            if (!abstractC6657h.mo28923b1(EnumC6659j.VALUE_NULL)) {
                objDeserialize = abstractC68909e == null ? abstractC34822k.deserialize(abstractC6657h, abstractC34818g) : abstractC34822k.deserializeWithType(abstractC6657h, abstractC34818g, abstractC68909e);
            } else {
                if (this.f219070j) {
                    return collection;
                }
                objDeserialize = this.f219069i.getNullValue(abstractC34818g);
            }
            collection.add(objDeserialize);
            return collection;
        } catch (Exception e14) {
            if (!abstractC34818g.m104002t0(EnumC34819h.WRAP_EXCEPTIONS)) {
                C1263h.m3899j0(e14);
            }
            throw JsonMappingException.m49480s(e14, Object.class, collection.size());
        }
    }

    /* renamed from: D0 */
    public C55326h mo172110D0(AbstractC34822k<?> abstractC34822k, AbstractC34822k<?> abstractC34822k2, AbstractC68909e abstractC68909e, InterfaceC44145r interfaceC44145r, Boolean bool) {
        return new C55326h(this.f219068h, abstractC34822k2, abstractC68909e, this.f219055n, abstractC34822k, interfaceC44145r, bool);
    }

    @Override // nj3.AbstractC55315b0, ij3.AbstractC34822k
    public Object deserializeWithType(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, AbstractC68909e abstractC68909e) throws IOException {
        return abstractC68909e.mo215295d(abstractC6657h, abstractC34818g);
    }

    @Override // ij3.AbstractC34822k
    public boolean isCachable() {
        return this.f219053l == null && this.f219054m == null && this.f219056o == null;
    }

    @Override // ij3.AbstractC34822k
    public EnumC87919f logicalType() {
        return EnumC87919f.Collection;
    }

    @Override // nj3.AbstractC55315b0
    /* renamed from: m0 */
    public AbstractC44150w mo138790m0() {
        return this.f219055n;
    }

    @Override // nj3.AbstractC55328i
    /* renamed from: t0 */
    public AbstractC34822k<Object> mo172240t0() {
        return this.f219053l;
    }

    /* renamed from: v0 */
    public Collection<Object> mo172112v0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Collection<Object> collection) throws IOException {
        Object objDeserialize;
        abstractC6657h.mo28941r1(collection);
        AbstractC34822k<Object> abstractC34822k = this.f219053l;
        if (abstractC34822k.getObjectIdReader() != null) {
            return m172242x0(abstractC6657h, abstractC34818g, collection);
        }
        AbstractC68909e abstractC68909e = this.f219054m;
        while (true) {
            EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
            if (enumC6659jMo4128l1 == EnumC6659j.END_ARRAY) {
                return collection;
            }
            try {
                if (enumC6659jMo4128l1 != EnumC6659j.VALUE_NULL) {
                    objDeserialize = abstractC68909e == null ? abstractC34822k.deserialize(abstractC6657h, abstractC34818g) : abstractC34822k.deserializeWithType(abstractC6657h, abstractC34818g, abstractC68909e);
                } else if (!this.f219070j) {
                    objDeserialize = this.f219069i.getNullValue(abstractC34818g);
                }
                collection.add(objDeserialize);
            } catch (Exception e14) {
                if (abstractC34818g != null && !abstractC34818g.m104002t0(EnumC34819h.WRAP_EXCEPTIONS)) {
                    C1263h.m3899j0(e14);
                }
                throw JsonMappingException.m49480s(e14, collection, collection.size());
            }
        }
    }

    /* renamed from: w0 */
    public Collection<Object> m172241w0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, String str) throws IOException {
        C55326h c55326h;
        AbstractC6657h abstractC6657h2;
        AbstractC34818g abstractC34818g2;
        Class<?> clsHandledType = handledType();
        if (str.isEmpty()) {
            c55326h = this;
            EnumC40596b enumC40596bM172149d = c55326h.m172149d(abstractC34818g, abstractC34818g.m103946G(logicalType(), clsHandledType, EnumC40599e.EmptyString), clsHandledType, str, "empty String (\"\")");
            abstractC34818g2 = abstractC34818g;
            if (enumC40596bM172149d != null) {
                return (Collection) c55326h.m172169p(abstractC6657h, abstractC34818g2, enumC40596bM172149d, clsHandledType, "empty String (\"\")");
            }
            abstractC6657h2 = abstractC6657h;
        } else {
            c55326h = this;
            abstractC6657h2 = abstractC6657h;
            abstractC34818g2 = abstractC34818g;
            if (AbstractC55315b0.m172120y(str)) {
                return (Collection) c55326h.m172169p(abstractC6657h2, abstractC34818g2, abstractC34818g2.m103948H(c55326h.logicalType(), clsHandledType, EnumC40596b.Fail), clsHandledType, "blank String (all whitespace)");
            }
        }
        return c55326h.m172239C0(abstractC6657h2, abstractC34818g2, c55326h.mo172113z0(abstractC34818g2));
    }

    /* renamed from: x0 */
    public Collection<Object> m172242x0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Collection<Object> collection) throws IOException {
        Object objDeserialize;
        if (!abstractC6657h.mo28928f1()) {
            return m172239C0(abstractC6657h, abstractC34818g, collection);
        }
        abstractC6657h.mo28941r1(collection);
        AbstractC34822k<Object> abstractC34822k = this.f219053l;
        AbstractC68909e abstractC68909e = this.f219054m;
        b bVar = new b(this.f219068h.mo104048i().m104054r(), collection);
        while (true) {
            EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
            if (enumC6659jMo4128l1 == EnumC6659j.END_ARRAY) {
                return collection;
            }
            try {
            } catch (UnresolvedForwardReference e14) {
                e14.m49489v().m164734a(bVar.m172245b(e14));
            } catch (Exception e15) {
                if (abstractC34818g != null && !abstractC34818g.m104002t0(EnumC34819h.WRAP_EXCEPTIONS)) {
                    C1263h.m3899j0(e15);
                }
                throw JsonMappingException.m49480s(e15, collection, collection.size());
            }
            if (enumC6659jMo4128l1 != EnumC6659j.VALUE_NULL) {
                objDeserialize = abstractC68909e == null ? abstractC34822k.deserialize(abstractC6657h, abstractC34818g) : abstractC34822k.deserializeWithType(abstractC6657h, abstractC34818g, abstractC68909e);
            } else if (!this.f219070j) {
                objDeserialize = this.f219069i.getNullValue(abstractC34818g);
            }
            bVar.m172244a(objDeserialize);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0067  */
    @Override // lj3.InterfaceC44136i
    /* renamed from: y0, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public nj3.C55326h mo34140a(ij3.AbstractC34818g r8, ij3.InterfaceC34815d r9) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r7 = this;
            lj3.w r0 = r7.f219055n
            if (r0 == 0) goto L67
            boolean r0 = r0.mo138969l()
            if (r0 == 0) goto L35
            lj3.w r0 = r7.f219055n
            ij3.f r1 = r8.mo103761l()
            ij3.j r0 = r0.mo138956E(r1)
            if (r0 != 0) goto L2f
            ij3.j r1 = r7.f219068h
            lj3.w r2 = r7.f219055n
            java.lang.Class r2 = r2.getClass()
            java.lang.String r2 = r2.getName()
            java.lang.Object[] r2 = new java.lang.Object[]{r1, r2}
            java.lang.String r3 = "Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingDelegate()', but null for 'getDelegateType()'"
            java.lang.String r2 = java.lang.String.format(r3, r2)
            r8.mo103769q(r1, r2)
        L2f:
            ij3.k r0 = r7.m172160i0(r8, r0, r9)
        L33:
            r2 = r0
            goto L69
        L35:
            lj3.w r0 = r7.f219055n
            boolean r0 = r0.mo138967i()
            if (r0 == 0) goto L67
            lj3.w r0 = r7.f219055n
            ij3.f r1 = r8.mo103761l()
            ij3.j r0 = r0.mo138953B(r1)
            if (r0 != 0) goto L62
            ij3.j r1 = r7.f219068h
            lj3.w r2 = r7.f219055n
            java.lang.Class r2 = r2.getClass()
            java.lang.String r2 = r2.getName()
            java.lang.Object[] r2 = new java.lang.Object[]{r1, r2}
            java.lang.String r3 = "Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingArrayDelegate()', but null for 'getArrayDelegateType()'"
            java.lang.String r2 = java.lang.String.format(r3, r2)
            r8.mo103769q(r1, r2)
        L62:
            ij3.k r0 = r7.m172160i0(r8, r0, r9)
            goto L33
        L67:
            r0 = 0
            goto L33
        L69:
            java.lang.Class<java.util.Collection> r0 = java.util.Collection.class
            aj3.k$a r1 = aj3.InterfaceC1146k.a.ACCEPT_SINGLE_VALUE_AS_ARRAY
            java.lang.Boolean r6 = r7.m172162j0(r8, r9, r0, r1)
            ij3.k<java.lang.Object> r0 = r7.f219053l
            ij3.k r0 = r7.m172158h0(r8, r9, r0)
            ij3.j r1 = r7.f219068h
            ij3.j r1 = r1.mo104048i()
            if (r0 != 0) goto L85
            ij3.k r0 = r8.m103950I(r1, r9)
        L83:
            r3 = r0
            goto L8a
        L85:
            ij3.k r0 = r8.m103987f0(r0, r9, r1)
            goto L83
        L8a:
            sj3.e r0 = r7.f219054m
            if (r0 == 0) goto L92
            sj3.e r0 = r0.mo215298g(r9)
        L92:
            r4 = r0
            lj3.r r5 = r7.m172154f0(r8, r9, r3)
            java.lang.Boolean r8 = r7.f219071k
            boolean r8 = java.util.Objects.equals(r6, r8)
            if (r8 == 0) goto Laf
            lj3.r r8 = r7.f219069i
            if (r5 != r8) goto Laf
            ij3.k<java.lang.Object> r8 = r7.f219056o
            if (r2 != r8) goto Laf
            ij3.k<java.lang.Object> r8 = r7.f219053l
            if (r3 != r8) goto Laf
            sj3.e r8 = r7.f219054m
            if (r4 == r8) goto Lb1
        Laf:
            r1 = r7
            goto Lb2
        Lb1:
            return r7
        Lb2:
            nj3.h r7 = r1.mo172110D0(r2, r3, r4, r5, r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: nj3.C55326h.mo34140a(ij3.g, ij3.d):nj3.h");
    }

    /* renamed from: z0 */
    public Collection<Object> mo172113z0(AbstractC34818g abstractC34818g) throws IOException {
        return (Collection) this.f219055n.mo138982y(abstractC34818g);
    }

    public C55326h(AbstractC34821j abstractC34821j, AbstractC34822k<Object> abstractC34822k, AbstractC68909e abstractC68909e, AbstractC44150w abstractC44150w, AbstractC34822k<Object> abstractC34822k2, InterfaceC44145r interfaceC44145r, Boolean bool) {
        super(abstractC34821j, interfaceC44145r, bool);
        this.f219053l = abstractC34822k;
        this.f219054m = abstractC68909e;
        this.f219055n = abstractC44150w;
        this.f219056o = abstractC34822k2;
    }
}
