package xe0;

import androidx.annotation.NonNull;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: MarkEnforcingInputStream.java */
/* renamed from: xe0.i */
/* loaded from: classes17.dex */
public class C82585i extends FilterInputStream {

    /* renamed from: d */
    public int f340885d;

    public C82585i(@NonNull InputStream inputStream) {
        super(inputStream);
        this.f340885d = Integer.MIN_VALUE;
    }

    /* renamed from: a */
    public final long m260870a(long j14) {
        int i14 = this.f340885d;
        if (i14 == 0) {
            return -1L;
        }
        return (i14 == Integer.MIN_VALUE || j14 <= ((long) i14)) ? j14 : i14;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        int i14 = this.f340885d;
        return i14 == Integer.MIN_VALUE ? super.available() : Math.min(i14, super.available());
    }

    /* renamed from: b */
    public final void m260871b(long j14) {
        int i14 = this.f340885d;
        if (i14 == Integer.MIN_VALUE || j14 == -1) {
            return;
        }
        this.f340885d = (int) (i14 - j14);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i14) {
        super.mark(i14);
        this.f340885d = i14;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        if (m260870a(1L) == -1) {
            return -1;
        }
        int i14 = super.read();
        m260871b(1L);
        return i14;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        super.reset();
        this.f340885d = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j14) throws IOException {
        long jM260870a = m260870a(j14);
        if (jM260870a == -1) {
            return 0L;
        }
        long jSkip = super.skip(jM260870a);
        m260871b(jSkip);
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(@NonNull byte[] bArr, int i14, int i15) throws IOException {
        int iM260870a = (int) m260870a(i15);
        if (iM260870a == -1) {
            return -1;
        }
        int i16 = super.read(bArr, i14, iM260870a);
        m260871b(i16);
        return i16;
    }
}
