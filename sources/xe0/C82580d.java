package xe0;

import androidx.annotation.NonNull;
import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* compiled from: ExceptionPassthroughInputStream.java */
/* renamed from: xe0.d */
/* loaded from: classes17.dex */
public final class C82580d extends InputStream {

    /* renamed from: f */
    public static final Queue<C82580d> f340871f = C82588l.m260882e(0);

    /* renamed from: d */
    public InputStream f340872d;

    /* renamed from: e */
    public IOException f340873e;

    @NonNull
    /* renamed from: b */
    public static C82580d m260855b(@NonNull InputStream inputStream) {
        C82580d c82580dPoll;
        Queue<C82580d> queue = f340871f;
        synchronized (queue) {
            c82580dPoll = queue.poll();
        }
        if (c82580dPoll == null) {
            c82580dPoll = new C82580d();
        }
        c82580dPoll.m260857c(inputStream);
        return c82580dPoll;
    }

    /* renamed from: a */
    public IOException m260856a() {
        return this.f340873e;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f340872d.available();
    }

    /* renamed from: c */
    public void m260857c(@NonNull InputStream inputStream) {
        this.f340872d = inputStream;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f340872d.close();
    }

    @Override // java.io.InputStream
    public void mark(int i14) {
        this.f340872d.mark(i14);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f340872d.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        try {
            return this.f340872d.read();
        } catch (IOException e14) {
            this.f340873e = e14;
            throw e14;
        }
    }

    public void release() {
        this.f340873e = null;
        this.f340872d = null;
        Queue<C82580d> queue = f340871f;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        this.f340872d.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j14) throws IOException {
        try {
            return this.f340872d.skip(j14);
        } catch (IOException e14) {
            this.f340873e = e14;
            throw e14;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        try {
            return this.f340872d.read(bArr);
        } catch (IOException e14) {
            this.f340873e = e14;
            throw e14;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i14, int i15) throws IOException {
        try {
            return this.f340872d.read(bArr, i14, i15);
        } catch (IOException e14) {
            this.f340873e = e14;
            throw e14;
        }
    }
}
