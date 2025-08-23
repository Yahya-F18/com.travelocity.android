package nj3;

import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.AbstractC34822k;
import ij3.AbstractC34826o;
import ij3.InterfaceC34815d;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.Map;
import jj3.InterfaceC37005a;
import lj3.InterfaceC44136i;
import lj3.InterfaceC44137j;
import sj3.AbstractC68909e;
import zj3.EnumC87919f;

/* compiled from: MapEntryDeserializer.java */
@InterfaceC37005a
/* renamed from: nj3.t */
/* loaded from: classes10.dex */
public class C55345t extends AbstractC55328i<Map.Entry<Object, Object>> implements InterfaceC44136i {
    private static final long serialVersionUID = 1;

    /* renamed from: l */
    public final AbstractC34826o f219141l;

    /* renamed from: m */
    public final AbstractC34822k<Object> f219142m;

    /* renamed from: n */
    public final AbstractC68909e f219143n;

    public C55345t(AbstractC34821j abstractC34821j, AbstractC34826o abstractC34826o, AbstractC34822k<Object> abstractC34822k, AbstractC68909e abstractC68909e) {
        super(abstractC34821j);
        if (abstractC34821j.mo104044e() == 2) {
            this.f219141l = abstractC34826o;
            this.f219142m = abstractC34822k;
            this.f219143n = abstractC68909e;
        } else {
            throw new IllegalArgumentException("Missing generic type information for " + abstractC34821j);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lj3.InterfaceC44136i
    /* renamed from: a */
    public AbstractC34822k<?> mo34140a(AbstractC34818g abstractC34818g, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        AbstractC34826o abstractC34826oM138857a;
        AbstractC34826o abstractC34826o = this.f219141l;
        if (abstractC34826o == 0) {
            abstractC34826oM138857a = abstractC34818g.m103954K(this.f219068h.mo104043d(0), interfaceC34815d);
        } else {
            boolean z14 = abstractC34826o instanceof InterfaceC44137j;
            abstractC34826oM138857a = abstractC34826o;
            if (z14) {
                abstractC34826oM138857a = ((InterfaceC44137j) abstractC34826o).m138857a(abstractC34818g, interfaceC34815d);
            }
        }
        AbstractC34822k<?> abstractC34822kM172158h0 = m172158h0(abstractC34818g, interfaceC34815d, this.f219142m);
        AbstractC34821j abstractC34821jMo104043d = this.f219068h.mo104043d(1);
        AbstractC34822k<?> abstractC34822kM103950I = abstractC34822kM172158h0 == null ? abstractC34818g.m103950I(abstractC34821jMo104043d, interfaceC34815d) : abstractC34818g.m103987f0(abstractC34822kM172158h0, interfaceC34815d, abstractC34821jMo104043d);
        AbstractC68909e abstractC68909eMo215298g = this.f219143n;
        if (abstractC68909eMo215298g != null) {
            abstractC68909eMo215298g = abstractC68909eMo215298g.mo215298g(interfaceC34815d);
        }
        return m172357x0(abstractC34826oM138857a, abstractC68909eMo215298g, abstractC34822kM103950I);
    }

    @Override // nj3.AbstractC55315b0, ij3.AbstractC34822k
    public Object deserializeWithType(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, AbstractC68909e abstractC68909e) throws IOException {
        return abstractC68909e.mo215296e(abstractC6657h, abstractC34818g);
    }

    @Override // ij3.AbstractC34822k
    public EnumC87919f logicalType() {
        return EnumC87919f.Map;
    }

    @Override // nj3.AbstractC55328i
    /* renamed from: t0 */
    public AbstractC34822k<Object> mo172240t0() {
        return this.f219142m;
    }

    @Override // ij3.AbstractC34822k
    /* renamed from: v0, reason: merged with bridge method [inline-methods] */
    public Map.Entry<Object, Object> deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        Object nullValue;
        EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
        if (enumC6659jMo28929g == EnumC6659j.START_OBJECT) {
            enumC6659jMo28929g = abstractC6657h.mo4128l1();
        } else if (enumC6659jMo28929g != EnumC6659j.FIELD_NAME && enumC6659jMo28929g != EnumC6659j.END_OBJECT) {
            return enumC6659jMo28929g == EnumC6659j.START_ARRAY ? mo138753o(abstractC6657h, abstractC34818g) : (Map.Entry) abstractC34818g.m103988g0(m172168o0(abstractC34818g), abstractC6657h);
        }
        if (enumC6659jMo28929g != EnumC6659j.FIELD_NAME) {
            return enumC6659jMo28929g == EnumC6659j.END_OBJECT ? (Map.Entry) abstractC34818g.m103947G0(this, "Cannot deserialize a Map.Entry out of empty JSON Object", new Object[0]) : (Map.Entry) abstractC34818g.m103990i0(handledType(), abstractC6657h);
        }
        AbstractC34826o abstractC34826o = this.f219141l;
        AbstractC34822k<Object> abstractC34822k = this.f219142m;
        AbstractC68909e abstractC68909e = this.f219143n;
        String strMo4122f = abstractC6657h.mo4122f();
        Object objMo65110a = abstractC34826o.mo65110a(strMo4122f, abstractC34818g);
        try {
            nullValue = abstractC6657h.mo4128l1() == EnumC6659j.VALUE_NULL ? abstractC34822k.getNullValue(abstractC34818g) : abstractC68909e == null ? abstractC34822k.deserialize(abstractC6657h, abstractC34818g) : abstractC34822k.deserializeWithType(abstractC6657h, abstractC34818g, abstractC68909e);
        } catch (Exception e14) {
            m172251u0(abstractC34818g, e14, Map.Entry.class, strMo4122f);
            nullValue = null;
        }
        EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
        if (enumC6659jMo4128l1 == EnumC6659j.END_OBJECT) {
            return new AbstractMap.SimpleEntry(objMo65110a, nullValue);
        }
        if (enumC6659jMo4128l1 == EnumC6659j.FIELD_NAME) {
            abstractC34818g.m103947G0(this, "Problem binding JSON into Map.Entry: more than one entry in JSON (second field: '%s')", abstractC6657h.mo4122f());
        } else {
            abstractC34818g.m103947G0(this, "Problem binding JSON into Map.Entry: unexpected content after JSON Object entry: " + enumC6659jMo4128l1, new Object[0]);
        }
        return null;
    }

    @Override // ij3.AbstractC34822k
    /* renamed from: w0, reason: merged with bridge method [inline-methods] */
    public Map.Entry<Object, Object> deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Map.Entry<Object, Object> entry) throws IOException {
        throw new IllegalStateException("Cannot update Map.Entry values");
    }

    /* renamed from: x0 */
    public C55345t m172357x0(AbstractC34826o abstractC34826o, AbstractC68909e abstractC68909e, AbstractC34822k<?> abstractC34822k) {
        return (this.f219141l == abstractC34826o && this.f219142m == abstractC34822k && this.f219143n == abstractC68909e) ? this : new C55345t(this, abstractC34826o, abstractC34822k, abstractC68909e);
    }

    public C55345t(C55345t c55345t, AbstractC34826o abstractC34826o, AbstractC34822k<Object> abstractC34822k, AbstractC68909e abstractC68909e) {
        super(c55345t);
        this.f219141l = abstractC34826o;
        this.f219142m = abstractC34822k;
        this.f219143n = abstractC68909e;
    }
}
