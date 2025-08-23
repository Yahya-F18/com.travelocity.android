package jm3;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import lm3.C44386b;

/* compiled from: AbstractHttpContent.java */
/* renamed from: jm3.a */
/* loaded from: classes10.dex */
public abstract class AbstractC37318a implements InterfaceC37319b {
    private long computedLength;
    private C37320c mediaType;

    public AbstractC37318a(String str) {
        this(str == null ? null : new C37320c(str));
    }

    public long computeLength() throws IOException {
        return computeLength(this);
    }

    public final Charset getCharset() {
        C37320c c37320c = this.mediaType;
        return (c37320c == null || c37320c.m111555d() == null) ? StandardCharsets.ISO_8859_1 : this.mediaType.m111555d();
    }

    public long getLength() throws IOException {
        if (this.computedLength == -1) {
            this.computedLength = computeLength();
        }
        return this.computedLength;
    }

    public final C37320c getMediaType() {
        return this.mediaType;
    }

    public String getType() {
        C37320c c37320c = this.mediaType;
        if (c37320c == null) {
            return null;
        }
        return c37320c.m111552a();
    }

    @Override // jm3.InterfaceC37319b
    public boolean retrySupported() {
        return true;
    }

    public AbstractC37318a setMediaType(C37320c c37320c) {
        this.mediaType = c37320c;
        return this;
    }

    public AbstractC37318a(C37320c c37320c) {
        this.computedLength = -1L;
        this.mediaType = c37320c;
    }

    public static long computeLength(InterfaceC37319b interfaceC37319b) throws IOException {
        if (interfaceC37319b.retrySupported()) {
            return C44386b.m139747a(interfaceC37319b);
        }
        return -1L;
    }
}
