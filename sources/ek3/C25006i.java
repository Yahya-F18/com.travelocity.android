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
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import sj3.AbstractC68912h;

/* compiled from: LocalDateSerializer.java */
/* renamed from: ek3.i */
/* loaded from: classes10.dex */
public class C25006i extends AbstractC25004g<LocalDate> {

    /* renamed from: j */
    public static final C25006i f89937j = new C25006i();
    private static final long serialVersionUID = 1;

    /* compiled from: LocalDateSerializer.java */
    /* renamed from: ek3.i$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f89938a;

        static {
            int[] iArr = new int[EnumC6659j.values().length];
            f89938a = iArr;
            try {
                iArr[EnumC6659j.START_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f89938a[EnumC6659j.VALUE_NUMBER_INT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public C25006i() {
        super(LocalDate.class);
    }

    /* renamed from: E */
    public void m74332E(LocalDate localDate, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        abstractC6655f.mo4055K0(localDate.getYear());
        abstractC6655f.mo4055K0(localDate.getMonthValue());
        abstractC6655f.mo4055K0(localDate.getDayOfMonth());
    }

    @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public void mo74322f(LocalDate localDate, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        if (!m74329B(abstractC34812a0)) {
            DateTimeFormatter dateTimeFormatter = this.f89935h;
            abstractC6655f.mo4094s1(dateTimeFormatter == null ? localDate.toString() : localDate.format(dateTimeFormatter));
        } else {
            if (this.f89936i == InterfaceC1146k.c.NUMBER_INT) {
                abstractC6655f.mo4057L0(localDate.toEpochDay());
                return;
            }
            abstractC6655f.mo4081k1();
            m74332E(localDate, abstractC6655f, abstractC34812a0);
            abstractC6655f.mo4090q0();
        }
    }

    @Override // ek3.AbstractC25005h, ij3.AbstractC34825n
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public void mo74331g(LocalDate localDate, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h) throws IOException {
        C18756c c18756cMo215325g = abstractC68912h.mo215325g(abstractC6655f, abstractC68912h.m215322d(localDate, mo74323w(abstractC34812a0)));
        int i14 = a.f89938a[c18756cMo215325g.f61048f.ordinal()];
        if (i14 == 1) {
            m74332E(localDate, abstractC6655f, abstractC34812a0);
        } else if (i14 != 2) {
            DateTimeFormatter dateTimeFormatter = this.f89935h;
            abstractC6655f.mo4094s1(dateTimeFormatter == null ? localDate.toString() : localDate.format(dateTimeFormatter));
        } else {
            abstractC6655f.mo4057L0(localDate.toEpochDay());
        }
        abstractC68912h.mo215326h(abstractC6655f, c18756cMo215325g);
    }

    @Override // ek3.AbstractC25004g
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public C25006i mo74316D(Boolean bool, DateTimeFormatter dateTimeFormatter, InterfaceC1146k.c cVar) {
        return new C25006i(this, bool, dateTimeFormatter, cVar);
    }

    @Override // ek3.AbstractC25004g, wj3.InterfaceC79581i
    /* renamed from: a */
    public /* bridge */ /* synthetic */ AbstractC34825n mo74321a(AbstractC34812a0 abstractC34812a0, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        return super.mo74321a(abstractC34812a0, interfaceC34815d);
    }

    @Override // ek3.AbstractC25005h
    /* renamed from: w */
    public EnumC6659j mo74323w(AbstractC34812a0 abstractC34812a0) {
        return m74329B(abstractC34812a0) ? this.f89936i == InterfaceC1146k.c.NUMBER_INT ? EnumC6659j.VALUE_NUMBER_INT : EnumC6659j.START_ARRAY : EnumC6659j.VALUE_STRING;
    }

    public C25006i(C25006i c25006i, Boolean bool, DateTimeFormatter dateTimeFormatter, InterfaceC1146k.c cVar) {
        super(c25006i, bool, dateTimeFormatter, cVar);
    }
}
