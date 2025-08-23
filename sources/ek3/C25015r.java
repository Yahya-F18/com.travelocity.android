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
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import sj3.AbstractC68912h;

/* compiled from: YearMonthSerializer.java */
/* renamed from: ek3.r */
/* loaded from: classes10.dex */
public class C25015r extends AbstractC25004g<YearMonth> {

    /* renamed from: j */
    public static final C25015r f89944j = new C25015r();
    private static final long serialVersionUID = 1;

    public C25015r() {
        this(null);
    }

    /* renamed from: E */
    public void m74353E(YearMonth yearMonth, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        abstractC6655f.mo4055K0(yearMonth.getYear());
        abstractC6655f.mo4055K0(yearMonth.getMonthValue());
    }

    @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public void mo74322f(YearMonth yearMonth, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        if (!m74329B(abstractC34812a0)) {
            DateTimeFormatter dateTimeFormatter = this.f89935h;
            abstractC6655f.mo4094s1(dateTimeFormatter == null ? yearMonth.toString() : yearMonth.format(dateTimeFormatter));
        } else {
            abstractC6655f.mo4081k1();
            m74353E(yearMonth, abstractC6655f, abstractC34812a0);
            abstractC6655f.mo4090q0();
        }
    }

    @Override // ek3.AbstractC25005h, ij3.AbstractC34825n
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public void mo74331g(YearMonth yearMonth, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h) throws IOException {
        C18756c c18756cMo215325g = abstractC68912h.mo215325g(abstractC6655f, abstractC68912h.m215322d(yearMonth, mo74323w(abstractC34812a0)));
        if (c18756cMo215325g.f61048f == EnumC6659j.START_ARRAY) {
            m74353E(yearMonth, abstractC6655f, abstractC34812a0);
        } else {
            DateTimeFormatter dateTimeFormatter = this.f89935h;
            abstractC6655f.mo4094s1(dateTimeFormatter == null ? yearMonth.toString() : yearMonth.format(dateTimeFormatter));
        }
        abstractC68912h.mo215326h(abstractC6655f, c18756cMo215325g);
    }

    @Override // ek3.AbstractC25004g
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public C25015r mo74316D(Boolean bool, DateTimeFormatter dateTimeFormatter, InterfaceC1146k.c cVar) {
        return new C25015r(this, bool, dateTimeFormatter);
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

    public C25015r(DateTimeFormatter dateTimeFormatter) {
        super(YearMonth.class, dateTimeFormatter);
    }

    public C25015r(C25015r c25015r, Boolean bool, DateTimeFormatter dateTimeFormatter) {
        super(c25015r, bool, dateTimeFormatter, null);
    }
}
