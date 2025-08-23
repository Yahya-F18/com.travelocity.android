package dk3;

import ij3.AbstractC34818g;
import java.io.IOException;
import java.time.DateTimeException;
import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAccessor;
import java.time.temporal.TemporalQuery;

/* compiled from: InstantKeyDeserializer.java */
/* renamed from: dk3.c */
/* loaded from: classes10.dex */
public class C22241c extends AbstractC22242d {

    /* renamed from: d */
    public static final C22241c f76860d = new C22241c();

    @Override // dk3.AbstractC22242d
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Instant mo65107c(String str, AbstractC34818g abstractC34818g) throws IOException {
        try {
            return (Instant) DateTimeFormatter.ISO_INSTANT.parse(str, new TemporalQuery() { // from class: dk3.b
                @Override // java.time.temporal.TemporalQuery
                public final Object queryFrom(TemporalAccessor temporalAccessor) {
                    return Instant.from(temporalAccessor);
                }
            });
        } catch (DateTimeException e14) {
            return (Instant) m65111b(abstractC34818g, Instant.class, e14, str);
        }
    }
}
