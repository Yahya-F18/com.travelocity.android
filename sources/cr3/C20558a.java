package cr3;

import com.expedia.cars.utils.CarSearchUrlQueryParams;
import cr3.C20574q;
import dr3.C23051j;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: Address.java */
/* renamed from: cr3.a */
/* loaded from: classes11.dex */
public final class C20558a {

    /* renamed from: a */
    public final C20574q f70614a;

    /* renamed from: b */
    public final InterfaceC20571n f70615b;

    /* renamed from: c */
    public final SocketFactory f70616c;

    /* renamed from: d */
    public final InterfaceC20559b f70617d;

    /* renamed from: e */
    public final List<EnumC20577t> f70618e;

    /* renamed from: f */
    public final List<C20568k> f70619f;

    /* renamed from: g */
    public final ProxySelector f70620g;

    /* renamed from: h */
    public final Proxy f70621h;

    /* renamed from: i */
    public final SSLSocketFactory f70622i;

    /* renamed from: j */
    public final HostnameVerifier f70623j;

    /* renamed from: k */
    public final C20563f f70624k;

    public C20558a(String str, int i14, InterfaceC20571n interfaceC20571n, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, C20563f c20563f, InterfaceC20559b interfaceC20559b, Proxy proxy, List<EnumC20577t> list, List<C20568k> list2, ProxySelector proxySelector) {
        this.f70614a = new C20574q.b().m60234w(sSLSocketFactory != null ? CarSearchUrlQueryParams.SCHEME_HTTPS : "http").m60225k(str).m60230r(i14).m60222c();
        if (interfaceC20571n == null) {
            throw new IllegalArgumentException("dns == null");
        }
        this.f70615b = interfaceC20571n;
        if (socketFactory == null) {
            throw new IllegalArgumentException("socketFactory == null");
        }
        this.f70616c = socketFactory;
        if (interfaceC20559b == null) {
            throw new IllegalArgumentException("authenticator == null");
        }
        this.f70617d = interfaceC20559b;
        if (list == null) {
            throw new IllegalArgumentException("protocols == null");
        }
        this.f70618e = C23051j.m67555j(list);
        if (list2 == null) {
            throw new IllegalArgumentException("connectionSpecs == null");
        }
        this.f70619f = C23051j.m67555j(list2);
        if (proxySelector == null) {
            throw new IllegalArgumentException("proxySelector == null");
        }
        this.f70620g = proxySelector;
        this.f70621h = proxy;
        this.f70622i = sSLSocketFactory;
        this.f70623j = hostnameVerifier;
        this.f70624k = c20563f;
    }

    /* renamed from: a */
    public InterfaceC20559b m60044a() {
        return this.f70617d;
    }

    /* renamed from: b */
    public C20563f m60045b() {
        return this.f70624k;
    }

    /* renamed from: c */
    public List<C20568k> m60046c() {
        return this.f70619f;
    }

    /* renamed from: d */
    public InterfaceC20571n m60047d() {
        return this.f70615b;
    }

    /* renamed from: e */
    public HostnameVerifier m60048e() {
        return this.f70623j;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C20558a) {
            C20558a c20558a = (C20558a) obj;
            if (this.f70614a.equals(c20558a.f70614a) && this.f70615b.equals(c20558a.f70615b) && this.f70617d.equals(c20558a.f70617d) && this.f70618e.equals(c20558a.f70618e) && this.f70619f.equals(c20558a.f70619f) && this.f70620g.equals(c20558a.f70620g) && C23051j.m67553h(this.f70621h, c20558a.f70621h) && C23051j.m67553h(this.f70622i, c20558a.f70622i) && C23051j.m67553h(this.f70623j, c20558a.f70623j) && C23051j.m67553h(this.f70624k, c20558a.f70624k)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public List<EnumC20577t> m60049f() {
        return this.f70618e;
    }

    /* renamed from: g */
    public Proxy m60050g() {
        return this.f70621h;
    }

    /* renamed from: h */
    public ProxySelector m60051h() {
        return this.f70620g;
    }

    public int hashCode() {
        int iHashCode = (((((((((((527 + this.f70614a.hashCode()) * 31) + this.f70615b.hashCode()) * 31) + this.f70617d.hashCode()) * 31) + this.f70618e.hashCode()) * 31) + this.f70619f.hashCode()) * 31) + this.f70620g.hashCode()) * 31;
        Proxy proxy = this.f70621h;
        int iHashCode2 = (iHashCode + (proxy != null ? proxy.hashCode() : 0)) * 31;
        SSLSocketFactory sSLSocketFactory = this.f70622i;
        int iHashCode3 = (iHashCode2 + (sSLSocketFactory != null ? sSLSocketFactory.hashCode() : 0)) * 31;
        HostnameVerifier hostnameVerifier = this.f70623j;
        int iHashCode4 = (iHashCode3 + (hostnameVerifier != null ? hostnameVerifier.hashCode() : 0)) * 31;
        C20563f c20563f = this.f70624k;
        return iHashCode4 + (c20563f != null ? c20563f.hashCode() : 0);
    }

    /* renamed from: i */
    public SocketFactory m60052i() {
        return this.f70616c;
    }

    /* renamed from: j */
    public SSLSocketFactory m60053j() {
        return this.f70622i;
    }

    @Deprecated
    /* renamed from: k */
    public String m60054k() {
        return this.f70614a.m60206q();
    }

    @Deprecated
    /* renamed from: l */
    public int m60055l() {
        return this.f70614a.m60192A();
    }

    /* renamed from: m */
    public C20574q m60056m() {
        return this.f70614a;
    }
}
