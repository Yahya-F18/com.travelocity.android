package sn3;

import com.expedia.bookings.utils.Constants;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import kn3.C40948g;
import okio.Segment;
import on3.C57977f;

/* compiled from: HttpGetRequest.java */
/* renamed from: sn3.a */
/* loaded from: classes10.dex */
public class C69420a {

    /* renamed from: a */
    public final String f278272a;

    /* renamed from: b */
    public final Map<String, String> f278273b;

    /* renamed from: c */
    public final Map<String, String> f278274c = new HashMap();

    public C69420a(String str, Map<String, String> map) {
        this.f278272a = str;
        this.f278273b = map;
    }

    /* renamed from: a */
    public final String m216805a(Map<String, String> map) throws UnsupportedEncodingException {
        StringBuilder sb4 = new StringBuilder();
        Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
        Map.Entry<String, String> next = it.next();
        sb4.append(next.getKey());
        sb4.append("=");
        sb4.append(next.getValue() != null ? URLEncoder.encode(next.getValue(), "UTF-8") : "");
        while (it.hasNext()) {
            Map.Entry<String, String> next2 = it.next();
            sb4.append("&");
            sb4.append(next2.getKey());
            sb4.append("=");
            sb4.append(next2.getValue() != null ? URLEncoder.encode(next2.getValue(), "UTF-8") : "");
        }
        return sb4.toString();
    }

    /* renamed from: b */
    public final String m216806b(String str, Map<String, String> map) throws UnsupportedEncodingException {
        String strM216805a = m216805a(map);
        if (strM216805a.isEmpty()) {
            return str;
        }
        if (!str.contains("?")) {
            return str + "?" + strM216805a;
        }
        if (!str.endsWith("&")) {
            strM216805a = "&" + strM216805a;
        }
        return str + strM216805a;
    }

    /* renamed from: c */
    public C69422c m216807c() throws Throwable {
        HttpsURLConnection httpsURLConnection;
        C57977f.m181330d();
        InputStream inputStream = null;
        String strM216809e = null;
        inputStream = null;
        try {
            String strM216806b = m216806b(this.f278272a, this.f278273b);
            C40948g.m122788f().m122796i("GET Request URL: " + strM216806b);
            httpsURLConnection = (HttpsURLConnection) new URL(strM216806b).openConnection();
            try {
                httpsURLConnection.setReadTimeout(Constants.LX_LAST_PAGE_INDEX);
                httpsURLConnection.setConnectTimeout(Constants.LX_LAST_PAGE_INDEX);
                httpsURLConnection.setRequestMethod("GET");
                for (Map.Entry<String, String> entry : this.f278274c.entrySet()) {
                    httpsURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                }
                httpsURLConnection.connect();
                int responseCode = httpsURLConnection.getResponseCode();
                InputStream inputStream2 = httpsURLConnection.getInputStream();
                if (inputStream2 != null) {
                    try {
                        strM216809e = m216809e(inputStream2);
                    } catch (Throwable th4) {
                        th = th4;
                        inputStream = inputStream2;
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (httpsURLConnection != null) {
                            httpsURLConnection.disconnect();
                        }
                        throw th;
                    }
                }
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                httpsURLConnection.disconnect();
                return new C69422c(responseCode, strM216809e);
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            th = th6;
            httpsURLConnection = null;
        }
    }

    /* renamed from: d */
    public C69420a m216808d(String str, String str2) {
        this.f278274c.put(str, str2);
        return this;
    }

    /* renamed from: e */
    public final String m216809e(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
        char[] cArr = new char[Segment.SIZE];
        StringBuilder sb4 = new StringBuilder();
        while (true) {
            int i14 = bufferedReader.read(cArr);
            if (i14 == -1) {
                return sb4.toString();
            }
            sb4.append(cArr, 0, i14);
        }
    }
}
