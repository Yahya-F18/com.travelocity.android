package qq3;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.AsyncTask;
import android.os.SystemClock;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.iovation.deviceprint.lib.DevicePrint.C19536R;
import com.iovation.mobile.android.FraudForceConfiguration;
import com.onetrust.otpublishers.headless.Public.OTCCPAGeolocationConstants;
import io.ably.lib.http.HttpConstants;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.Iterator;
import java.util.Locale;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManagerFactory;
import oq3.C58249a;
import oq3.C58250b;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;
import pq3.C60886j;
import pq3.InterfaceC60879c;

/* renamed from: qq3.c */
/* loaded from: classes11.dex */
public class C62951c implements InterfaceC60879c {

    /* renamed from: f */
    public static String f251088f;

    /* renamed from: g */
    public static JSONObject f251089g;

    /* renamed from: a */
    public int f251090a = -1;

    /* renamed from: b */
    public long f251091b;

    /* renamed from: c */
    public String f251092c;

    /* renamed from: d */
    public C60886j f251093d;

    /* renamed from: e */
    public Context f251094e;

    /* renamed from: qq3.c$a */
    public class a extends AsyncTask<String, Void, String> {

        /* renamed from: a */
        public SSLContext f251095a;

        public a() {
        }

        /* renamed from: a */
        public final String m195939a() throws JSONException, NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException, KeyManagementException {
            CertificateFactory certificateFactory;
            Certificate certificateGenerateCertificate;
            C58250b c58250bM182215a = C58250b.m182215a();
            URL url = new URL(C62951c.this.f251094e.getString(C19536R.string.ff_ep) + "mobispace/" + URLEncoder.encode(c58250bM182215a.f231720a.f64768b, "UTF-8") + "/android");
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            InputStream inputStream = null;
            try {
                certificateFactory = CertificateFactory.getInstance("X.509");
            } catch (CertificateException unused) {
                certificateFactory = null;
            }
            String[] strArr = {"DigiCertHighAssuranceEVRootCA.crt", "entrust_g2_ca.cer"};
            Certificate[] certificateArr = new Certificate[2];
            if (certificateFactory != null) {
                AssetManager assets = C62951c.this.f251094e.getResources().getAssets();
                for (int i14 = 0; i14 < 2; i14++) {
                    String str = strArr[i14];
                    if (str != null) {
                        try {
                            certificateGenerateCertificate = certificateFactory.generateCertificate(new BufferedInputStream(assets.open(str)));
                        } catch (IOException | CertificateException unused2) {
                            certificateGenerateCertificate = null;
                        }
                        if (certificateGenerateCertificate != null) {
                            certificateArr[i14] = certificateGenerateCertificate;
                        }
                    }
                }
            }
            KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
            keyStore.load(null, null);
            for (int i15 = 0; i15 < 2; i15++) {
                keyStore.setCertificateEntry(OTCCPAGeolocationConstants.f65052CA + i15, certificateArr[i15]);
            }
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init(keyStore);
            SSLContext sSLContext = SSLContext.getInstance("TLSv1.2");
            this.f251095a = sSLContext;
            sSLContext.init(null, trustManagerFactory.getTrustManagers(), null);
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
            httpsURLConnection.setReadTimeout(1000);
            httpsURLConnection.setConnectTimeout(1000);
            httpsURLConnection.setRequestMethod("POST");
            httpsURLConnection.setRequestProperty(HttpConstants.Headers.CONTENT_TYPE, HttpConstants.ContentTypes.JSON);
            httpsURLConnection.setRequestProperty(HttpConstants.Headers.ACCEPT, HttpConstants.ContentTypes.JSON);
            httpsURLConnection.setDoInput(true);
            httpsURLConnection.setSSLSocketFactory(this.f251095a.getSocketFactory());
            OutputStream outputStream = httpsURLConnection.getOutputStream();
            JSONStringer jSONStringer = new JSONStringer();
            jSONStringer.object().key("sdkVersion").value(C62951c.this.f251094e.getString(C19536R.string.ff_sdk_ver)).key("configHash").value(C62951c.f251088f).endObject();
            jSONStringer.toString();
            outputStream.write(jSONStringer.toString().getBytes());
            outputStream.close();
            httpsURLConnection.connect();
            int responseCode = httpsURLConnection.getResponseCode();
            if (responseCode != 200) {
                C62951c.this.f251090a = responseCode;
                throw new IOException("HTTP error code: " + responseCode);
            }
            try {
                inputStream = httpsURLConnection.getInputStream();
                String string = "";
                if (inputStream != null) {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                    StringBuilder sb4 = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        sb4.append(line);
                    }
                    string = sb4.toString();
                }
                if (inputStream != null) {
                    inputStream.close();
                }
                httpsURLConnection.disconnect();
                C62951c.this.f251091b = SystemClock.elapsedRealtime() - jElapsedRealtime;
                if (string != null) {
                    return string;
                }
                throw new IOException("No response received.");
            } catch (Throwable th4) {
                if (inputStream != null) {
                    inputStream.close();
                }
                httpsURLConnection.disconnect();
                throw th4;
            }
        }

        @Override // android.os.AsyncTask
        public String doInBackground(String[] strArr) throws JSONException, IOException {
            String strM195939a;
            try {
                strM195939a = m195939a();
                try {
                    JSONObject jSONObject = new JSONObject(strM195939a);
                    if (jSONObject.has("cfg")) {
                        String string = jSONObject.getString("cfg");
                        C62951c c62951c = C62951c.this;
                        C58249a.m182213c(string, c62951c.f251094e, c62951c.f251093d);
                    } else {
                        try {
                            RandomAccessFile randomAccessFile = new RandomAccessFile(new File(C62951c.this.f251094e.getFilesDir(), "iovcfg"), "rw");
                            long length = randomAccessFile.length();
                            randomAccessFile.setLength(1 + length);
                            randomAccessFile.setLength(length);
                            randomAccessFile.close();
                        } catch (IOException unused) {
                        }
                    }
                    if (jSONObject.has("data")) {
                        C62951c.f251089g = jSONObject.getJSONObject("data");
                    }
                    C62951c.this.f251092c = jSONObject.getString("timestamp");
                } catch (Exception e14) {
                    e = e14;
                    C60886j c60886j = C62951c.this.f251093d;
                    c60886j.f242406a.put("PHERR", e.getMessage());
                    Context context = C62951c.this.f251094e;
                    C58249a.m182214d(new File(context.getFilesDir(), "iovcfg"), context);
                    return strM195939a;
                }
            } catch (Exception e15) {
                e = e15;
                strM195939a = null;
            }
            return strM195939a;
        }
    }

    @Override // pq3.InterfaceC60885i
    /* renamed from: a */
    public String mo55076a() {
        return "f87312";
    }

    @Override // pq3.InterfaceC60885i
    /* renamed from: b */
    public void mo55079b(Context context, C60886j c60886j) throws JSONException {
        C58250b c58250bM182215a = C58250b.m182215a();
        c60886j.f242406a.put("SKEY", c58250bM182215a.f231720a.f64768b);
        FraudForceConfiguration fraudForceConfiguration = c58250bM182215a.f231720a;
        String str = fraudForceConfiguration.f64768b;
        Boolean.toString(fraudForceConfiguration.f64767a);
        c60886j.f242406a.put("PHACH", C58250b.m182215a().f231721b.f231723b);
        c60886j.f242406a.put("PHCCH", f251088f);
        String str2 = c58250bM182215a.f231720a.f64768b;
        if (str2 == null || str2.isEmpty() || c58250bM182215a.f231720a.f64768b.equals("") || !c58250bM182215a.f231720a.f64767a) {
            c60886j.f242406a.put("PHEN", "0");
            return;
        }
        c60886j.f242406a.put("PHEN", "1");
        int i14 = this.f251090a;
        if (i14 > -1) {
            c60886j.f242406a.put("PHNSC", Integer.toString(i14));
        }
        c60886j.f242406a.put("PHNCT", Long.toString(this.f251091b));
        c60886j.f242406a.put("PHUT", this.f251092c);
        JSONObject jSONObject = f251089g;
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    c60886j.f242406a.put(next.toUpperCase(Locale.US), f251089g.getString(next));
                } catch (JSONException e14) {
                    c60886j.f242406a.put("PHERR", e14.getMessage());
                }
            }
        }
    }

    @Override // pq3.InterfaceC60879c
    /* renamed from: a */
    public void mo190255a(Context context, C60886j c60886j) {
        this.f251094e = context;
        this.f251093d = c60886j;
        C58250b c58250bM182215a = C58250b.m182215a();
        f251088f = c58250bM182215a.f231721b.f231723b;
        String str = c58250bM182215a.f231720a.f64768b;
        if (str == null || str.isEmpty() || c58250bM182215a.f231720a.f64768b.equals("") || !c58250bM182215a.f231720a.f64767a) {
            return;
        }
        new a().execute("");
    }
}
