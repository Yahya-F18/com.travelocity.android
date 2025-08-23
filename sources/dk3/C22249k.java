package dk3;

import ij3.AbstractC34818g;
import java.io.IOException;
import java.time.DateTimeException;
import java.time.Period;

/* compiled from: PeriodKeyDeserializer.java */
/* renamed from: dk3.k */
/* loaded from: classes10.dex */
public class C22249k extends AbstractC22242d {

    /* renamed from: d */
    public static final C22249k f76868d = new C22249k();

    @Override // dk3.AbstractC22242d
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Period mo65107c(String str, AbstractC34818g abstractC34818g) throws IOException {
        try {
            return Period.parse(str);
        } catch (DateTimeException e14) {
            return (Period) this.m65111b(abstractC34818g, Period.class, e14, str);
        }
    }
}
