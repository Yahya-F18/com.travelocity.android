package dk3;

import ij3.AbstractC34818g;
import java.io.IOException;
import java.time.DateTimeException;
import java.time.ZoneId;

/* compiled from: ZoneIdKeyDeserializer.java */
/* renamed from: dk3.n */
/* loaded from: classes10.dex */
public class C22252n extends AbstractC22242d {

    /* renamed from: d */
    public static final C22252n f76872d = new C22252n();

    @Override // dk3.AbstractC22242d
    /* renamed from: c */
    public Object mo65107c(String str, AbstractC34818g abstractC34818g) throws IOException {
        try {
            return ZoneId.of(str);
        } catch (DateTimeException e14) {
            return this.m65111b(abstractC34818g, ZoneId.class, e14, str);
        }
    }
}
