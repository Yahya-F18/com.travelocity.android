package com.quantummetric.instrument.internal;

import java.io.InputStream;
import okio.Buffer;
import okio.Okio;
import org.brotli.dec.BrotliInputStream;

/* renamed from: com.quantummetric.instrument.internal.cj */
/* loaded from: classes11.dex */
public final class C19970cj {
    /* renamed from: a */
    public static Buffer m56639a(Buffer buffer) {
        Buffer buffer2 = new Buffer();
        try {
            buffer2.writeAll(Okio.source((InputStream) new BrotliInputStream(buffer.inputStream())));
        } catch (Throwable unused) {
        }
        return buffer2;
    }
}
