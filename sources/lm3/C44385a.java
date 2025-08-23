package lm3;

import java.io.IOException;
import java.io.OutputStream;

/* compiled from: ByteCountingOutputStream.java */
/* renamed from: lm3.a */
/* loaded from: classes10.dex */
public final class C44385a extends OutputStream {

    /* renamed from: d */
    public long f178149d;

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i14, int i15) throws IOException {
        this.f178149d += i15;
    }

    @Override // java.io.OutputStream
    public void write(int i14) throws IOException {
        this.f178149d++;
    }
}
