package kr3;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.usebutton.merchant.exception.ButtonNetworkException;
import com.usebutton.merchant.exception.HttpStatusException;
import com.usebutton.merchant.exception.NetworkNotFoundException;
import io.ably.lib.http.HttpConstants;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ConnectionManagerImpl.java */
/* renamed from: kr3.n */
/* loaded from: classes11.dex */
public final class C41604n implements InterfaceC41603m {

    /* renamed from: e */
    public static final String f165379e = "n";

    /* renamed from: f */
    public static InterfaceC41603m f165380f;

    /* renamed from: g */
    public static final int f165381g;

    /* renamed from: h */
    public static final int f165382h;

    /* renamed from: a */
    public String f165383a;

    /* renamed from: b */
    public String f165384b;

    /* renamed from: c */
    public final String f165385c;

    /* renamed from: d */
    public final InterfaceC41615y f165386d;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f165381g = (int) timeUnit.toMillis(5L);
        f165382h = (int) timeUnit.toMillis(15L);
    }

    public C41604n(String str, String str2, InterfaceC41615y interfaceC41615y) {
        this.f165384b = str;
        this.f165385c = str2;
        this.f165386d = interfaceC41615y;
    }

    /* renamed from: e */
    public static InterfaceC41603m m131143e(String str, String str2, InterfaceC41615y interfaceC41615y) {
        if (f165380f == null) {
            f165380f = new C41604n(str, str2, interfaceC41615y);
        }
        return f165380f;
    }

    /* renamed from: f */
    public static JSONObject m131144f(HttpURLConnection httpURLConnection) throws JSONException, IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new BufferedInputStream(httpURLConnection.getInputStream()), "UTF-8"));
        StringBuilder sb4 = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                bufferedReader.close();
                return new JSONObject(sb4.toString());
            }
            sb4.append(line);
        }
    }

    @Override // kr3.InterfaceC41603m
    /* renamed from: a */
    public String mo131140a() {
        return this.f165383a;
    }

    @Override // kr3.InterfaceC41603m
    /* renamed from: b */
    public void mo131141b(String str) {
        if (C41602l.m131139c(str)) {
            this.f165383a = str;
            this.f165384b = String.format("https://%s.mobileapi.usebutton.com", str);
        }
    }

    @Override // kr3.InterfaceC41603m
    /* renamed from: c */
    public C41614x mo131142c(@NonNull C41587b c41587b) throws ButtonNetworkException {
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                try {
                    HttpURLConnection httpURLConnectionM131145d = m131145d(c41587b.m131066c());
                    httpURLConnectionM131145d.setRequestMethod(c41587b.m131067d().m131075b());
                    httpURLConnectionM131145d.setRequestProperty(HttpConstants.Headers.CONTENT_TYPE, HttpConstants.ContentTypes.JSON);
                    for (Map.Entry<String, String> entry : c41587b.m131065b().entrySet()) {
                        httpURLConnectionM131145d.setRequestProperty(entry.getKey(), entry.getValue());
                    }
                    JSONObject jSONObjectM131064a = c41587b.m131064a();
                    jSONObjectM131064a.put("application_id", this.f165383a);
                    jSONObjectM131064a.put("session_id", this.f165386d.mo131188a());
                    OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpURLConnectionM131145d.getOutputStream(), "UTF-8");
                    outputStreamWriter.write(jSONObjectM131064a.toString());
                    outputStreamWriter.close();
                    int responseCode = httpURLConnectionM131145d.getResponseCode();
                    String str = f165379e;
                    Log.d(str, "Request Body: " + jSONObjectM131064a);
                    Log.d(str, "Response Code: " + responseCode);
                    if (responseCode < 400) {
                        JSONObject jSONObjectM131144f = m131144f(httpURLConnectionM131145d);
                        m131146g(jSONObjectM131144f);
                        C41614x c41614x = new C41614x(responseCode, jSONObjectM131144f);
                        httpURLConnectionM131145d.disconnect();
                        return c41614x;
                    }
                    String str2 = "Unsuccessful Request. HTTP StatusCode: " + responseCode;
                    Log.e(str, str2);
                    throw new HttpStatusException(str2, responseCode);
                } catch (JSONException e14) {
                    Log.e(f165379e, "Error has occurred", e14);
                    throw new ButtonNetworkException(e14.getClass().getSimpleName() + " has occurred");
                }
            } catch (IOException e15) {
                Log.e(f165379e, "Error has occurred", e15);
                throw new NetworkNotFoundException(e15);
            }
        } catch (Throwable th4) {
            if (0 != 0) {
                httpURLConnection.disconnect();
            }
            throw th4;
        }
    }

    /* renamed from: d */
    public final HttpURLConnection m131145d(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(this.f165384b + str).openConnection()));
        httpURLConnection.setConnectTimeout(f165381g);
        httpURLConnection.setReadTimeout(f165382h);
        httpURLConnection.setRequestProperty("User-Agent", this.f165385c);
        httpURLConnection.setRequestProperty(HttpConstants.Headers.ACCEPT, HttpConstants.ContentTypes.JSON);
        httpURLConnection.setDoOutput(true);
        return httpURLConnection;
    }

    /* renamed from: g */
    public final void m131146g(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("meta");
            if (jSONObject2.has("session_id")) {
                String strOptString = jSONObject2.optString("session_id", null);
                if (strOptString != null) {
                    this.f165386d.mo131189b(strOptString);
                } else {
                    this.f165386d.clear();
                }
            }
        } catch (JSONException e14) {
            Log.e(f165379e, "Error parsing session data from response body", e14);
        }
    }
}
