package fr3;

import cr3.AbstractC20581x;
import cr3.C20573p;
import cr3.C20578u;
import cr3.C20580w;
import dr3.AbstractC23045d;
import dr3.C23051j;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ForwardingTimeout;
import okio.Okio;
import okio.Sink;
import okio.Source;
import okio.Timeout;

/* compiled from: Http1xStream.java */
/* renamed from: fr3.e */
/* loaded from: classes11.dex */
public final class C27926e implements InterfaceC27931j {

    /* renamed from: a */
    public final C27938q f103377a;

    /* renamed from: b */
    public final BufferedSource f103378b;

    /* renamed from: c */
    public final BufferedSink f103379c;

    /* renamed from: d */
    public C27929h f103380d;

    /* renamed from: e */
    public int f103381e = 0;

    /* compiled from: Http1xStream.java */
    /* renamed from: fr3.e$b */
    public abstract class b implements Source {

        /* renamed from: d */
        public final ForwardingTimeout f103382d;

        /* renamed from: e */
        public boolean f103383e;

        public b() {
            this.f103382d = new ForwardingTimeout(C27926e.this.f103378b.getTimeout());
        }

        /* renamed from: a */
        public final void m83156a() throws IOException {
            if (C27926e.this.f103381e != 5) {
                throw new IllegalStateException("state: " + C27926e.this.f103381e);
            }
            C27926e.this.m83146m(this.f103382d);
            C27926e.this.f103381e = 6;
            if (C27926e.this.f103377a != null) {
                C27926e.this.f103377a.m83252q(C27926e.this);
            }
        }

        /* renamed from: b */
        public final void m83157b() throws IOException {
            if (C27926e.this.f103381e == 6) {
                return;
            }
            C27926e.this.f103381e = 6;
            if (C27926e.this.f103377a != null) {
                C27926e.this.f103377a.m83246k();
                C27926e.this.f103377a.m83252q(C27926e.this);
            }
        }

        @Override // okio.Source
        /* renamed from: timeout */
        public Timeout getTimeout() {
            return this.f103382d;
        }
    }

    /* compiled from: Http1xStream.java */
    /* renamed from: fr3.e$c */
    public final class c implements Sink {

        /* renamed from: d */
        public final ForwardingTimeout f103385d;

        /* renamed from: e */
        public boolean f103386e;

        public c() {
            this.f103385d = new ForwardingTimeout(C27926e.this.f103379c.getTimeout());
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() throws IOException {
            if (this.f103386e) {
                return;
            }
            this.f103386e = true;
            C27926e.this.f103379c.writeUtf8("0\r\n\r\n");
            C27926e.this.m83146m(this.f103385d);
            C27926e.this.f103381e = 3;
        }

        @Override // okio.Sink, java.io.Flushable
        public synchronized void flush() throws IOException {
            if (this.f103386e) {
                return;
            }
            C27926e.this.f103379c.flush();
        }

        @Override // okio.Sink
        /* renamed from: timeout */
        public Timeout getTimeout() {
            return this.f103385d;
        }

        @Override // okio.Sink
        public void write(Buffer buffer, long j14) throws IOException {
            if (this.f103386e) {
                throw new IllegalStateException("closed");
            }
            if (j14 == 0) {
                return;
            }
            C27926e.this.f103379c.writeHexadecimalUnsignedLong(j14);
            C27926e.this.f103379c.writeUtf8("\r\n");
            C27926e.this.f103379c.write(buffer, j14);
            C27926e.this.f103379c.writeUtf8("\r\n");
        }
    }

    /* compiled from: Http1xStream.java */
    /* renamed from: fr3.e$d */
    public class d extends b {

        /* renamed from: g */
        public long f103388g;

        /* renamed from: h */
        public boolean f103389h;

        /* renamed from: i */
        public final C27929h f103390i;

        public d(C27929h c27929h) throws IOException {
            super();
            this.f103388g = -1L;
            this.f103389h = true;
            this.f103390i = c27929h;
        }

        /* renamed from: c */
        public final void m83158c() throws IOException {
            if (this.f103388g != -1) {
                C27926e.this.f103378b.readUtf8LineStrict();
            }
            try {
                this.f103388g = C27926e.this.f103378b.readHexadecimalUnsignedLong();
                String strTrim = C27926e.this.f103378b.readUtf8LineStrict().trim();
                if (this.f103388g < 0 || !(strTrim.isEmpty() || strTrim.startsWith(";"))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f103388g + strTrim + "\"");
                }
                if (this.f103388g == 0) {
                    this.f103389h = false;
                    this.f103390i.m83188r(C27926e.this.m83153t());
                    m83156a();
                }
            } catch (NumberFormatException e14) {
                throw new ProtocolException(e14.getMessage());
            }
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f103383e) {
                return;
            }
            if (this.f103389h && !C23051j.m67552g(this, 100, TimeUnit.MILLISECONDS)) {
                m83157b();
            }
            this.f103383e = true;
        }

        @Override // okio.Source
        public long read(Buffer buffer, long j14) throws IOException {
            if (j14 < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j14);
            }
            if (this.f103383e) {
                throw new IllegalStateException("closed");
            }
            if (!this.f103389h) {
                return -1L;
            }
            long j15 = this.f103388g;
            if (j15 == 0 || j15 == -1) {
                m83158c();
                if (!this.f103389h) {
                    return -1L;
                }
            }
            long j16 = C27926e.this.f103378b.read(buffer, Math.min(j14, this.f103388g));
            if (j16 != -1) {
                this.f103388g -= j16;
                return j16;
            }
            m83157b();
            throw new ProtocolException("unexpected end of stream");
        }
    }

    /* compiled from: Http1xStream.java */
    /* renamed from: fr3.e$e */
    public final class e implements Sink {

        /* renamed from: d */
        public final ForwardingTimeout f103392d;

        /* renamed from: e */
        public boolean f103393e;

        /* renamed from: f */
        public long f103394f;

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f103393e) {
                return;
            }
            this.f103393e = true;
            if (this.f103394f > 0) {
                throw new ProtocolException("unexpected end of stream");
            }
            C27926e.this.m83146m(this.f103392d);
            C27926e.this.f103381e = 3;
        }

        @Override // okio.Sink, java.io.Flushable
        public void flush() throws IOException {
            if (this.f103393e) {
                return;
            }
            C27926e.this.f103379c.flush();
        }

        @Override // okio.Sink
        /* renamed from: timeout */
        public Timeout getTimeout() {
            return this.f103392d;
        }

        @Override // okio.Sink
        public void write(Buffer buffer, long j14) throws IOException {
            if (this.f103393e) {
                throw new IllegalStateException("closed");
            }
            C23051j.m67546a(buffer.size(), 0L, j14);
            if (j14 <= this.f103394f) {
                C27926e.this.f103379c.write(buffer, j14);
                this.f103394f -= j14;
                return;
            }
            throw new ProtocolException("expected " + this.f103394f + " bytes but received " + j14);
        }

        public e(long j14) {
            this.f103392d = new ForwardingTimeout(C27926e.this.f103379c.getTimeout());
            this.f103394f = j14;
        }
    }

    /* compiled from: Http1xStream.java */
    /* renamed from: fr3.e$f */
    public class f extends b {

        /* renamed from: g */
        public long f103396g;

        public f(long j14) throws IOException {
            super();
            this.f103396g = j14;
            if (j14 == 0) {
                m83156a();
            }
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f103383e) {
                return;
            }
            if (this.f103396g != 0 && !C23051j.m67552g(this, 100, TimeUnit.MILLISECONDS)) {
                m83157b();
            }
            this.f103383e = true;
        }

        @Override // okio.Source
        public long read(Buffer buffer, long j14) throws IOException {
            if (j14 < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j14);
            }
            if (this.f103383e) {
                throw new IllegalStateException("closed");
            }
            if (this.f103396g == 0) {
                return -1L;
            }
            long j15 = C27926e.this.f103378b.read(buffer, Math.min(this.f103396g, j14));
            if (j15 == -1) {
                m83157b();
                throw new ProtocolException("unexpected end of stream");
            }
            long j16 = this.f103396g - j15;
            this.f103396g = j16;
            if (j16 == 0) {
                m83156a();
            }
            return j15;
        }
    }

    /* compiled from: Http1xStream.java */
    /* renamed from: fr3.e$g */
    public class g extends b {

        /* renamed from: g */
        public boolean f103398g;

        public g() {
            super();
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f103383e) {
                return;
            }
            if (!this.f103398g) {
                m83157b();
            }
            this.f103383e = true;
        }

        @Override // okio.Source
        public long read(Buffer buffer, long j14) throws IOException {
            if (j14 < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j14);
            }
            if (this.f103383e) {
                throw new IllegalStateException("closed");
            }
            if (this.f103398g) {
                return -1L;
            }
            long j15 = C27926e.this.f103378b.read(buffer, j14);
            if (j15 != -1) {
                return j15;
            }
            this.f103398g = true;
            m83156a();
            return -1L;
        }
    }

    public C27926e(C27938q c27938q, BufferedSource bufferedSource, BufferedSink bufferedSink) {
        this.f103377a = c27938q;
        this.f103378b = bufferedSource;
        this.f103379c = bufferedSink;
    }

    @Override // fr3.InterfaceC27931j
    /* renamed from: a */
    public AbstractC20581x mo83140a(C20580w c20580w) throws IOException {
        return new C27933l(c20580w.m60324s(), Okio.buffer(m83147n(c20580w)));
    }

    @Override // fr3.InterfaceC27931j
    /* renamed from: b */
    public C20580w.b mo83141b() throws IOException {
        return m83154u();
    }

    @Override // fr3.InterfaceC27931j
    /* renamed from: c */
    public Sink mo83142c(C20578u c20578u, long j14) throws IOException {
        if ("chunked".equalsIgnoreCase(c20578u.m60283h("Transfer-Encoding"))) {
            return m83148o();
        }
        if (j14 != -1) {
            return m83150q(j14);
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    @Override // fr3.InterfaceC27931j
    /* renamed from: d */
    public void mo83143d(C27929h c27929h) {
        this.f103380d = c27929h;
    }

    @Override // fr3.InterfaceC27931j
    /* renamed from: e */
    public void mo83144e(C27935n c27935n) throws IOException {
        if (this.f103381e == 1) {
            this.f103381e = 3;
            c27935n.m83222b(this.f103379c);
        } else {
            throw new IllegalStateException("state: " + this.f103381e);
        }
    }

    @Override // fr3.InterfaceC27931j
    /* renamed from: f */
    public void mo83145f(C20578u c20578u) throws IOException {
        this.f103380d.m83176A();
        m83155v(c20578u.m60284i(), C27934m.m83218a(c20578u, this.f103380d.m83181j().mo60123a().m60357b().type()));
    }

    @Override // fr3.InterfaceC27931j
    public void finishRequest() throws IOException {
        this.f103379c.flush();
    }

    /* renamed from: m */
    public final void m83146m(ForwardingTimeout forwardingTimeout) {
        Timeout delegate = forwardingTimeout.getDelegate();
        forwardingTimeout.setDelegate(Timeout.NONE);
        delegate.clearDeadline();
        delegate.clearTimeout();
    }

    /* renamed from: n */
    public final Source m83147n(C20580w c20580w) throws IOException {
        if (!C27929h.m83173l(c20580w)) {
            return m83151r(0L);
        }
        if ("chunked".equalsIgnoreCase(c20580w.m60322q("Transfer-Encoding"))) {
            return m83149p(this.f103380d);
        }
        long jM83204e = C27932k.m83204e(c20580w);
        return jM83204e != -1 ? m83151r(jM83204e) : m83152s();
    }

    /* renamed from: o */
    public Sink m83148o() {
        if (this.f103381e == 1) {
            this.f103381e = 2;
            return new c();
        }
        throw new IllegalStateException("state: " + this.f103381e);
    }

    /* renamed from: p */
    public Source m83149p(C27929h c27929h) throws IOException {
        if (this.f103381e == 4) {
            this.f103381e = 5;
            return new d(c27929h);
        }
        throw new IllegalStateException("state: " + this.f103381e);
    }

    /* renamed from: q */
    public Sink m83150q(long j14) {
        if (this.f103381e == 1) {
            this.f103381e = 2;
            return new e(j14);
        }
        throw new IllegalStateException("state: " + this.f103381e);
    }

    /* renamed from: r */
    public Source m83151r(long j14) throws IOException {
        if (this.f103381e == 4) {
            this.f103381e = 5;
            return new f(j14);
        }
        throw new IllegalStateException("state: " + this.f103381e);
    }

    /* renamed from: s */
    public Source m83152s() throws IOException {
        if (this.f103381e != 4) {
            throw new IllegalStateException("state: " + this.f103381e);
        }
        C27938q c27938q = this.f103377a;
        if (c27938q == null) {
            throw new IllegalStateException("streamAllocation == null");
        }
        this.f103381e = 5;
        c27938q.m83246k();
        return new g();
    }

    /* renamed from: t */
    public C20573p m83153t() throws IOException {
        C20573p.b bVar = new C20573p.b();
        while (true) {
            String utf8LineStrict = this.f103378b.readUtf8LineStrict();
            if (utf8LineStrict.length() == 0) {
                return bVar.m60171e();
            }
            AbstractC23045d.f79886b.mo60268a(bVar, utf8LineStrict);
        }
    }

    /* renamed from: u */
    public C20580w.b m83154u() throws NumberFormatException, IOException {
        C27937p c27937pM83235a;
        C20580w.b bVarM60349t;
        int i14 = this.f103381e;
        if (i14 != 1 && i14 != 3) {
            throw new IllegalStateException("state: " + this.f103381e);
        }
        do {
            try {
                c27937pM83235a = C27937p.m83235a(this.f103378b.readUtf8LineStrict());
                bVarM60349t = new C20580w.b().m60353x(c27937pM83235a.f103468a).m60346q(c27937pM83235a.f103469b).m60350u(c27937pM83235a.f103470c).m60349t(m83153t());
            } catch (EOFException e14) {
                IOException iOException = new IOException("unexpected end of stream on " + this.f103377a);
                iOException.initCause(e14);
                throw iOException;
            }
        } while (c27937pM83235a.f103469b == 100);
        this.f103381e = 4;
        return bVarM60349t;
    }

    /* renamed from: v */
    public void m83155v(C20573p c20573p, String str) throws IOException {
        if (this.f103381e != 0) {
            throw new IllegalStateException("state: " + this.f103381e);
        }
        this.f103379c.writeUtf8(str).writeUtf8("\r\n");
        int iM60164f = c20573p.m60164f();
        for (int i14 = 0; i14 < iM60164f; i14++) {
            this.f103379c.writeUtf8(c20573p.m60162d(i14)).writeUtf8(": ").writeUtf8(c20573p.m60165g(i14)).writeUtf8("\r\n");
        }
        this.f103379c.writeUtf8("\r\n");
        this.f103381e = 1;
    }
}
