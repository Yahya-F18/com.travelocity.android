package fr3;

import cr3.C20558a;
import cr3.C20574q;
import cr3.C20582y;
import dr3.C23050i;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;

/* compiled from: RouteSelector.java */
/* renamed from: fr3.o */
/* loaded from: classes11.dex */
public final class C27936o {

    /* renamed from: a */
    public final C20558a f103459a;

    /* renamed from: b */
    public final C23050i f103460b;

    /* renamed from: c */
    public Proxy f103461c;

    /* renamed from: d */
    public InetSocketAddress f103462d;

    /* renamed from: e */
    public List<Proxy> f103463e;

    /* renamed from: f */
    public int f103464f;

    /* renamed from: g */
    public List<InetSocketAddress> f103465g;

    /* renamed from: h */
    public int f103466h;

    /* renamed from: i */
    public final List<C20582y> f103467i;

    public C27936o(C20558a c20558a, C23050i c23050i) {
        List list = Collections.EMPTY_LIST;
        this.f103463e = list;
        this.f103465g = list;
        this.f103467i = new ArrayList();
        this.f103459a = c20558a;
        this.f103460b = c23050i;
        m83234l(c20558a.m60056m(), c20558a.m60050g());
    }

    /* renamed from: b */
    public static String m83223b(InetSocketAddress inetSocketAddress) {
        InetAddress address = inetSocketAddress.getAddress();
        return address == null ? inetSocketAddress.getHostName() : address.getHostAddress();
    }

    /* renamed from: a */
    public void m83224a(C20582y c20582y, IOException iOException) {
        if (c20582y.m60357b().type() != Proxy.Type.DIRECT && this.f103459a.m60051h() != null) {
            this.f103459a.m60051h().connectFailed(this.f103459a.m60056m().m60198H(), c20582y.m60357b().address(), iOException);
        }
        this.f103460b.m67544b(c20582y);
    }

    /* renamed from: c */
    public boolean m83225c() {
        return m83226d() || m83228f() || m83227e();
    }

    /* renamed from: d */
    public final boolean m83226d() {
        return this.f103466h < this.f103465g.size();
    }

    /* renamed from: e */
    public final boolean m83227e() {
        return !this.f103467i.isEmpty();
    }

    /* renamed from: f */
    public final boolean m83228f() {
        return this.f103464f < this.f103463e.size();
    }

    /* renamed from: g */
    public C20582y m83229g() throws IOException {
        if (!m83226d()) {
            if (!m83228f()) {
                if (m83227e()) {
                    return m83231i();
                }
                throw new NoSuchElementException();
            }
            this.f103461c = m83232j();
        }
        InetSocketAddress inetSocketAddressM83230h = m83230h();
        this.f103462d = inetSocketAddressM83230h;
        C20582y c20582y = new C20582y(this.f103459a, this.f103461c, inetSocketAddressM83230h);
        if (!this.f103460b.m67545c(c20582y)) {
            return c20582y;
        }
        this.f103467i.add(c20582y);
        return m83229g();
    }

    /* renamed from: h */
    public final InetSocketAddress m83230h() throws IOException {
        if (m83226d()) {
            List<InetSocketAddress> list = this.f103465g;
            int i14 = this.f103466h;
            this.f103466h = i14 + 1;
            return list.get(i14);
        }
        throw new SocketException("No route to " + this.f103459a.m60054k() + "; exhausted inet socket addresses: " + this.f103465g);
    }

    /* renamed from: i */
    public final C20582y m83231i() {
        return this.f103467i.remove(0);
    }

    /* renamed from: j */
    public final Proxy m83232j() throws IOException {
        if (m83228f()) {
            List<Proxy> list = this.f103463e;
            int i14 = this.f103464f;
            this.f103464f = i14 + 1;
            Proxy proxy = list.get(i14);
            m83233k(proxy);
            return proxy;
        }
        throw new SocketException("No route to " + this.f103459a.m60054k() + "; exhausted proxy configurations: " + this.f103463e);
    }

    /* renamed from: k */
    public final void m83233k(Proxy proxy) throws IOException {
        String strM60054k;
        int iM60055l;
        this.f103465g = new ArrayList();
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            strM60054k = this.f103459a.m60054k();
            iM60055l = this.f103459a.m60055l();
        } else {
            SocketAddress socketAddressAddress = proxy.address();
            if (!(socketAddressAddress instanceof InetSocketAddress)) {
                throw new IllegalArgumentException("Proxy.address() is not an InetSocketAddress: " + socketAddressAddress.getClass());
            }
            InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
            strM60054k = m83223b(inetSocketAddress);
            iM60055l = inetSocketAddress.getPort();
        }
        if (iM60055l < 1 || iM60055l > 65535) {
            throw new SocketException("No route to " + strM60054k + ":" + iM60055l + "; port is out of range");
        }
        if (proxy.type() == Proxy.Type.SOCKS) {
            this.f103465g.add(InetSocketAddress.createUnresolved(strM60054k, iM60055l));
        } else {
            List<InetAddress> listLookup = this.f103459a.m60047d().lookup(strM60054k);
            int size = listLookup.size();
            for (int i14 = 0; i14 < size; i14++) {
                this.f103465g.add(new InetSocketAddress(listLookup.get(i14), iM60055l));
            }
        }
        this.f103466h = 0;
    }

    /* renamed from: l */
    public final void m83234l(C20574q c20574q, Proxy proxy) {
        if (proxy != null) {
            this.f103463e = Collections.singletonList(proxy);
        } else {
            this.f103463e = new ArrayList();
            List<Proxy> listSelect = this.f103459a.m60051h().select(c20574q.m60198H());
            if (listSelect != null) {
                this.f103463e.addAll(listSelect);
            }
            List<Proxy> list = this.f103463e;
            Proxy proxy2 = Proxy.NO_PROXY;
            list.removeAll(Collections.singleton(proxy2));
            this.f103463e.add(proxy2);
        }
        this.f103464f = 0;
    }
}
