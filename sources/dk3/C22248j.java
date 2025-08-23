package dk3;

import ij3.AbstractC34818g;
import java.io.IOException;
import java.time.DateTimeException;
import java.time.OffsetTime;
import java.time.format.DateTimeFormatter;

/* compiled from: OffsetTimeKeyDeserializer.java */
/* renamed from: dk3.j */
/* loaded from: classes10.dex */
public class C22248j extends AbstractC22242d {

    /* renamed from: d */
    public static final C22248j f76867d = new C22248j();

    @Override // dk3.AbstractC22242d
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public OffsetTime mo65107c(String str, AbstractC34818g abstractC34818g) throws IOException {
        try {
            return OffsetTime.parse(str, DateTimeFormatter.ISO_OFFSET_TIME);
        } catch (DateTimeException e14) {
            return (OffsetTime) this.m65111b(abstractC34818g, OffsetTime.class, e14, str);
        }
    }
}
