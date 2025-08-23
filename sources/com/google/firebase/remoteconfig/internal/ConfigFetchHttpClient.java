package com.google.firebase.remoteconfig.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.core.content.p020pm.C3759a;
import com.expedia.bookings.utils.Constants;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.google.android.gms.common.util.Hex;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException;
import com.google.firebase.remoteconfig.internal.C19410b;
import com.google.firebase.remoteconfig.internal.C19411c;
import io.ably.lib.http.HttpConstants;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class ConfigFetchHttpClient {

    /* renamed from: h */
    public static final Pattern f64121h = Pattern.compile("^[^:]+:([0-9]+):(android|ios|web):([0-9a-f]+)");

    /* renamed from: a */
    public final Context f64122a;

    /* renamed from: b */
    public final String f64123b;

    /* renamed from: c */
    public final String f64124c;

    /* renamed from: d */
    public final String f64125d;

    /* renamed from: e */
    public final String f64126e;

    /* renamed from: f */
    public final long f64127f;

    /* renamed from: g */
    public final long f64128g;

    public ConfigFetchHttpClient(Context context, String str, String str2, String str3, long j14, long j15) {
        this.f64122a = context;
        this.f64123b = str;
        this.f64124c = str2;
        this.f64125d = m53728f(str);
        this.f64126e = str3;
        this.f64127f = j14;
        this.f64128g = j15;
    }

    /* renamed from: e */
    public static C19410b m53727e(JSONObject jSONObject, Date date) throws JSONException, FirebaseRemoteConfigClientException {
        JSONObject jSONObject2;
        JSONArray jSONArray;
        JSONObject jSONObject3;
        try {
            C19410b.b bVarM53765d = C19410b.m53753l().m53765d(date);
            JSONArray jSONArray2 = null;
            try {
                jSONObject2 = jSONObject.getJSONObject("entries");
            } catch (JSONException unused) {
                jSONObject2 = null;
            }
            if (jSONObject2 != null) {
                bVarM53765d = bVarM53765d.m53763b(jSONObject2);
            }
            try {
                jSONArray = jSONObject.getJSONArray("experimentDescriptions");
            } catch (JSONException unused2) {
                jSONArray = null;
            }
            if (jSONArray != null) {
                bVarM53765d = bVarM53765d.m53764c(jSONArray);
            }
            try {
                jSONObject3 = jSONObject.getJSONObject("personalizationMetadata");
            } catch (JSONException unused3) {
                jSONObject3 = null;
            }
            if (jSONObject3 != null) {
                bVarM53765d = bVarM53765d.m53766e(jSONObject3);
            }
            String string = jSONObject.has("templateVersion") ? jSONObject.getString("templateVersion") : null;
            if (string != null) {
                bVarM53765d.m53768g(Long.parseLong(string));
            }
            try {
                jSONArray2 = jSONObject.getJSONArray("rolloutMetadata");
            } catch (JSONException unused4) {
            }
            if (jSONArray2 != null) {
                bVarM53765d = bVarM53765d.m53767f(jSONArray2);
            }
            return bVarM53765d.m53762a();
        } catch (JSONException e14) {
            throw new FirebaseRemoteConfigClientException("Fetch failed: fetch response could not be parsed.", e14);
        }
    }

    /* renamed from: f */
    public static String m53728f(String str) {
        Matcher matcher = f64121h.matcher(str);
        if (matcher.matches()) {
            return matcher.group(1);
        }
        return null;
    }

    /* renamed from: a */
    public final boolean m53729a(JSONObject jSONObject) {
        try {
            return true ^ jSONObject.get("state").equals("NO_CHANGE");
        } catch (JSONException unused) {
            return true;
        }
    }

    /* renamed from: b */
    public final String m53730b(long j14) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        return simpleDateFormat.format(Long.valueOf(j14));
    }

    /* renamed from: c */
    public final JSONObject m53731c(String str, String str2, Map<String, String> map, Long l14, Map<String, String> map2) throws PackageManager.NameNotFoundException, FirebaseRemoteConfigClientException {
        HashMap map3 = new HashMap();
        if (str == null) {
            throw new FirebaseRemoteConfigClientException("Fetch failed: Firebase installation id is null.");
        }
        map3.put("appInstanceId", str);
        map3.put("appInstanceIdToken", str2);
        map3.put("appId", this.f64123b);
        Locale locale = this.f64122a.getResources().getConfiguration().locale;
        map3.put("countryCode", locale.getCountry());
        int i14 = Build.VERSION.SDK_INT;
        map3.put("languageCode", locale.toLanguageTag());
        map3.put("platformVersion", Integer.toString(i14));
        map3.put("timeZone", TimeZone.getDefault().getID());
        try {
            PackageInfo packageInfo = this.f64122a.getPackageManager().getPackageInfo(this.f64122a.getPackageName(), 0);
            if (packageInfo != null) {
                map3.put(Constants.APP_VERSION_COOKIE, packageInfo.versionName);
                map3.put("appBuild", Long.toString(C3759a.m16500a(packageInfo)));
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        map3.put("packageName", this.f64122a.getPackageName());
        map3.put("sdkVersion", "22.1.0");
        map3.put("analyticsUserProperties", new JSONObject(map));
        if (!map2.isEmpty()) {
            map3.put("customSignals", new JSONObject(map2));
            Log.d("FirebaseRemoteConfig", "Keys of custom signals during fetch: " + map2.keySet());
        }
        if (l14 != null) {
            map3.put("firstOpenTime", m53730b(l14.longValue()));
        }
        return new JSONObject(map3);
    }

    /* renamed from: d */
    public HttpURLConnection m53732d() throws FirebaseRemoteConfigException {
        try {
            return (HttpURLConnection) new URL(m53734h(this.f64125d, this.f64126e)).openConnection();
        } catch (IOException e14) {
            throw new FirebaseRemoteConfigException(e14.getMessage());
        }
    }

    @Keep
    public C19411c.a fetch(HttpURLConnection httpURLConnection, String str, String str2, Map<String, String> map, String str3, Map<String, String> map2, Long l14, Date date, Map<String, String> map3) throws FirebaseRemoteConfigException {
        m53739m(httpURLConnection, str3, str2, map2);
        try {
            try {
                m53738l(httpURLConnection, m53731c(str, str2, map, l14, map3).toString().getBytes("utf-8"));
                httpURLConnection.connect();
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode != 200) {
                    throw new FirebaseRemoteConfigServerException(responseCode, httpURLConnection.getResponseMessage());
                }
                String headerField = httpURLConnection.getHeaderField("ETag");
                JSONObject jSONObjectM53733g = m53733g(httpURLConnection);
                httpURLConnection.disconnect();
                try {
                    httpURLConnection.getInputStream().close();
                } catch (IOException unused) {
                }
                C19410b c19410bM53727e = m53727e(jSONObjectM53733g, date);
                return !m53729a(jSONObjectM53733g) ? C19411c.a.m53793a(date, c19410bM53727e) : C19411c.a.m53794b(c19410bM53727e, headerField);
            } catch (IOException | JSONException e14) {
                throw new FirebaseRemoteConfigClientException("The client had an error while calling the backend!", e14);
            }
        } finally {
        }
    }

    /* renamed from: g */
    public final JSONObject m53733g(URLConnection uRLConnection) throws JSONException, IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(uRLConnection.getInputStream(), "utf-8"));
        StringBuilder sb4 = new StringBuilder();
        while (true) {
            int i14 = bufferedReader.read();
            if (i14 == -1) {
                return new JSONObject(sb4.toString());
            }
            sb4.append((char) i14);
        }
    }

    /* renamed from: h */
    public final String m53734h(String str, String str2) {
        return String.format("https://firebaseremoteconfig.googleapis.com/v1/projects/%s/namespaces/%s:fetch", str, str2);
    }

    /* renamed from: i */
    public final String m53735i() {
        try {
            Context context = this.f64122a;
            byte[] packageCertificateHashBytes = AndroidUtilsLight.getPackageCertificateHashBytes(context, context.getPackageName());
            if (packageCertificateHashBytes != null) {
                return Hex.bytesToStringUppercase(packageCertificateHashBytes, false);
            }
            Log.e("FirebaseRemoteConfig", "Could not get fingerprint hash for package: " + this.f64122a.getPackageName());
            return null;
        } catch (PackageManager.NameNotFoundException e14) {
            Log.e("FirebaseRemoteConfig", "No such package: " + this.f64122a.getPackageName(), e14);
            return null;
        }
    }

    /* renamed from: j */
    public final void m53736j(HttpURLConnection httpURLConnection, String str) {
        httpURLConnection.setRequestProperty("X-Goog-Api-Key", this.f64124c);
        httpURLConnection.setRequestProperty("X-Android-Package", this.f64122a.getPackageName());
        httpURLConnection.setRequestProperty("X-Android-Cert", m53735i());
        httpURLConnection.setRequestProperty("X-Google-GFE-Can-Retry", "yes");
        httpURLConnection.setRequestProperty("X-Goog-Firebase-Installations-Auth", str);
        httpURLConnection.setRequestProperty(HttpConstants.Headers.CONTENT_TYPE, HttpConstants.ContentTypes.JSON);
        httpURLConnection.setRequestProperty(HttpConstants.Headers.ACCEPT, HttpConstants.ContentTypes.JSON);
    }

    /* renamed from: k */
    public final void m53737k(HttpURLConnection httpURLConnection, Map<String, String> map) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
    }

    /* renamed from: l */
    public final void m53738l(HttpURLConnection httpURLConnection, byte[] bArr) throws IOException {
        httpURLConnection.setFixedLengthStreamingMode(bArr.length);
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
        bufferedOutputStream.write(bArr);
        bufferedOutputStream.flush();
        bufferedOutputStream.close();
    }

    /* renamed from: m */
    public final void m53739m(HttpURLConnection httpURLConnection, String str, String str2, Map<String, String> map) {
        httpURLConnection.setDoOutput(true);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        httpURLConnection.setConnectTimeout((int) timeUnit.toMillis(this.f64127f));
        httpURLConnection.setReadTimeout((int) timeUnit.toMillis(this.f64128g));
        httpURLConnection.setRequestProperty("If-None-Match", str);
        m53736j(httpURLConnection, str2);
        m53737k(httpURLConnection, map);
    }
}
