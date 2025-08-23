package ko3;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.JsonReader;
import android.util.Log;
import androidx.annotation.NonNull;
import com.expedia.bookings.utils.Constants;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.google.android.gms.common.util.Hex;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.installations.FirebaseInstallationsException;
import eo3.InterfaceC25365i;
import go3.InterfaceC30523b;
import io.ably.lib.http.HttpConstants;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.concurrent.ExecutionException;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import ko3.AbstractC41033d;
import ko3.AbstractC41035f;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: FirebaseInstallationServiceClient.java */
/* renamed from: ko3.c */
/* loaded from: classes10.dex */
public class C41032c {

    /* renamed from: d */
    public static final Pattern f159853d = Pattern.compile("[0-9]+s");

    /* renamed from: e */
    public static final Charset f159854e = Charset.forName("UTF-8");

    /* renamed from: a */
    public final Context f159855a;

    /* renamed from: b */
    public final InterfaceC30523b<InterfaceC25365i> f159856b;

    /* renamed from: c */
    public final C41034e f159857c = new C41034e();

    public C41032c(@NonNull Context context, @NonNull InterfaceC30523b<InterfaceC25365i> interfaceC30523b) {
        this.f159855a = context;
        this.f159856b = interfaceC30523b;
    }

    /* renamed from: a */
    public static String m122920a(String str, @NonNull String str2, @NonNull String str3) {
        String str4;
        if (TextUtils.isEmpty(str)) {
            str4 = "";
        } else {
            str4 = ", " + str;
        }
        return String.format("Firebase options used while communicating with Firebase server APIs: %s, %s%s", str2, str3, str4);
    }

    /* renamed from: b */
    public static JSONObject m122921b(String str, @NonNull String str2) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("fid", str);
            jSONObject.put("appId", str2);
            jSONObject.put("authVersion", "FIS_v2");
            jSONObject.put("sdkVersion", "a:18.0.0");
            return jSONObject;
        } catch (JSONException e14) {
            throw new IllegalStateException(e14);
        }
    }

    /* renamed from: c */
    public static JSONObject m122922c() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sdkVersion", "a:18.0.0");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("installation", jSONObject);
            return jSONObject2;
        } catch (JSONException e14) {
            throw new IllegalStateException(e14);
        }
    }

    /* renamed from: h */
    public static byte[] m122923h(JSONObject jSONObject) throws IOException {
        return jSONObject.toString().getBytes("UTF-8");
    }

    /* renamed from: i */
    public static boolean m122924i(int i14) {
        return i14 >= 200 && i14 < 300;
    }

    /* renamed from: j */
    public static void m122925j() {
        Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
    }

    /* renamed from: k */
    public static void m122926k(HttpURLConnection httpURLConnection, String str, @NonNull String str2, @NonNull String str3) throws IOException {
        String strM122928o = m122928o(httpURLConnection);
        if (TextUtils.isEmpty(strM122928o)) {
            return;
        }
        Log.w("Firebase-Installations", strM122928o);
        Log.w("Firebase-Installations", m122920a(str, str2, str3));
    }

    /* renamed from: m */
    public static long m122927m(String str) {
        Preconditions.checkArgument(f159853d.matcher(str).matches(), "Invalid Expiration Timestamp.");
        if (str == null || str.length() == 0) {
            return 0L;
        }
        return Long.parseLong(str.substring(0, str.length() - 1));
    }

    /* renamed from: o */
    public static String m122928o(HttpURLConnection httpURLConnection) throws IOException {
        InputStream errorStream = httpURLConnection.getErrorStream();
        if (errorStream == null) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, f159854e));
        try {
            try {
                StringBuilder sb4 = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb4.append(line);
                    sb4.append('\n');
                }
                String str = String.format("Error when communicating with the Firebase Installations server API. HTTP response: [%d %s: %s]", Integer.valueOf(httpURLConnection.getResponseCode()), httpURLConnection.getResponseMessage(), sb4);
                try {
                    bufferedReader.close();
                } catch (IOException unused) {
                }
                return str;
            } catch (IOException unused2) {
                return null;
            }
        } catch (IOException unused3) {
            bufferedReader.close();
            return null;
        } catch (Throwable th4) {
            try {
                bufferedReader.close();
            } catch (IOException unused4) {
            }
            throw th4;
        }
    }

    /* renamed from: s */
    public static void m122929s(URLConnection uRLConnection, byte[] bArr) throws IOException {
        OutputStream outputStream = uRLConnection.getOutputStream();
        if (outputStream == null) {
            throw new IOException("Cannot send request to FIS servers. No OutputStream available.");
        }
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
        try {
            gZIPOutputStream.write(bArr);
        } finally {
            try {
                gZIPOutputStream.close();
                outputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @NonNull
    /* renamed from: d */
    public AbstractC41033d m122930d(@NonNull String str, String str2, @NonNull String str3, @NonNull String str4, String str5) throws FirebaseInstallationsException {
        int responseCode;
        AbstractC41033d abstractC41033dM122935n;
        if (!this.f159857c.m122944b()) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.EnumC19321a.UNAVAILABLE);
        }
        URL urlM122933g = m122933g(String.format("projects/%s/installations", str3));
        for (int i14 = 0; i14 <= 1; i14++) {
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection httpURLConnectionM122934l = m122934l(urlM122933g, str);
            try {
                try {
                    httpURLConnectionM122934l.setRequestMethod("POST");
                    httpURLConnectionM122934l.setDoOutput(true);
                    if (str5 != null) {
                        httpURLConnectionM122934l.addRequestProperty("x-goog-fis-android-iid-migration-auth", str5);
                    }
                    m122937q(httpURLConnectionM122934l, str2, str4);
                    responseCode = httpURLConnectionM122934l.getResponseCode();
                    this.f159857c.m122946f(responseCode);
                } catch (IOException | AssertionError unused) {
                }
                if (m122924i(responseCode)) {
                    abstractC41033dM122935n = m122935n(httpURLConnectionM122934l);
                } else {
                    m122926k(httpURLConnectionM122934l, str4, str, str3);
                    if (responseCode == 429) {
                        throw new FirebaseInstallationsException("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", FirebaseInstallationsException.EnumC19321a.TOO_MANY_REQUESTS);
                    }
                    if (responseCode < 500 || responseCode >= 600) {
                        m122925j();
                        abstractC41033dM122935n = AbstractC41033d.m122939a().mo122911e(AbstractC41033d.b.BAD_CONFIG).mo122907a();
                    }
                    httpURLConnectionM122934l.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
                httpURLConnectionM122934l.disconnect();
                TrafficStats.clearThreadStatsTag();
                return abstractC41033dM122935n;
            } catch (Throwable th4) {
                httpURLConnectionM122934l.disconnect();
                TrafficStats.clearThreadStatsTag();
                throw th4;
            }
        }
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.EnumC19321a.UNAVAILABLE);
    }

    @NonNull
    /* renamed from: e */
    public AbstractC41035f m122931e(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4) throws FirebaseInstallationsException {
        int responseCode;
        AbstractC41035f abstractC41035fM122936p;
        if (!this.f159857c.m122944b()) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.EnumC19321a.UNAVAILABLE);
        }
        URL urlM122933g = m122933g(String.format("projects/%s/installations/%s/authTokens:generate", str3, str2));
        for (int i14 = 0; i14 <= 1; i14++) {
            TrafficStats.setThreadStatsTag(32771);
            HttpURLConnection httpURLConnectionM122934l = m122934l(urlM122933g, str);
            try {
                try {
                    httpURLConnectionM122934l.setRequestMethod("POST");
                    httpURLConnectionM122934l.addRequestProperty(HttpConstants.Headers.AUTHORIZATION, "FIS_v2 " + str4);
                    httpURLConnectionM122934l.setDoOutput(true);
                    m122938r(httpURLConnectionM122934l);
                    responseCode = httpURLConnectionM122934l.getResponseCode();
                    this.f159857c.m122946f(responseCode);
                } finally {
                    httpURLConnectionM122934l.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
            } catch (IOException | AssertionError unused) {
            }
            if (m122924i(responseCode)) {
                abstractC41035fM122936p = m122936p(httpURLConnectionM122934l);
            } else {
                m122926k(httpURLConnectionM122934l, null, str, str3);
                if (responseCode == 401 || responseCode == 404) {
                    abstractC41035fM122936p = AbstractC41035f.m122947a().mo122917b(AbstractC41035f.b.AUTH_ERROR).mo122916a();
                } else {
                    if (responseCode == 429) {
                        throw new FirebaseInstallationsException("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", FirebaseInstallationsException.EnumC19321a.TOO_MANY_REQUESTS);
                    }
                    if (responseCode < 500 || responseCode >= 600) {
                        m122925j();
                        abstractC41035fM122936p = AbstractC41035f.m122947a().mo122917b(AbstractC41035f.b.BAD_CONFIG).mo122916a();
                    }
                }
            }
            return abstractC41035fM122936p;
        }
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.EnumC19321a.UNAVAILABLE);
    }

    /* renamed from: f */
    public final String m122932f() {
        try {
            Context context = this.f159855a;
            byte[] packageCertificateHashBytes = AndroidUtilsLight.getPackageCertificateHashBytes(context, context.getPackageName());
            if (packageCertificateHashBytes != null) {
                return Hex.bytesToStringUppercase(packageCertificateHashBytes, false);
            }
            Log.e("ContentValues", "Could not get fingerprint hash for package: " + this.f159855a.getPackageName());
            return null;
        } catch (PackageManager.NameNotFoundException e14) {
            Log.e("ContentValues", "No such package: " + this.f159855a.getPackageName(), e14);
            return null;
        }
    }

    /* renamed from: g */
    public final URL m122933g(String str) throws FirebaseInstallationsException {
        try {
            return new URL(String.format("https://%s/%s/%s", "firebaseinstallations.googleapis.com", "v1", str));
        } catch (MalformedURLException e14) {
            throw new FirebaseInstallationsException(e14.getMessage(), FirebaseInstallationsException.EnumC19321a.UNAVAILABLE);
        }
    }

    /* renamed from: l */
    public final HttpURLConnection m122934l(URL url, String str) throws FirebaseInstallationsException {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setConnectTimeout(Constants.LX_LAST_PAGE_INDEX);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setReadTimeout(Constants.LX_LAST_PAGE_INDEX);
            httpURLConnection.addRequestProperty(HttpConstants.Headers.CONTENT_TYPE, HttpConstants.ContentTypes.JSON);
            httpURLConnection.addRequestProperty(HttpConstants.Headers.ACCEPT, HttpConstants.ContentTypes.JSON);
            httpURLConnection.addRequestProperty("Content-Encoding", "gzip");
            httpURLConnection.addRequestProperty("Cache-Control", "no-cache");
            httpURLConnection.addRequestProperty("X-Android-Package", this.f159855a.getPackageName());
            InterfaceC25365i interfaceC25365i = this.f159856b.get();
            if (interfaceC25365i != null) {
                try {
                    httpURLConnection.addRequestProperty("x-firebase-client", (String) Tasks.await(interfaceC25365i.mo75241b()));
                } catch (InterruptedException e14) {
                    Thread.currentThread().interrupt();
                    Log.w("ContentValues", "Failed to get heartbeats header", e14);
                } catch (ExecutionException e15) {
                    Log.w("ContentValues", "Failed to get heartbeats header", e15);
                }
            }
            httpURLConnection.addRequestProperty("X-Android-Cert", m122932f());
            httpURLConnection.addRequestProperty("x-goog-api-key", str);
            return httpURLConnection;
        } catch (IOException unused) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.EnumC19321a.UNAVAILABLE);
        }
    }

    /* renamed from: n */
    public final AbstractC41033d m122935n(HttpURLConnection httpURLConnection) throws IOException, AssertionError {
        InputStream inputStream = httpURLConnection.getInputStream();
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, f159854e));
        AbstractC41035f.a aVarM122947a = AbstractC41035f.m122947a();
        AbstractC41033d.a aVarM122939a = AbstractC41033d.m122939a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (strNextName.equals("name")) {
                aVarM122939a.mo122912f(jsonReader.nextString());
            } else if (strNextName.equals("fid")) {
                aVarM122939a.mo122909c(jsonReader.nextString());
            } else if (strNextName.equals("refreshToken")) {
                aVarM122939a.mo122910d(jsonReader.nextString());
            } else if (strNextName.equals("authToken")) {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName2 = jsonReader.nextName();
                    if (strNextName2.equals("token")) {
                        aVarM122947a.mo122918c(jsonReader.nextString());
                    } else if (strNextName2.equals("expiresIn")) {
                        aVarM122947a.mo122919d(m122927m(jsonReader.nextString()));
                    } else {
                        jsonReader.skipValue();
                    }
                }
                aVarM122939a.mo122908b(aVarM122947a.mo122916a());
                jsonReader.endObject();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        jsonReader.close();
        inputStream.close();
        return aVarM122939a.mo122911e(AbstractC41033d.b.OK).mo122907a();
    }

    /* renamed from: p */
    public final AbstractC41035f m122936p(HttpURLConnection httpURLConnection) throws IOException, AssertionError {
        InputStream inputStream = httpURLConnection.getInputStream();
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, f159854e));
        AbstractC41035f.a aVarM122947a = AbstractC41035f.m122947a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (strNextName.equals("token")) {
                aVarM122947a.mo122918c(jsonReader.nextString());
            } else if (strNextName.equals("expiresIn")) {
                aVarM122947a.mo122919d(m122927m(jsonReader.nextString()));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        jsonReader.close();
        inputStream.close();
        return aVarM122947a.mo122917b(AbstractC41035f.b.OK).mo122916a();
    }

    /* renamed from: q */
    public final void m122937q(HttpURLConnection httpURLConnection, String str, @NonNull String str2) throws IOException {
        m122929s(httpURLConnection, m122923h(m122921b(str, str2)));
    }

    /* renamed from: r */
    public final void m122938r(HttpURLConnection httpURLConnection) throws IOException {
        m122929s(httpURLConnection, m122923h(m122922c()));
    }
}
