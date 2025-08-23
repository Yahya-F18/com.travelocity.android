package ek3;

import aj3.InterfaceC1146k;
import bj3.AbstractC6655f;
import bj3.EnumC6659j;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34812a0;
import ij3.AbstractC34825n;
import ij3.InterfaceC34815d;
import java.io.IOException;
import java.time.Year;
import java.time.format.DateTimeFormatter;

/* compiled from: YearSerializer.java */
/* renamed from: ek3.s */
/* loaded from: classes10.dex */
public class C25016s extends AbstractC25004g<Year> {

    /* renamed from: j */
    public static final C25016s f89945j = new C25016s();
    private static final long serialVersionUID = 1;

    public C25016s() {
        this(null);
    }

    @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public void mo74322f(Year year, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        if (m74329B(abstractC34812a0)) {
            abstractC6655f.mo4055K0(year.getValue());
        } else {
            DateTimeFormatter dateTimeFormatter = this.f89935h;
            abstractC6655f.mo4094s1(dateTimeFormatter == null ? year.toString() : year.format(dateTimeFormatter));
        }
    }

    @Override // ek3.AbstractC25004g
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public C25016s mo74316D(Boolean bool, DateTimeFormatter dateTimeFormatter, InterfaceC1146k.c cVar) {
        return new C25016s(this, bool, dateTimeFormatter);
    }

    @Override // ek3.AbstractC25004g, wj3.InterfaceC79581i
    /* renamed from: a */
    public /* bridge */ /* synthetic */ AbstractC34825n mo74321a(AbstractC34812a0 abstractC34812a0, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        return super.mo74321a(abstractC34812a0, interfaceC34815d);
    }

    @Override // ek3.AbstractC25005h
    /* renamed from: w */
    public EnumC6659j mo74323w(AbstractC34812a0 abstractC34812a0) {
        return m74329B(abstractC34812a0) ? EnumC6659j.VALUE_NUMBER_INT : EnumC6659j.VALUE_STRING;
    }

    public C25016s(DateTimeFormatter dateTimeFormatter) {
        super(Year.class, dateTimeFormatter);
    }

    public C25016s(C25016s c25016s, Boolean bool, DateTimeFormatter dateTimeFormatter) {
        super(c25016s, bool, dateTimeFormatter, null);
    }
}
