package ck3;

import aj3.InterfaceC1146k;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import com.expedia.creditcard.utils.CreditCardTimerFormatter;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import ij3.AbstractC34818g;
import ij3.EnumC34819h;
import java.io.IOException;
import java.time.DateTimeException;
import java.time.OffsetTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

/* compiled from: OffsetTimeDeserializer.java */
/* renamed from: ck3.x */
/* loaded from: classes10.dex */
public class C8348x extends AbstractC8341q<OffsetTime> {

    /* renamed from: k */
    public static final C8348x f42691k = new C8348x();
    private static final long serialVersionUID = 1;

    public C8348x() {
        this(DateTimeFormatter.ISO_OFFSET_TIME);
    }

    /* renamed from: H0 */
    public OffsetTime m34199H0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, String str) throws IOException {
        String strTrim = str.trim();
        if (strTrim.length() == 0) {
            return m34170u0(abstractC6657h, abstractC34818g, strTrim);
        }
        try {
            return OffsetTime.parse(strTrim, this.f42676i);
        } catch (DateTimeException e14) {
            return (OffsetTime) this.m34171v0(abstractC34818g, e14, strTrim);
        }
    }

    @Override // ij3.AbstractC34822k
    /* renamed from: I0, reason: merged with bridge method [inline-methods] */
    public OffsetTime deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        int i14;
        EnumC6659j enumC6659j = EnumC6659j.VALUE_STRING;
        if (abstractC6657h.mo28923b1(enumC6659j)) {
            return m34199H0(abstractC6657h, abstractC34818g, abstractC6657h.mo4132q0());
        }
        if (abstractC6657h.mo28930g1()) {
            return m34199H0(abstractC6657h, abstractC34818g, abstractC34818g.m103942E(abstractC6657h, this, handledType()));
        }
        if (!abstractC6657h.mo28928f1()) {
            if (abstractC6657h.mo28923b1(EnumC6659j.VALUE_EMBEDDED_OBJECT)) {
                return (OffsetTime) abstractC6657h.mo4107O();
            }
            if (abstractC6657h.mo28923b1(EnumC6659j.VALUE_NUMBER_INT)) {
                m34166B0(abstractC6657h, abstractC34818g);
            }
            throw abstractC34818g.m103977V0(abstractC6657h, handledType(), EnumC6659j.START_ARRAY, "Expected array or string.");
        }
        EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
        EnumC6659j enumC6659j2 = EnumC6659j.VALUE_NUMBER_INT;
        if (enumC6659jMo4128l1 != enumC6659j2) {
            EnumC6659j enumC6659j3 = EnumC6659j.END_ARRAY;
            if (enumC6659jMo4128l1 == enumC6659j3) {
                return null;
            }
            if ((enumC6659jMo4128l1 == enumC6659j || enumC6659jMo4128l1 == EnumC6659j.VALUE_EMBEDDED_OBJECT) && abstractC34818g.m104002t0(EnumC34819h.UNWRAP_SINGLE_VALUE_ARRAYS)) {
                OffsetTime offsetTimeDeserialize = deserialize(abstractC6657h, abstractC34818g);
                if (abstractC6657h.mo4128l1() != enumC6659j3) {
                    m172170p0(abstractC6657h, abstractC34818g);
                }
                return offsetTimeDeserialize;
            }
            abstractC34818g.m103949H0(handledType(), "Unexpected token (%s) within Array, expected VALUE_NUMBER_INT", enumC6659jMo4128l1);
        }
        int iMo4111Y = abstractC6657h.mo4111Y();
        int iMo28932j1 = abstractC6657h.mo28932j1(-1);
        if (iMo28932j1 == -1) {
            EnumC6659j enumC6659jMo28946z = abstractC6657h.mo28946z();
            if (enumC6659jMo28946z == EnumC6659j.END_ARRAY) {
                return null;
            }
            if (enumC6659jMo28946z != enumC6659j2) {
                m34175z0(abstractC34818g, enumC6659j2, CreditCardTimerFormatter.MINUTES_KEY);
            }
            iMo28932j1 = abstractC6657h.mo4111Y();
        }
        int i15 = 0;
        if (abstractC6657h.mo4128l1() == enumC6659j2) {
            int iMo4111Y2 = abstractC6657h.mo4111Y();
            if (abstractC6657h.mo4128l1() == enumC6659j2) {
                int iMo4111Y3 = abstractC6657h.mo4111Y();
                if (iMo4111Y3 < 1000 && !abstractC34818g.m104002t0(EnumC34819h.READ_DATE_TIMESTAMPS_AS_NANOSECONDS)) {
                    iMo4111Y3 *= 1000000;
                }
                i15 = iMo4111Y3;
                abstractC6657h.mo4128l1();
            }
            i14 = i15;
            i15 = iMo4111Y2;
        } else {
            i14 = 0;
        }
        if (abstractC6657h.mo28946z() != enumC6659j) {
            throw abstractC34818g.m103977V0(abstractC6657h, handledType(), enumC6659j, "Expected string for TimeZone after numeric values");
        }
        OffsetTime offsetTimeOf = OffsetTime.of(iMo4111Y, iMo28932j1, i15, i14, ZoneOffset.of(abstractC6657h.mo4132q0()));
        EnumC6659j enumC6659jMo4128l12 = abstractC6657h.mo4128l1();
        EnumC6659j enumC6659j4 = EnumC6659j.END_ARRAY;
        if (enumC6659jMo4128l12 != enumC6659j4) {
            m34175z0(abstractC34818g, enumC6659j4, C20314k.a.f69533e);
        }
        return offsetTimeOf;
    }

    @Override // ck3.AbstractC8341q
    /* renamed from: J0, reason: merged with bridge method [inline-methods] */
    public C8348x mo34151E0(DateTimeFormatter dateTimeFormatter) {
        return new C8348x(dateTimeFormatter);
    }

    @Override // ck3.AbstractC8341q
    /* renamed from: K0, reason: merged with bridge method [inline-methods] */
    public C8348x mo34152F0(Boolean bool) {
        return new C8348x(this, bool);
    }

    public C8348x(DateTimeFormatter dateTimeFormatter) {
        super(OffsetTime.class, dateTimeFormatter);
    }

    public C8348x(C8348x c8348x, Boolean bool) {
        super(c8348x, bool);
    }

    @Override // ck3.AbstractC8341q
    /* renamed from: L0, reason: merged with bridge method [inline-methods] */
    public C8348x mo34153G0(InterfaceC1146k.c cVar) {
        return this;
    }
}
