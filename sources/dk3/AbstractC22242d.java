package dk3;

import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34818g;
import ij3.AbstractC34826o;
import java.io.IOException;
import java.time.DateTimeException;

/* compiled from: Jsr310KeyDeserializer.java */
/* renamed from: dk3.d */
/* loaded from: classes10.dex */
public abstract class AbstractC22242d extends AbstractC34826o {
    @Override // ij3.AbstractC34826o
    /* renamed from: a */
    public final Object mo65110a(String str, AbstractC34818g abstractC34818g) throws IOException {
        if ("".equals(str)) {
            return null;
        }
        return mo65107c(str, abstractC34818g);
    }

    /* renamed from: b */
    public <T> T m65111b(AbstractC34818g abstractC34818g, Class<?> cls, DateTimeException dateTimeException, String str) throws IOException {
        try {
            return (T) abstractC34818g.m103994m0(cls, str, "Failed to deserialize %s: (%s) %s", cls.getName(), dateTimeException.getClass().getName(), dateTimeException.getMessage());
        } catch (JsonMappingException e14) {
            e14.initCause(dateTimeException);
            throw e14;
        } catch (IOException e15) {
            if (e15.getCause() == null) {
                e15.initCause(dateTimeException);
            }
            throw JsonMappingException.m49478n(e15);
        }
    }

    /* renamed from: c */
    public abstract Object mo65107c(String str, AbstractC34818g abstractC34818g) throws IOException;
}
