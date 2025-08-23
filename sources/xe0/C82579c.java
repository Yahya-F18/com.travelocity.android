package xe0;

import androidx.annotation.NonNull;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: ContentLengthInputStream.java */
/* renamed from: xe0.c */
/* loaded from: classes17.dex */
public final class C82579c extends FilterInputStream {

    /* renamed from: d */
    public final long f340869d;

    /* renamed from: e */
    public int f340870e;

    public C82579c(@NonNull InputStream inputStream, long j14) {
        super(inputStream);
        this.f340869d = j14;
    }

    @NonNull
    /* renamed from: b */
    public static InputStream m260853b(@NonNull InputStream inputStream, long j14) {
        return new C82579c(inputStream, j14);
    }

    /* renamed from: a */
    public final int m260854a(int i14) throws IOException {
        if (i14 >= 0) {
            this.f340870e += i14;
            return i14;
        }
        if (this.f340869d - this.f340870e <= 0) {
            return i14;
        }
        throw new IOException("Failed to read all expected data, expected: " + this.f340869d + ", but read: " + this.f340870e);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() throws IOException {
        return (int) Math.max(this.f340869d - this.f340870e, ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        int i14;
        i14 = super.read();
        m260854a(i14 >= 0 ? 1 : -1);
        return i14;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i14, int i15) throws IOException {
        return m260854a(super.read(bArr, i14, i15));
    }
}
