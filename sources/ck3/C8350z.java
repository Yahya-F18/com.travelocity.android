package ck3;

import aj3.InterfaceC1146k;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import ij3.AbstractC34818g;
import ij3.EnumC34819h;
import java.io.IOException;
import java.time.DateTimeException;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;

/* compiled from: YearMonthDeserializer.java */
/* renamed from: ck3.z */
/* loaded from: classes10.dex */
public class C8350z extends AbstractC8341q<YearMonth> {

    /* renamed from: k */
    public static final C8350z f42693k = new C8350z();
    private static final long serialVersionUID = 1;

    public C8350z() {
        this(DateTimeFormatter.ofPattern("uuuu-MM"));
    }

    /* renamed from: H0 */
    public YearMonth m34210H0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, String str) throws IOException {
        String strTrim = str.trim();
        if (strTrim.length() == 0) {
            return m34170u0(abstractC6657h, abstractC34818g, strTrim);
        }
        try {
            return YearMonth.parse(strTrim, this.f42676i);
        } catch (DateTimeException e14) {
            return (YearMonth) this.m34171v0(abstractC34818g, e14, strTrim);
        }
    }

    @Override // ij3.AbstractC34822k
    /* renamed from: I0, reason: merged with bridge method [inline-methods] */
    public YearMonth deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        EnumC6659j enumC6659j = EnumC6659j.VALUE_STRING;
        if (abstractC6657h.mo28923b1(enumC6659j)) {
            return m34210H0(abstractC6657h, abstractC34818g, abstractC6657h.mo4132q0());
        }
        if (abstractC6657h.mo28930g1()) {
            return m34210H0(abstractC6657h, abstractC34818g, abstractC34818g.m103942E(abstractC6657h, this, handledType()));
        }
        if (!abstractC6657h.mo28928f1()) {
            return abstractC6657h.mo28923b1(EnumC6659j.VALUE_EMBEDDED_OBJECT) ? (YearMonth) abstractC6657h.mo4107O() : (YearMonth) m34173x0(abstractC34818g, abstractC6657h, enumC6659j, EnumC6659j.START_ARRAY);
        }
        EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
        EnumC6659j enumC6659j2 = EnumC6659j.END_ARRAY;
        if (enumC6659jMo4128l1 == enumC6659j2) {
            return null;
        }
        if ((enumC6659jMo4128l1 == enumC6659j || enumC6659jMo4128l1 == EnumC6659j.VALUE_EMBEDDED_OBJECT) && abstractC34818g.m104002t0(EnumC34819h.UNWRAP_SINGLE_VALUE_ARRAYS)) {
            YearMonth yearMonthDeserialize = deserialize(abstractC6657h, abstractC34818g);
            if (abstractC6657h.mo4128l1() != enumC6659j2) {
                m172170p0(abstractC6657h, abstractC34818g);
            }
            return yearMonthDeserialize;
        }
        EnumC6659j enumC6659j3 = EnumC6659j.VALUE_NUMBER_INT;
        if (enumC6659jMo4128l1 != enumC6659j3) {
            m34175z0(abstractC34818g, enumC6659j3, "years");
        }
        int iMo4111Y = abstractC6657h.mo4111Y();
        int iMo28932j1 = abstractC6657h.mo28932j1(-1);
        if (iMo28932j1 == -1) {
            if (!abstractC6657h.mo28923b1(enumC6659j3)) {
                m34175z0(abstractC34818g, enumC6659j3, "months");
            }
            iMo28932j1 = abstractC6657h.mo4111Y();
        }
        if (abstractC6657h.mo4128l1() == enumC6659j2) {
            return YearMonth.of(iMo4111Y, iMo28932j1);
        }
        throw abstractC34818g.m103977V0(abstractC6657h, handledType(), enumC6659j2, "Expected array to end");
    }

    @Override // ck3.AbstractC8341q
    /* renamed from: J0, reason: merged with bridge method [inline-methods] */
    public C8350z mo34151E0(DateTimeFormatter dateTimeFormatter) {
        return new C8350z(dateTimeFormatter);
    }

    @Override // ck3.AbstractC8341q
    /* renamed from: K0, reason: merged with bridge method [inline-methods] */
    public C8350z mo34152F0(Boolean bool) {
        return new C8350z(this, bool);
    }

    public C8350z(DateTimeFormatter dateTimeFormatter) {
        super(YearMonth.class, dateTimeFormatter);
    }

    public C8350z(C8350z c8350z, Boolean bool) {
        super(c8350z, bool);
    }

    @Override // ck3.AbstractC8341q
    /* renamed from: L0, reason: merged with bridge method [inline-methods] */
    public C8350z mo34153G0(InterfaceC1146k.c cVar) {
        return this;
    }
}
