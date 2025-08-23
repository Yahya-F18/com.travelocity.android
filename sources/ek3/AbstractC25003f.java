package ek3;

import bj3.AbstractC6655f;
import bj3.EnumC6659j;
import bk3.C6679a;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34812a0;
import ij3.AbstractC34825n;
import ij3.EnumC34837z;
import ij3.InterfaceC34815d;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.time.temporal.Temporal;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;

/* compiled from: InstantSerializerBase.java */
/* renamed from: ek3.f */
/* loaded from: classes10.dex */
public abstract class AbstractC25003f<T extends Temporal> extends AbstractC25004g<T> {

    /* renamed from: j */
    public final DateTimeFormatter f89929j;

    /* renamed from: k */
    public final ToLongFunction<T> f89930k;

    /* renamed from: l */
    public final ToLongFunction<T> f89931l;

    /* renamed from: m */
    public final ToIntFunction<T> f89932m;

    public AbstractC25003f(Class<T> cls, ToLongFunction<T> toLongFunction, ToLongFunction<T> toLongFunction2, ToIntFunction<T> toIntFunction, DateTimeFormatter dateTimeFormatter) {
        super(cls, null);
        this.f89929j = dateTimeFormatter;
        this.f89930k = toLongFunction;
        this.f89931l = toLongFunction2;
        this.f89932m = toIntFunction;
    }

    /* renamed from: E */
    public String m74326E(T t14, AbstractC34812a0 abstractC34812a0) {
        DateTimeFormatter dateTimeFormatterWithZone = this.f89935h;
        if (dateTimeFormatterWithZone == null) {
            dateTimeFormatterWithZone = this.f89929j;
        }
        if (dateTimeFormatterWithZone == null) {
            return t14.toString();
        }
        if (dateTimeFormatterWithZone.getZone() == null && abstractC34812a0.mo103761l().m121985B() && abstractC34812a0.m103767o0(EnumC34837z.WRITE_DATES_WITH_CONTEXT_TIME_ZONE)) {
            dateTimeFormatterWithZone = dateTimeFormatterWithZone.withZone(abstractC34812a0.m103757h0().toZoneId());
        }
        return dateTimeFormatterWithZone.format(t14);
    }

    @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public void mo74322f(T t14, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        if (!m74329B(abstractC34812a0)) {
            abstractC6655f.mo4094s1(m74326E(t14, abstractC34812a0));
        } else if (m74328A(abstractC34812a0)) {
            abstractC6655f.mo4067V0(C6679a.m29006b(this.f89931l.applyAsLong(t14), this.f89932m.applyAsInt(t14)));
        } else {
            abstractC6655f.mo4057L0(this.f89930k.applyAsLong(t14));
        }
    }

    @Override // ek3.AbstractC25004g, wj3.InterfaceC79581i
    /* renamed from: a */
    public /* bridge */ /* synthetic */ AbstractC34825n mo74321a(AbstractC34812a0 abstractC34812a0, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        return super.mo74321a(abstractC34812a0, interfaceC34815d);
    }

    @Override // ek3.AbstractC25005h
    /* renamed from: w */
    public EnumC6659j mo74323w(AbstractC34812a0 abstractC34812a0) {
        return m74329B(abstractC34812a0) ? m74328A(abstractC34812a0) ? EnumC6659j.VALUE_NUMBER_FLOAT : EnumC6659j.VALUE_NUMBER_INT : EnumC6659j.VALUE_STRING;
    }

    public AbstractC25003f(AbstractC25003f<T> abstractC25003f, Boolean bool, Boolean bool2, DateTimeFormatter dateTimeFormatter) {
        super(abstractC25003f, bool, bool2, dateTimeFormatter, null);
        this.f89929j = abstractC25003f.f89929j;
        this.f89930k = abstractC25003f.f89930k;
        this.f89931l = abstractC25003f.f89931l;
        this.f89932m = abstractC25003f.f89932m;
    }
}
