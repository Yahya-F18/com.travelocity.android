package dk3;

import ij3.AbstractC34818g;
import java.io.IOException;
import java.time.DateTimeException;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;

/* compiled from: OffsetDateTimeKeyDeserializer.java */
/* renamed from: dk3.i */
/* loaded from: classes10.dex */
public class C22247i extends AbstractC22242d {

    /* renamed from: d */
    public static final C22247i f76866d = new C22247i();

    @Override // dk3.AbstractC22242d
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public OffsetDateTime mo65107c(String str, AbstractC34818g abstractC34818g) throws IOException {
        try {
            return OffsetDateTime.parse(str, DateTimeFormatter.ISO_OFFSET_DATE_TIME);
        } catch (DateTimeException e14) {
            return (OffsetDateTime) this.m65111b(abstractC34818g, OffsetDateTime.class, e14, str);
        }
    }
}
