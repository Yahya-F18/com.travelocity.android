package fr3;

import com.expedia.bookings.utils.Constants;
import com.squareup.okhttp.internal.http.RequestException;
import com.squareup.okhttp.internal.http.RouteException;
import cr3.AbstractC20581x;
import cr3.C20558a;
import cr3.C20563f;
import cr3.C20573p;
import cr3.C20574q;
import cr3.C20576s;
import cr3.C20578u;
import cr3.C20580w;
import cr3.C20582y;
import cr3.EnumC20577t;
import cr3.InterfaceC20566i;
import cr3.InterfaceC20575r;
import dr3.AbstractC23045d;
import dr3.C23051j;
import dr3.C23052k;
import dr3.InterfaceC23046e;
import fr3.C27924c;
import gr3.C30615b;
import io.ably.lib.http.HttpConstants;
import java.io.IOException;
import java.net.CookieHandler;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.GzipSource;
import okio.Okio;
import okio.Sink;
import okio.Source;
import okio.Timeout;

/* compiled from: HttpEngine.java */
/* renamed from: fr3.h */
/* loaded from: classes11.dex */
public final class C27929h {

    /* renamed from: r */
    public static final AbstractC20581x f103421r = new a();

    /* renamed from: a */
    public final C20576s f103422a;

    /* renamed from: b */
    public final C27938q f103423b;

    /* renamed from: c */
    public final C20580w f103424c;

    /* renamed from: d */
    public InterfaceC27931j f103425d;

    /* renamed from: e */
    public long f103426e = -1;

    /* renamed from: f */
    public boolean f103427f;

    /* renamed from: g */
    public final boolean f103428g;

    /* renamed from: h */
    public final C20578u f103429h;

    /* renamed from: i */
    public C20578u f103430i;

    /* renamed from: j */
    public C20580w f103431j;

    /* renamed from: k */
    public C20580w f103432k;

    /* renamed from: l */
    public Sink f103433l;

    /* renamed from: m */
    public BufferedSink f103434m;

    /* renamed from: n */
    public final boolean f103435n;

    /* renamed from: o */
    public final boolean f103436o;

    /* renamed from: p */
    public InterfaceC27923b f103437p;

    /* renamed from: q */
    public C27924c f103438q;

    /* compiled from: HttpEngine.java */
    /* renamed from: fr3.h$a */
    public static class a extends AbstractC20581x {
        @Override // cr3.AbstractC20581x
        /* renamed from: b */
        public long mo60085b() {
            return 0L;
        }

        @Override // cr3.AbstractC20581x
        /* renamed from: c */
        public BufferedSource mo60086c() {
            return new Buffer();
        }
    }

    /* compiled from: HttpEngine.java */
    /* renamed from: fr3.h$b */
    public class b implements Source {

        /* renamed from: d */
        public boolean f103439d;

        /* renamed from: e */
        public final /* synthetic */ BufferedSource f103440e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC27923b f103441f;

        /* renamed from: g */
        public final /* synthetic */ BufferedSink f103442g;

        public b(BufferedSource bufferedSource, InterfaceC27923b interfaceC27923b, BufferedSink bufferedSink) {
            this.f103440e = bufferedSource;
            this.f103441f = interfaceC27923b;
            this.f103442g = bufferedSink;
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f103439d && !C23051j.m67552g(this, 100, TimeUnit.MILLISECONDS)) {
                this.f103439d = true;
                this.f103441f.abort();
            }
            this.f103440e.close();
        }

        @Override // okio.Source
        public long read(Buffer buffer, long j14) throws IOException {
            try {
                long j15 = this.f103440e.read(buffer, j14);
                if (j15 != -1) {
                    buffer.copyTo(this.f103442g.getBufferField(), buffer.size() - j15, j15);
                    this.f103442g.emitCompleteSegments();
                    return j15;
                }
                if (!this.f103439d) {
                    this.f103439d = true;
                    this.f103442g.close();
                }
                return -1L;
            } catch (IOException e14) {
                if (this.f103439d) {
                    throw e14;
                }
                this.f103439d = true;
                this.f103441f.abort();
                throw e14;
            }
        }

        @Override // okio.Source
        /* renamed from: timeout */
        public Timeout getTimeout() {
            return this.f103440e.getTimeout();
        }
    }

    /* compiled from: HttpEngine.java */
    /* renamed from: fr3.h$c */
    public class c implements InterfaceC20575r.a {

        /* renamed from: a */
        public final int f103444a;

        /* renamed from: b */
        public final C20578u f103445b;

        /* renamed from: c */
        public int f103446c;

        public c(int i14, C20578u c20578u) {
            this.f103444a = i14;
            this.f103445b = c20578u;
        }

        @Override // cr3.InterfaceC20575r.a
        /* renamed from: a */
        public C20580w mo60113a(C20578u c20578u) throws IOException {
            this.f103446c++;
            if (this.f103444a > 0) {
                InterfaceC20575r interfaceC20575r = C27929h.this.f103422a.m60238A().get(this.f103444a - 1);
                C20558a c20558aM60356a = m83195b().mo60123a().m60356a();
                if (!c20578u.m60286k().m60206q().equals(c20558aM60356a.m60054k()) || c20578u.m60286k().m60192A() != c20558aM60356a.m60055l()) {
                    throw new IllegalStateException("network interceptor " + interfaceC20575r + " must retain the same host and port");
                }
                if (this.f103446c > 1) {
                    throw new IllegalStateException("network interceptor " + interfaceC20575r + " must call proceed() exactly once");
                }
            }
            if (this.f103444a < C27929h.this.f103422a.m60238A().size()) {
                c cVar = C27929h.this.new c(this.f103444a + 1, c20578u);
                InterfaceC20575r interfaceC20575r2 = C27929h.this.f103422a.m60238A().get(this.f103444a);
                C20580w c20580wM60237a = interfaceC20575r2.m60237a(cVar);
                if (cVar.f103446c != 1) {
                    throw new IllegalStateException("network interceptor " + interfaceC20575r2 + " must call proceed() exactly once");
                }
                if (c20580wM60237a != null) {
                    return c20580wM60237a;
                }
                throw new NullPointerException("network interceptor " + interfaceC20575r2 + " returned null");
            }
            C27929h.this.f103425d.mo83145f(c20578u);
            C27929h.this.f103430i = c20578u;
            if (C27929h.this.m83185o(c20578u)) {
                c20578u.m60281f();
            }
            C20580w c20580wM83186p = C27929h.this.m83186p();
            int iM60320o = c20580wM83186p.m60320o();
            if ((iM60320o != 204 && iM60320o != 205) || c20580wM83186p.m60316k().mo60085b() <= 0) {
                return c20580wM83186p;
            }
            throw new ProtocolException("HTTP " + iM60320o + " had non-zero Content-Length: " + c20580wM83186p.m60316k().mo60085b());
        }

        /* renamed from: b */
        public InterfaceC20566i m83195b() {
            return C27929h.this.f103423b.m83237b();
        }
    }

    public C27929h(C20576s c20576s, C20578u c20578u, boolean z14, boolean z15, boolean z16, C27938q c27938q, C27935n c27935n, C20580w c20580w) {
        this.f103422a = c20576s;
        this.f103429h = c20578u;
        this.f103428g = z14;
        this.f103435n = z15;
        this.f103436o = z16;
        this.f103423b = c27938q == null ? new C27938q(c20576s.m60249g(), m83172h(c20576s, c20578u)) : c27938q;
        this.f103433l = c27935n;
        this.f103424c = c20580w;
    }

    /* renamed from: f */
    public static C20573p m83171f(C20573p c20573p, C20573p c20573p2) throws IOException {
        C20573p.b bVar = new C20573p.b();
        int iM60164f = c20573p.m60164f();
        for (int i14 = 0; i14 < iM60164f; i14++) {
            String strM60162d = c20573p.m60162d(i14);
            String strM60165g = c20573p.m60165g(i14);
            if ((!"Warning".equalsIgnoreCase(strM60162d) || !strM60165g.startsWith("1")) && (!C27932k.m83207h(strM60162d) || c20573p2.m60160a(strM60162d) == null)) {
                bVar.m60168b(strM60162d, strM60165g);
            }
        }
        int iM60164f2 = c20573p2.m60164f();
        for (int i15 = 0; i15 < iM60164f2; i15++) {
            String strM60162d2 = c20573p2.m60162d(i15);
            if (!HttpConstants.Headers.CONTENT_LENGTH.equalsIgnoreCase(strM60162d2) && C27932k.m83207h(strM60162d2)) {
                bVar.m60168b(strM60162d2, c20573p2.m60165g(i15));
            }
        }
        return bVar.m60171e();
    }

    /* renamed from: h */
    public static C20558a m83172h(C20576s c20576s, C20578u c20578u) {
        SSLSocketFactory sSLSocketFactoryM60264w;
        HostnameVerifier hostnameVerifierM60257o;
        C20563f c20563fM60247e;
        if (c20578u.m60287l()) {
            sSLSocketFactoryM60264w = c20576s.m60264w();
            hostnameVerifierM60257o = c20576s.m60257o();
            c20563fM60247e = c20576s.m60247e();
        } else {
            sSLSocketFactoryM60264w = null;
            hostnameVerifierM60257o = null;
            c20563fM60247e = null;
        }
        return new C20558a(c20578u.m60286k().m60206q(), c20578u.m60286k().m60192A(), c20576s.m60254l(), c20576s.m60263v(), sSLSocketFactoryM60264w, hostnameVerifierM60257o, c20563fM60247e, c20576s.m60246d(), c20576s.m60259q(), c20576s.m60258p(), c20576s.m60250h(), c20576s.m60260r());
    }

    /* renamed from: l */
    public static boolean m83173l(C20580w c20580w) {
        if (c20580w.m60329x().m60288m().equals("HEAD")) {
            return false;
        }
        int iM60320o = c20580w.m60320o();
        return (((iM60320o >= 100 && iM60320o < 200) || iM60320o == 204 || iM60320o == 304) && C27932k.m83204e(c20580w) == -1 && !"chunked".equalsIgnoreCase(c20580w.m60322q("Transfer-Encoding"))) ? false : true;
    }

    /* renamed from: x */
    public static C20580w m83174x(C20580w c20580w) {
        return (c20580w == null || c20580w.m60316k() == null) ? c20580w : c20580w.m60327v().m60341l(null).m60342m();
    }

    /* renamed from: z */
    public static boolean m83175z(C20580w c20580w, C20580w c20580w2) {
        Date dateM60161c;
        if (c20580w2.m60320o() == 304) {
            return true;
        }
        Date dateM60161c2 = c20580w.m60324s().m60161c("Last-Modified");
        return (dateM60161c2 == null || (dateM60161c = c20580w2.m60324s().m60161c("Last-Modified")) == null || dateM60161c.getTime() >= dateM60161c2.getTime()) ? false : true;
    }

    /* renamed from: A */
    public void m83176A() {
        if (this.f103426e != -1) {
            throw new IllegalStateException();
        }
        this.f103426e = System.currentTimeMillis();
    }

    /* renamed from: d */
    public final C20580w m83177d(InterfaceC27923b interfaceC27923b, C20580w c20580w) throws IOException {
        Sink sinkBody;
        return (interfaceC27923b == null || (sinkBody = interfaceC27923b.body()) == null) ? c20580w : c20580w.m60327v().m60341l(new C27933l(c20580w.m60324s(), Okio.buffer(new b(c20580w.m60316k().mo60086c(), interfaceC27923b, Okio.buffer(sinkBody))))).m60342m();
    }

    /* renamed from: e */
    public C27938q m83178e() throws IOException {
        BufferedSink bufferedSink = this.f103434m;
        if (bufferedSink != null) {
            C23051j.m67548c(bufferedSink);
        } else {
            Sink sink = this.f103433l;
            if (sink != null) {
                C23051j.m67548c(sink);
            }
        }
        C20580w c20580w = this.f103432k;
        if (c20580w != null) {
            C23051j.m67548c(c20580w.m60316k());
        } else {
            this.f103423b.m83238c();
        }
        return this.f103423b;
    }

    /* renamed from: g */
    public final InterfaceC27931j m83179g() throws RouteException, RequestException, IOException {
        return this.f103423b.m83245j(this.f103422a.m60248f(), this.f103422a.m60261t(), this.f103422a.m60265x(), this.f103422a.m60262u(), !this.f103430i.m60288m().equals("GET"));
    }

    /* renamed from: i */
    public C20578u m83180i() throws IOException {
        String strM60322q;
        C20574q c20574qM60196F;
        if (this.f103432k == null) {
            throw new IllegalStateException();
        }
        C30615b c30615bM83237b = this.f103423b.m83237b();
        C20582y c20582yMo60123a = c30615bM83237b != null ? c30615bM83237b.mo60123a() : null;
        Proxy proxyM60357b = c20582yMo60123a != null ? c20582yMo60123a.m60357b() : this.f103422a.m60259q();
        int iM60320o = this.f103432k.m60320o();
        String strM60288m = this.f103429h.m60288m();
        if (iM60320o != 307 && iM60320o != 308) {
            if (iM60320o != 401) {
                if (iM60320o != 407) {
                    switch (iM60320o) {
                        case 300:
                        case Constants.LX_SHOW_DEFAULT_SEARCH_RESULT_CODE /* 301 */:
                        case Constants.LX_EXIT_LOB_RESULT_CODE /* 302 */:
                        case Constants.LX_BACK_RESULT_CODE /* 303 */:
                            break;
                        default:
                            return null;
                    }
                } else if (proxyM60357b.type() != Proxy.Type.HTTP) {
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
            }
            return C27932k.m83209j(this.f103422a.m60246d(), this.f103432k, proxyM60357b);
        }
        if (!strM60288m.equals("GET") && !strM60288m.equals("HEAD")) {
            return null;
        }
        if (!this.f103422a.m60255m() || (strM60322q = this.f103432k.m60322q("Location")) == null || (c20574qM60196F = this.f103429h.m60286k().m60196F(strM60322q)) == null) {
            return null;
        }
        if (!c20574qM60196F.m60197G().equals(this.f103429h.m60286k().m60197G()) && !this.f103422a.m60256n()) {
            return null;
        }
        C20578u.b bVarM60289n = this.f103429h.m60289n();
        if (C27930i.m83197b(strM60288m)) {
            if (C27930i.m83198c(strM60288m)) {
                bVarM60289n.m60302k("GET", null);
            } else {
                bVarM60289n.m60302k(strM60288m, null);
            }
            bVarM60289n.m60303l("Transfer-Encoding");
            bVarM60289n.m60303l(HttpConstants.Headers.CONTENT_LENGTH);
            bVarM60289n.m60303l(HttpConstants.Headers.CONTENT_TYPE);
        }
        if (!m83192v(c20574qM60196F)) {
            bVarM60289n.m60303l(HttpConstants.Headers.AUTHORIZATION);
        }
        return bVarM60289n.m60304m(c20574qM60196F).m60298g();
    }

    /* renamed from: j */
    public InterfaceC20566i m83181j() {
        return this.f103423b.m83237b();
    }

    /* renamed from: k */
    public C20580w m83182k() {
        C20580w c20580w = this.f103432k;
        if (c20580w != null) {
            return c20580w;
        }
        throw new IllegalStateException();
    }

    /* renamed from: m */
    public final void m83183m() throws IOException {
        InterfaceC23046e interfaceC23046eMo60272e = AbstractC23045d.f79886b.mo60272e(this.f103422a);
        if (interfaceC23046eMo60272e == null) {
            return;
        }
        if (C27924c.m83124a(this.f103432k, this.f103430i)) {
            this.f103437p = interfaceC23046eMo60272e.mo60076a(m83174x(this.f103432k));
        } else if (C27930i.m83196a(this.f103430i.m60288m())) {
            try {
                interfaceC23046eMo60272e.mo60080e(this.f103430i);
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: n */
    public final C20578u m83184n(C20578u c20578u) throws IOException {
        C20578u.b bVarM60289n = c20578u.m60289n();
        if (c20578u.m60283h("Host") == null) {
            bVarM60289n.m60300i("Host", C23051j.m67554i(c20578u.m60286k()));
        }
        if (c20578u.m60283h("Connection") == null) {
            bVarM60289n.m60300i("Connection", "Keep-Alive");
        }
        if (c20578u.m60283h("Accept-Encoding") == null) {
            this.f103427f = true;
            bVarM60289n.m60300i("Accept-Encoding", "gzip");
        }
        CookieHandler cookieHandlerM60251i = this.f103422a.m60251i();
        if (cookieHandlerM60251i != null) {
            C27932k.m83200a(bVarM60289n, cookieHandlerM60251i.get(c20578u.m60290o(), C27932k.m83211l(bVarM60289n.m60298g().m60284i(), null)));
        }
        if (c20578u.m60283h("User-Agent") == null) {
            bVarM60289n.m60300i("User-Agent", C23052k.m67565a());
        }
        return bVarM60289n.m60298g();
    }

    /* renamed from: o */
    public boolean m83185o(C20578u c20578u) {
        return C27930i.m83197b(c20578u.m60288m());
    }

    /* renamed from: p */
    public final C20580w m83186p() throws IOException {
        this.f103425d.finishRequest();
        C20580w c20580wM60342m = this.f103425d.mo83141b().m60354y(this.f103430i).m60347r(this.f103423b.m83237b().m91428h()).m60348s(C27932k.f103450c, Long.toString(this.f103426e)).m60348s(C27932k.f103451d, Long.toString(System.currentTimeMillis())).m60342m();
        if (!this.f103436o) {
            c20580wM60342m = c20580wM60342m.m60327v().m60341l(this.f103425d.mo83140a(c20580wM60342m)).m60342m();
        }
        if (!"close".equalsIgnoreCase(c20580wM60342m.m60329x().m60283h("Connection")) && !"close".equalsIgnoreCase(c20580wM60342m.m60322q("Connection"))) {
            return c20580wM60342m;
        }
        this.f103423b.m83246k();
        return c20580wM60342m;
    }

    /* renamed from: q */
    public void m83187q() throws IOException {
        C20580w c20580wM83186p;
        if (this.f103432k != null) {
            return;
        }
        C20578u c20578u = this.f103430i;
        if (c20578u == null && this.f103431j == null) {
            throw new IllegalStateException("call sendRequest() first!");
        }
        if (c20578u == null) {
            return;
        }
        if (this.f103436o) {
            this.f103425d.mo83145f(c20578u);
            c20580wM83186p = m83186p();
        } else if (this.f103435n) {
            BufferedSink bufferedSink = this.f103434m;
            if (bufferedSink != null && bufferedSink.getBufferField().size() > 0) {
                this.f103434m.emit();
            }
            if (this.f103426e == -1) {
                if (C27932k.m83203d(this.f103430i) == -1) {
                    Sink sink = this.f103433l;
                    if (sink instanceof C27935n) {
                        this.f103430i = this.f103430i.m60289n().m60300i(HttpConstants.Headers.CONTENT_LENGTH, Long.toString(((C27935n) sink).m83221a())).m60298g();
                    }
                }
                this.f103425d.mo83145f(this.f103430i);
            }
            Sink sink2 = this.f103433l;
            if (sink2 != null) {
                BufferedSink bufferedSink2 = this.f103434m;
                if (bufferedSink2 != null) {
                    bufferedSink2.close();
                } else {
                    sink2.close();
                }
                Sink sink3 = this.f103433l;
                if (sink3 instanceof C27935n) {
                    this.f103425d.mo83144e((C27935n) sink3);
                }
            }
            c20580wM83186p = m83186p();
        } else {
            c20580wM83186p = new c(0, c20578u).mo60113a(this.f103430i);
        }
        m83188r(c20580wM83186p.m60324s());
        C20580w c20580w = this.f103431j;
        if (c20580w != null) {
            if (m83175z(c20580w, c20580wM83186p)) {
                this.f103432k = this.f103431j.m60327v().m60354y(this.f103429h).m60352w(m83174x(this.f103424c)).m60349t(m83171f(this.f103431j.m60324s(), c20580wM83186p.m60324s())).m60343n(m83174x(this.f103431j)).m60351v(m83174x(c20580wM83186p)).m60342m();
                c20580wM83186p.m60316k().close();
                m83191u();
                InterfaceC23046e interfaceC23046eMo60272e = AbstractC23045d.f79886b.mo60272e(this.f103422a);
                interfaceC23046eMo60272e.mo60078c();
                interfaceC23046eMo60272e.mo60079d(this.f103431j, m83174x(this.f103432k));
                this.f103432k = m83194y(this.f103432k);
                return;
            }
            C23051j.m67548c(this.f103431j.m60316k());
        }
        C20580w c20580wM60342m = c20580wM83186p.m60327v().m60354y(this.f103429h).m60352w(m83174x(this.f103424c)).m60343n(m83174x(this.f103431j)).m60351v(m83174x(c20580wM83186p)).m60342m();
        this.f103432k = c20580wM60342m;
        if (m83173l(c20580wM60342m)) {
            m83183m();
            this.f103432k = m83194y(m83177d(this.f103437p, this.f103432k));
        }
    }

    /* renamed from: r */
    public void m83188r(C20573p c20573p) throws IOException {
        CookieHandler cookieHandlerM60251i = this.f103422a.m60251i();
        if (cookieHandlerM60251i != null) {
            cookieHandlerM60251i.put(this.f103429h.m60290o(), C27932k.m83211l(c20573p, null));
        }
    }

    /* renamed from: s */
    public C27929h m83189s(RouteException routeException) throws IOException {
        if (!this.f103423b.m83247l(routeException) || !this.f103422a.m60262u()) {
            return null;
        }
        return new C27929h(this.f103422a, this.f103429h, this.f103428g, this.f103435n, this.f103436o, m83178e(), (C27935n) this.f103433l, this.f103424c);
    }

    /* renamed from: t */
    public C27929h m83190t(IOException iOException, Sink sink) throws IOException {
        if (!this.f103423b.m83248m(iOException, sink) || !this.f103422a.m60262u()) {
            return null;
        }
        return new C27929h(this.f103422a, this.f103429h, this.f103428g, this.f103435n, this.f103436o, m83178e(), (C27935n) sink, this.f103424c);
    }

    /* renamed from: u */
    public void m83191u() throws IOException {
        this.f103423b.m83249n();
    }

    /* renamed from: v */
    public boolean m83192v(C20574q c20574q) {
        C20574q c20574qM60286k = this.f103429h.m60286k();
        return c20574qM60286k.m60206q().equals(c20574q.m60206q()) && c20574qM60286k.m60192A() == c20574q.m60192A() && c20574qM60286k.m60197G().equals(c20574q.m60197G());
    }

    /* renamed from: w */
    public void m83193w() throws RouteException, IOException, RequestException {
        if (this.f103438q != null) {
            return;
        }
        if (this.f103425d != null) {
            throw new IllegalStateException();
        }
        C20578u c20578uM83184n = m83184n(this.f103429h);
        InterfaceC23046e interfaceC23046eMo60272e = AbstractC23045d.f79886b.mo60272e(this.f103422a);
        C20580w c20580wMo60077b = interfaceC23046eMo60272e != null ? interfaceC23046eMo60272e.mo60077b(c20578uM83184n) : null;
        C27924c c27924cM83128c = new C27924c.b(System.currentTimeMillis(), c20578uM83184n, c20580wMo60077b).m83128c();
        this.f103438q = c27924cM83128c;
        this.f103430i = c27924cM83128c.f103363a;
        this.f103431j = c27924cM83128c.f103364b;
        if (interfaceC23046eMo60272e != null) {
            interfaceC23046eMo60272e.mo60081f(c27924cM83128c);
        }
        if (c20580wMo60077b != null && this.f103431j == null) {
            C23051j.m67548c(c20580wMo60077b.m60316k());
        }
        if (this.f103430i == null) {
            C20580w c20580w = this.f103431j;
            if (c20580w != null) {
                this.f103432k = c20580w.m60327v().m60354y(this.f103429h).m60352w(m83174x(this.f103424c)).m60343n(m83174x(this.f103431j)).m60342m();
            } else {
                this.f103432k = new C20580w.b().m60354y(this.f103429h).m60352w(m83174x(this.f103424c)).m60353x(EnumC20577t.HTTP_1_1).m60346q(504).m60350u("Unsatisfiable Request (only-if-cached)").m60341l(f103421r).m60342m();
            }
            this.f103432k = m83194y(this.f103432k);
            return;
        }
        InterfaceC27931j interfaceC27931jM83179g = m83179g();
        this.f103425d = interfaceC27931jM83179g;
        interfaceC27931jM83179g.mo83143d(this);
        if (this.f103435n && m83185o(this.f103430i) && this.f103433l == null) {
            long jM83203d = C27932k.m83203d(c20578uM83184n);
            if (!this.f103428g) {
                this.f103425d.mo83145f(this.f103430i);
                this.f103433l = this.f103425d.mo83142c(this.f103430i, jM83203d);
            } else {
                if (jM83203d > 2147483647L) {
                    throw new IllegalStateException("Use setFixedLengthStreamingMode() or setChunkedStreamingMode() for requests larger than 2 GiB.");
                }
                if (jM83203d == -1) {
                    this.f103433l = new C27935n();
                } else {
                    this.f103425d.mo83145f(this.f103430i);
                    this.f103433l = new C27935n((int) jM83203d);
                }
            }
        }
    }

    /* renamed from: y */
    public final C20580w m83194y(C20580w c20580w) throws IOException {
        if (!this.f103427f || !"gzip".equalsIgnoreCase(this.f103432k.m60322q("Content-Encoding")) || c20580w.m60316k() == null) {
            return c20580w;
        }
        GzipSource gzipSource = new GzipSource(c20580w.m60316k().mo60086c());
        C20573p c20573pM60171e = c20580w.m60324s().m60163e().m60173g("Content-Encoding").m60173g(HttpConstants.Headers.CONTENT_LENGTH).m60171e();
        return c20580w.m60327v().m60349t(c20573pM60171e).m60341l(new C27933l(c20573pM60171e, Okio.buffer(gzipSource))).m60342m();
    }
}
