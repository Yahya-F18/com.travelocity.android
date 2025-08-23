package ck3;

import aj3.InterfaceC1146k;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import ij3.AbstractC34818g;
import ij3.EnumC34819h;
import java.io.IOException;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/* compiled from: LocalDateDeserializer.java */
/* renamed from: ck3.t */
/* loaded from: classes10.dex */
public class C8344t extends AbstractC8341q<LocalDate> {

    /* renamed from: k */
    public static final DateTimeFormatter f42684k = DateTimeFormatter.ISO_LOCAL_DATE;

    /* renamed from: l */
    public static final C8344t f42685l = new C8344t();
    private static final long serialVersionUID = 1;

    public C8344t() {
        this(f42684k);
    }

    /* renamed from: H0 */
    public LocalDate m34179H0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, String str) throws IOException {
        String strTrim = str.trim();
        if (strTrim.length() == 0) {
            return m34170u0(abstractC6657h, abstractC34818g, strTrim);
        }
        try {
            DateTimeFormatter dateTimeFormatter = this.f42676i;
            return (dateTimeFormatter == f42684k && strTrim.length() > 10 && strTrim.charAt(10) == 'T') ? m34168A0() ? strTrim.endsWith("Z") ? LocalDate.parse(strTrim.substring(0, strTrim.length() - 1), DateTimeFormatter.ISO_LOCAL_DATE_TIME) : LocalDate.parse(strTrim, DateTimeFormatter.ISO_LOCAL_DATE_TIME) : (LocalDate) abstractC34818g.m103997p0(m172168o0(abstractC34818g).m104054r(), strTrim, "Should not contain time component when 'strict' mode set for property or type (enable 'lenient' handling to allow)", new Object[0]) : LocalDate.parse(strTrim, dateTimeFormatter);
        } catch (DateTimeException e14) {
            return (LocalDate) m34171v0(abstractC34818g, e14, strTrim);
        }
    }

    @Override // ij3.AbstractC34822k
    /* renamed from: I0, reason: merged with bridge method [inline-methods] */
    public LocalDate deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        EnumC6659j enumC6659j = EnumC6659j.VALUE_STRING;
        if (abstractC6657h.mo28923b1(enumC6659j)) {
            return m34179H0(abstractC6657h, abstractC34818g, abstractC6657h.mo4132q0());
        }
        if (abstractC6657h.mo28930g1()) {
            return m34179H0(abstractC6657h, abstractC34818g, abstractC34818g.m103942E(abstractC6657h, this, handledType()));
        }
        if (abstractC6657h.mo28928f1()) {
            EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
            EnumC6659j enumC6659j2 = EnumC6659j.END_ARRAY;
            if (enumC6659jMo4128l1 == enumC6659j2) {
                return null;
            }
            if (abstractC34818g.m104002t0(EnumC34819h.UNWRAP_SINGLE_VALUE_ARRAYS) && (enumC6659jMo4128l1 == enumC6659j || enumC6659jMo4128l1 == EnumC6659j.VALUE_EMBEDDED_OBJECT)) {
                LocalDate localDateDeserialize = deserialize(abstractC6657h, abstractC34818g);
                if (abstractC6657h.mo4128l1() != enumC6659j2) {
                    m172170p0(abstractC6657h, abstractC34818g);
                }
                return localDateDeserialize;
            }
            if (enumC6659jMo4128l1 == EnumC6659j.VALUE_NUMBER_INT) {
                int iMo4111Y = abstractC6657h.mo4111Y();
                int iMo28932j1 = abstractC6657h.mo28932j1(-1);
                int iMo28932j12 = abstractC6657h.mo28932j1(-1);
                if (abstractC6657h.mo4128l1() == enumC6659j2) {
                    return LocalDate.of(iMo4111Y, iMo28932j1, iMo28932j12);
                }
                throw abstractC34818g.m103977V0(abstractC6657h, handledType(), enumC6659j2, "Expected array to end");
            }
            abstractC34818g.m103949H0(handledType(), "Unexpected token (%s) within Array, expected VALUE_NUMBER_INT", enumC6659jMo4128l1);
        }
        return abstractC6657h.mo28923b1(EnumC6659j.VALUE_EMBEDDED_OBJECT) ? (LocalDate) abstractC6657h.mo4107O() : abstractC6657h.mo28923b1(EnumC6659j.VALUE_NUMBER_INT) ? (this.f42677j == InterfaceC1146k.c.NUMBER_INT || m34168A0()) ? LocalDate.ofEpochDay(abstractC6657h.mo4113Z()) : m34169t0(abstractC6657h, abstractC34818g, enumC6659j) : (LocalDate) m34172w0(abstractC34818g, abstractC6657h, "Expected array or string.", new Object[0]);
    }

    @Override // ck3.AbstractC8341q
    /* renamed from: J0, reason: merged with bridge method [inline-methods] */
    public C8344t mo34151E0(DateTimeFormatter dateTimeFormatter) {
        return new C8344t(this, dateTimeFormatter);
    }

    @Override // ck3.AbstractC8341q
    /* renamed from: K0, reason: merged with bridge method [inline-methods] */
    public C8344t mo34152F0(Boolean bool) {
        return new C8344t(this, bool);
    }

    @Override // ck3.AbstractC8341q
    /* renamed from: L0, reason: merged with bridge method [inline-methods] */
    public C8344t mo34153G0(InterfaceC1146k.c cVar) {
        return new C8344t(this, cVar);
    }

    public C8344t(DateTimeFormatter dateTimeFormatter) {
        super(LocalDate.class, dateTimeFormatter);
    }

    public C8344t(C8344t c8344t, DateTimeFormatter dateTimeFormatter) {
        super(c8344t, dateTimeFormatter);
    }

    public C8344t(C8344t c8344t, Boolean bool) {
        super(c8344t, bool);
    }

    public C8344t(C8344t c8344t, InterfaceC1146k.c cVar) {
        super(c8344t, cVar);
    }
}
