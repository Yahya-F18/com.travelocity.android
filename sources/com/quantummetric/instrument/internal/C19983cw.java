package com.quantummetric.instrument.internal;

import androidx.annotation.NonNull;
import com.qualtrics.digital.RequestInterceptor;
import com.quantummetric.instrument.internal.C20008dt;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FilterInputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ProtocolException;
import java.net.URL;
import java.security.Permission;
import java.security.Principal;
import java.security.cert.Certificate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import okhttp3.internal.p482ws.RealWebSocket;

/* renamed from: com.quantummetric.instrument.internal.cw */
/* loaded from: classes11.dex */
final class C19983cw extends HttpsURLConnection {

    /* renamed from: a */
    private long f67241a;

    /* renamed from: b */
    private long f67242b;

    /* renamed from: c */
    private boolean f67243c;

    /* renamed from: d */
    private HttpsURLConnection f67244d;

    /* renamed from: e */
    private boolean f67245e;

    /* renamed from: f */
    private String f67246f;

    /* renamed from: g */
    private StringBuilder f67247g;

    /* renamed from: h */
    private HashMap<String, String> f67248h;

    /* renamed from: com.quantummetric.instrument.internal.cw$a */
    public class a extends FilterInputStream {

        /* renamed from: a */
        private ByteArrayOutputStream f67249a;

        /* renamed from: b */
        private boolean f67250b;

        /* renamed from: c */
        private boolean f67251c;

        /* renamed from: d */
        private boolean f67252d;

        /* renamed from: e */
        private byte[] f67253e;

        public a(InputStream inputStream) {
            super(inputStream);
            this.f67252d = false;
            this.f67253e = new byte[2];
            if (C20008dt.m57088b(C19983cw.this.getHeaderFields().get(RequestInterceptor.CONTENT_TYPE))) {
                this.f67252d = true;
            }
            if (!C19983cw.this.f67245e || this.f67252d) {
                return;
            }
            this.f67249a = new ByteArrayOutputStream();
            String headerField = C19983cw.this.getHeaderField("Content-Encoding");
            if (C20020ed.m57232b(headerField) || !headerField.equals("gzip")) {
                return;
            }
            this.f67250b = true;
        }

        /* renamed from: a */
        private static String m56734a(byte[] bArr) throws IOException {
            StringBuilder sb4 = new StringBuilder();
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream, 32);
                byte[] bArr2 = new byte[32];
                while (true) {
                    int i14 = gZIPInputStream.read(bArr2);
                    if (i14 == -1) {
                        break;
                    }
                    sb4.append(new String(bArr2, 0, i14));
                }
                gZIPInputStream.close();
                byteArrayInputStream.close();
            } catch (Exception unused) {
            }
            return sb4.toString();
        }

        /* renamed from: b */
        private boolean m56736b() {
            return (!C19983cw.this.f67245e || this.f67249a == null || this.f67251c || this.f67252d) ? false : true;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            C19983cw c19983cw;
            String string;
            super.close();
            if (!this.f67251c && C19983cw.this.f67245e) {
                try {
                    if (this.f67252d) {
                        c19983cw = C19983cw.this;
                        string = C20008dt.m57081a(C20008dt.b.f67685c);
                    } else if (this.f67250b) {
                        c19983cw = C19983cw.this;
                        string = m56734a(this.f67249a.toByteArray());
                    } else {
                        c19983cw = C19983cw.this;
                        string = this.f67249a.toString("UTF-8");
                    }
                    C19983cw.m56728a(c19983cw, string);
                } catch (Throwable unused) {
                }
            }
            this.f67251c = true;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public final int read() throws IOException, NumberFormatException {
            byte[] bArr;
            byte b14;
            int i14 = super.read();
            if (m56736b()) {
                this.f67249a.write(i14);
                if (!this.f67250b && ((b14 = (bArr = this.f67253e)[0]) == 0 || bArr[1] == 0)) {
                    if (b14 == 0) {
                        bArr[0] = (byte) i14;
                    } else if (bArr[1] == 0) {
                        byte b15 = (byte) i14;
                        bArr[1] = b15;
                        if (b14 == 31 && b15 == -117) {
                            this.f67250b = true;
                        }
                    }
                }
                if (this.f67249a.size() > C19983cw.this.f67241a) {
                    m56735a();
                }
            }
            return i14;
        }

        /* renamed from: a */
        private void m56735a() throws NumberFormatException, IOException {
            StringBuilder sb4;
            String str;
            if (C19983cw.this.f67243c) {
                sb4 = new StringBuilder("QM: response exceeds the ");
                sb4.append(C19983cw.this.f67241a / RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE);
                str = "kb configured limit!";
            } else {
                sb4 = new StringBuilder("QM: response exceeds the ");
                sb4.append(C19983cw.this.f67241a / RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE);
                str = "kb memory protection limit set by QM!";
            }
            sb4.append(str);
            C19983cw.m56728a(C19983cw.this, sb4.toString());
            this.f67251c = true;
            this.f67249a = null;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public final int read(@NonNull byte[] bArr) throws IOException, NumberFormatException {
            int i14 = super.read(bArr);
            if (m56736b()) {
                this.f67249a.write(bArr);
                if (this.f67249a.size() > C19983cw.this.f67241a) {
                    m56735a();
                }
            }
            return i14;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public final int read(@NonNull byte[] bArr, int i14, int i15) throws IOException, NumberFormatException {
            int i16 = super.read(bArr, i14, i15);
            if (m56736b() && bArr.length > i14 && i16 > 0) {
                this.f67249a.write(bArr, i14, i16);
                if (this.f67249a.size() > C19983cw.this.f67241a) {
                    m56735a();
                }
            }
            return i16;
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.cw$b */
    public class b extends FilterOutputStream {

        /* renamed from: a */
        private boolean f67255a;

        public b(OutputStream outputStream) {
            super(outputStream);
        }

        /* renamed from: a */
        private void m56737a() throws IOException {
            StringBuilder sb4;
            String str;
            C19983cw.this.f67247g.length();
            C19983cw.this.f67247g.setLength(0);
            if (C19983cw.this.f67243c) {
                sb4 = new StringBuilder("QM: request exceeds the ");
                sb4.append(C19983cw.this.f67241a / RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE);
                str = "kb configured limit!";
            } else {
                sb4 = new StringBuilder("QM: request exceeds the ");
                sb4.append(C19983cw.this.f67241a / RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE);
                str = "kb memory protection limit set by QM!";
            }
            sb4.append(str);
            C19983cw.this.f67247g.append(sb4.toString());
            this.f67255a = true;
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            super.close();
            this.f67255a = true;
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public final void write(int i14) throws IOException {
            if (C19983cw.this.f67245e && !this.f67255a) {
                C19983cw.this.f67247g.append((char) i14);
                if (C19983cw.this.f67247g.length() > C19983cw.this.f67242b) {
                    m56737a();
                }
            }
            ((FilterOutputStream) this).out.write(i14);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public final void write(@NonNull byte[] bArr) throws IOException {
            if (C19983cw.this.f67245e && !this.f67255a) {
                C19983cw.this.f67247g.append(new String(bArr, 0, bArr.length, "UTF-8"));
                if (C19983cw.this.f67247g.length() > C19983cw.this.f67242b) {
                    m56737a();
                }
            }
            ((FilterOutputStream) this).out.write(bArr);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public final void write(@NonNull byte[] bArr, int i14, int i15) throws IOException {
            if (C19983cw.this.f67245e && !this.f67255a) {
                C19983cw.this.f67247g.append(new String(bArr, i14, i15, "UTF-8"));
                if (C19983cw.this.f67247g.length() > C19983cw.this.f67242b) {
                    m56737a();
                }
            }
            ((FilterOutputStream) this).out.write(bArr, i14, i15);
        }
    }

    public C19983cw(HttpsURLConnection httpsURLConnection) {
        super(httpsURLConnection.getURL());
        this.f67241a = 10485760L;
        this.f67242b = 10485760 / 2;
        this.f67243c = false;
        this.f67244d = httpsURLConnection;
        this.f67246f = httpsURLConnection.getURL().toString();
        this.f67247g = new StringBuilder();
        this.f67248h = new HashMap<>();
        if (C19985cy.m56806a().m56816b() && C19985cy.m56806a().m56822h().m57102a(this.f67246f, true)) {
            this.f67245e = true;
            if (C19985cy.m56806a().m56822h().m57103b() < this.f67241a) {
                long jM57103b = C19985cy.m56806a().m56822h().m57103b();
                this.f67241a = jM57103b;
                this.f67242b = jM57103b / 2;
                this.f67243c = true;
            }
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m56728a(C19983cw c19983cw, String str) throws NumberFormatException, IOException {
        long j14;
        long j15;
        int responseCode;
        long j16;
        if (c19983cw.f67245e) {
            String headerField = c19983cw.getHeaderField("X-Android-Sent-Millis");
            String headerField2 = c19983cw.getHeaderField("X-Android-Received-Millis");
            long j17 = 0;
            try {
                j16 = Long.parseLong(headerField);
            } catch (Exception unused) {
                j14 = 0;
            }
            try {
                j17 = Long.parseLong(headerField2);
                responseCode = c19983cw.getResponseCode();
                j15 = j16;
            } catch (Exception unused2) {
                j14 = j17;
                j17 = j16;
                j15 = j17;
                responseCode = -1;
                j17 = j14;
                C20008dt.m57083a(C20008dt.m57080a(c19983cw.f67246f, ((HttpsURLConnection) c19983cw).method, j17 - j15, j15, responseCode, c19983cw.f67247g.toString(), str, null, new HashMap(c19983cw.f67248h), c19983cw.getHeaderFields()));
                c19983cw.f67247g.setLength(0);
                c19983cw.f67248h.clear();
            }
            C20008dt.m57083a(C20008dt.m57080a(c19983cw.f67246f, ((HttpsURLConnection) c19983cw).method, j17 - j15, j15, responseCode, c19983cw.f67247g.toString(), str, null, new HashMap(c19983cw.f67248h), c19983cw.getHeaderFields()));
            c19983cw.f67247g.setLength(0);
            c19983cw.f67248h.clear();
        }
    }

    @Override // java.net.URLConnection
    public final void addRequestProperty(String str, String str2) {
        if (this.f67245e) {
            this.f67248h.put(str, str2);
        }
        this.f67244d.addRequestProperty(str, str2);
    }

    @Override // java.net.URLConnection
    public final void connect() throws IOException {
        this.f67244d.connect();
    }

    @Override // java.net.HttpURLConnection
    public final void disconnect() {
        this.f67244d.disconnect();
    }

    @Override // java.net.URLConnection
    public final boolean getAllowUserInteraction() {
        return this.f67244d.getAllowUserInteraction();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public final String getCipherSuite() {
        return this.f67244d.getCipherSuite();
    }

    @Override // java.net.URLConnection
    public final int getConnectTimeout() {
        return this.f67244d.getConnectTimeout();
    }

    @Override // java.net.URLConnection
    public final Object getContent() throws IOException {
        return this.f67244d.getContent();
    }

    @Override // java.net.URLConnection
    public final String getContentEncoding() {
        return this.f67244d.getContentEncoding();
    }

    @Override // java.net.URLConnection
    public final int getContentLength() {
        return this.f67244d.getContentLength();
    }

    @Override // java.net.URLConnection
    public final long getContentLengthLong() {
        return this.f67244d.getContentLengthLong();
    }

    @Override // java.net.URLConnection
    public final String getContentType() {
        return this.f67244d.getContentType();
    }

    @Override // java.net.URLConnection
    public final long getDate() {
        return this.f67244d.getDate();
    }

    @Override // java.net.URLConnection
    public final boolean getDefaultUseCaches() {
        return this.f67244d.getDefaultUseCaches();
    }

    @Override // java.net.URLConnection
    public final boolean getDoInput() {
        return this.f67244d.getDoInput();
    }

    @Override // java.net.URLConnection
    public final boolean getDoOutput() {
        return this.f67244d.getDoOutput();
    }

    @Override // java.net.HttpURLConnection
    public final InputStream getErrorStream() {
        return this.f67244d.getErrorStream();
    }

    @Override // java.net.URLConnection
    public final long getExpiration() {
        return this.f67244d.getExpiration();
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final String getHeaderField(int i14) {
        return this.f67244d.getHeaderField(i14);
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final long getHeaderFieldDate(String str, long j14) {
        return this.f67244d.getHeaderFieldDate(str, j14);
    }

    @Override // java.net.URLConnection
    public final int getHeaderFieldInt(String str, int i14) {
        return this.f67244d.getHeaderFieldInt(str, i14);
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final String getHeaderFieldKey(int i14) {
        return this.f67244d.getHeaderFieldKey(i14);
    }

    @Override // java.net.URLConnection
    public final long getHeaderFieldLong(String str, long j14) {
        return this.f67244d.getHeaderFieldLong(str, j14);
    }

    @Override // java.net.URLConnection
    public final Map<String, List<String>> getHeaderFields() {
        return this.f67244d.getHeaderFields();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public final HostnameVerifier getHostnameVerifier() {
        return this.f67244d.getHostnameVerifier();
    }

    @Override // java.net.URLConnection
    public final long getIfModifiedSince() {
        return this.f67244d.getIfModifiedSince();
    }

    @Override // java.net.URLConnection
    public final InputStream getInputStream() throws IOException {
        return new a(this.f67244d.getInputStream());
    }

    @Override // java.net.HttpURLConnection
    public final boolean getInstanceFollowRedirects() {
        return this.f67244d.getInstanceFollowRedirects();
    }

    @Override // java.net.URLConnection
    public final long getLastModified() {
        return this.f67244d.getLastModified();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public final Certificate[] getLocalCertificates() {
        return this.f67244d.getLocalCertificates();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public final Principal getLocalPrincipal() {
        return this.f67244d.getLocalPrincipal();
    }

    @Override // java.net.URLConnection
    public final OutputStream getOutputStream() throws IOException {
        return new b(this.f67244d.getOutputStream());
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public final Principal getPeerPrincipal() throws SSLPeerUnverifiedException {
        return this.f67244d.getPeerPrincipal();
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final Permission getPermission() throws IOException {
        return this.f67244d.getPermission();
    }

    @Override // java.net.URLConnection
    public final int getReadTimeout() {
        return this.f67244d.getReadTimeout();
    }

    @Override // java.net.HttpURLConnection
    public final String getRequestMethod() {
        return this.f67244d.getRequestMethod();
    }

    @Override // java.net.URLConnection
    public final Map<String, List<String>> getRequestProperties() {
        return this.f67244d.getRequestProperties();
    }

    @Override // java.net.URLConnection
    public final String getRequestProperty(String str) {
        return this.f67244d.getRequestProperty(str);
    }

    @Override // java.net.HttpURLConnection
    public final int getResponseCode() throws IOException {
        return this.f67244d.getResponseCode();
    }

    @Override // java.net.HttpURLConnection
    public final String getResponseMessage() throws IOException {
        return this.f67244d.getResponseMessage();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public final SSLSocketFactory getSSLSocketFactory() {
        return this.f67244d.getSSLSocketFactory();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public final Certificate[] getServerCertificates() throws SSLPeerUnverifiedException {
        return this.f67244d.getServerCertificates();
    }

    @Override // java.net.URLConnection
    public final URL getURL() {
        return this.f67244d.getURL();
    }

    @Override // java.net.URLConnection
    public final boolean getUseCaches() {
        return this.f67244d.getUseCaches();
    }

    @Override // java.net.URLConnection
    public final void setAllowUserInteraction(boolean z14) {
        this.f67244d.setAllowUserInteraction(z14);
    }

    @Override // java.net.HttpURLConnection
    public final void setChunkedStreamingMode(int i14) {
        this.f67244d.setChunkedStreamingMode(i14);
    }

    @Override // java.net.URLConnection
    public final void setConnectTimeout(int i14) {
        this.f67244d.setConnectTimeout(i14);
    }

    @Override // java.net.URLConnection
    public final void setDefaultUseCaches(boolean z14) {
        this.f67244d.setDefaultUseCaches(z14);
    }

    @Override // java.net.URLConnection
    public final void setDoInput(boolean z14) {
        this.f67244d.setDoInput(z14);
    }

    @Override // java.net.URLConnection
    public final void setDoOutput(boolean z14) {
        this.f67244d.setDoOutput(z14);
    }

    @Override // java.net.HttpURLConnection
    public final void setFixedLengthStreamingMode(int i14) {
        this.f67244d.setFixedLengthStreamingMode(i14);
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public final void setHostnameVerifier(HostnameVerifier hostnameVerifier) {
        this.f67244d.setHostnameVerifier(hostnameVerifier);
    }

    @Override // java.net.URLConnection
    public final void setIfModifiedSince(long j14) {
        this.f67244d.setIfModifiedSince(j14);
    }

    @Override // java.net.HttpURLConnection
    public final void setInstanceFollowRedirects(boolean z14) {
        this.f67244d.setInstanceFollowRedirects(z14);
    }

    @Override // java.net.URLConnection
    public final void setReadTimeout(int i14) {
        this.f67244d.setReadTimeout(i14);
    }

    @Override // java.net.HttpURLConnection
    public final void setRequestMethod(String str) throws ProtocolException {
        this.f67244d.setRequestMethod(str);
    }

    @Override // java.net.URLConnection
    public final void setRequestProperty(String str, String str2) {
        if (this.f67245e) {
            this.f67248h.put(str, str2);
        }
        this.f67244d.setRequestProperty(str, str2);
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public final void setSSLSocketFactory(SSLSocketFactory sSLSocketFactory) {
        this.f67244d.setSSLSocketFactory(sSLSocketFactory);
    }

    @Override // java.net.URLConnection
    public final void setUseCaches(boolean z14) {
        this.f67244d.setUseCaches(z14);
    }

    @Override // java.net.URLConnection
    public final String toString() {
        return this.f67244d.toString();
    }

    @Override // java.net.HttpURLConnection
    public final boolean usingProxy() {
        return this.f67244d.usingProxy();
    }

    @Override // java.net.URLConnection
    public final Object getContent(Class[] clsArr) throws IOException {
        return this.f67244d.getContent(clsArr);
    }

    @Override // java.net.URLConnection
    public final String getHeaderField(String str) {
        return this.f67244d.getHeaderField(str);
    }

    @Override // java.net.HttpURLConnection
    public final void setFixedLengthStreamingMode(long j14) {
        this.f67244d.setFixedLengthStreamingMode(j14);
    }
}
