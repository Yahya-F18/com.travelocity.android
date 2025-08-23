package com.quantummetric.instrument.internal;

import android.net.http.X509TrustManagerExtensions;
import android.util.Base64;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.quantummetric.instrument.QuantumMetric;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLConnection;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* renamed from: com.quantummetric.instrument.internal.cp */
/* loaded from: classes11.dex */
public final class RunnableC19976cp implements Runnable {

    /* renamed from: g */
    private static X509TrustManagerExtensions f67173g;

    /* renamed from: b */
    private HttpsURLConnection f67176b;

    /* renamed from: c */
    private InterfaceC20018eb<a> f67177c;

    /* renamed from: e */
    private boolean f67179e;

    /* renamed from: f */
    private static Set<String> f67172f = new HashSet();

    /* renamed from: h */
    private static final ExecutorService f67174h = Executors.newFixedThreadPool(4);

    /* renamed from: a */
    private byte[] f67175a = null;

    /* renamed from: d */
    private int f67178d = 100;

    /* renamed from: com.quantummetric.instrument.internal.cp$a */
    public static class a {

        /* renamed from: a */
        int f67180a;

        /* renamed from: b */
        public String f67181b = "";
    }

    public RunnableC19976cp(String str, InterfaceC20018eb<a> interfaceC20018eb) {
        this.f67179e = false;
        try {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
            this.f67176b = httpsURLConnection;
            httpsURLConnection.setReadTimeout(30000);
            if (C19994df.f67395c && !str.contains("cdn") && !str.contains("crash-reports") && !str.contains("https://rl")) {
                this.f67179e = true;
            }
        } catch (Exception unused) {
        }
        this.f67177c = interfaceC20018eb;
    }

    /* renamed from: c */
    private static X509TrustManagerExtensions m56681c() throws NoSuchAlgorithmException, KeyStoreException {
        X509TrustManager x509TrustManager;
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init((KeyStore) null);
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            int length = trustManagers.length;
            int i14 = 0;
            while (true) {
                if (i14 >= length) {
                    x509TrustManager = null;
                    break;
                }
                TrustManager trustManager = trustManagers[i14];
                if (trustManager instanceof X509TrustManager) {
                    x509TrustManager = (X509TrustManager) trustManager;
                    break;
                }
                i14++;
            }
            return new X509TrustManagerExtensions(x509TrustManager);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public final RunnableC19976cp m56682a() {
        this.f67178d = 2048;
        return this;
    }

    /* renamed from: b */
    public final RunnableC19976cp m56686b(String str) {
        this.f67175a = str.getBytes();
        return this;
    }

    @Override // java.lang.Runnable
    public final void run() throws NoSuchAlgorithmException, IOException {
        a aVar = new a();
        try {
            if (this.f67179e) {
                if (f67173g == null) {
                    f67173g = m56681c();
                }
                this.f67176b.connect();
                X509TrustManagerExtensions x509TrustManagerExtensions = f67173g;
                HttpsURLConnection httpsURLConnection = this.f67176b;
                StringBuilder sb4 = new StringBuilder();
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                    for (X509Certificate x509Certificate : m56679a(x509TrustManagerExtensions, httpsURLConnection)) {
                        byte[] encoded = x509Certificate.getPublicKey().getEncoded();
                        messageDigest.update(encoded, 0, encoded.length);
                        String strEncodeToString = Base64.encodeToString(messageDigest.digest(), 2);
                        sb4.append("sha256/");
                        sb4.append(strEncodeToString);
                        sb4.append(" : ");
                        sb4.append(x509Certificate.getSubjectDN().toString());
                        sb4.append("\n");
                        if (f67172f.contains(strEncodeToString)) {
                        }
                    }
                    throw new SSLPeerUnverifiedException("SimpleHttpCall: ".concat(String.valueOf(sb4)));
                } catch (NoSuchAlgorithmException e14) {
                    throw new SSLException(e14);
                }
            }
            if (this.f67175a != null) {
                this.f67176b.getOutputStream().write(this.f67175a);
            }
            int responseCode = this.f67176b.getResponseCode();
            aVar.f67180a = responseCode;
            if (responseCode == 200) {
                aVar.f67181b = C20020ed.m57198a(this.f67176b.getInputStream(), this.f67178d);
            }
        } catch (SSLException e15) {
            C20012dx.m57163a("SSL Exception ".concat(String.valueOf(e15)));
        } catch (Exception unused) {
            if (!C19994df.f67412t && C19985cy.m56806a().m56809C().m56715d()) {
                C19994df.f67412t = true;
                QuantumMetric.sendPage();
            }
        }
        InterfaceC20018eb<a> interfaceC20018eb = this.f67177c;
        if (interfaceC20018eb != null) {
            interfaceC20018eb.mo56291a(aVar);
        }
    }

    /* renamed from: a */
    public final RunnableC19976cp m56683a(C20006dr c20006dr) {
        if (this.f67176b != null) {
            for (Map.Entry<String, Object> entry : c20006dr.entrySet()) {
                this.f67176b.addRequestProperty(entry.getKey(), entry.getValue().toString());
            }
        }
        return this;
    }

    /* renamed from: b */
    public final void m56687b() {
        f67174h.execute(this);
    }

    /* renamed from: a */
    public final RunnableC19976cp m56684a(String str) {
        try {
            this.f67176b.setRequestMethod(str);
        } catch (ProtocolException unused) {
        }
        return this;
    }

    /* renamed from: a */
    public final RunnableC19976cp m56685a(byte[] bArr) {
        this.f67175a = bArr;
        return this;
    }

    /* renamed from: a */
    private static List<X509Certificate> m56679a(X509TrustManagerExtensions x509TrustManagerExtensions, HttpsURLConnection httpsURLConnection) throws SSLException {
        Certificate[] serverCertificates = httpsURLConnection.getServerCertificates();
        if (serverCertificates == null || serverCertificates.length == 0) {
            throw new SSLException("conn.getServerCertificates() is null");
        }
        try {
            return x509TrustManagerExtensions.checkServerTrusted((X509Certificate[]) Arrays.copyOf(serverCertificates, serverCertificates.length, X509Certificate[].class), "RSA", httpsURLConnection.getURL().getHost());
        } catch (CertificateException e14) {
            throw new SSLException(e14);
        }
    }

    /* renamed from: a */
    public static void m56680a(Set<String> set) {
        f67172f.addAll(set);
    }
}
