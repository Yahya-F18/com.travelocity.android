package co3;

import androidx.annotation.NonNull;
import java.io.OutputStream;

/* compiled from: LengthCountingOutputStream.java */
/* renamed from: co3.b */
/* loaded from: classes10.dex */
public final class C8476b extends OutputStream {

    /* renamed from: d */
    public long f43181d = 0;

    /* renamed from: a */
    public long m34470a() {
        return this.f43181d;
    }

    @Override // java.io.OutputStream
    public void write(int i14) {
        this.f43181d++;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        this.f43181d += bArr.length;
    }

    @Override // java.io.OutputStream
    public void write(@NonNull byte[] bArr, int i14, int i15) {
        int i16;
        if (i14 >= 0 && i14 <= bArr.length && i15 >= 0 && (i16 = i14 + i15) <= bArr.length && i16 >= 0) {
            this.f43181d += i15;
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
