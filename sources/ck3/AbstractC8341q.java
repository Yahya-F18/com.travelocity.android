package ck3;

import aj3.InterfaceC1146k;
import bj3.AbstractC6657h;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34818g;
import ij3.AbstractC34822k;
import ij3.EnumC34827p;
import ij3.InterfaceC34815d;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.ResolverStyle;
import java.util.Locale;
import lj3.InterfaceC44136i;
import sj3.AbstractC68909e;
import zj3.EnumC87919f;

/* compiled from: JSR310DateTimeDeserializerBase.java */
/* renamed from: ck3.q */
/* loaded from: classes10.dex */
public abstract class AbstractC8341q<T> extends AbstractC8342r<T> implements InterfaceC44136i {

    /* renamed from: i */
    public final DateTimeFormatter f42676i;

    /* renamed from: j */
    public final InterfaceC1146k.c f42677j;

    public AbstractC8341q(Class<T> cls, DateTimeFormatter dateTimeFormatter) {
        super(cls);
        this.f42676i = dateTimeFormatter;
        this.f42677j = null;
    }

    /* renamed from: B0 */
    public void m34166B0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        abstractC34818g.m103949H0(handledType(), "raw timestamp (%d) not allowed for `%s`: need additional information such as an offset or time-zone (see class Javadocs)", abstractC6657h.mo4124i0(), handledType().getName());
    }

    /* renamed from: C0 */
    public AbstractC8341q<?> mo34150C0(AbstractC34818g abstractC34818g, InterfaceC34815d interfaceC34815d, InterfaceC1146k.d dVar) {
        Boolean boolM3658f;
        AbstractC8341q<T> abstractC8341qMo34152F0 = (!dVar.m3663l() || (boolM3658f = dVar.m3658f()) == null) ? this : mo34152F0(boolM3658f);
        if (dVar.m3665n()) {
            String strM3660h = dVar.m3660h();
            Locale localeM3659g = dVar.m3664m() ? dVar.m3659g() : abstractC34818g.m103978W();
            DateTimeFormatterBuilder dateTimeFormatterBuilder = new DateTimeFormatterBuilder();
            if (m34167D0(abstractC34818g, dVar)) {
                dateTimeFormatterBuilder.parseCaseInsensitive();
            }
            dateTimeFormatterBuilder.appendPattern(strM3660h);
            DateTimeFormatter formatter = localeM3659g == null ? dateTimeFormatterBuilder.toFormatter() : dateTimeFormatterBuilder.toFormatter(localeM3659g);
            if (!abstractC8341qMo34152F0.m34168A0()) {
                formatter = formatter.withResolverStyle(ResolverStyle.STRICT);
            }
            if (dVar.m3667p()) {
                formatter = formatter.withZone(dVar.m3662j().toZoneId());
            }
            abstractC8341qMo34152F0 = abstractC8341qMo34152F0.mo34151E0(formatter);
        }
        InterfaceC1146k.c cVarM3661i = dVar.m3661i();
        return (cVarM3661i == null || cVarM3661i == this.f42677j) ? abstractC8341qMo34152F0 : abstractC8341qMo34152F0.mo34153G0(cVarM3661i);
    }

    /* renamed from: D0 */
    public final boolean m34167D0(AbstractC34818g abstractC34818g, InterfaceC1146k.d dVar) {
        Boolean boolM3657e = dVar.m3657e(InterfaceC1146k.a.ACCEPT_CASE_INSENSITIVE_VALUES);
        if (boolM3657e == null) {
            boolM3657e = Boolean.valueOf(abstractC34818g.m104004u0(EnumC34827p.ACCEPT_CASE_INSENSITIVE_VALUES));
        }
        return boolM3657e.booleanValue();
    }

    /* renamed from: E0 */
    public abstract AbstractC8341q<T> mo34151E0(DateTimeFormatter dateTimeFormatter);

    /* renamed from: F0 */
    public abstract AbstractC8341q<T> mo34152F0(Boolean bool);

    /* renamed from: G0 */
    public abstract AbstractC8341q<T> mo34153G0(InterfaceC1146k.c cVar);

    @Override // lj3.InterfaceC44136i
    /* renamed from: a */
    public AbstractC34822k<?> mo34140a(AbstractC34818g abstractC34818g, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        InterfaceC1146k.d dVarM172163k0 = m172163k0(abstractC34818g, interfaceC34815d, handledType());
        return dVarM172163k0 == null ? this : mo34150C0(abstractC34818g, interfaceC34815d, dVarM172163k0);
    }

    @Override // ck3.AbstractC8342r, nj3.AbstractC55323f0, nj3.AbstractC55315b0, ij3.AbstractC34822k
    public /* bridge */ /* synthetic */ Object deserializeWithType(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, AbstractC68909e abstractC68909e) throws IOException {
        return super.deserializeWithType(abstractC6657h, abstractC34818g, abstractC68909e);
    }

    @Override // ck3.AbstractC8342r, nj3.AbstractC55323f0, ij3.AbstractC34822k
    public /* bridge */ /* synthetic */ EnumC87919f logicalType() {
        return super.logicalType();
    }

    public AbstractC8341q(Class<T> cls, DateTimeFormatter dateTimeFormatter, Boolean bool) {
        super(cls, bool);
        this.f42676i = dateTimeFormatter;
        this.f42677j = null;
    }

    public AbstractC8341q(AbstractC8341q<T> abstractC8341q, DateTimeFormatter dateTimeFormatter) {
        super(abstractC8341q);
        this.f42676i = dateTimeFormatter;
        this.f42677j = abstractC8341q.f42677j;
    }

    public AbstractC8341q(AbstractC8341q<T> abstractC8341q, Boolean bool) {
        super(abstractC8341q, bool);
        this.f42676i = abstractC8341q.f42676i;
        this.f42677j = abstractC8341q.f42677j;
    }

    public AbstractC8341q(AbstractC8341q<T> abstractC8341q, InterfaceC1146k.c cVar) {
        super(abstractC8341q);
        this.f42676i = abstractC8341q.f42676i;
        this.f42677j = cVar;
    }
}
