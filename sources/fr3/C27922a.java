package fr3;

import cr3.C20564g;
import cr3.C20569l;
import cr3.C20574q;
import cr3.C20578u;
import cr3.C20580w;
import cr3.InterfaceC20559b;
import io.ably.lib.http.HttpConstants;
import java.io.IOException;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.util.List;

/* compiled from: AuthenticatorAdapter.java */
/* renamed from: fr3.a */
/* loaded from: classes11.dex */
public final class C27922a implements InterfaceC20559b {

    /* renamed from: a */
    public static final InterfaceC20559b f103362a = new C27922a();

    @Override // cr3.InterfaceC20559b
    /* renamed from: a */
    public C20578u mo60057a(Proxy proxy, C20580w c20580w) throws IOException {
        PasswordAuthentication passwordAuthenticationRequestPasswordAuthentication;
        List<C20564g> listM60319n = c20580w.m60319n();
        C20578u c20578uM60329x = c20580w.m60329x();
        C20574q c20574qM60286k = c20578uM60329x.m60286k();
        int size = listM60319n.size();
        for (int i14 = 0; i14 < size; i14++) {
            C20564g c20564g = listM60319n.get(i14);
            if ("Basic".equalsIgnoreCase(c20564g.m60121b()) && (passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(c20574qM60286k.m60206q(), m83123c(proxy, c20574qM60286k), c20574qM60286k.m60192A(), c20574qM60286k.m60197G(), c20564g.m60120a(), c20564g.m60121b(), c20574qM60286k.m60199I(), Authenticator.RequestorType.SERVER)) != null) {
                return c20578uM60329x.m60289n().m60300i(HttpConstants.Headers.AUTHORIZATION, C20569l.m60151a(passwordAuthenticationRequestPasswordAuthentication.getUserName(), new String(passwordAuthenticationRequestPasswordAuthentication.getPassword()))).m60298g();
            }
        }
        return null;
    }

    @Override // cr3.InterfaceC20559b
    /* renamed from: b */
    public C20578u mo60058b(Proxy proxy, C20580w c20580w) throws IOException {
        List<C20564g> listM60319n = c20580w.m60319n();
        C20578u c20578uM60329x = c20580w.m60329x();
        C20574q c20574qM60286k = c20578uM60329x.m60286k();
        int size = listM60319n.size();
        for (int i14 = 0; i14 < size; i14++) {
            C20564g c20564g = listM60319n.get(i14);
            if ("Basic".equalsIgnoreCase(c20564g.m60121b())) {
                InetSocketAddress inetSocketAddress = (InetSocketAddress) proxy.address();
                PasswordAuthentication passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(inetSocketAddress.getHostName(), m83123c(proxy, c20574qM60286k), inetSocketAddress.getPort(), c20574qM60286k.m60197G(), c20564g.m60120a(), c20564g.m60121b(), c20574qM60286k.m60199I(), Authenticator.RequestorType.PROXY);
                if (passwordAuthenticationRequestPasswordAuthentication != null) {
                    return c20578uM60329x.m60289n().m60300i(HttpConstants.Headers.PROXY_AUTHORIZATION, C20569l.m60151a(passwordAuthenticationRequestPasswordAuthentication.getUserName(), new String(passwordAuthenticationRequestPasswordAuthentication.getPassword()))).m60298g();
                }
            }
        }
        return null;
    }

    /* renamed from: c */
    public final InetAddress m83123c(Proxy proxy, C20574q c20574q) throws IOException {
        return (proxy == null || proxy.type() == Proxy.Type.DIRECT) ? InetAddress.getByName(c20574q.m60206q()) : ((InetSocketAddress) proxy.address()).getAddress();
    }
}
