package ck3;

import aj3.InterfaceC1146k;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import ij3.AbstractC34818g;
import ij3.EnumC34819h;
import java.io.IOException;
import java.time.DateTimeException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/* compiled from: LocalTimeDeserializer.java */
/* renamed from: ck3.v */
/* loaded from: classes10.dex */
public class C8346v extends AbstractC8341q<LocalTime> {

    /* renamed from: k */
    public static final DateTimeFormatter f42688k = DateTimeFormatter.ISO_LOCAL_TIME;

    /* renamed from: l */
    public static final C8346v f42689l = new C8346v();
    private static final long serialVersionUID = 1;

    public C8346v() {
        this(f42688k);
    }

    /* renamed from: H0 */
    public LocalTime m34189H0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, String str) throws IOException {
        String strTrim = str.trim();
        if (strTrim.length() == 0) {
            return m34170u0(abstractC6657h, abstractC34818g, strTrim);
        }
        DateTimeFormatter dateTimeFormatter = this.f42676i;
        try {
            return (dateTimeFormatter == f42688k && strTrim.contains("T")) ? LocalTime.parse(strTrim, DateTimeFormatter.ISO_LOCAL_DATE_TIME) : LocalTime.parse(strTrim, dateTimeFormatter);
        } catch (DateTimeException e14) {
            return (LocalTime) m34171v0(abstractC34818g, e14, strTrim);
        }
    }

    @Override // ij3.AbstractC34822k
    /* renamed from: I0, reason: merged with bridge method [inline-methods] */
    public LocalTime deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        EnumC6659j enumC6659j = EnumC6659j.VALUE_STRING;
        if (abstractC6657h.mo28923b1(enumC6659j)) {
            return m34189H0(abstractC6657h, abstractC34818g, abstractC6657h.mo4132q0());
        }
        if (abstractC6657h.mo28930g1()) {
            return m34189H0(abstractC6657h, abstractC34818g, abstractC34818g.m103942E(abstractC6657h, this, handledType()));
        }
        if (abstractC6657h.mo28928f1()) {
            EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
            EnumC6659j enumC6659j2 = EnumC6659j.END_ARRAY;
            if (enumC6659jMo4128l1 == enumC6659j2) {
                return null;
            }
            if (abstractC34818g.m104002t0(EnumC34819h.UNWRAP_SINGLE_VALUE_ARRAYS) && (enumC6659jMo4128l1 == enumC6659j || enumC6659jMo4128l1 == EnumC6659j.VALUE_EMBEDDED_OBJECT)) {
                LocalTime localTimeDeserialize = deserialize(abstractC6657h, abstractC34818g);
                if (abstractC6657h.mo4128l1() != enumC6659j2) {
                    m172170p0(abstractC6657h, abstractC34818g);
                }
                return localTimeDeserialize;
            }
            if (enumC6659jMo4128l1 == EnumC6659j.VALUE_NUMBER_INT) {
                int iMo4111Y = abstractC6657h.mo4111Y();
                abstractC6657h.mo4128l1();
                int iMo4111Y2 = abstractC6657h.mo4111Y();
                if (abstractC6657h.mo4128l1() == enumC6659j2) {
                    return LocalTime.of(iMo4111Y, iMo4111Y2);
                }
                int iMo4111Y3 = abstractC6657h.mo4111Y();
                if (abstractC6657h.mo4128l1() == enumC6659j2) {
                    return LocalTime.of(iMo4111Y, iMo4111Y2, iMo4111Y3);
                }
                int iMo4111Y4 = abstractC6657h.mo4111Y();
                if (iMo4111Y4 < 1000 && !abstractC34818g.m104002t0(EnumC34819h.READ_DATE_TIMESTAMPS_AS_NANOSECONDS)) {
                    iMo4111Y4 *= 1000000;
                }
                if (abstractC6657h.mo4128l1() == enumC6659j2) {
                    return LocalTime.of(iMo4111Y, iMo4111Y2, iMo4111Y3, iMo4111Y4);
                }
                throw abstractC34818g.m103977V0(abstractC6657h, handledType(), enumC6659j2, "Expected array to end");
            }
            abstractC34818g.m103949H0(handledType(), "Unexpected token (%s) within Array, expected VALUE_NUMBER_INT", enumC6659jMo4128l1);
        }
        if (abstractC6657h.mo28923b1(EnumC6659j.VALUE_EMBEDDED_OBJECT)) {
            return (LocalTime) abstractC6657h.mo4107O();
        }
        if (abstractC6657h.mo28923b1(EnumC6659j.VALUE_NUMBER_INT)) {
            m34166B0(abstractC6657h, abstractC34818g);
        }
        return (LocalTime) m34172w0(abstractC34818g, abstractC6657h, "Expected array or string.", new Object[0]);
    }

    @Override // ck3.AbstractC8341q
    /* renamed from: J0, reason: merged with bridge method [inline-methods] */
    public C8346v mo34151E0(DateTimeFormatter dateTimeFormatter) {
        return new C8346v(dateTimeFormatter);
    }

    @Override // ck3.AbstractC8341q
    /* renamed from: K0, reason: merged with bridge method [inline-methods] */
    public C8346v mo34152F0(Boolean bool) {
        return new C8346v(this, bool);
    }

    public C8346v(DateTimeFormatter dateTimeFormatter) {
        super(LocalTime.class, dateTimeFormatter);
    }

    public C8346v(C8346v c8346v, Boolean bool) {
        super(c8346v, bool);
    }

    @Override // ck3.AbstractC8341q
    /* renamed from: L0, reason: merged with bridge method [inline-methods] */
    public C8346v mo34153G0(InterfaceC1146k.c cVar) {
        return this;
    }
}
