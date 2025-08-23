package ek3;

import aj3.InterfaceC1146k;
import bj3.AbstractC6655f;
import bj3.EnumC6659j;
import com.fasterxml.jackson.core.type.C18756c;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34812a0;
import ij3.AbstractC34825n;
import ij3.InterfaceC34815d;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoField;
import sj3.AbstractC68912h;

/* compiled from: LocalDateTimeSerializer.java */
/* renamed from: ek3.j */
/* loaded from: classes10.dex */
public class C25007j extends AbstractC25004g<LocalDateTime> {

    /* renamed from: j */
    public static final C25007j f89939j = new C25007j();
    private static final long serialVersionUID = 1;

    public C25007j() {
        this(null);
    }

    @Override // ek3.AbstractC25004g
    /* renamed from: C */
    public AbstractC25004g<?> mo74315C(Boolean bool, Boolean bool2) {
        return new C25007j(this, this.f89933f, bool2, this.f89935h);
    }

    @Override // ek3.AbstractC25004g
    /* renamed from: D */
    public AbstractC25004g<LocalDateTime> mo74316D(Boolean bool, DateTimeFormatter dateTimeFormatter, InterfaceC1146k.c cVar) {
        return new C25007j(this, bool, this.f89934g, dateTimeFormatter);
    }

    /* renamed from: E */
    public DateTimeFormatter m74336E() {
        return DateTimeFormatter.ISO_LOCAL_DATE_TIME;
    }

    /* renamed from: F */
    public final void m74337F(LocalDateTime localDateTime, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        abstractC6655f.mo4055K0(localDateTime.getYear());
        abstractC6655f.mo4055K0(localDateTime.getMonthValue());
        abstractC6655f.mo4055K0(localDateTime.getDayOfMonth());
        abstractC6655f.mo4055K0(localDateTime.getHour());
        abstractC6655f.mo4055K0(localDateTime.getMinute());
        int second = localDateTime.getSecond();
        int nano = localDateTime.getNano();
        if (second > 0 || nano > 0) {
            abstractC6655f.mo4055K0(second);
            if (nano > 0) {
                if (m74328A(abstractC34812a0)) {
                    abstractC6655f.mo4055K0(nano);
                } else {
                    abstractC6655f.mo4055K0(localDateTime.get(ChronoField.MILLI_OF_SECOND));
                }
            }
        }
    }

    @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public void mo74322f(LocalDateTime localDateTime, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        if (m74329B(abstractC34812a0)) {
            abstractC6655f.mo4081k1();
            m74337F(localDateTime, abstractC6655f, abstractC34812a0);
            abstractC6655f.mo4090q0();
        } else {
            DateTimeFormatter dateTimeFormatterM74336E = this.f89935h;
            if (dateTimeFormatterM74336E == null) {
                dateTimeFormatterM74336E = m74336E();
            }
            abstractC6655f.mo4094s1(localDateTime.format(dateTimeFormatterM74336E));
        }
    }

    @Override // ek3.AbstractC25005h, ij3.AbstractC34825n
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public void mo74331g(LocalDateTime localDateTime, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h) throws IOException {
        C18756c c18756cMo215325g = abstractC68912h.mo215325g(abstractC6655f, abstractC68912h.m215322d(localDateTime, mo74323w(abstractC34812a0)));
        if (c18756cMo215325g.f61048f == EnumC6659j.START_ARRAY) {
            m74337F(localDateTime, abstractC6655f, abstractC34812a0);
        } else {
            DateTimeFormatter dateTimeFormatterM74336E = this.f89935h;
            if (dateTimeFormatterM74336E == null) {
                dateTimeFormatterM74336E = m74336E();
            }
            abstractC6655f.mo4094s1(localDateTime.format(dateTimeFormatterM74336E));
        }
        abstractC68912h.mo215326h(abstractC6655f, c18756cMo215325g);
    }

    @Override // ek3.AbstractC25004g, wj3.InterfaceC79581i
    /* renamed from: a */
    public /* bridge */ /* synthetic */ AbstractC34825n mo74321a(AbstractC34812a0 abstractC34812a0, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        return super.mo74321a(abstractC34812a0, interfaceC34815d);
    }

    @Override // ek3.AbstractC25005h
    /* renamed from: w */
    public EnumC6659j mo74323w(AbstractC34812a0 abstractC34812a0) {
        return m74329B(abstractC34812a0) ? EnumC6659j.START_ARRAY : EnumC6659j.VALUE_STRING;
    }

    public C25007j(DateTimeFormatter dateTimeFormatter) {
        super(LocalDateTime.class, dateTimeFormatter);
    }

    public C25007j(C25007j c25007j, Boolean bool, Boolean bool2, DateTimeFormatter dateTimeFormatter) {
        super(c25007j, bool, bool2, dateTimeFormatter, null);
    }
}
