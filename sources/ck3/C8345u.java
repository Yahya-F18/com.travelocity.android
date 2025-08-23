package ck3;

import aj3.InterfaceC1146k;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import ij3.AbstractC34818g;
import ij3.EnumC34819h;
import java.io.IOException;
import java.time.DateTimeException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/* compiled from: LocalDateTimeDeserializer.java */
/* renamed from: ck3.u */
/* loaded from: classes10.dex */
public class C8345u extends AbstractC8341q<LocalDateTime> {

    /* renamed from: k */
    public static final DateTimeFormatter f42686k = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    /* renamed from: l */
    public static final C8345u f42687l = new C8345u();
    private static final long serialVersionUID = 1;

    public C8345u() {
        this(f42686k);
    }

    /* renamed from: H0 */
    public LocalDateTime m34184H0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, String str) throws IOException {
        String strTrim = str.trim();
        if (strTrim.length() == 0) {
            return m34170u0(abstractC6657h, abstractC34818g, strTrim);
        }
        try {
            return (this.f42676i == f42686k && strTrim.length() > 10 && strTrim.charAt(10) == 'T' && strTrim.endsWith("Z")) ? m34168A0() ? LocalDateTime.parse(strTrim.substring(0, strTrim.length() - 1), this.f42676i) : (LocalDateTime) abstractC34818g.m103997p0(m172168o0(abstractC34818g).m104054r(), strTrim, "Should not contain offset when 'strict' mode set for property or type (enable 'lenient' handling to allow)", new Object[0]) : LocalDateTime.parse(strTrim, this.f42676i);
        } catch (DateTimeException e14) {
            return (LocalDateTime) m34171v0(abstractC34818g, e14, strTrim);
        }
    }

    @Override // ij3.AbstractC34822k
    /* renamed from: I0, reason: merged with bridge method [inline-methods] */
    public LocalDateTime deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        if (abstractC6657h.mo28924c1(6)) {
            return m34184H0(abstractC6657h, abstractC34818g, abstractC6657h.mo4132q0());
        }
        if (abstractC6657h.mo28930g1()) {
            return m34184H0(abstractC6657h, abstractC34818g, abstractC34818g.m103942E(abstractC6657h, this, handledType()));
        }
        if (abstractC6657h.mo28928f1()) {
            EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
            EnumC6659j enumC6659j = EnumC6659j.END_ARRAY;
            if (enumC6659jMo4128l1 == enumC6659j) {
                return null;
            }
            if ((enumC6659jMo4128l1 == EnumC6659j.VALUE_STRING || enumC6659jMo4128l1 == EnumC6659j.VALUE_EMBEDDED_OBJECT) && abstractC34818g.m104002t0(EnumC34819h.UNWRAP_SINGLE_VALUE_ARRAYS)) {
                LocalDateTime localDateTimeDeserialize = deserialize(abstractC6657h, abstractC34818g);
                if (abstractC6657h.mo4128l1() != enumC6659j) {
                    m172170p0(abstractC6657h, abstractC34818g);
                }
                return localDateTimeDeserialize;
            }
            if (enumC6659jMo4128l1 == EnumC6659j.VALUE_NUMBER_INT) {
                int iMo4111Y = abstractC6657h.mo4111Y();
                int iMo28932j1 = abstractC6657h.mo28932j1(-1);
                int iMo28932j12 = abstractC6657h.mo28932j1(-1);
                int iMo28932j13 = abstractC6657h.mo28932j1(-1);
                int iMo28932j14 = abstractC6657h.mo28932j1(-1);
                if (abstractC6657h.mo4128l1() == enumC6659j) {
                    return LocalDateTime.of(iMo4111Y, iMo28932j1, iMo28932j12, iMo28932j13, iMo28932j14);
                }
                int iMo4111Y2 = abstractC6657h.mo4111Y();
                if (abstractC6657h.mo4128l1() == enumC6659j) {
                    return LocalDateTime.of(iMo4111Y, iMo28932j1, iMo28932j12, iMo28932j13, iMo28932j14, iMo4111Y2);
                }
                int iMo4111Y3 = abstractC6657h.mo4111Y();
                if (iMo4111Y3 < 1000 && !abstractC34818g.m104002t0(EnumC34819h.READ_DATE_TIMESTAMPS_AS_NANOSECONDS)) {
                    iMo4111Y3 *= 1000000;
                }
                int i14 = iMo4111Y3;
                if (abstractC6657h.mo4128l1() == enumC6659j) {
                    return LocalDateTime.of(iMo4111Y, iMo28932j1, iMo28932j12, iMo28932j13, iMo28932j14, iMo4111Y2, i14);
                }
                throw abstractC34818g.m103977V0(abstractC6657h, handledType(), enumC6659j, "Expected array to end");
            }
            abstractC34818g.m103949H0(handledType(), "Unexpected token (%s) within Array, expected VALUE_NUMBER_INT", enumC6659jMo4128l1);
        }
        if (abstractC6657h.mo28923b1(EnumC6659j.VALUE_EMBEDDED_OBJECT)) {
            return (LocalDateTime) abstractC6657h.mo4107O();
        }
        if (abstractC6657h.mo28923b1(EnumC6659j.VALUE_NUMBER_INT)) {
            m34166B0(abstractC6657h, abstractC34818g);
        }
        return (LocalDateTime) m34172w0(abstractC34818g, abstractC6657h, "Expected array or string.", new Object[0]);
    }

    @Override // ck3.AbstractC8341q
    /* renamed from: J0, reason: merged with bridge method [inline-methods] */
    public C8345u mo34151E0(DateTimeFormatter dateTimeFormatter) {
        return new C8345u(dateTimeFormatter);
    }

    @Override // ck3.AbstractC8341q
    /* renamed from: K0, reason: merged with bridge method [inline-methods] */
    public C8345u mo34152F0(Boolean bool) {
        return new C8345u(this, bool);
    }

    public C8345u(DateTimeFormatter dateTimeFormatter) {
        super(LocalDateTime.class, dateTimeFormatter);
    }

    public C8345u(C8345u c8345u, Boolean bool) {
        super(c8345u, bool);
    }

    @Override // ck3.AbstractC8341q
    /* renamed from: L0, reason: merged with bridge method [inline-methods] */
    public C8345u mo34153G0(InterfaceC1146k.c cVar) {
        return this;
    }
}
