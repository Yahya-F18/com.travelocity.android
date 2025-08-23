package com.quantummetric.instrument.internal;

import com.expedia.cars.utils.CarSearchUrlQueryParams;
import java.io.IOException;
import java.lang.reflect.Field;
import java.net.InetAddress;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;
import java.util.Hashtable;
import javax.net.ssl.HttpsURLConnection;

/* renamed from: com.quantummetric.instrument.internal.cv */
/* loaded from: classes11.dex */
final class C19982cv extends URLStreamHandler {

    /* renamed from: a */
    private URLStreamHandler f67240a;

    public C19982cv() {
    }

    /* renamed from: a */
    public static void m56727a() throws NoSuchFieldException, SecurityException {
        try {
            C19982cv c19982cv = new C19982cv((URLStreamHandler) Class.forName("com.android.okhttp.HttpsHandler").newInstance());
            Field declaredField = URL.class.getDeclaredField("handlers");
            declaredField.setAccessible(true);
            Hashtable hashtable = (Hashtable) declaredField.get(null);
            if (hashtable != null) {
                hashtable.put(CarSearchUrlQueryParams.SCHEME_HTTPS, c19982cv);
            }
        } catch (Exception unused) {
        }
    }

    @Override // java.net.URLStreamHandler
    public final boolean equals(URL url, URL url2) {
        return ((Boolean) C19905aa.m56165a("equals", URLStreamHandler.class, this.f67240a, url, url2)).booleanValue();
    }

    @Override // java.net.URLStreamHandler
    public final int getDefaultPort() {
        return ((Integer) C19905aa.m56165a("getDefaultPort", URLStreamHandler.class, this.f67240a, new Object[0])).intValue();
    }

    @Override // java.net.URLStreamHandler
    public final synchronized InetAddress getHostAddress(URL url) {
        return (InetAddress) C19905aa.m56165a("getHostAddress", URLStreamHandler.class, this.f67240a, url);
    }

    @Override // java.net.URLStreamHandler
    public final int hashCode(URL url) {
        return ((Integer) C19905aa.m56165a("hashCode", URLStreamHandler.class, this.f67240a, url)).intValue();
    }

    @Override // java.net.URLStreamHandler
    public final boolean hostsEqual(URL url, URL url2) {
        return ((Boolean) C19905aa.m56165a("hostEquals", URLStreamHandler.class, this.f67240a, url, url2)).booleanValue();
    }

    @Override // java.net.URLStreamHandler
    public final URLConnection openConnection(URL url) throws IOException {
        return new C19983cw((HttpsURLConnection) C19905aa.m56165a("openConnection", URLStreamHandler.class, this.f67240a, url));
    }

    @Override // java.net.URLStreamHandler
    public final boolean sameFile(URL url, URL url2) {
        return ((Boolean) C19905aa.m56165a("sameFile", URLStreamHandler.class, this.f67240a, url, url2)).booleanValue();
    }

    @Override // java.net.URLStreamHandler
    public final String toExternalForm(URL url) {
        return (String) C19905aa.m56165a("toExternalForm", URLStreamHandler.class, this.f67240a, url);
    }

    private C19982cv(URLStreamHandler uRLStreamHandler) {
        this.f67240a = uRLStreamHandler;
    }

    @Override // java.net.URLStreamHandler
    public final URLConnection openConnection(URL url, Proxy proxy) throws IOException {
        return (URLConnection) C19905aa.m56165a("openConnection", URLStreamHandler.class, this.f67240a, url, proxy);
    }
}
