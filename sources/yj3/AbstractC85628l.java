package yj3;

import aj3.InterfaceC1146k;
import ak3.C1279x;
import bj3.AbstractC6655f;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34812a0;
import ij3.AbstractC34825n;
import ij3.EnumC34837z;
import ij3.InterfaceC34815d;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C76896e1;
import wj3.InterfaceC79581i;

/* compiled from: DateTimeSerializerBase.java */
/* renamed from: yj3.l */
/* loaded from: classes10.dex */
public abstract class AbstractC85628l<T> extends AbstractC85623i0<T> implements InterfaceC79581i {

    /* renamed from: f */
    public final Boolean f353208f;

    /* renamed from: g */
    public final DateFormat f353209g;

    /* renamed from: h */
    public final AtomicReference<DateFormat> f353210h;

    public AbstractC85628l(Class<T> cls, Boolean bool, DateFormat dateFormat) {
        super(cls);
        this.f353208f = bool;
        this.f353209g = dateFormat;
        this.f353210h = dateFormat == null ? null : new AtomicReference<>();
    }

    @Override // wj3.InterfaceC79581i
    /* renamed from: a */
    public AbstractC34825n<?> mo74321a(AbstractC34812a0 abstractC34812a0, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        InterfaceC1146k.d dVarM268990q = m268990q(abstractC34812a0, interfaceC34815d, mo104078c());
        if (dVarM268990q != null) {
            InterfaceC1146k.c cVarM3661i = dVarM268990q.m3661i();
            if (cVarM3661i.m3651a()) {
                return mo268972y(Boolean.TRUE, null);
            }
            if (dVarM268990q.m3665n()) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(dVarM268990q.m3660h(), dVarM268990q.m3664m() ? dVarM268990q.m3659g() : abstractC34812a0.m103756g0());
                simpleDateFormat.setTimeZone(dVarM268990q.m3667p() ? dVarM268990q.m3662j() : abstractC34812a0.m103757h0());
                return mo268972y(Boolean.FALSE, simpleDateFormat);
            }
            boolean zM3664m = dVarM268990q.m3664m();
            boolean zM3667p = dVarM268990q.m3667p();
            boolean z14 = cVarM3661i == InterfaceC1146k.c.STRING;
            if (zM3664m || zM3667p || z14) {
                DateFormat dateFormatM122001l = abstractC34812a0.mo103761l().m122001l();
                if (dateFormatM122001l instanceof C1279x) {
                    C1279x c1279xM4040z = (C1279x) dateFormatM122001l;
                    if (dVarM268990q.m3664m()) {
                        c1279xM4040z = c1279xM4040z.m4039y(dVarM268990q.m3659g());
                    }
                    if (dVarM268990q.m3667p()) {
                        c1279xM4040z = c1279xM4040z.m4040z(dVarM268990q.m3662j());
                    }
                    return mo268972y(Boolean.FALSE, c1279xM4040z);
                }
                if (!(dateFormatM122001l instanceof SimpleDateFormat)) {
                    abstractC34812a0.m103910r(mo104078c(), String.format("Configured `DateFormat` (%s) not a `SimpleDateFormat`; cannot configure `Locale` or `TimeZone`", dateFormatM122001l.getClass().getName()));
                }
                SimpleDateFormat simpleDateFormat2 = (SimpleDateFormat) dateFormatM122001l;
                SimpleDateFormat simpleDateFormat3 = zM3664m ? new SimpleDateFormat(simpleDateFormat2.toPattern(), dVarM268990q.m3659g()) : (SimpleDateFormat) simpleDateFormat2.clone();
                TimeZone timeZoneM3662j = dVarM268990q.m3662j();
                if (timeZoneM3662j != null && !timeZoneM3662j.equals(simpleDateFormat3.getTimeZone())) {
                    simpleDateFormat3.setTimeZone(timeZoneM3662j);
                }
                return mo268972y(Boolean.FALSE, simpleDateFormat3);
            }
        }
        return this;
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: d */
    public boolean mo104079d(AbstractC34812a0 abstractC34812a0, T t14) {
        return false;
    }

    /* renamed from: w */
    public boolean m268999w(AbstractC34812a0 abstractC34812a0) {
        Boolean bool = this.f353208f;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (this.f353209g != null) {
            return false;
        }
        if (abstractC34812a0 != null) {
            return abstractC34812a0.m103767o0(EnumC34837z.WRITE_DATES_AS_TIMESTAMPS);
        }
        throw new IllegalArgumentException("Null SerializerProvider passed for " + mo104078c().getName());
    }

    /* renamed from: x */
    public void m269000x(Date date, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        if (this.f353209g == null) {
            abstractC34812a0.m103729F(date, abstractC6655f);
            return;
        }
        DateFormat andSet = this.f353210h.getAndSet(null);
        if (andSet == null) {
            andSet = (DateFormat) this.f353209g.clone();
        }
        abstractC6655f.mo4094s1(andSet.format(date));
        C76896e1.m240924a(this.f353210h, null, andSet);
    }

    /* renamed from: y */
    public abstract AbstractC85628l<T> mo268972y(Boolean bool, DateFormat dateFormat);
}
