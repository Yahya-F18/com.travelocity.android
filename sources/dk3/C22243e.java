package dk3;

import ij3.AbstractC34818g;
import java.io.IOException;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/* compiled from: LocalDateKeyDeserializer.java */
/* renamed from: dk3.e */
/* loaded from: classes10.dex */
public class C22243e extends AbstractC22242d {

    /* renamed from: d */
    public static final C22243e f76861d = new C22243e();

    @Override // dk3.AbstractC22242d
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public LocalDate mo65107c(String str, AbstractC34818g abstractC34818g) throws IOException {
        try {
            return LocalDate.parse(str, DateTimeFormatter.ISO_LOCAL_DATE);
        } catch (DateTimeException e14) {
            return (LocalDate) this.m65111b(abstractC34818g, LocalDate.class, e14, str);
        }
    }
}
