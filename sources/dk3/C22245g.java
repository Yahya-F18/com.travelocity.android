package dk3;

import ij3.AbstractC34818g;
import java.io.IOException;
import java.time.DateTimeException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/* compiled from: LocalTimeKeyDeserializer.java */
/* renamed from: dk3.g */
/* loaded from: classes10.dex */
public class C22245g extends AbstractC22242d {

    /* renamed from: d */
    public static final C22245g f76863d = new C22245g();

    @Override // dk3.AbstractC22242d
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public LocalTime mo65107c(String str, AbstractC34818g abstractC34818g) throws IOException {
        try {
            return LocalTime.parse(str, DateTimeFormatter.ISO_LOCAL_TIME);
        } catch (DateTimeException e14) {
            return (LocalTime) this.m65111b(abstractC34818g, LocalTime.class, e14, str);
        }
    }
}
