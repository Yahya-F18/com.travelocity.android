package km3;

import io.ably.lib.http.HttpConstants;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.Arrays;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import jm3.AbstractC37324g;

/* compiled from: NetHttpTransport.java */
/* renamed from: km3.c */
/* loaded from: classes10.dex */
public final class C40883c extends AbstractC37324g {

    /* renamed from: g */
    public static final String[] f159067g;

    /* renamed from: c */
    public final InterfaceC40881a f159068c;

    /* renamed from: d */
    public final SSLSocketFactory f159069d;

    /* renamed from: e */
    public final HostnameVerifier f159070e;

    /* renamed from: f */
    public final boolean f159071f;

    static {
        String[] strArr = {HttpConstants.Methods.DELETE, "GET", "HEAD", "OPTIONS", "POST", "PUT", "TRACE"};
        f159067g = strArr;
        Arrays.sort(strArr);
    }

    public C40883c() {
        this(null, null, null, false);
    }

    /* renamed from: b */
    public static Proxy m122634b() {
        return new Proxy(Proxy.Type.HTTP, new InetSocketAddress(System.getProperty("https.proxyHost"), Integer.parseInt(System.getProperty("https.proxyPort"))));
    }

    /* renamed from: c */
    public final InterfaceC40881a m122635c(InterfaceC40881a interfaceC40881a) {
        return interfaceC40881a == null ? System.getProperty("com.google.api.client.should_use_proxy") != null ? new C40882b(m122634b()) : new C40882b() : interfaceC40881a;
    }

    public C40883c(InterfaceC40881a interfaceC40881a, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, boolean z14) {
        this.f159068c = m122635c(interfaceC40881a);
        this.f159069d = sSLSocketFactory;
        this.f159070e = hostnameVerifier;
        this.f159071f = z14;
    }
}
