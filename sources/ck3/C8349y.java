package ck3;

import aj3.InterfaceC1146k;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import bj3.EnumC6663n;
import ej3.C24967h;
import ij3.AbstractC34818g;
import java.io.IOException;
import java.time.DateTimeException;
import java.time.Year;
import java.time.format.DateTimeFormatter;

/* compiled from: YearDeserializer.java */
/* renamed from: ck3.y */
/* loaded from: classes10.dex */
public class C8349y extends AbstractC8341q<Year> {

    /* renamed from: k */
    public static final C8349y f42692k = new C8349y();
    private static final long serialVersionUID = 1;

    public C8349y() {
        this(null);
    }

    /* renamed from: H0 */
    public Year m34204H0(AbstractC34818g abstractC34818g, int i14) {
        return Year.of(i14);
    }

    /* renamed from: I0 */
    public Year m34205I0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, String str) throws IOException {
        String strTrim = str.trim();
        if (strTrim.length() == 0) {
            return m34170u0(abstractC6657h, abstractC34818g, strTrim);
        }
        if (abstractC34818g.m104000s0(EnumC6663n.UNTYPED_SCALARS) && m34174y0(strTrim)) {
            return m34204H0(abstractC34818g, C24967h.m74204i(strTrim));
        }
        try {
            DateTimeFormatter dateTimeFormatter = this.f42676i;
            return dateTimeFormatter == null ? Year.parse(strTrim) : Year.parse(strTrim, dateTimeFormatter);
        } catch (DateTimeException e14) {
            return (Year) m34171v0(abstractC34818g, e14, strTrim);
        }
    }

    @Override // ij3.AbstractC34822k
    /* renamed from: J0, reason: merged with bridge method [inline-methods] */
    public Year deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
        EnumC6659j enumC6659j = EnumC6659j.VALUE_STRING;
        if (enumC6659jMo28929g == enumC6659j) {
            return m34205I0(abstractC6657h, abstractC34818g, abstractC6657h.mo4132q0());
        }
        if (enumC6659jMo28929g == EnumC6659j.START_OBJECT) {
            return m34205I0(abstractC6657h, abstractC34818g, abstractC34818g.m103942E(abstractC6657h, this, handledType()));
        }
        EnumC6659j enumC6659j2 = EnumC6659j.VALUE_NUMBER_INT;
        return enumC6659jMo28929g == enumC6659j2 ? m34204H0(abstractC34818g, abstractC6657h.mo4111Y()) : enumC6659jMo28929g == EnumC6659j.VALUE_EMBEDDED_OBJECT ? (Year) abstractC6657h.mo4107O() : abstractC6657h.mo28923b1(EnumC6659j.START_ARRAY) ? mo138753o(abstractC6657h, abstractC34818g) : (Year) m34173x0(abstractC34818g, abstractC6657h, enumC6659j, enumC6659j2);
    }

    @Override // ck3.AbstractC8341q
    /* renamed from: K0, reason: merged with bridge method [inline-methods] */
    public C8349y mo34151E0(DateTimeFormatter dateTimeFormatter) {
        return new C8349y(dateTimeFormatter);
    }

    @Override // ck3.AbstractC8341q
    /* renamed from: L0, reason: merged with bridge method [inline-methods] */
    public C8349y mo34152F0(Boolean bool) {
        return new C8349y(this, bool);
    }

    public C8349y(DateTimeFormatter dateTimeFormatter) {
        super(Year.class, dateTimeFormatter);
    }

    public C8349y(C8349y c8349y, Boolean bool) {
        super(c8349y, bool);
    }

    @Override // ck3.AbstractC8341q
    /* renamed from: M0, reason: merged with bridge method [inline-methods] */
    public C8349y mo34153G0(InterfaceC1146k.c cVar) {
        return this;
    }
}
