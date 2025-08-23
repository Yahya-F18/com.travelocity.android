package ck3;

import aj3.InterfaceC1146k;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import bj3.EnumC6663n;
import bk3.C6679a;
import com.fasterxml.jackson.databind.JsonMappingException;
import ej3.C24967h;
import gk3.C30320j;
import ij3.AbstractC34818g;
import ij3.AbstractC34822k;
import ij3.EnumC34819h;
import ij3.InterfaceC34815d;
import java.io.IOException;
import java.time.DateTimeException;
import java.time.Duration;
import java.util.function.BiFunction;
import lj3.InterfaceC44136i;
import sj3.AbstractC68909e;
import zj3.EnumC87919f;

/* compiled from: DurationDeserializer.java */
/* renamed from: ck3.b */
/* loaded from: classes10.dex */
public class C8326b extends AbstractC8342r<Duration> implements InterfaceC44136i {

    /* renamed from: j */
    public static final C8326b f42656j = new C8326b();
    private static final long serialVersionUID = 1;

    /* renamed from: i */
    public final C30320j f42657i;

    public C8326b() {
        super(Duration.class);
        this.f42657i = null;
    }

    /* renamed from: B0 */
    public Duration m34135B0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, String str) throws IOException {
        String strTrim = str.trim();
        if (strTrim.length() == 0) {
            return m34170u0(abstractC6657h, abstractC34818g, strTrim);
        }
        if (abstractC34818g.m104000s0(EnumC6663n.UNTYPED_SCALARS) && m34174y0(strTrim)) {
            return m34136C0(abstractC34818g, C24967h.m74206k(strTrim));
        }
        try {
            return Duration.parse(strTrim);
        } catch (DateTimeException e14) {
            return (Duration) this.m34171v0(abstractC34818g, e14, strTrim);
        }
    }

    /* renamed from: C0 */
    public Duration m34136C0(AbstractC34818g abstractC34818g, long j14) {
        C30320j c30320j = this.f42657i;
        return c30320j != null ? c30320j.m90573d(j14) : abstractC34818g.m104002t0(EnumC34819h.READ_DATE_TIMESTAMPS_AS_NANOSECONDS) ? Duration.ofSeconds(j14) : Duration.ofMillis(j14);
    }

    @Override // ij3.AbstractC34822k
    /* renamed from: D0, reason: merged with bridge method [inline-methods] */
    public Duration deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        int iMo28931h = abstractC6657h.mo28931h();
        return iMo28931h != 1 ? iMo28931h != 3 ? iMo28931h != 12 ? iMo28931h != 6 ? iMo28931h != 7 ? iMo28931h != 8 ? (Duration) m34173x0(abstractC34818g, abstractC6657h, EnumC6659j.VALUE_STRING, EnumC6659j.VALUE_NUMBER_INT, EnumC6659j.VALUE_NUMBER_FLOAT) : (Duration) C6679a.m29005a(abstractC6657h.mo4105I(), new BiFunction() { // from class: ck3.a
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return Duration.ofSeconds(((Long) obj).longValue(), ((Integer) obj2).intValue());
            }
        }) : m34136C0(abstractC34818g, abstractC6657h.mo4113Z()) : m34135B0(abstractC6657h, abstractC34818g, abstractC6657h.mo4132q0()) : (Duration) abstractC6657h.mo4107O() : mo138753o(abstractC6657h, abstractC34818g) : m34135B0(abstractC6657h, abstractC34818g, abstractC34818g.m103942E(abstractC6657h, this, handledType()));
    }

    /* renamed from: E0 */
    public C8326b m34138E0(C30320j c30320j) {
        return new C8326b(this, c30320j);
    }

    /* renamed from: F0 */
    public C8326b m34139F0(Boolean bool) {
        return new C8326b(this, bool);
    }

    @Override // lj3.InterfaceC44136i
    /* renamed from: a */
    public AbstractC34822k<?> mo34140a(AbstractC34818g abstractC34818g, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        Boolean boolM3658f;
        InterfaceC1146k.d dVarM172163k0 = m172163k0(abstractC34818g, interfaceC34815d, handledType());
        if (dVarM172163k0 == null) {
            return this;
        }
        C8326b c8326bM34139F0 = (!dVarM172163k0.m3663l() || (boolM3658f = dVarM172163k0.m3658f()) == null) ? this : m34139F0(boolM3658f);
        if (!dVarM172163k0.m3665n()) {
            return c8326bM34139F0;
        }
        String strM3660h = dVarM172163k0.m3660h();
        C30320j c30320jM90571f = C30320j.m90571f(strM3660h);
        if (c30320jM90571f == null) {
            abstractC34818g.mo103769q(m172168o0(abstractC34818g), String.format("Bad 'pattern' definition (\"%s\") for `Duration`: expected one of [%s]", strM3660h, C30320j.m90570e()));
        }
        return c8326bM34139F0.m34138E0(c30320jM90571f);
    }

    @Override // ck3.AbstractC8342r, nj3.AbstractC55323f0, nj3.AbstractC55315b0, ij3.AbstractC34822k
    public /* bridge */ /* synthetic */ Object deserializeWithType(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, AbstractC68909e abstractC68909e) throws IOException {
        return super.deserializeWithType(abstractC6657h, abstractC34818g, abstractC68909e);
    }

    @Override // ck3.AbstractC8342r, nj3.AbstractC55323f0, ij3.AbstractC34822k
    public /* bridge */ /* synthetic */ EnumC87919f logicalType() {
        return super.logicalType();
    }

    public C8326b(C8326b c8326b, Boolean bool) {
        super(c8326b, bool);
        this.f42657i = c8326b.f42657i;
    }

    public C8326b(C8326b c8326b, C30320j c30320j) {
        super(c8326b, Boolean.valueOf(c8326b.f42678h));
        this.f42657i = c30320j;
    }
}
