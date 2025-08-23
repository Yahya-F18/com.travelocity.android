package dk3;

import ij3.AbstractC34818g;
import java.io.IOException;
import java.time.DateTimeException;
import java.time.Duration;

/* compiled from: DurationKeyDeserializer.java */
/* renamed from: dk3.a */
/* loaded from: classes10.dex */
public class C22239a extends AbstractC22242d {

    /* renamed from: d */
    public static final C22239a f76859d = new C22239a();

    @Override // dk3.AbstractC22242d
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Duration mo65107c(String str, AbstractC34818g abstractC34818g) throws IOException {
        try {
            return Duration.parse(str);
        } catch (DateTimeException e14) {
            return (Duration) this.m65111b(abstractC34818g, Duration.class, e14, str);
        }
    }
}
