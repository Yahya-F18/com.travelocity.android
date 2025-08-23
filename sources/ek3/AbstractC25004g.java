package ek3;

import aj3.InterfaceC1146k;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34812a0;
import ij3.AbstractC34825n;
import ij3.EnumC34837z;
import ij3.InterfaceC34815d;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import wj3.InterfaceC79581i;

/* compiled from: JSR310FormattedSerializerBase.java */
/* renamed from: ek3.g */
/* loaded from: classes10.dex */
public abstract class AbstractC25004g<T> extends AbstractC25005h<T> implements InterfaceC79581i {
    private static final long serialVersionUID = 1;

    /* renamed from: f */
    public final Boolean f89933f;

    /* renamed from: g */
    public final Boolean f89934g;

    /* renamed from: h */
    public final DateTimeFormatter f89935h;

    /* renamed from: i */
    public final InterfaceC1146k.c f89936i;

    public AbstractC25004g(Class<T> cls) {
        this(cls, null);
    }

    /* renamed from: A */
    public boolean m74328A(AbstractC34812a0 abstractC34812a0) {
        Boolean bool = this.f89934g;
        if (bool != null) {
            return bool.booleanValue();
        }
        InterfaceC1146k.c cVar = this.f89936i;
        if (cVar != null) {
            if (cVar == InterfaceC1146k.c.NUMBER_INT) {
                return false;
            }
            if (cVar == InterfaceC1146k.c.NUMBER_FLOAT) {
                return true;
            }
        }
        return abstractC34812a0 != null && abstractC34812a0.m103767o0(EnumC34837z.WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS);
    }

    /* renamed from: B */
    public boolean m74329B(AbstractC34812a0 abstractC34812a0) {
        Boolean bool = this.f89933f;
        if (bool != null) {
            return bool.booleanValue();
        }
        InterfaceC1146k.c cVar = this.f89936i;
        if (cVar != null) {
            if (cVar == InterfaceC1146k.c.STRING) {
                return false;
            }
            if (cVar == InterfaceC1146k.c.NUMBER_INT) {
                return true;
            }
        }
        return this.f89935h == null && abstractC34812a0 != null && abstractC34812a0.m103767o0(mo74325z());
    }

    /* renamed from: D */
    public abstract AbstractC25004g<?> mo74316D(Boolean bool, DateTimeFormatter dateTimeFormatter, InterfaceC1146k.c cVar);

    /* renamed from: a */
    public AbstractC34825n<?> mo74321a(AbstractC34812a0 abstractC34812a0, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        InterfaceC1146k.d dVarM268990q = m268990q(abstractC34812a0, interfaceC34815d, mo104078c());
        if (dVarM268990q == null) {
            return this;
        }
        InterfaceC1146k.c cVarM3661i = dVarM268990q.m3661i();
        Boolean bool = (cVarM3661i == InterfaceC1146k.c.ARRAY || cVarM3661i.m3651a()) ? Boolean.TRUE : cVarM3661i == InterfaceC1146k.c.STRING ? Boolean.FALSE : null;
        DateTimeFormatter dateTimeFormatterMo74324x = this.f89935h;
        if (dVarM268990q.m3665n()) {
            dateTimeFormatterMo74324x = mo74324x(abstractC34812a0, dVarM268990q);
        }
        if (cVarM3661i != this.f89936i || bool != this.f89933f || dateTimeFormatterMo74324x != this.f89935h) {
            this = (AbstractC25004g<T>) mo74316D(bool, dateTimeFormatterMo74324x, cVarM3661i);
        }
        Boolean boolM3657e = dVarM268990q.m3657e(InterfaceC1146k.a.WRITE_DATES_WITH_ZONE_ID);
        Boolean boolM3657e2 = dVarM268990q.m3657e(InterfaceC1146k.a.WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS);
        return (boolM3657e == null && boolM3657e2 == null) ? this : this.mo74315C(boolM3657e, boolM3657e2);
    }

    /* renamed from: x */
    public DateTimeFormatter mo74324x(AbstractC34812a0 abstractC34812a0, InterfaceC1146k.d dVar) {
        String strM3660h = dVar.m3660h();
        Locale localeM3659g = dVar.m3664m() ? dVar.m3659g() : abstractC34812a0.m103756g0();
        DateTimeFormatter dateTimeFormatterOfPattern = localeM3659g == null ? DateTimeFormatter.ofPattern(strM3660h) : DateTimeFormatter.ofPattern(strM3660h, localeM3659g);
        return dVar.m3667p() ? dateTimeFormatterOfPattern.withZone(dVar.m3662j().toZoneId()) : dateTimeFormatterOfPattern;
    }

    /* renamed from: y */
    public boolean m74330y(AbstractC34812a0 abstractC34812a0) {
        Boolean bool = this.f89933f;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* renamed from: z */
    public EnumC34837z mo74325z() {
        return EnumC34837z.WRITE_DATES_AS_TIMESTAMPS;
    }

    public AbstractC25004g(Class<T> cls, DateTimeFormatter dateTimeFormatter) {
        super(cls);
        this.f89933f = null;
        this.f89934g = null;
        this.f89936i = null;
        this.f89935h = dateTimeFormatter;
    }

    public AbstractC25004g(AbstractC25004g<?> abstractC25004g, Boolean bool, DateTimeFormatter dateTimeFormatter, InterfaceC1146k.c cVar) {
        this(abstractC25004g, bool, null, dateTimeFormatter, cVar);
    }

    public AbstractC25004g(AbstractC25004g<?> abstractC25004g, Boolean bool, Boolean bool2, DateTimeFormatter dateTimeFormatter, InterfaceC1146k.c cVar) {
        super(abstractC25004g.mo104078c());
        this.f89933f = bool;
        this.f89934g = bool2;
        this.f89935h = dateTimeFormatter;
        this.f89936i = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: C */
    public AbstractC25004g<?> mo74315C(Boolean bool, Boolean bool2) {
        return this;
    }
}
