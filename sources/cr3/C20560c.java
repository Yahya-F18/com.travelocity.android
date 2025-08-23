package cr3;

import com.expedia.bookings.utils.Constants;
import cr3.C20573p;
import cr3.C20578u;
import cr3.C20580w;
import dr3.C23043b;
import dr3.C23051j;
import dr3.InterfaceC23046e;
import fr3.C27924c;
import fr3.C27930i;
import fr3.C27932k;
import fr3.C27937p;
import fr3.InterfaceC27923b;
import gr3.InterfaceC30614a;
import io.ably.lib.http.HttpConstants;
import java.io.File;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.ForwardingSink;
import okio.ForwardingSource;
import okio.Okio;
import okio.Sink;
import okio.Source;

/* compiled from: Cache.java */
/* renamed from: cr3.c */
/* loaded from: classes11.dex */
public final class C20560c {

    /* renamed from: a */
    public final InterfaceC23046e f70625a;

    /* renamed from: b */
    public final C23043b f70626b;

    /* renamed from: c */
    public int f70627c;

    /* renamed from: d */
    public int f70628d;

    /* renamed from: e */
    public int f70629e;

    /* renamed from: f */
    public int f70630f;

    /* renamed from: g */
    public int f70631g;

    /* compiled from: Cache.java */
    /* renamed from: cr3.c$a */
    public class a implements InterfaceC23046e {
        public a() {
        }

        @Override // dr3.InterfaceC23046e
        /* renamed from: a */
        public InterfaceC27923b mo60076a(C20580w c20580w) throws IOException {
            return C20560c.this.m60071k(c20580w);
        }

        @Override // dr3.InterfaceC23046e
        /* renamed from: b */
        public C20580w mo60077b(C20578u c20578u) throws IOException {
            return C20560c.this.m60070j(c20578u);
        }

        @Override // dr3.InterfaceC23046e
        /* renamed from: c */
        public void mo60078c() {
            C20560c.this.m60073n();
        }

        @Override // dr3.InterfaceC23046e
        /* renamed from: d */
        public void mo60079d(C20580w c20580w, C20580w c20580w2) throws IOException {
            C20560c.this.m60075p(c20580w, c20580w2);
        }

        @Override // dr3.InterfaceC23046e
        /* renamed from: e */
        public void mo60080e(C20578u c20578u) throws IOException {
            C20560c.this.m60072m(c20578u);
        }

        @Override // dr3.InterfaceC23046e
        /* renamed from: f */
        public void mo60081f(C27924c c27924c) {
            C20560c.this.m60074o(c27924c);
        }
    }

    /* compiled from: Cache.java */
    /* renamed from: cr3.c$b */
    public final class b implements InterfaceC27923b {

        /* renamed from: a */
        public final C23043b.d f70633a;

        /* renamed from: b */
        public Sink f70634b;

        /* renamed from: c */
        public boolean f70635c;

        /* renamed from: d */
        public Sink f70636d;

        /* compiled from: Cache.java */
        /* renamed from: cr3.c$b$a */
        public class a extends ForwardingSink {

            /* renamed from: d */
            public final /* synthetic */ C20560c f70638d;

            /* renamed from: e */
            public final /* synthetic */ C23043b.d f70639e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Sink sink, C20560c c20560c, C23043b.d dVar) {
                super(sink);
                this.f70638d = c20560c;
                this.f70639e = dVar;
            }

            @Override // okio.ForwardingSink, okio.Sink, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                synchronized (C20560c.this) {
                    try {
                        if (b.this.f70635c) {
                            return;
                        }
                        b.this.f70635c = true;
                        C20560c.m60065h(C20560c.this);
                        super.close();
                        this.f70639e.m67505e();
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            }
        }

        public b(C23043b.d dVar) throws IOException {
            this.f70633a = dVar;
            Sink sinkM67506f = dVar.m67506f(1);
            this.f70634b = sinkM67506f;
            this.f70636d = new a(sinkM67506f, C20560c.this, dVar);
        }

        @Override // fr3.InterfaceC27923b
        public void abort() throws IOException {
            synchronized (C20560c.this) {
                try {
                    if (this.f70635c) {
                        return;
                    }
                    this.f70635c = true;
                    C20560c.m60066i(C20560c.this);
                    C23051j.m67548c(this.f70634b);
                    try {
                        this.f70633a.m67504a();
                    } catch (IOException unused) {
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }

        @Override // fr3.InterfaceC27923b
        public Sink body() {
            return this.f70636d;
        }
    }

    /* compiled from: Cache.java */
    /* renamed from: cr3.c$c */
    public static class c extends AbstractC20581x {

        /* renamed from: d */
        public final C23043b.f f70641d;

        /* renamed from: e */
        public final BufferedSource f70642e;

        /* renamed from: f */
        public final String f70643f;

        /* renamed from: g */
        public final String f70644g;

        /* compiled from: Cache.java */
        /* renamed from: cr3.c$c$a */
        public class a extends ForwardingSource {

            /* renamed from: d */
            public final /* synthetic */ C23043b.f f70645d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Source source, C23043b.f fVar) {
                super(source);
                this.f70645d = fVar;
            }

            @Override // okio.ForwardingSource, okio.Source, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                this.f70645d.close();
                super.close();
            }
        }

        public c(C23043b.f fVar, String str, String str2) {
            this.f70641d = fVar;
            this.f70643f = str;
            this.f70644g = str2;
            this.f70642e = Okio.buffer(new a(fVar.m67523b(1), fVar));
        }

        @Override // cr3.AbstractC20581x
        /* renamed from: b */
        public long mo60085b() {
            try {
                String str = this.f70644g;
                if (str != null) {
                    return Long.parseLong(str);
                }
                return -1L;
            } catch (NumberFormatException unused) {
                return -1L;
            }
        }

        @Override // cr3.AbstractC20581x
        /* renamed from: c */
        public BufferedSource mo60086c() {
            return this.f70642e;
        }
    }

    public C20560c(File file, long j14) {
        this(file, j14, InterfaceC30614a.f114404a);
    }

    /* renamed from: h */
    public static /* synthetic */ int m60065h(C20560c c20560c) {
        int i14 = c20560c.f70627c;
        c20560c.f70627c = i14 + 1;
        return i14;
    }

    /* renamed from: i */
    public static /* synthetic */ int m60066i(C20560c c20560c) {
        int i14 = c20560c.f70628d;
        c20560c.f70628d = i14 + 1;
        return i14;
    }

    /* renamed from: l */
    public static int m60067l(BufferedSource bufferedSource) throws IOException {
        try {
            long decimalLong = bufferedSource.readDecimalLong();
            String utf8LineStrict = bufferedSource.readUtf8LineStrict();
            if (decimalLong >= 0 && decimalLong <= 2147483647L && utf8LineStrict.isEmpty()) {
                return (int) decimalLong;
            }
            throw new IOException("expected an int but was \"" + decimalLong + utf8LineStrict + "\"");
        } catch (NumberFormatException e14) {
            throw new IOException(e14.getMessage());
        }
    }

    /* renamed from: q */
    public static String m60068q(C20578u c20578u) {
        return C23051j.m67561p(c20578u.m60291p());
    }

    /* renamed from: a */
    public final void m60069a(C23043b.d dVar) {
        if (dVar != null) {
            try {
                dVar.m67504a();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: j */
    public C20580w m60070j(C20578u c20578u) throws IOException {
        try {
            C23043b.f fVarM67486Q = this.f70626b.m67486Q(m60068q(c20578u));
            if (fVarM67486Q == null) {
                return null;
            }
            try {
                d dVar = new d(fVarM67486Q.m67523b(0));
                C20580w c20580wM60090d = dVar.m60090d(c20578u, fVarM67486Q);
                if (dVar.m60088b(c20578u, c20580wM60090d)) {
                    return c20580wM60090d;
                }
                C23051j.m67548c(c20580wM60090d.m60316k());
                return null;
            } catch (IOException unused) {
                C23051j.m67548c(fVarM67486Q);
                return null;
            }
        } catch (IOException unused2) {
        }
    }

    /* renamed from: k */
    public final InterfaceC27923b m60071k(C20580w c20580w) throws IOException {
        C23043b.d dVarM67484J;
        String strM60288m = c20580w.m60329x().m60288m();
        if (C27930i.m83196a(c20580w.m60329x().m60288m())) {
            try {
                m60072m(c20580w.m60329x());
            } catch (IOException unused) {
            }
            return null;
        }
        if (!strM60288m.equals("GET") || C27932k.m83206g(c20580w)) {
            return null;
        }
        d dVar = new d(c20580w);
        try {
            dVarM67484J = this.f70626b.m67484J(m60068q(c20580w.m60329x()));
            if (dVarM67484J == null) {
                return null;
            }
            try {
                dVar.m60092f(dVarM67484J);
                return new b(dVarM67484J);
            } catch (IOException unused2) {
                m60069a(dVarM67484J);
                return null;
            }
        } catch (IOException unused3) {
            dVarM67484J = null;
        }
    }

    /* renamed from: m */
    public final void m60072m(C20578u c20578u) throws IOException {
        this.f70626b.m67494n0(m60068q(c20578u));
    }

    /* renamed from: n */
    public final synchronized void m60073n() {
        this.f70630f++;
    }

    /* renamed from: o */
    public final synchronized void m60074o(C27924c c27924c) {
        try {
            this.f70631g++;
            if (c27924c.f103363a != null) {
                this.f70629e++;
            } else if (c27924c.f103364b != null) {
                this.f70630f++;
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* renamed from: p */
    public final void m60075p(C20580w c20580w, C20580w c20580w2) {
        C23043b.d dVarM67522a;
        d dVar = new d(c20580w2);
        try {
            dVarM67522a = ((c) c20580w.m60316k()).f70641d.m67522a();
            if (dVarM67522a != null) {
                try {
                    dVar.m60092f(dVarM67522a);
                    dVarM67522a.m67505e();
                } catch (IOException unused) {
                    m60069a(dVarM67522a);
                }
            }
        } catch (IOException unused2) {
            dVarM67522a = null;
        }
    }

    public C20560c(File file, long j14, InterfaceC30614a interfaceC30614a) {
        this.f70625a = new a();
        this.f70626b = C23043b.m67468A(interfaceC30614a, file, 201105, 2, j14);
    }

    /* compiled from: Cache.java */
    /* renamed from: cr3.c$d */
    public static final class d {

        /* renamed from: a */
        public final String f70647a;

        /* renamed from: b */
        public final C20573p f70648b;

        /* renamed from: c */
        public final String f70649c;

        /* renamed from: d */
        public final EnumC20577t f70650d;

        /* renamed from: e */
        public final int f70651e;

        /* renamed from: f */
        public final String f70652f;

        /* renamed from: g */
        public final C20573p f70653g;

        /* renamed from: h */
        public final C20572o f70654h;

        public d(Source source) throws IOException {
            try {
                BufferedSource bufferedSourceBuffer = Okio.buffer(source);
                this.f70647a = bufferedSourceBuffer.readUtf8LineStrict();
                this.f70649c = bufferedSourceBuffer.readUtf8LineStrict();
                C20573p.b bVar = new C20573p.b();
                int iM60067l = C20560c.m60067l(bufferedSourceBuffer);
                for (int i14 = 0; i14 < iM60067l; i14++) {
                    bVar.m60169c(bufferedSourceBuffer.readUtf8LineStrict());
                }
                this.f70648b = bVar.m60171e();
                C27937p c27937pM83235a = C27937p.m83235a(bufferedSourceBuffer.readUtf8LineStrict());
                this.f70650d = c27937pM83235a.f103468a;
                this.f70651e = c27937pM83235a.f103469b;
                this.f70652f = c27937pM83235a.f103470c;
                C20573p.b bVar2 = new C20573p.b();
                int iM60067l2 = C20560c.m60067l(bufferedSourceBuffer);
                for (int i15 = 0; i15 < iM60067l2; i15++) {
                    bVar2.m60169c(bufferedSourceBuffer.readUtf8LineStrict());
                }
                this.f70653g = bVar2.m60171e();
                if (m60087a()) {
                    String utf8LineStrict = bufferedSourceBuffer.readUtf8LineStrict();
                    if (utf8LineStrict.length() > 0) {
                        throw new IOException("expected \"\" but was \"" + utf8LineStrict + "\"");
                    }
                    this.f70654h = C20572o.m60154b(bufferedSourceBuffer.readUtf8LineStrict(), m60089c(bufferedSourceBuffer), m60089c(bufferedSourceBuffer));
                } else {
                    this.f70654h = null;
                }
                source.close();
            } catch (Throwable th4) {
                source.close();
                throw th4;
            }
        }

        /* renamed from: a */
        public final boolean m60087a() {
            return this.f70647a.startsWith(Constants.HTTPS_PREFIX);
        }

        /* renamed from: b */
        public boolean m60088b(C20578u c20578u, C20580w c20580w) {
            return this.f70647a.equals(c20578u.m60291p()) && this.f70649c.equals(c20578u.m60288m()) && C27932k.m83216q(c20580w, this.f70648b, c20578u);
        }

        /* renamed from: c */
        public final List<Certificate> m60089c(BufferedSource bufferedSource) throws IOException, CertificateException {
            int iM60067l = C20560c.m60067l(bufferedSource);
            if (iM60067l == -1) {
                return Collections.EMPTY_LIST;
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(iM60067l);
                for (int i14 = 0; i14 < iM60067l; i14++) {
                    String utf8LineStrict = bufferedSource.readUtf8LineStrict();
                    Buffer buffer = new Buffer();
                    buffer.write(ByteString.decodeBase64(utf8LineStrict));
                    arrayList.add(certificateFactory.generateCertificate(buffer.inputStream()));
                }
                return arrayList;
            } catch (CertificateException e14) {
                throw new IOException(e14.getMessage());
            }
        }

        /* renamed from: d */
        public C20580w m60090d(C20578u c20578u, C23043b.f fVar) {
            String strM60160a = this.f70653g.m60160a(HttpConstants.Headers.CONTENT_TYPE);
            String strM60160a2 = this.f70653g.m60160a(HttpConstants.Headers.CONTENT_LENGTH);
            return new C20580w.b().m60354y(new C20578u.b().m60305n(this.f70647a).m60302k(this.f70649c, null).m60301j(this.f70648b).m60298g()).m60353x(this.f70650d).m60346q(this.f70651e).m60350u(this.f70652f).m60349t(this.f70653g).m60341l(new c(fVar, strM60160a, strM60160a2)).m60347r(this.f70654h).m60342m();
        }

        /* renamed from: e */
        public final void m60091e(BufferedSink bufferedSink, List<Certificate> list) throws IOException {
            try {
                bufferedSink.writeDecimalLong(list.size());
                bufferedSink.writeByte(10);
                int size = list.size();
                for (int i14 = 0; i14 < size; i14++) {
                    bufferedSink.writeUtf8(ByteString.m181080of(list.get(i14).getEncoded()).base64());
                    bufferedSink.writeByte(10);
                }
            } catch (CertificateEncodingException e14) {
                throw new IOException(e14.getMessage());
            }
        }

        /* renamed from: f */
        public void m60092f(C23043b.d dVar) throws IOException {
            BufferedSink bufferedSinkBuffer = Okio.buffer(dVar.m67506f(0));
            bufferedSinkBuffer.writeUtf8(this.f70647a);
            bufferedSinkBuffer.writeByte(10);
            bufferedSinkBuffer.writeUtf8(this.f70649c);
            bufferedSinkBuffer.writeByte(10);
            bufferedSinkBuffer.writeDecimalLong(this.f70648b.m60164f());
            bufferedSinkBuffer.writeByte(10);
            int iM60164f = this.f70648b.m60164f();
            for (int i14 = 0; i14 < iM60164f; i14++) {
                bufferedSinkBuffer.writeUtf8(this.f70648b.m60162d(i14));
                bufferedSinkBuffer.writeUtf8(": ");
                bufferedSinkBuffer.writeUtf8(this.f70648b.m60165g(i14));
                bufferedSinkBuffer.writeByte(10);
            }
            bufferedSinkBuffer.writeUtf8(new C27937p(this.f70650d, this.f70651e, this.f70652f).toString());
            bufferedSinkBuffer.writeByte(10);
            bufferedSinkBuffer.writeDecimalLong(this.f70653g.m60164f());
            bufferedSinkBuffer.writeByte(10);
            int iM60164f2 = this.f70653g.m60164f();
            for (int i15 = 0; i15 < iM60164f2; i15++) {
                bufferedSinkBuffer.writeUtf8(this.f70653g.m60162d(i15));
                bufferedSinkBuffer.writeUtf8(": ");
                bufferedSinkBuffer.writeUtf8(this.f70653g.m60165g(i15));
                bufferedSinkBuffer.writeByte(10);
            }
            if (m60087a()) {
                bufferedSinkBuffer.writeByte(10);
                bufferedSinkBuffer.writeUtf8(this.f70654h.m60156a());
                bufferedSinkBuffer.writeByte(10);
                m60091e(bufferedSinkBuffer, this.f70654h.m60158e());
                m60091e(bufferedSinkBuffer, this.f70654h.m60157d());
            }
            bufferedSinkBuffer.close();
        }

        public d(C20580w c20580w) {
            this.f70647a = c20580w.m60329x().m60291p();
            this.f70648b = C27932k.m83215p(c20580w);
            this.f70649c = c20580w.m60329x().m60288m();
            this.f70650d = c20580w.m60328w();
            this.f70651e = c20580w.m60320o();
            this.f70652f = c20580w.m60325t();
            this.f70653g = c20580w.m60324s();
            this.f70654h = c20580w.m60321p();
        }
    }
}
