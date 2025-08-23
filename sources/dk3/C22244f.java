package dk3;

import ij3.AbstractC34818g;
import java.io.IOException;
import java.time.DateTimeException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/* compiled from: LocalDateTimeKeyDeserializer.java */
/* renamed from: dk3.f */
/* loaded from: classes10.dex */
public class C22244f extends AbstractC22242d {

    /* renamed from: d */
    public static final C22244f f76862d = new C22244f();

    @Override // dk3.AbstractC22242d
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public LocalDateTime mo65107c(String str, AbstractC34818g abstractC34818g) throws IOException {
        try {
            return LocalDateTime.parse(str, DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        } catch (DateTimeException e14) {
            return (LocalDateTime) this.m65111b(abstractC34818g, LocalDateTime.class, e14, str);
        }
    }
}
