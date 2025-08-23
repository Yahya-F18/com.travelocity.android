package ek3;

import aj3.InterfaceC1146k;
import bj3.AbstractC6655f;
import bj3.EnumC6659j;
import ij3.AbstractC34812a0;
import ij3.EnumC34837z;
import java.io.IOException;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;

/* compiled from: ZonedDateTimeSerializer.java */
/* renamed from: ek3.x */
/* loaded from: classes10.dex */
public class C25021x extends AbstractC25003f<ZonedDateTime> {

    /* renamed from: o */
    public static final C25021x f89946o = new C25021x();
    private static final long serialVersionUID = 1;

    /* renamed from: n */
    public final Boolean f89947n;

    public C25021x() {
        this(DateTimeFormatter.ISO_OFFSET_DATE_TIME);
    }

    @Override // ek3.AbstractC25004g
    /* renamed from: C */
    public AbstractC25004g<?> mo74315C(Boolean bool, Boolean bool2) {
        return new C25021x(this, this.f89933f, bool2, this.f89935h, bool);
    }

    @Override // ek3.AbstractC25004g
    /* renamed from: D */
    public AbstractC25004g<?> mo74316D(Boolean bool, DateTimeFormatter dateTimeFormatter, InterfaceC1146k.c cVar) {
        return new C25021x(this, bool, dateTimeFormatter, this.f89947n);
    }

    @Override // ek3.AbstractC25003f, yj3.AbstractC85625j0, ij3.AbstractC34825n
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public void mo74322f(ZonedDateTime zonedDateTime, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        if (m74329B(abstractC34812a0) || !m74362I(abstractC34812a0)) {
            super.mo74322f(zonedDateTime, abstractC6655f, abstractC34812a0);
        } else {
            abstractC6655f.mo4094s1(DateTimeFormatter.ISO_ZONED_DATE_TIME.format(zonedDateTime));
        }
    }

    /* renamed from: I */
    public boolean m74362I(AbstractC34812a0 abstractC34812a0) {
        Boolean bool = this.f89947n;
        return bool != null ? bool.booleanValue() : abstractC34812a0.m103767o0(EnumC34837z.WRITE_DATES_WITH_ZONE_ID);
    }

    @Override // ek3.AbstractC25003f, ek3.AbstractC25005h
    /* renamed from: w */
    public EnumC6659j mo74323w(AbstractC34812a0 abstractC34812a0) {
        return (m74329B(abstractC34812a0) || !m74362I(abstractC34812a0)) ? super.mo74323w(abstractC34812a0) : EnumC6659j.VALUE_STRING;
    }

    public C25021x(DateTimeFormatter dateTimeFormatter) {
        super(ZonedDateTime.class, new ToLongFunction() { // from class: ek3.u
            @Override // java.util.function.ToLongFunction
            public final long applyAsLong(Object obj) {
                return ((ZonedDateTime) obj).toInstant().toEpochMilli();
            }
        }, new ToLongFunction() { // from class: ek3.v
            @Override // java.util.function.ToLongFunction
            public final long applyAsLong(Object obj) {
                return ((ZonedDateTime) obj).toEpochSecond();
            }
        }, new ToIntFunction() { // from class: ek3.w
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return ((ZonedDateTime) obj).getNano();
            }
        }, dateTimeFormatter);
        this.f89947n = null;
    }

    public C25021x(C25021x c25021x, Boolean bool, DateTimeFormatter dateTimeFormatter, Boolean bool2) {
        this(c25021x, bool, null, dateTimeFormatter, bool2);
    }

    public C25021x(C25021x c25021x, Boolean bool, Boolean bool2, DateTimeFormatter dateTimeFormatter, Boolean bool3) {
        super(c25021x, bool, bool2, dateTimeFormatter);
        this.f89947n = bool3;
    }
}
