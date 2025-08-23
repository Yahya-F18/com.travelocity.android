package dk3;

import ij3.AbstractC34818g;
import java.io.IOException;
import java.time.DateTimeException;
import java.time.ZoneOffset;

/* compiled from: ZoneOffsetKeyDeserializer.java */
/* renamed from: dk3.o */
/* loaded from: classes10.dex */
public class C22253o extends AbstractC22242d {

    /* renamed from: d */
    public static final C22253o f76873d = new C22253o();

    @Override // dk3.AbstractC22242d
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public ZoneOffset mo65107c(String str, AbstractC34818g abstractC34818g) throws IOException {
        try {
            return ZoneOffset.of(str);
        } catch (DateTimeException e14) {
            return (ZoneOffset) this.m65111b(abstractC34818g, ZoneOffset.class, e14, str);
        }
    }
}
