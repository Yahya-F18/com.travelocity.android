package ck3;

import aj3.InterfaceC1146k;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import com.fasterxml.jackson.databind.JsonMappingException;
import hj3.C32273q;
import ij3.AbstractC34818g;
import ij3.AbstractC34822k;
import ij3.InterfaceC34815d;
import java.io.IOException;
import java.time.DateTimeException;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZoneOffset;
import kj3.EnumC40596b;
import kj3.EnumC40599e;
import lj3.InterfaceC44136i;
import sj3.AbstractC68909e;
import zj3.EnumC87919f;

/* compiled from: JSR310StringParsableDeserializer.java */
/* renamed from: ck3.s */
/* loaded from: classes10.dex */
public class C8343s extends AbstractC8342r<Object> implements InterfaceC44136i {

    /* renamed from: j */
    public static final AbstractC34822k<Period> f42680j = m34176C0(Period.class, 1);

    /* renamed from: k */
    public static final AbstractC34822k<ZoneId> f42681k = m34176C0(ZoneId.class, 2);

    /* renamed from: l */
    public static final AbstractC34822k<ZoneOffset> f42682l = m34176C0(ZoneOffset.class, 3);
    private static final long serialVersionUID = 1;

    /* renamed from: i */
    public final int f42683i;

    public C8343s(Class<?> cls, int i14) {
        super(cls);
        this.f42683i = i14;
    }

    /* renamed from: C0 */
    public static <T> AbstractC34822k<T> m34176C0(Class<T> cls, int i14) {
        return new C8343s((Class<?>) cls, i14);
    }

    /* renamed from: B0 */
    public Object m34177B0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, String str) throws IOException {
        String strTrim = str.trim();
        if (strTrim.length() == 0) {
            EnumC40596b enumC40596bM103946G = abstractC34818g.m103946G(logicalType(), this.f219015d, EnumC40599e.EmptyString);
            if (enumC40596bM103946G == EnumC40596b.Fail) {
                abstractC34818g.m103947G0(this, "Cannot coerce empty String (\"\") to %s (but could if enabling coercion using `CoercionConfig`)", m172167n());
            }
            if (!m34168A0()) {
                return m34169t0(abstractC6657h, abstractC34818g, EnumC6659j.VALUE_STRING);
            }
            if (enumC40596bM103946G == EnumC40596b.AsEmpty) {
                return getEmptyValue(abstractC34818g);
            }
            return null;
        }
        try {
            int i14 = this.f42683i;
            if (i14 == 1) {
                return Period.parse(strTrim);
            }
            if (i14 == 2) {
                return ZoneId.of(strTrim);
            }
            if (i14 == 3) {
                return ZoneOffset.of(strTrim);
            }
            C32273q.m95602c();
            return null;
        } catch (DateTimeException e14) {
            return m34171v0(abstractC34818g, e14, strTrim);
        }
    }

    /* renamed from: D0 */
    public C8343s m34178D0(Boolean bool) {
        return this.f42678h == (Boolean.FALSE.equals(bool) ^ true) ? this : new C8343s(this, bool);
    }

    @Override // lj3.InterfaceC44136i
    /* renamed from: a */
    public AbstractC34822k<?> mo34140a(AbstractC34818g abstractC34818g, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        Boolean boolM3658f;
        InterfaceC1146k.d dVarM172163k0 = m172163k0(abstractC34818g, interfaceC34815d, handledType());
        return (dVarM172163k0 == null || !dVarM172163k0.m3663l() || (boolM3658f = dVarM172163k0.m3658f()) == null) ? this : m34178D0(boolM3658f);
    }

    @Override // ij3.AbstractC34822k
    public Object deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        EnumC6659j enumC6659j = EnumC6659j.VALUE_STRING;
        if (abstractC6657h.mo28923b1(enumC6659j)) {
            return m34177B0(abstractC6657h, abstractC34818g, abstractC6657h.mo4132q0());
        }
        if (abstractC6657h.mo28930g1()) {
            return m34177B0(abstractC6657h, abstractC34818g, abstractC34818g.m103942E(abstractC6657h, this, handledType()));
        }
        if (abstractC6657h.mo28923b1(EnumC6659j.VALUE_EMBEDDED_OBJECT)) {
            return abstractC6657h.mo4107O();
        }
        if (abstractC6657h.mo28928f1()) {
            return mo138753o(abstractC6657h, abstractC34818g);
        }
        throw abstractC34818g.m103977V0(abstractC6657h, handledType(), enumC6659j, null);
    }

    @Override // ck3.AbstractC8342r, nj3.AbstractC55323f0, nj3.AbstractC55315b0, ij3.AbstractC34822k
    public Object deserializeWithType(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, AbstractC68909e abstractC68909e) throws IOException {
        EnumC6659j enumC6659jMo28946z = abstractC6657h.mo28946z();
        return (enumC6659jMo28946z == null || !enumC6659jMo28946z.m28961m()) ? abstractC68909e.mo215294c(abstractC6657h, abstractC34818g) : deserialize(abstractC6657h, abstractC34818g);
    }

    @Override // ck3.AbstractC8342r, nj3.AbstractC55323f0, ij3.AbstractC34822k
    public /* bridge */ /* synthetic */ EnumC87919f logicalType() {
        return super.logicalType();
    }

    public C8343s(C8343s c8343s, Boolean bool) {
        super(c8343s, bool);
        this.f42683i = c8343s.f42683i;
    }
}
