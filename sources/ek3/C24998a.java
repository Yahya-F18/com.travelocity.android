package ek3;

import aj3.InterfaceC1146k;
import bj3.AbstractC6655f;
import bj3.EnumC6659j;
import bk3.C6679a;
import com.fasterxml.jackson.databind.JsonMappingException;
import gk3.C30320j;
import ij3.AbstractC34812a0;
import ij3.AbstractC34825n;
import ij3.EnumC34837z;
import ij3.InterfaceC34815d;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.Duration;
import java.time.format.DateTimeFormatter;

/* compiled from: DurationSerializer.java */
/* renamed from: ek3.a */
/* loaded from: classes10.dex */
public class C24998a extends AbstractC25004g<Duration> {

    /* renamed from: k */
    public static final C24998a f89926k = new C24998a();
    private static final long serialVersionUID = 1;

    /* renamed from: j */
    public C30320j f89927j;

    public C24998a() {
        super(Duration.class);
    }

    @Override // ek3.AbstractC25004g
    /* renamed from: C */
    public AbstractC25004g<?> mo74315C(Boolean bool, Boolean bool2) {
        return new C24998a(this, this.f89933f, bool2, this.f89935h);
    }

    /* renamed from: E */
    public final BigDecimal m74317E(Duration duration) {
        if (!duration.isNegative()) {
            return C6679a.m29006b(duration.getSeconds(), duration.getNano());
        }
        Duration durationAbs = duration.abs();
        return C6679a.m29006b(durationAbs.getSeconds(), durationAbs.getNano()).negate();
    }

    @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public void mo74322f(Duration duration, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        if (!m74329B(abstractC34812a0)) {
            abstractC6655f.mo4094s1(duration.toString());
            return;
        }
        if (m74328A(abstractC34812a0)) {
            abstractC6655f.mo4067V0(m74317E(duration));
            return;
        }
        C30320j c30320j = this.f89927j;
        if (c30320j != null) {
            abstractC6655f.mo4057L0(c30320j.m90572c(duration));
        } else {
            abstractC6655f.mo4057L0(duration.toMillis());
        }
    }

    /* renamed from: G */
    public C24998a m74319G(C30320j c30320j) {
        return new C24998a(this, c30320j);
    }

    @Override // ek3.AbstractC25004g
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public C24998a mo74316D(Boolean bool, DateTimeFormatter dateTimeFormatter, InterfaceC1146k.c cVar) {
        return new C24998a(this, bool, dateTimeFormatter);
    }

    @Override // ek3.AbstractC25004g, wj3.InterfaceC79581i
    /* renamed from: a */
    public AbstractC34825n<?> mo74321a(AbstractC34812a0 abstractC34812a0, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        C24998a c24998a = (C24998a) super.mo74321a(abstractC34812a0, interfaceC34815d);
        InterfaceC1146k.d dVarM268990q = m268990q(abstractC34812a0, interfaceC34815d, mo104078c());
        if (dVarM268990q == null || !dVarM268990q.m3665n()) {
            return c24998a;
        }
        String strM3660h = dVarM268990q.m3660h();
        C30320j c30320jM90571f = C30320j.m90571f(strM3660h);
        if (c30320jM90571f == null) {
            abstractC34812a0.m103910r(mo104078c(), String.format("Bad 'pattern' definition (\"%s\") for `Duration`: expected one of [%s]", strM3660h, C30320j.m90570e()));
        }
        return c24998a.m74319G(c30320jM90571f);
    }

    @Override // ek3.AbstractC25005h
    /* renamed from: w */
    public EnumC6659j mo74323w(AbstractC34812a0 abstractC34812a0) {
        return m74329B(abstractC34812a0) ? m74328A(abstractC34812a0) ? EnumC6659j.VALUE_NUMBER_FLOAT : EnumC6659j.VALUE_NUMBER_INT : EnumC6659j.VALUE_STRING;
    }

    @Override // ek3.AbstractC25004g
    /* renamed from: x */
    public DateTimeFormatter mo74324x(AbstractC34812a0 abstractC34812a0, InterfaceC1146k.d dVar) {
        return null;
    }

    @Override // ek3.AbstractC25004g
    /* renamed from: z */
    public EnumC34837z mo74325z() {
        return EnumC34837z.WRITE_DURATIONS_AS_TIMESTAMPS;
    }

    public C24998a(C24998a c24998a, Boolean bool, DateTimeFormatter dateTimeFormatter) {
        super(c24998a, bool, dateTimeFormatter, null);
    }

    public C24998a(C24998a c24998a, Boolean bool, Boolean bool2, DateTimeFormatter dateTimeFormatter) {
        super(c24998a, bool, bool2, dateTimeFormatter, null);
    }

    public C24998a(C24998a c24998a, C30320j c30320j) {
        super(c24998a, c24998a.f89933f, c24998a.f89934g, c24998a.f89935h, c24998a.f89936i);
        this.f89927j = c30320j;
    }
}
