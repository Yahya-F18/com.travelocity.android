package ak3;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* compiled from: ByteBufferBackedInputStream.java */
/* renamed from: ak3.f */
/* loaded from: classes10.dex */
public class C1261f extends InputStream {

    /* renamed from: d */
    public final ByteBuffer f6408d;

    public C1261f(ByteBuffer byteBuffer) {
        this.f6408d = byteBuffer;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f6408d.remaining();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.f6408d.hasRemaining()) {
            return this.f6408d.get() & 255;
        }
        return -1;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i14, int i15) throws IOException {
        if (!this.f6408d.hasRemaining()) {
            return -1;
        }
        int iMin = Math.min(i15, this.f6408d.remaining());
        this.f6408d.get(bArr, i14, iMin);
        return iMin;
    }
}
