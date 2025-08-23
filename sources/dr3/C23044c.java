package dr3;

import java.io.IOException;
import okio.Buffer;
import okio.ForwardingSink;
import okio.Sink;

/* compiled from: FaultHidingSink.java */
/* renamed from: dr3.c */
/* loaded from: classes11.dex */
public class C23044c extends ForwardingSink {

    /* renamed from: d */
    public boolean f79884d;

    public C23044c(Sink sink) {
        super(sink);
    }

    /* renamed from: a */
    public void mo67500a(IOException iOException) {
        throw null;
    }

    @Override // okio.ForwardingSink, okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f79884d) {
            return;
        }
        try {
            super.close();
        } catch (IOException e14) {
            this.f79884d = true;
            mo67500a(e14);
        }
    }

    @Override // okio.ForwardingSink, okio.Sink, java.io.Flushable
    public void flush() throws IOException {
        if (this.f79884d) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e14) {
            this.f79884d = true;
            mo67500a(e14);
        }
    }

    @Override // okio.ForwardingSink, okio.Sink
    public void write(Buffer buffer, long j14) throws IOException {
        if (this.f79884d) {
            buffer.skip(j14);
            return;
        }
        try {
            super.write(buffer, j14);
        } catch (IOException e14) {
            this.f79884d = true;
            mo67500a(e14);
        }
    }
}
