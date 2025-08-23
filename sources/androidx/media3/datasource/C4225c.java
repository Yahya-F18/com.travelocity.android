package androidx.media3.datasource;

import android.net.Uri;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import androidx.media3.datasource.C4225c;
import androidx.media3.datasource.InterfaceC4223a;
import com.expedia.bookings.androidcommon.snackbar.SnackbarViewModelKt;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import io.ably.lib.http.HttpConstants;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import mm3.InterfaceC52610r;
import nm3.AbstractC55492g0;
import nm3.AbstractC55510m0;
import nm3.C55538v1;
import p336j5.AbstractC36132a;
import p336j5.C36137f;
import p336j5.C36140i;
import p336j5.C36141j;
import p336j5.InterfaceC36146o;

/* compiled from: DefaultHttpDataSource.java */
/* renamed from: androidx.media3.datasource.c */
/* loaded from: classes.dex */
public class C4225c extends AbstractC36132a implements InterfaceC4223a {

    /* renamed from: e */
    public final boolean f23141e;

    /* renamed from: f */
    public final int f23142f;

    /* renamed from: g */
    public final int f23143g;

    /* renamed from: h */
    public final String f23144h;

    /* renamed from: i */
    public final C36140i f23145i;

    /* renamed from: j */
    public final C36140i f23146j;

    /* renamed from: k */
    public final boolean f23147k;

    /* renamed from: l */
    public InterfaceC52610r<String> f23148l;

    /* renamed from: m */
    public C36137f f23149m;

    /* renamed from: n */
    public HttpURLConnection f23150n;

    /* renamed from: o */
    public InputStream f23151o;

    /* renamed from: p */
    public boolean f23152p;

    /* renamed from: q */
    public int f23153q;

    /* renamed from: r */
    public long f23154r;

    /* renamed from: s */
    public long f23155s;

    /* compiled from: DefaultHttpDataSource.java */
    /* renamed from: androidx.media3.datasource.c$b */
    public static final class b implements InterfaceC4223a.a {

        /* renamed from: b */
        public InterfaceC36146o f23157b;

        /* renamed from: c */
        public InterfaceC52610r<String> f23158c;

        /* renamed from: d */
        public String f23159d;

        /* renamed from: g */
        public boolean f23162g;

        /* renamed from: h */
        public boolean f23163h;

        /* renamed from: a */
        public final C36140i f23156a = new C36140i();

        /* renamed from: e */
        public int f23160e = SnackbarViewModelKt.EGDS_TOAST_DURATION_LONG;

        /* renamed from: f */
        public int f23161f = SnackbarViewModelKt.EGDS_TOAST_DURATION_LONG;

        @Override // androidx.media3.datasource.InterfaceC4223a.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public C4225c mo19446a() {
            C4225c c4225c = new C4225c(this.f23159d, this.f23160e, this.f23161f, this.f23162g, this.f23156a, this.f23158c, this.f23163h);
            InterfaceC36146o interfaceC36146o = this.f23157b;
            if (interfaceC36146o != null) {
                c4225c.mo19452d(interfaceC36146o);
            }
            return c4225c;
        }

        /* renamed from: c */
        public b m19473c(boolean z14) {
            this.f23162g = z14;
            return this;
        }

        /* renamed from: d */
        public b m19474d(String str) {
            this.f23159d = str;
            return this;
        }
    }

    /* compiled from: DefaultHttpDataSource.java */
    /* renamed from: androidx.media3.datasource.c$c */
    public static class c extends AbstractC55492g0<String, List<String>> {

        /* renamed from: d */
        public final Map<String, List<String>> f23164d;

        public c(Map<String, List<String>> map) {
            this.f23164d = map;
        }

        /* renamed from: f */
        public static /* synthetic */ boolean m19475f(Map.Entry entry) {
            return entry.getKey() != null;
        }

        /* renamed from: g */
        public static /* synthetic */ boolean m19476g(String str) {
            return str != null;
        }

        @Override // nm3.AbstractC55495h0
        /* renamed from: b */
        public Map<String, List<String>> mo19478b() {
            return this.f23164d;
        }

        @Override // nm3.AbstractC55492g0, java.util.Map
        public boolean containsKey(Object obj) {
            return obj != null && super.containsKey(obj);
        }

        @Override // nm3.AbstractC55492g0, java.util.Map
        public boolean containsValue(Object obj) {
            return super.m172840c(obj);
        }

        @Override // nm3.AbstractC55492g0, java.util.Map
        public Set<Map.Entry<String, List<String>>> entrySet() {
            return C55538v1.m173085b(super.entrySet(), new InterfaceC52610r() { // from class: j5.g
                @Override // mm3.InterfaceC52610r
                public final boolean apply(Object obj) {
                    return C4225c.c.m19475f((Map.Entry) obj);
                }
            });
        }

        @Override // nm3.AbstractC55492g0, java.util.Map
        public boolean equals(Object obj) {
            return obj != null && super.m172841d(obj);
        }

        @Override // nm3.AbstractC55492g0, java.util.Map
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public List<String> get(Object obj) {
            if (obj == null) {
                return null;
            }
            return (List) super.get(obj);
        }

        @Override // nm3.AbstractC55492g0, java.util.Map
        public int hashCode() {
            return super.m172842e();
        }

        @Override // nm3.AbstractC55492g0, java.util.Map
        public boolean isEmpty() {
            return super.isEmpty() || (super.size() == 1 && super.containsKey(null));
        }

        @Override // nm3.AbstractC55492g0, java.util.Map
        public Set<String> keySet() {
            return C55538v1.m173085b(super.keySet(), new InterfaceC52610r() { // from class: j5.h
                @Override // mm3.InterfaceC52610r
                public final boolean apply(Object obj) {
                    return C4225c.c.m19476g((String) obj);
                }
            });
        }

        @Override // nm3.AbstractC55492g0, java.util.Map
        public int size() {
            return super.size() - (super.containsKey(null) ? 1 : 0);
        }
    }

    /* renamed from: u */
    public static boolean m19463u(HttpURLConnection httpURLConnection) {
        return "gzip".equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
    }

    /* renamed from: x */
    public static void m19464x(HttpURLConnection httpURLConnection, long j14) throws IllegalAccessException, NoSuchMethodException, IOException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int i14;
        if (httpURLConnection == null || (i14 = C4197k0.f23020a) < 19 || i14 > 20) {
            return;
        }
        try {
            InputStream inputStream = httpURLConnection.getInputStream();
            if (j14 == -1) {
                if (inputStream.read() == -1) {
                    return;
                }
            } else if (j14 <= 2048) {
                return;
            }
            String name = inputStream.getClass().getName();
            if ("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(name) || "com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(name)) {
                Method declaredMethod = ((Class) C4176a.m19074e(inputStream.getClass().getSuperclass())).getDeclaredMethod("unexpectedEndOfInput", null);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(inputStream, null);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: A */
    public final void m19465A(long j14, C36137f c36137f) throws IOException {
        if (j14 == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j14 > 0) {
            int i14 = ((InputStream) C4197k0.m19260i(this.f23151o)).read(bArr, 0, (int) Math.min(j14, 4096));
            if (Thread.currentThread().isInterrupted()) {
                throw new HttpDataSource$HttpDataSourceException(new InterruptedIOException(), c36137f, 2000, 1);
            }
            if (i14 == -1) {
                throw new HttpDataSource$HttpDataSourceException(c36137f, 2008, 1);
            }
            j14 -= i14;
            m108178o(i14);
        }
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: a */
    public long mo19440a(final C36137f c36137f) throws IOException, NumberFormatException {
        byte[] bArrM19286q1;
        this.f23149m = c36137f;
        long j14 = 0;
        this.f23155s = 0L;
        this.f23154r = 0L;
        m108180q(c36137f);
        try {
            HttpURLConnection httpURLConnectionM19468v = m19468v(c36137f);
            this.f23150n = httpURLConnectionM19468v;
            this.f23153q = httpURLConnectionM19468v.getResponseCode();
            String responseMessage = httpURLConnectionM19468v.getResponseMessage();
            int i14 = this.f23153q;
            if (i14 < 200 || i14 > 299) {
                Map<String, List<String>> headerFields = httpURLConnectionM19468v.getHeaderFields();
                if (this.f23153q == 416) {
                    if (c36137f.f138669g == C36141j.m108205c(httpURLConnectionM19468v.getHeaderField("Content-Range"))) {
                        this.f23152p = true;
                        m108181r(c36137f);
                        long j15 = c36137f.f138670h;
                        if (j15 != -1) {
                            return j15;
                        }
                        return 0L;
                    }
                }
                InputStream errorStream = httpURLConnectionM19468v.getErrorStream();
                try {
                    bArrM19286q1 = errorStream != null ? C4197k0.m19286q1(errorStream) : C4197k0.f23025f;
                } catch (IOException unused) {
                    bArrM19286q1 = C4197k0.f23025f;
                }
                byte[] bArr = bArrM19286q1;
                m19466s();
                throw new HttpDataSource$InvalidResponseCodeException(this.f23153q, responseMessage, this.f23153q == 416 ? new DataSourceException(2008) : null, headerFields, c36137f, bArr);
            }
            final String contentType = httpURLConnectionM19468v.getContentType();
            InterfaceC52610r<String> interfaceC52610r = this.f23148l;
            if (interfaceC52610r != null && !interfaceC52610r.apply(contentType)) {
                m19466s();
                throw new HttpDataSource$HttpDataSourceException(contentType, c36137f) { // from class: androidx.media3.datasource.HttpDataSource$InvalidContentTypeException

                    /* renamed from: g */
                    public final String f23107g;

                    {
                        super("Invalid content type: " + contentType, c36137f, 2003, 1);
                        this.f23107g = contentType;
                    }
                };
            }
            if (this.f23153q == 200) {
                long j16 = c36137f.f138669g;
                if (j16 != 0) {
                    j14 = j16;
                }
            }
            boolean zM19463u = m19463u(httpURLConnectionM19468v);
            if (zM19463u) {
                this.f23154r = c36137f.f138670h;
            } else {
                long j17 = c36137f.f138670h;
                if (j17 != -1) {
                    this.f23154r = j17;
                } else {
                    long jM108204b = C36141j.m108204b(httpURLConnectionM19468v.getHeaderField(HttpConstants.Headers.CONTENT_LENGTH), httpURLConnectionM19468v.getHeaderField("Content-Range"));
                    this.f23154r = jM108204b != -1 ? jM108204b - j14 : -1L;
                }
            }
            try {
                this.f23151o = httpURLConnectionM19468v.getInputStream();
                if (zM19463u) {
                    this.f23151o = new GZIPInputStream(this.f23151o);
                }
                this.f23152p = true;
                m108181r(c36137f);
                try {
                    m19465A(j14, c36137f);
                    return this.f23154r;
                } catch (IOException e14) {
                    m19466s();
                    if (e14 instanceof HttpDataSource$HttpDataSourceException) {
                        throw ((HttpDataSource$HttpDataSourceException) e14);
                    }
                    throw new HttpDataSource$HttpDataSourceException(e14, c36137f, 2000, 1);
                }
            } catch (IOException e15) {
                m19466s();
                throw new HttpDataSource$HttpDataSourceException(e15, c36137f, 2000, 1);
            }
        } catch (IOException e16) {
            m19466s();
            throw HttpDataSource$HttpDataSourceException.m19449c(e16, c36137f, 1);
        }
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: c */
    public Map<String, List<String>> mo19451c() {
        HttpURLConnection httpURLConnection = this.f23150n;
        return httpURLConnection == null ? AbstractC55510m0.m172918o() : new c(httpURLConnection.getHeaderFields());
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    public void close() throws HttpDataSource$HttpDataSourceException {
        try {
            InputStream inputStream = this.f23151o;
            if (inputStream != null) {
                long j14 = this.f23154r;
                long j15 = -1;
                if (j14 != -1) {
                    j15 = j14 - this.f23155s;
                }
                m19464x(this.f23150n, j15);
                try {
                    inputStream.close();
                } catch (IOException e14) {
                    throw new HttpDataSource$HttpDataSourceException(e14, (C36137f) C4197k0.m19260i(this.f23149m), 2000, 3);
                }
            }
        } finally {
            this.f23151o = null;
            m19466s();
            if (this.f23152p) {
                this.f23152p = false;
                m108179p();
            }
        }
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: g */
    public Uri mo19441g() {
        HttpURLConnection httpURLConnection = this.f23150n;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // p200e5.InterfaceC24014k
    public int read(byte[] bArr, int i14, int i15) throws HttpDataSource$HttpDataSourceException {
        try {
            return m19471z(bArr, i14, i15);
        } catch (IOException e14) {
            throw HttpDataSource$HttpDataSourceException.m19449c(e14, (C36137f) C4197k0.m19260i(this.f23149m), 2);
        }
    }

    /* renamed from: s */
    public final void m19466s() {
        HttpURLConnection httpURLConnection = this.f23150n;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e14) {
                C4203p.m19338d("DefaultHttpDataSource", "Unexpected error while disconnecting", e14);
            }
            this.f23150n = null;
        }
    }

    /* renamed from: t */
    public final URL m19467t(URL url, String str, C36137f c36137f) throws HttpDataSource$HttpDataSourceException {
        if (str == null) {
            throw new HttpDataSource$HttpDataSourceException("Null location redirect", c36137f, 2001, 1);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!CarSearchUrlQueryParams.SCHEME_HTTPS.equals(protocol) && !"http".equals(protocol)) {
                throw new HttpDataSource$HttpDataSourceException("Unsupported protocol redirect: " + protocol, c36137f, 2001, 1);
            }
            if (this.f23141e || protocol.equals(url.getProtocol())) {
                return url2;
            }
            throw new HttpDataSource$HttpDataSourceException("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + ")", c36137f, 2001, 1);
        } catch (MalformedURLException e14) {
            throw new HttpDataSource$HttpDataSourceException(e14, c36137f, 2001, 1);
        }
    }

    /* renamed from: v */
    public final HttpURLConnection m19468v(C36137f c36137f) throws IOException {
        HttpURLConnection httpURLConnectionM19469w;
        URL url = new URL(c36137f.f138663a.toString());
        int i14 = c36137f.f138665c;
        byte[] bArr = c36137f.f138666d;
        long j14 = c36137f.f138669g;
        long j15 = c36137f.f138670h;
        int i15 = 1;
        boolean zM108188d = c36137f.m108188d(1);
        if (!this.f23141e && !this.f23147k) {
            return m19469w(url, i14, bArr, j14, j15, zM108188d, true, c36137f.f138667e);
        }
        int i16 = 0;
        while (true) {
            int i17 = i16 + 1;
            if (i16 > 20) {
                throw new HttpDataSource$HttpDataSourceException(new NoRouteToHostException("Too many redirects: " + i17), c36137f, 2001, 1);
            }
            httpURLConnectionM19469w = m19469w(url, i14, bArr, j14, j15, zM108188d, false, c36137f.f138667e);
            int responseCode = httpURLConnectionM19469w.getResponseCode();
            String headerField = httpURLConnectionM19469w.getHeaderField("Location");
            if ((i14 == i15 || i14 == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                httpURLConnectionM19469w.disconnect();
                url = m19467t(url, headerField, c36137f);
            } else {
                if (i14 != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    break;
                }
                httpURLConnectionM19469w.disconnect();
                if (!this.f23147k || responseCode != 302) {
                    bArr = null;
                    i14 = 1;
                }
                url = m19467t(url, headerField, c36137f);
            }
            i16 = i17;
            i15 = 1;
        }
        return httpURLConnectionM19469w;
    }

    /* renamed from: w */
    public final HttpURLConnection m19469w(URL url, int i14, byte[] bArr, long j14, long j15, boolean z14, boolean z15, Map<String, String> map) throws IOException {
        HttpURLConnection httpURLConnectionM19470y = m19470y(url);
        httpURLConnectionM19470y.setConnectTimeout(this.f23142f);
        httpURLConnectionM19470y.setReadTimeout(this.f23143g);
        HashMap map2 = new HashMap();
        C36140i c36140i = this.f23145i;
        if (c36140i != null) {
            map2.putAll(c36140i.m108202a());
        }
        map2.putAll(this.f23146j.m108202a());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnectionM19470y.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String strM108203a = C36141j.m108203a(j14, j15);
        if (strM108203a != null) {
            httpURLConnectionM19470y.setRequestProperty("Range", strM108203a);
        }
        String str = this.f23144h;
        if (str != null) {
            httpURLConnectionM19470y.setRequestProperty("User-Agent", str);
        }
        httpURLConnectionM19470y.setRequestProperty("Accept-Encoding", z14 ? "gzip" : "identity");
        httpURLConnectionM19470y.setInstanceFollowRedirects(z15);
        httpURLConnectionM19470y.setDoOutput(bArr != null);
        httpURLConnectionM19470y.setRequestMethod(C36137f.m108185c(i14));
        if (bArr == null) {
            httpURLConnectionM19470y.connect();
            return httpURLConnectionM19470y;
        }
        httpURLConnectionM19470y.setFixedLengthStreamingMode(bArr.length);
        httpURLConnectionM19470y.connect();
        OutputStream outputStream = httpURLConnectionM19470y.getOutputStream();
        outputStream.write(bArr);
        outputStream.close();
        return httpURLConnectionM19470y;
    }

    /* renamed from: y */
    public HttpURLConnection m19470y(URL url) throws IOException {
        return (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
    }

    /* renamed from: z */
    public final int m19471z(byte[] bArr, int i14, int i15) throws IOException {
        if (i15 == 0) {
            return 0;
        }
        long j14 = this.f23154r;
        if (j14 != -1) {
            long j15 = j14 - this.f23155s;
            if (j15 == 0) {
                return -1;
            }
            i15 = (int) Math.min(i15, j15);
        }
        int i16 = ((InputStream) C4197k0.m19260i(this.f23151o)).read(bArr, i14, i15);
        if (i16 == -1) {
            return -1;
        }
        this.f23155s += i16;
        m108178o(i16);
        return i16;
    }

    public C4225c(String str, int i14, int i15, boolean z14, C36140i c36140i, InterfaceC52610r<String> interfaceC52610r, boolean z15) {
        super(true);
        this.f23144h = str;
        this.f23142f = i14;
        this.f23143g = i15;
        this.f23141e = z14;
        this.f23145i = c36140i;
        this.f23148l = interfaceC52610r;
        this.f23146j = new C36140i();
        this.f23147k = z15;
    }
}
