package fr3;

import dr3.C23051j;
import java.io.IOException;
import java.net.ProtocolException;
import okio.Buffer;
import okio.Sink;
import okio.Timeout;

/* compiled from: RetryableSink.java */
/* renamed from: fr3.n */
/* loaded from: classes11.dex */
public final class C27935n implements Sink {

    /* renamed from: d */
    public boolean f103456d;

    /* renamed from: e */
    public final int f103457e;

    /* renamed from: f */
    public final Buffer f103458f;

    public C27935n(int i14) {
        this.f103458f = new Buffer();
        this.f103457e = i14;
    }

    /* renamed from: a */
    public long m83221a() throws IOException {
        return this.f103458f.size();
    }

    /* renamed from: b */
    public void m83222b(Sink sink) throws IOException {
        Buffer buffer = new Buffer();
        Buffer buffer2 = this.f103458f;
        buffer2.copyTo(buffer, 0L, buffer2.size());
        sink.write(buffer, buffer.size());
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f103456d) {
            return;
        }
        this.f103456d = true;
        if (this.f103458f.size() >= this.f103457e) {
            return;
        }
        throw new ProtocolException("content-length promised " + this.f103457e + " bytes, but received " + this.f103458f.size());
    }

    @Override // okio.Sink
    public Timeout timeout() {
        return Timeout.NONE;
    }

    @Override // okio.Sink
    public void write(Buffer buffer, long j14) throws IOException {
        if (this.f103456d) {
            throw new IllegalStateException("closed");
        }
        C23051j.m67546a(buffer.size(), 0L, j14);
        if (this.f103457e == -1 || this.f103458f.size() <= this.f103457e - j14) {
            this.f103458f.write(buffer, j14);
            return;
        }
        throw new ProtocolException("exceeded content-length limit of " + this.f103457e + " bytes");
    }

    public C27935n() {
        this(-1);
    }

    @Override // okio.Sink, java.io.Flushable
    public void flush() throws IOException {
    }
}
