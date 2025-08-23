package er3;

import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.List;
import okhttp3.internal.http2.Http2Stream;
import okio.AsyncTimeout;
import okio.Buffer;
import okio.BufferedSource;
import okio.Sink;
import okio.Source;
import okio.Timeout;

/* compiled from: FramedStream.java */
/* renamed from: er3.e */
/* loaded from: classes11.dex */
public final class C25559e {

    /* renamed from: b */
    public long f92297b;

    /* renamed from: c */
    public final int f92298c;

    /* renamed from: d */
    public final C25558d f92299d;

    /* renamed from: e */
    public final List<C25560f> f92300e;

    /* renamed from: f */
    public List<C25560f> f92301f;

    /* renamed from: g */
    public final c f92302g;

    /* renamed from: h */
    public final b f92303h;

    /* renamed from: a */
    public long f92296a = 0;

    /* renamed from: i */
    public final d f92304i = new d();

    /* renamed from: j */
    public final d f92305j = new d();

    /* renamed from: k */
    public EnumC25555a f92306k = null;

    /* compiled from: FramedStream.java */
    /* renamed from: er3.e$b */
    public final class b implements Sink {

        /* renamed from: d */
        public final Buffer f92307d = new Buffer();

        /* renamed from: e */
        public boolean f92308e;

        /* renamed from: f */
        public boolean f92309f;

        public b() {
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            synchronized (C25559e.this) {
                try {
                    if (this.f92308e) {
                        return;
                    }
                    if (!C25559e.this.f92303h.f92309f) {
                        if (this.f92307d.size() > 0) {
                            while (this.f92307d.size() > 0) {
                                m75936d(true);
                            }
                        } else {
                            C25559e.this.f92299d.m75873L0(C25559e.this.f92298c, true, null, 0L);
                        }
                    }
                    synchronized (C25559e.this) {
                        this.f92308e = true;
                    }
                    C25559e.this.f92299d.flush();
                    C25559e.this.m75916j();
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }

        /* JADX WARN: Finally extract failed */
        /* renamed from: d */
        public final void m75936d(boolean z14) throws IOException {
            long jMin;
            C25559e c25559e;
            synchronized (C25559e.this) {
                C25559e.this.f92305j.enter();
                while (true) {
                    try {
                        C25559e c25559e2 = C25559e.this;
                        if (c25559e2.f92297b > 0 || this.f92309f || this.f92308e || c25559e2.f92306k != null) {
                            break;
                        } else {
                            C25559e.this.m75932z();
                        }
                    } catch (Throwable th4) {
                        C25559e.this.f92305j.exitAndThrowIfTimedOut();
                        throw th4;
                    }
                }
                C25559e.this.f92305j.exitAndThrowIfTimedOut();
                C25559e.this.m75917k();
                jMin = Math.min(C25559e.this.f92297b, this.f92307d.size());
                c25559e = C25559e.this;
                c25559e.f92297b -= jMin;
            }
            c25559e.f92305j.enter();
            try {
                C25559e.this.f92299d.m75873L0(C25559e.this.f92298c, z14 && jMin == this.f92307d.size(), this.f92307d, jMin);
                C25559e.this.f92305j.exitAndThrowIfTimedOut();
            } catch (Throwable th5) {
                C25559e.this.f92305j.exitAndThrowIfTimedOut();
                throw th5;
            }
        }

        @Override // okio.Sink, java.io.Flushable
        public void flush() throws IOException {
            synchronized (C25559e.this) {
                C25559e.this.m75917k();
            }
            while (this.f92307d.size() > 0) {
                m75936d(false);
                C25559e.this.f92299d.flush();
            }
        }

        @Override // okio.Sink
        /* renamed from: timeout */
        public Timeout getTimeout() {
            return C25559e.this.f92305j;
        }

        @Override // okio.Sink
        public void write(Buffer buffer, long j14) throws IOException {
            this.f92307d.write(buffer, j14);
            while (this.f92307d.size() >= Http2Stream.EMIT_BUFFER_SIZE) {
                m75936d(false);
            }
        }
    }

    /* compiled from: FramedStream.java */
    /* renamed from: er3.e$c */
    public final class c implements Source {

        /* renamed from: d */
        public final Buffer f92311d;

        /* renamed from: e */
        public final Buffer f92312e;

        /* renamed from: f */
        public final long f92313f;

        /* renamed from: g */
        public boolean f92314g;

        /* renamed from: h */
        public boolean f92315h;

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            synchronized (C25559e.this) {
                this.f92314g = true;
                this.f92312e.clear();
                C25559e.this.notifyAll();
            }
            C25559e.this.m75916j();
        }

        /* renamed from: d */
        public final void m75940d() throws IOException {
            if (this.f92314g) {
                throw new IOException("stream closed");
            }
            if (C25559e.this.f92306k == null) {
                return;
            }
            throw new IOException("stream was reset: " + C25559e.this.f92306k);
        }

        /* renamed from: e */
        public void m75941e(BufferedSource bufferedSource, long j14) throws IOException {
            boolean z14;
            boolean z15;
            while (j14 > 0) {
                synchronized (C25559e.this) {
                    z14 = this.f92315h;
                    z15 = this.f92312e.size() + j14 > this.f92313f;
                }
                if (z15) {
                    bufferedSource.skip(j14);
                    C25559e.this.m75920n(EnumC25555a.FLOW_CONTROL_ERROR);
                    return;
                }
                if (z14) {
                    bufferedSource.skip(j14);
                    return;
                }
                long j15 = bufferedSource.read(this.f92311d, j14);
                if (j15 == -1) {
                    throw new EOFException();
                }
                j14 -= j15;
                synchronized (C25559e.this) {
                    try {
                        boolean z16 = this.f92312e.size() == 0;
                        this.f92312e.writeAll(this.f92311d);
                        if (z16) {
                            C25559e.this.notifyAll();
                        }
                    } finally {
                    }
                }
            }
        }

        /* renamed from: f */
        public final void m75942f() throws IOException {
            C25559e.this.f92304i.enter();
            while (this.f92312e.size() == 0 && !this.f92315h && !this.f92314g && C25559e.this.f92306k == null) {
                try {
                    C25559e.this.m75932z();
                } finally {
                    C25559e.this.f92304i.exitAndThrowIfTimedOut();
                }
            }
        }

        @Override // okio.Source
        public long read(Buffer buffer, long j14) throws IOException {
            if (j14 < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j14);
            }
            synchronized (C25559e.this) {
                try {
                    m75942f();
                    m75940d();
                    if (this.f92312e.size() == 0) {
                        return -1L;
                    }
                    Buffer buffer2 = this.f92312e;
                    long j15 = buffer2.read(buffer, Math.min(j14, buffer2.size()));
                    C25559e c25559e = C25559e.this;
                    long j16 = c25559e.f92296a + j15;
                    c25559e.f92296a = j16;
                    if (j16 >= c25559e.f92299d.f92246s.m76026e(65536) / 2) {
                        C25559e.this.f92299d.m75879b1(C25559e.this.f92298c, C25559e.this.f92296a);
                        C25559e.this.f92296a = 0L;
                    }
                    synchronized (C25559e.this.f92299d) {
                        try {
                            C25559e.this.f92299d.f92244q += j15;
                            if (C25559e.this.f92299d.f92244q >= C25559e.this.f92299d.f92246s.m76026e(65536) / 2) {
                                C25559e.this.f92299d.m75879b1(0, C25559e.this.f92299d.f92244q);
                                C25559e.this.f92299d.f92244q = 0L;
                            }
                        } finally {
                        }
                    }
                    return j15;
                } finally {
                }
            }
        }

        @Override // okio.Source
        /* renamed from: timeout */
        public Timeout getTimeout() {
            return C25559e.this.f92304i;
        }

        public c(long j14) {
            this.f92311d = new Buffer();
            this.f92312e = new Buffer();
            this.f92313f = j14;
        }
    }

    /* compiled from: FramedStream.java */
    /* renamed from: er3.e$d */
    public class d extends AsyncTimeout {
        public d() {
        }

        public void exitAndThrowIfTimedOut() throws IOException {
            if (exit()) {
                throw newTimeoutException(null);
            }
        }

        @Override // okio.AsyncTimeout
        public IOException newTimeoutException(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // okio.AsyncTimeout
        public void timedOut() {
            C25559e.this.m75920n(EnumC25555a.CANCEL);
        }
    }

    public C25559e(int i14, C25558d c25558d, boolean z14, boolean z15, List<C25560f> list) {
        if (c25558d == null) {
            throw new NullPointerException("connection == null");
        }
        if (list == null) {
            throw new NullPointerException("requestHeaders == null");
        }
        this.f92298c = i14;
        this.f92299d = c25558d;
        this.f92297b = c25558d.f92247t.m76026e(65536);
        c cVar = new c(c25558d.f92246s.m76026e(65536));
        this.f92302g = cVar;
        b bVar = new b();
        this.f92303h = bVar;
        cVar.f92315h = z15;
        bVar.f92309f = z14;
        this.f92300e = list;
    }

    /* renamed from: A */
    public Timeout m75914A() {
        return this.f92305j;
    }

    /* renamed from: i */
    public void m75915i(long j14) {
        this.f92297b += j14;
        if (j14 > 0) {
            notifyAll();
        }
    }

    /* renamed from: j */
    public final void m75916j() throws IOException {
        boolean z14;
        boolean zM75926t;
        synchronized (this) {
            try {
                z14 = !this.f92302g.f92315h && this.f92302g.f92314g && (this.f92303h.f92309f || this.f92303h.f92308e);
                zM75926t = m75926t();
            } catch (Throwable th4) {
                throw th4;
            }
        }
        if (z14) {
            m75918l(EnumC25555a.CANCEL);
        } else {
            if (zM75926t) {
                return;
            }
            this.f92299d.m75869C0(this.f92298c);
        }
    }

    /* renamed from: k */
    public final void m75917k() throws IOException {
        if (this.f92303h.f92308e) {
            throw new IOException("stream closed");
        }
        if (this.f92303h.f92309f) {
            throw new IOException("stream finished");
        }
        if (this.f92306k == null) {
            return;
        }
        throw new IOException("stream was reset: " + this.f92306k);
    }

    /* renamed from: l */
    public void m75918l(EnumC25555a enumC25555a) throws IOException {
        if (m75919m(enumC25555a)) {
            this.f92299d.m75876W0(this.f92298c, enumC25555a);
        }
    }

    /* renamed from: m */
    public final boolean m75919m(EnumC25555a enumC25555a) {
        synchronized (this) {
            try {
                if (this.f92306k != null) {
                    return false;
                }
                if (this.f92302g.f92315h && this.f92303h.f92309f) {
                    return false;
                }
                this.f92306k = enumC25555a;
                notifyAll();
                this.f92299d.m75869C0(this.f92298c);
                return true;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: n */
    public void m75920n(EnumC25555a enumC25555a) {
        if (m75919m(enumC25555a)) {
            this.f92299d.m75878Z0(this.f92298c, enumC25555a);
        }
    }

    /* renamed from: o */
    public int m75921o() {
        return this.f92298c;
    }

    /* renamed from: p */
    public synchronized List<C25560f> m75922p() throws IOException {
        List<C25560f> list;
        try {
            this.f92304i.enter();
            while (this.f92301f == null && this.f92306k == null) {
                try {
                    m75932z();
                } catch (Throwable th4) {
                    this.f92304i.exitAndThrowIfTimedOut();
                    throw th4;
                }
            }
            this.f92304i.exitAndThrowIfTimedOut();
            list = this.f92301f;
            if (list == null) {
                throw new IOException("stream was reset: " + this.f92306k);
            }
        } catch (Throwable th5) {
            throw th5;
        }
        return list;
    }

    /* renamed from: q */
    public Sink m75923q() {
        synchronized (this) {
            try {
                if (this.f92301f == null && !m75925s()) {
                    throw new IllegalStateException("reply before requesting the sink");
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return this.f92303h;
    }

    /* renamed from: r */
    public Source m75924r() {
        return this.f92302g;
    }

    /* renamed from: s */
    public boolean m75925s() {
        return this.f92299d.f92232e == ((this.f92298c & 1) == 1);
    }

    /* renamed from: t */
    public synchronized boolean m75926t() {
        try {
            if (this.f92306k != null) {
                return false;
            }
            if (this.f92302g.f92315h || this.f92302g.f92314g) {
                if (this.f92303h.f92309f || this.f92303h.f92308e) {
                    if (this.f92301f != null) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* renamed from: u */
    public Timeout m75927u() {
        return this.f92304i;
    }

    /* renamed from: v */
    public void m75928v(BufferedSource bufferedSource, int i14) throws IOException {
        this.f92302g.m75941e(bufferedSource, i14);
    }

    /* renamed from: w */
    public void m75929w() {
        boolean zM75926t;
        synchronized (this) {
            this.f92302g.f92315h = true;
            zM75926t = m75926t();
            notifyAll();
        }
        if (zM75926t) {
            return;
        }
        this.f92299d.m75869C0(this.f92298c);
    }

    /* renamed from: x */
    public void m75930x(List<C25560f> list, EnumC25561g enumC25561g) {
        EnumC25555a enumC25555a;
        boolean zM75926t;
        synchronized (this) {
            try {
                enumC25555a = null;
                zM75926t = true;
                if (this.f92301f == null) {
                    if (enumC25561g.m75943a()) {
                        enumC25555a = EnumC25555a.PROTOCOL_ERROR;
                    } else {
                        this.f92301f = list;
                        zM75926t = m75926t();
                        notifyAll();
                    }
                } else if (enumC25561g.m75944b()) {
                    enumC25555a = EnumC25555a.STREAM_IN_USE;
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(this.f92301f);
                    arrayList.addAll(list);
                    this.f92301f = arrayList;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        if (enumC25555a != null) {
            m75920n(enumC25555a);
        } else {
            if (zM75926t) {
                return;
            }
            this.f92299d.m75869C0(this.f92298c);
        }
    }

    /* renamed from: y */
    public synchronized void m75931y(EnumC25555a enumC25555a) {
        if (this.f92306k == null) {
            this.f92306k = enumC25555a;
            notifyAll();
        }
    }

    /* renamed from: z */
    public final void m75932z() throws InterruptedException, InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            throw new InterruptedIOException();
        }
    }
}
