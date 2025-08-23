package dk3;

import ij3.AbstractC34818g;
import java.io.IOException;
import java.time.DateTimeException;
import java.time.Year;

/* compiled from: YearKeyDeserializer.java */
/* renamed from: dk3.l */
/* loaded from: classes10.dex */
public class C22250l extends AbstractC22242d {

    /* renamed from: d */
    public static final C22250l f76869d = new C22250l();

    @Override // dk3.AbstractC22242d
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Year mo65107c(String str, AbstractC34818g abstractC34818g) throws IOException {
        try {
            return Year.of(Integer.parseInt(str));
        } catch (NumberFormatException e14) {
            return (Year) this.m65111b(abstractC34818g, Year.class, new DateTimeException("Number format exception", e14), str);
        } catch (DateTimeException e15) {
            return (Year) this.m65111b(abstractC34818g, Year.class, e15, str);
        }
    }
}
