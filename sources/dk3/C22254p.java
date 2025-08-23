package dk3;

import ij3.AbstractC34818g;
import java.io.IOException;
import java.time.DateTimeException;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

/* compiled from: ZonedDateTimeKeyDeserializer.java */
/* renamed from: dk3.p */
/* loaded from: classes10.dex */
public class C22254p extends AbstractC22242d {

    /* renamed from: d */
    public static final C22254p f76874d = new C22254p();

    @Override // dk3.AbstractC22242d
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public ZonedDateTime mo65107c(String str, AbstractC34818g abstractC34818g) throws IOException {
        try {
            return ZonedDateTime.parse(str, DateTimeFormatter.ISO_OFFSET_DATE_TIME);
        } catch (DateTimeException e14) {
            return (ZonedDateTime) this.m65111b(abstractC34818g, ZonedDateTime.class, e14, str);
        }
    }
}
