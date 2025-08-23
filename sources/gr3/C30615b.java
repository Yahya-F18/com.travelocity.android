package gr3;

import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import com.squareup.okhttp.internal.http.RouteException;
import cr3.C20558a;
import cr3.C20563f;
import cr3.C20568k;
import cr3.C20572o;
import cr3.C20574q;
import cr3.C20578u;
import cr3.C20580w;
import cr3.C20582y;
import cr3.EnumC20577t;
import cr3.InterfaceC20566i;
import dr3.C23042a;
import dr3.C23049h;
import dr3.C23051j;
import dr3.C23052k;
import er3.C25558d;
import fr3.C27926e;
import fr3.C27932k;
import fr3.C27938q;
import hr3.C32893b;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;
import okio.Source;

/* compiled from: RealConnection.java */
/* renamed from: gr3.b */
/* loaded from: classes11.dex */
public final class C30615b implements InterfaceC20566i {

    /* renamed from: a */
    public final C20582y f114405a;

    /* renamed from: b */
    public Socket f114406b;

    /* renamed from: c */
    public Socket f114407c;

    /* renamed from: d */
    public C20572o f114408d;

    /* renamed from: e */
    public EnumC20577t f114409e;

    /* renamed from: f */
    public volatile C25558d f114410f;

    /* renamed from: g */
    public int f114411g;

    /* renamed from: h */
    public BufferedSource f114412h;

    /* renamed from: i */
    public BufferedSink f114413i;

    /* renamed from: k */
    public boolean f114415k;

    /* renamed from: j */
    public final List<Reference<C27938q>> f114414j = new ArrayList();

    /* renamed from: l */
    public long f114416l = Long.MAX_VALUE;

    public C30615b(C20582y c20582y) {
        this.f114405a = c20582y;
    }

    @Override // cr3.InterfaceC20566i
    /* renamed from: a */
    public C20582y mo60123a() {
        return this.f114405a;
    }

    /* renamed from: b */
    public int m91422b() {
        C25558d c25558d = this.f114410f;
        if (c25558d != null) {
            return c25558d.m75883l0();
        }
        return 1;
    }

    /* renamed from: c */
    public void m91423c(int i14, int i15, int i16, List<C20568k> list, boolean z14) throws RouteException {
        if (this.f114409e != null) {
            throw new IllegalStateException("already connected");
        }
        C23042a c23042a = new C23042a(list);
        Proxy proxyM60357b = this.f114405a.m60357b();
        C20558a c20558aM60356a = this.f114405a.m60356a();
        if (this.f114405a.m60356a().m60053j() == null && !list.contains(C20568k.f70799h)) {
            throw new RouteException(new UnknownServiceException("CLEARTEXT communication not supported: " + list));
        }
        RouteException routeException = null;
        while (this.f114409e == null) {
            try {
                this.f114406b = (proxyM60357b.type() == Proxy.Type.DIRECT || proxyM60357b.type() == Proxy.Type.HTTP) ? c20558aM60356a.m60052i().createSocket() : new Socket(proxyM60357b);
                m91424d(i14, i15, i16, c23042a);
            } catch (IOException e14) {
                C23051j.m67549d(this.f114407c);
                C23051j.m67549d(this.f114406b);
                this.f114407c = null;
                this.f114406b = null;
                this.f114412h = null;
                this.f114413i = null;
                this.f114408d = null;
                this.f114409e = null;
                if (routeException == null) {
                    routeException = new RouteException(e14);
                } else {
                    routeException.m59090a(e14);
                }
                if (!z14) {
                    throw routeException;
                }
                if (!c23042a.m67466b(e14)) {
                    throw routeException;
                }
            }
        }
    }

    /* renamed from: d */
    public final void m91424d(int i14, int i15, int i16, C23042a c23042a) throws Throwable {
        this.f114406b.setSoTimeout(i15);
        try {
            C23049h.m67534f().mo67537d(this.f114406b, this.f114405a.m60358c(), i14);
            this.f114412h = Okio.buffer(Okio.source(this.f114406b));
            this.f114413i = Okio.buffer(Okio.sink(this.f114406b));
            if (this.f114405a.m60356a().m60053j() != null) {
                m91425e(i15, i16, c23042a);
            } else {
                this.f114409e = EnumC20577t.HTTP_1_1;
                this.f114407c = this.f114406b;
            }
            EnumC20577t enumC20577t = this.f114409e;
            if (enumC20577t == EnumC20577t.SPDY_3 || enumC20577t == EnumC20577t.HTTP_2) {
                this.f114407c.setSoTimeout(0);
                C25558d c25558dM75900i = new C25558d.h(true).m75902k(this.f114407c, this.f114405a.m60356a().m60056m().m60206q(), this.f114412h, this.f114413i).m75901j(this.f114409e).m75900i();
                c25558dM75900i.m75870E0();
                this.f114410f = c25558dM75900i;
            }
        } catch (ConnectException unused) {
            throw new ConnectException("Failed to connect to " + this.f114405a.m60358c());
        }
    }

    /* renamed from: e */
    public final void m91425e(int i14, int i15, C23042a c23042a) throws Throwable {
        SSLSocket sSLSocket;
        if (this.f114405a.m60359d()) {
            m91426f(i14, i15);
        }
        C20558a c20558aM60356a = this.f114405a.m60356a();
        SSLSocket sSLSocket2 = null;
        try {
            try {
                sSLSocket = (SSLSocket) c20558aM60356a.m60053j().createSocket(this.f114406b, c20558aM60356a.m60054k(), c20558aM60356a.m60055l(), true);
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (AssertionError e14) {
            e = e14;
        }
        try {
            C20568k c20568kM67465a = c23042a.m67465a(sSLSocket);
            if (c20568kM67465a.m60139j()) {
                C23049h.m67534f().mo67536c(sSLSocket, c20558aM60356a.m60054k(), c20558aM60356a.m60049f());
            }
            sSLSocket.startHandshake();
            C20572o c20572oM60155c = C20572o.m60155c(sSLSocket.getSession());
            if (c20558aM60356a.m60048e().verify(c20558aM60356a.m60054k(), sSLSocket.getSession())) {
                c20558aM60356a.m60045b().m60116a(c20558aM60356a.m60054k(), c20572oM60155c.m60158e());
                String strMo67539h = c20568kM67465a.m60139j() ? C23049h.m67534f().mo67539h(sSLSocket) : null;
                this.f114407c = sSLSocket;
                this.f114412h = Okio.buffer(Okio.source(sSLSocket));
                this.f114413i = Okio.buffer(Okio.sink(this.f114407c));
                this.f114408d = c20572oM60155c;
                this.f114409e = strMo67539h != null ? EnumC20577t.m60275a(strMo67539h) : EnumC20577t.HTTP_1_1;
                C23049h.m67534f().mo67535a(sSLSocket);
                return;
            }
            X509Certificate x509Certificate = (X509Certificate) c20572oM60155c.m60158e().get(0);
            throw new SSLPeerUnverifiedException("Hostname " + c20558aM60356a.m60054k() + " not verified:\n    certificate: " + C20563f.m60114c(x509Certificate) + "\n    DN: " + x509Certificate.getSubjectDN().getName() + "\n    subjectAltNames: " + C32893b.m97624a(x509Certificate));
        } catch (AssertionError e15) {
            e = e15;
            if (!C23051j.m67560o(e)) {
                throw e;
            }
            throw new IOException(e);
        } catch (Throwable th5) {
            th = th5;
            sSLSocket2 = sSLSocket;
            if (sSLSocket2 != null) {
                C23049h.m67534f().mo67535a(sSLSocket2);
            }
            C23051j.m67549d(sSLSocket2);
            throw th;
        }
    }

    /* renamed from: f */
    public final void m91426f(int i14, int i15) throws IOException {
        C20578u c20578uM91427g = m91427g();
        C20574q c20574qM60286k = c20578uM91427g.m60286k();
        String str = "CONNECT " + c20574qM60286k.m60206q() + ":" + c20574qM60286k.m60192A() + " HTTP/1.1";
        do {
            C27926e c27926e = new C27926e(null, this.f114412h, this.f114413i);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.f114412h.getTimeout().timeout(i14, timeUnit);
            this.f114413i.getTimeout().timeout(i15, timeUnit);
            c27926e.m83155v(c20578uM91427g.m60284i(), str);
            c27926e.finishRequest();
            C20580w c20580wM60342m = c27926e.m83154u().m60354y(c20578uM91427g).m60342m();
            long jM83204e = C27932k.m83204e(c20580wM60342m);
            if (jM83204e == -1) {
                jM83204e = 0;
            }
            Source sourceM83151r = c27926e.m83151r(jM83204e);
            C23051j.m67563r(sourceM83151r, Integer.MAX_VALUE, timeUnit);
            sourceM83151r.close();
            int iM60320o = c20580wM60342m.m60320o();
            if (iM60320o == 200) {
                if (!this.f114412h.getBufferField().exhausted() || !this.f114413i.getBufferField().exhausted()) {
                    throw new IOException("TLS tunnel buffered too many bytes!");
                }
                return;
            } else {
                if (iM60320o != 407) {
                    throw new IOException("Unexpected response code for CONNECT: " + c20580wM60342m.m60320o());
                }
                c20578uM91427g = C27932k.m83209j(this.f114405a.m60356a().m60044a(), c20580wM60342m, this.f114405a.m60357b());
            }
        } while (c20578uM91427g != null);
        throw new IOException("Failed to authenticate with proxy");
    }

    /* renamed from: g */
    public final C20578u m91427g() throws IOException {
        return new C20578u.b().m60304m(this.f114405a.m60356a().m60056m()).m60300i("Host", C23051j.m67554i(this.f114405a.m60356a().m60056m())).m60300i("Proxy-Connection", "Keep-Alive").m60300i("User-Agent", C23052k.m67565a()).m60298g();
    }

    /* renamed from: h */
    public C20572o m91428h() {
        return this.f114408d;
    }

    /* renamed from: i */
    public Socket m91429i() {
        return this.f114407c;
    }

    /* renamed from: j */
    public boolean m91430j(boolean z14) throws SocketException {
        if (this.f114407c.isClosed() || this.f114407c.isInputShutdown() || this.f114407c.isOutputShutdown()) {
            return false;
        }
        if (this.f114410f == null && z14) {
            try {
                int soTimeout = this.f114407c.getSoTimeout();
                try {
                    this.f114407c.setSoTimeout(1);
                    return !this.f114412h.exhausted();
                } finally {
                    this.f114407c.setSoTimeout(soTimeout);
                }
            } catch (SocketTimeoutException unused) {
            } catch (IOException unused2) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("Connection{");
        sb4.append(this.f114405a.m60356a().m60056m().m60206q());
        sb4.append(":");
        sb4.append(this.f114405a.m60356a().m60056m().m60192A());
        sb4.append(", proxy=");
        sb4.append(this.f114405a.m60357b());
        sb4.append(" hostAddress=");
        sb4.append(this.f114405a.m60358c());
        sb4.append(" cipherSuite=");
        C20572o c20572o = this.f114408d;
        sb4.append(c20572o != null ? c20572o.m60156a() : DevicePublicKeyStringDef.NONE);
        sb4.append(" protocol=");
        sb4.append(this.f114409e);
        sb4.append('}');
        return sb4.toString();
    }
}
