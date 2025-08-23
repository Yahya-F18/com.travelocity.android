package ak3;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* compiled from: ByteBufferBackedOutputStream.java */
/* renamed from: ak3.g */
/* loaded from: classes10.dex */
public class C1262g extends OutputStream {

    /* renamed from: d */
    public final ByteBuffer f6409d;

    public C1262g(ByteBuffer byteBuffer) {
        this.f6409d = byteBuffer;
    }

    @Override // java.io.OutputStream
    public void write(int i14) throws IOException {
        this.f6409d.put((byte) i14);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i14, int i15) throws IOException {
        this.f6409d.put(bArr, i14, i15);
    }
}
