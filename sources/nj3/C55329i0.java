package nj3;

import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.AbstractC34822k;
import ij3.EnumC34819h;
import java.io.IOException;
import java.util.Collection;
import java.util.Objects;
import jj3.InterfaceC37005a;
import lj3.AbstractC44150w;
import lj3.InterfaceC44136i;
import lj3.InterfaceC44145r;
import sj3.AbstractC68909e;
import zj3.EnumC87919f;

/* compiled from: StringCollectionDeserializer.java */
@InterfaceC37005a
/* renamed from: nj3.i0 */
/* loaded from: classes10.dex */
public final class C55329i0 extends AbstractC55328i<Collection<String>> implements InterfaceC44136i {
    private static final long serialVersionUID = 1;

    /* renamed from: l */
    public final AbstractC34822k<String> f219072l;

    /* renamed from: m */
    public final AbstractC44150w f219073m;

    /* renamed from: n */
    public final AbstractC34822k<Object> f219074n;

    public C55329i0(AbstractC34821j abstractC34821j, AbstractC34822k<?> abstractC34822k, AbstractC44150w abstractC44150w) {
        this(abstractC34821j, abstractC44150w, null, abstractC34822k, abstractC34822k, null);
    }

    /* renamed from: y0 */
    private final Collection<String> m172252y0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Collection<String> collection) throws IOException {
        String strM172144Z;
        Boolean bool = this.f219071k;
        if (bool != Boolean.TRUE && (bool != null || !abstractC34818g.m104002t0(EnumC34819h.ACCEPT_SINGLE_VALUE_AS_ARRAY))) {
            return abstractC6657h.mo28923b1(EnumC6659j.VALUE_STRING) ? m172171q(abstractC6657h, abstractC34818g) : (Collection) abstractC34818g.m103988g0(this.f219068h, abstractC6657h);
        }
        AbstractC34822k<String> abstractC34822k = this.f219072l;
        if (abstractC6657h.mo28929g() != EnumC6659j.VALUE_NULL) {
            try {
                strM172144Z = abstractC34822k == null ? m172144Z(abstractC6657h, abstractC34818g) : abstractC34822k.deserialize(abstractC6657h, abstractC34818g);
            } catch (Exception e14) {
                throw JsonMappingException.m49480s(e14, collection, collection.size());
            }
        } else {
            if (this.f219070j) {
                return collection;
            }
            strM172144Z = (String) this.f219069i.getNullValue(abstractC34818g);
        }
        collection.add(strM172144Z);
        return collection;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0031  */
    @Override // lj3.InterfaceC44136i
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ij3.AbstractC34822k<?> mo34140a(ij3.AbstractC34818g r6, ij3.InterfaceC34815d r7) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r5 = this;
            lj3.w r0 = r5.f219073m
            r1 = 0
            if (r0 == 0) goto L31
            pj3.o r0 = r0.mo138952A()
            if (r0 == 0) goto L1a
            lj3.w r0 = r5.f219073m
            ij3.f r2 = r6.mo103761l()
            ij3.j r0 = r0.mo138953B(r2)
            ij3.k r0 = r5.m172160i0(r6, r0, r7)
            goto L32
        L1a:
            lj3.w r0 = r5.f219073m
            pj3.o r0 = r0.mo138955D()
            if (r0 == 0) goto L31
            lj3.w r0 = r5.f219073m
            ij3.f r2 = r6.mo103761l()
            ij3.j r0 = r0.mo138956E(r2)
            ij3.k r0 = r5.m172160i0(r6, r0, r7)
            goto L32
        L31:
            r0 = r1
        L32:
            ij3.k<java.lang.String> r2 = r5.f219072l
            ij3.j r3 = r5.f219068h
            ij3.j r3 = r3.mo104048i()
            if (r2 != 0) goto L47
            ij3.k r2 = r5.m172158h0(r6, r7, r2)
            if (r2 != 0) goto L4b
            ij3.k r2 = r6.m103950I(r3, r7)
            goto L4b
        L47:
            ij3.k r2 = r6.m103987f0(r2, r7, r3)
        L4b:
            java.lang.Class<java.util.Collection> r3 = java.util.Collection.class
            aj3.k$a r4 = aj3.InterfaceC1146k.a.ACCEPT_SINGLE_VALUE_AS_ARRAY
            java.lang.Boolean r3 = r5.m172162j0(r6, r7, r3, r4)
            lj3.r r6 = r5.m172154f0(r6, r7, r2)
            boolean r7 = r5.m172173r0(r2)
            if (r7 == 0) goto L5e
            goto L5f
        L5e:
            r1 = r2
        L5f:
            nj3.i0 r5 = r5.m172256z0(r0, r1, r6, r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: nj3.C55329i0.mo34140a(ij3.g, ij3.d):ij3.k");
    }

    @Override // nj3.AbstractC55315b0, ij3.AbstractC34822k
    public Object deserializeWithType(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, AbstractC68909e abstractC68909e) throws IOException {
        return abstractC68909e.mo215295d(abstractC6657h, abstractC34818g);
    }

    @Override // ij3.AbstractC34822k
    public boolean isCachable() {
        return this.f219072l == null && this.f219074n == null;
    }

    @Override // ij3.AbstractC34822k
    public EnumC87919f logicalType() {
        return EnumC87919f.Collection;
    }

    @Override // nj3.AbstractC55315b0
    /* renamed from: m0 */
    public AbstractC44150w mo138790m0() {
        return this.f219073m;
    }

    @Override // nj3.AbstractC55328i
    /* renamed from: t0 */
    public AbstractC34822k<Object> mo172240t0() {
        return this.f219072l;
    }

    @Override // ij3.AbstractC34822k
    /* renamed from: v0, reason: merged with bridge method [inline-methods] */
    public Collection<String> deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        AbstractC34822k<Object> abstractC34822k = this.f219074n;
        return abstractC34822k != null ? (Collection) this.f219073m.mo138983z(abstractC34818g, abstractC34822k.deserialize(abstractC6657h, abstractC34818g)) : deserialize(abstractC6657h, abstractC34818g, (Collection) this.f219073m.mo138982y(abstractC34818g));
    }

    @Override // ij3.AbstractC34822k
    /* renamed from: w0, reason: merged with bridge method [inline-methods] */
    public Collection<String> deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Collection<String> collection) throws IOException {
        String strM172144Z;
        if (!abstractC6657h.mo28928f1()) {
            return m172252y0(abstractC6657h, abstractC34818g, collection);
        }
        AbstractC34822k<String> abstractC34822k = this.f219072l;
        if (abstractC34822k != null) {
            return m172255x0(abstractC6657h, abstractC34818g, collection, abstractC34822k);
        }
        while (true) {
            try {
                String strMo28934k1 = abstractC6657h.mo28934k1();
                if (strMo28934k1 != null) {
                    collection.add(strMo28934k1);
                } else {
                    EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
                    if (enumC6659jMo28929g == EnumC6659j.END_ARRAY) {
                        return collection;
                    }
                    if (enumC6659jMo28929g != EnumC6659j.VALUE_NULL) {
                        strM172144Z = m172144Z(abstractC6657h, abstractC34818g);
                    } else if (!this.f219070j) {
                        strM172144Z = (String) this.f219069i.getNullValue(abstractC34818g);
                    }
                    collection.add(strM172144Z);
                }
            } catch (Exception e14) {
                throw JsonMappingException.m49480s(e14, collection, collection.size());
            }
        }
    }

    /* renamed from: x0 */
    public final Collection<String> m172255x0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Collection<String> collection, AbstractC34822k<String> abstractC34822k) throws IOException {
        String strDeserialize;
        while (true) {
            try {
                if (abstractC6657h.mo28934k1() == null) {
                    EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
                    if (enumC6659jMo28929g == EnumC6659j.END_ARRAY) {
                        return collection;
                    }
                    if (enumC6659jMo28929g != EnumC6659j.VALUE_NULL) {
                        strDeserialize = abstractC34822k.deserialize(abstractC6657h, abstractC34818g);
                    } else if (!this.f219070j) {
                        strDeserialize = (String) this.f219069i.getNullValue(abstractC34818g);
                    }
                } else {
                    strDeserialize = abstractC34822k.deserialize(abstractC6657h, abstractC34818g);
                }
                collection.add(strDeserialize);
            } catch (Exception e14) {
                throw JsonMappingException.m49480s(e14, collection, collection.size());
            }
        }
    }

    /* renamed from: z0 */
    public C55329i0 m172256z0(AbstractC34822k<?> abstractC34822k, AbstractC34822k<?> abstractC34822k2, InterfaceC44145r interfaceC44145r, Boolean bool) {
        return (Objects.equals(this.f219071k, bool) && this.f219069i == interfaceC44145r && this.f219072l == abstractC34822k2 && this.f219074n == abstractC34822k) ? this : new C55329i0(this.f219068h, this.f219073m, abstractC34822k, abstractC34822k2, interfaceC44145r, bool);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C55329i0(AbstractC34821j abstractC34821j, AbstractC44150w abstractC44150w, AbstractC34822k<?> abstractC34822k, AbstractC34822k<?> abstractC34822k2, InterfaceC44145r interfaceC44145r, Boolean bool) {
        super(abstractC34821j, interfaceC44145r, bool);
        this.f219072l = abstractC34822k2;
        this.f219073m = abstractC44150w;
        this.f219074n = abstractC34822k;
    }
}
