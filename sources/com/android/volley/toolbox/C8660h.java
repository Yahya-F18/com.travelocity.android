package com.android.volley.toolbox;

import com.android.volley.AuthFailureError;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import io.ably.lib.http.HttpConstants;
import java.io.DataOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;
import p376ka.AbstractC38988i;
import p376ka.C38984e;

/* compiled from: HurlStack.java */
/* renamed from: com.android.volley.toolbox.h */
/* loaded from: classes12.dex */
public class C8660h extends AbstractC8653a {

    /* renamed from: a */
    public final SSLSocketFactory f43793a;

    /* compiled from: HurlStack.java */
    /* renamed from: com.android.volley.toolbox.h$a */
    public static class a extends FilterInputStream {

        /* renamed from: d */
        public final HttpURLConnection f43794d;

        public a(HttpURLConnection httpURLConnection) {
            super(C8660h.m34980j(httpURLConnection));
            this.f43794d = httpURLConnection;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            super.close();
            this.f43794d.disconnect();
        }
    }

    /* compiled from: HurlStack.java */
    /* renamed from: com.android.volley.toolbox.h$b */
    public interface b {
    }

    public C8660h() {
        this(null);
    }

    /* renamed from: e */
    public static List<C38984e> m34978e(Map<String, List<String>> map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            if (entry.getKey() != null) {
                Iterator<String> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    arrayList.add(new C38984e(entry.getKey(), it.next()));
                }
            }
        }
        return arrayList;
    }

    /* renamed from: i */
    public static boolean m34979i(int i14, int i15) {
        if (i14 != 4) {
            return ((100 <= i15 && i15 < 200) || i15 == 204 || i15 == 304) ? false : true;
        }
        return false;
    }

    /* renamed from: j */
    public static InputStream m34980j(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getInputStream();
        } catch (IOException unused) {
            return httpURLConnection.getErrorStream();
        }
    }

    @Override // com.android.volley.toolbox.AbstractC8653a
    /* renamed from: a */
    public C8658f mo34932a(AbstractC38988i<?> abstractC38988i, Map<String, String> map) throws IOException, AuthFailureError {
        String url = abstractC38988i.getUrl();
        HashMap map2 = new HashMap();
        map2.putAll(map);
        map2.putAll(abstractC38988i.getHeaders());
        HttpURLConnection httpURLConnectionM34986k = m34986k(new URL(url), abstractC38988i);
        try {
            for (String str : map2.keySet()) {
                httpURLConnectionM34986k.setRequestProperty(str, (String) map2.get(str));
            }
            m34987l(httpURLConnectionM34986k, abstractC38988i);
            int responseCode = httpURLConnectionM34986k.getResponseCode();
            if (responseCode == -1) {
                throw new IOException("Could not retrieve response code from HttpUrlConnection.");
            }
            if (m34979i(abstractC38988i.getMethod(), responseCode)) {
                return new C8658f(responseCode, m34978e(httpURLConnectionM34986k.getHeaderFields()), httpURLConnectionM34986k.getContentLength(), m34984g(abstractC38988i, httpURLConnectionM34986k));
            }
            C8658f c8658f = new C8658f(responseCode, m34978e(httpURLConnectionM34986k.getHeaderFields()));
            httpURLConnectionM34986k.disconnect();
            return c8658f;
        } catch (Throwable th4) {
            if (0 == 0) {
                httpURLConnectionM34986k.disconnect();
            }
            throw th4;
        }
    }

    /* renamed from: c */
    public final void m34981c(HttpURLConnection httpURLConnection, AbstractC38988i<?> abstractC38988i, byte[] bArr) throws IOException {
        httpURLConnection.setDoOutput(true);
        if (!httpURLConnection.getRequestProperties().containsKey(HttpConstants.Headers.CONTENT_TYPE)) {
            httpURLConnection.setRequestProperty(HttpConstants.Headers.CONTENT_TYPE, abstractC38988i.getBodyContentType());
        }
        DataOutputStream dataOutputStream = new DataOutputStream(m34985h(abstractC38988i, httpURLConnection, bArr.length));
        dataOutputStream.write(bArr);
        dataOutputStream.close();
    }

    /* renamed from: d */
    public final void m34982d(HttpURLConnection httpURLConnection, AbstractC38988i<?> abstractC38988i) throws IOException, AuthFailureError {
        byte[] body = abstractC38988i.getBody();
        if (body != null) {
            m34981c(httpURLConnection, abstractC38988i, body);
        }
    }

    /* renamed from: f */
    public HttpURLConnection m34983f(URL url) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
        httpURLConnection.setInstanceFollowRedirects(HttpURLConnection.getFollowRedirects());
        return httpURLConnection;
    }

    /* renamed from: g */
    public InputStream m34984g(AbstractC38988i<?> abstractC38988i, HttpURLConnection httpURLConnection) {
        return new a(httpURLConnection);
    }

    /* renamed from: h */
    public OutputStream m34985h(AbstractC38988i<?> abstractC38988i, HttpURLConnection httpURLConnection, int i14) throws IOException {
        return httpURLConnection.getOutputStream();
    }

    /* renamed from: k */
    public final HttpURLConnection m34986k(URL url, AbstractC38988i<?> abstractC38988i) throws IOException {
        SSLSocketFactory sSLSocketFactory;
        HttpURLConnection httpURLConnectionM34983f = m34983f(url);
        int timeoutMs = abstractC38988i.getTimeoutMs();
        httpURLConnectionM34983f.setConnectTimeout(timeoutMs);
        httpURLConnectionM34983f.setReadTimeout(timeoutMs);
        httpURLConnectionM34983f.setUseCaches(false);
        httpURLConnectionM34983f.setDoInput(true);
        if (CarSearchUrlQueryParams.SCHEME_HTTPS.equals(url.getProtocol()) && (sSLSocketFactory = this.f43793a) != null) {
            ((HttpsURLConnection) httpURLConnectionM34983f).setSSLSocketFactory(sSLSocketFactory);
        }
        return httpURLConnectionM34983f;
    }

    /* renamed from: l */
    public void m34987l(HttpURLConnection httpURLConnection, AbstractC38988i<?> abstractC38988i) throws IOException, AuthFailureError {
        switch (abstractC38988i.getMethod()) {
            case -1:
                byte[] postBody = abstractC38988i.getPostBody();
                if (postBody != null) {
                    httpURLConnection.setRequestMethod("POST");
                    m34981c(httpURLConnection, abstractC38988i, postBody);
                    return;
                }
                return;
            case 0:
                httpURLConnection.setRequestMethod("GET");
                return;
            case 1:
                httpURLConnection.setRequestMethod("POST");
                m34982d(httpURLConnection, abstractC38988i);
                return;
            case 2:
                httpURLConnection.setRequestMethod("PUT");
                m34982d(httpURLConnection, abstractC38988i);
                return;
            case 3:
                httpURLConnection.setRequestMethod(HttpConstants.Methods.DELETE);
                return;
            case 4:
                httpURLConnection.setRequestMethod("HEAD");
                return;
            case 5:
                httpURLConnection.setRequestMethod("OPTIONS");
                return;
            case 6:
                httpURLConnection.setRequestMethod("TRACE");
                return;
            case 7:
                httpURLConnection.setRequestMethod("PATCH");
                m34982d(httpURLConnection, abstractC38988i);
                return;
            default:
                throw new IllegalStateException("Unknown method type.");
        }
    }

    public C8660h(b bVar) {
        this(bVar, null);
    }

    public C8660h(b bVar, SSLSocketFactory sSLSocketFactory) {
        this.f43793a = sSLSocketFactory;
    }
}
