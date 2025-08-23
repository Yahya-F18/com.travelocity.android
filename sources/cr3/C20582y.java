package cr3;

import java.net.InetSocketAddress;
import java.net.Proxy;

/* compiled from: Route.java */
/* renamed from: cr3.y */
/* loaded from: classes11.dex */
public final class C20582y {

    /* renamed from: a */
    public final C20558a f70907a;

    /* renamed from: b */
    public final Proxy f70908b;

    /* renamed from: c */
    public final InetSocketAddress f70909c;

    public C20582y(C20558a c20558a, Proxy proxy, InetSocketAddress inetSocketAddress) {
        if (c20558a == null) {
            throw new NullPointerException("address == null");
        }
        if (proxy == null) {
            throw new NullPointerException("proxy == null");
        }
        if (inetSocketAddress == null) {
            throw new NullPointerException("inetSocketAddress == null");
        }
        this.f70907a = c20558a;
        this.f70908b = proxy;
        this.f70909c = inetSocketAddress;
    }

    /* renamed from: a */
    public C20558a m60356a() {
        return this.f70907a;
    }

    /* renamed from: b */
    public Proxy m60357b() {
        return this.f70908b;
    }

    /* renamed from: c */
    public InetSocketAddress m60358c() {
        return this.f70909c;
    }

    /* renamed from: d */
    public boolean m60359d() {
        return this.f70907a.f70622i != null && this.f70908b.type() == Proxy.Type.HTTP;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C20582y) {
            C20582y c20582y = (C20582y) obj;
            if (this.f70907a.equals(c20582y.f70907a) && this.f70908b.equals(c20582y.f70908b) && this.f70909c.equals(c20582y.f70909c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((527 + this.f70907a.hashCode()) * 31) + this.f70908b.hashCode()) * 31) + this.f70909c.hashCode();
    }
}
