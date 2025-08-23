package io.branch.referral;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.common.ConnectionResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: UniversalResourceAnalyser.java */
/* renamed from: io.branch.referral.p0 */
/* loaded from: classes11.dex */
public class C35151p0 {

    /* renamed from: c */
    public static JSONObject f133867c;

    /* renamed from: d */
    public static C35151p0 f133868d;

    /* renamed from: a */
    public final ArrayList<String> f133869a;

    /* renamed from: b */
    public final JSONObject f133870b;

    /* compiled from: UniversalResourceAnalyser.java */
    /* renamed from: io.branch.referral.p0$b */
    public static class b extends AbstractAsyncTaskC35126e<Void, Void, JSONObject> {

        /* renamed from: a */
        public final C35121b0 f133871a;

        /* renamed from: b */
        public final int f133872b;

        /* JADX WARN: Removed duplicated region for block: B:26:0x008a  */
        @Override // android.os.AsyncTask
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public org.json.JSONObject doInBackground(java.lang.Void... r7) throws java.lang.Throwable {
            /*
                r6 = this;
                r6 = 0
                android.net.TrafficStats.setThreadStatsTag(r6)
                org.json.JSONObject r6 = new org.json.JSONObject
                r6.<init>()
                r7 = 0
                java.lang.String r0 = "%sdk/uriskiplist_v#.json"
                java.lang.String r1 = "%"
                java.lang.String r2 = io.branch.referral.C35121b0.m104787o()     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L77
                java.lang.String r0 = r0.replace(r1, r2)     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L77
                java.net.URL r1 = new java.net.URL     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L77
                java.lang.String r2 = "#"
                org.json.JSONObject r3 = io.branch.referral.C35151p0.m105200a()     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L77
                java.lang.String r4 = "version"
                int r3 = r3.optInt(r4)     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L77
                int r3 = r3 + 1
                java.lang.String r3 = java.lang.Integer.toString(r3)     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L77
                java.lang.String r0 = r0.replace(r2, r3)     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L77
                r1.<init>(r0)     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L77
                java.net.URLConnection r0 = r1.openConnection()     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L77
                java.lang.Object r0 = com.google.firebase.perf.network.FirebasePerfUrlConnection.instrument(r0)     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L77
                java.net.URLConnection r0 = (java.net.URLConnection) r0     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L77
                javax.net.ssl.HttpsURLConnection r0 = (javax.net.ssl.HttpsURLConnection) r0     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L77
                r7 = 1500(0x5dc, float:2.102E-42)
                r0.setConnectTimeout(r7)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6f
                r0.setReadTimeout(r7)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6f
                int r7 = r0.getResponseCode()     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6f
                r1 = 200(0xc8, float:2.8E-43)
                if (r7 != r1) goto L71
                java.io.InputStream r7 = r0.getInputStream()     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6f
                if (r7 == 0) goto L71
                java.io.BufferedReader r7 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6f
                java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6f
                java.io.InputStream r2 = r0.getInputStream()     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6f
                r1.<init>(r2)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6f
                r7.<init>(r1)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6f
                org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6f
                java.lang.String r7 = r7.readLine()     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6f
                r1.<init>(r7)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6f
                r6 = r1
                goto L71
            L6c:
                r6 = move-exception
                r7 = r0
                goto L88
            L6f:
                r7 = move-exception
                goto L7b
            L71:
                r0.disconnect()
                return r6
            L75:
                r6 = move-exception
                goto L88
            L77:
                r0 = move-exception
                r5 = r0
                r0 = r7
                r7 = r5
            L7b:
                java.lang.String r7 = r7.getMessage()     // Catch: java.lang.Throwable -> L6c
                io.branch.referral.C35134i.m105067a(r7)     // Catch: java.lang.Throwable -> L6c
                if (r0 == 0) goto L87
                r0.disconnect()
            L87:
                return r6
            L88:
                if (r7 == 0) goto L8d
                r7.disconnect()
            L8d:
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: io.branch.referral.C35151p0.b.doInBackground(java.lang.Void[]):org.json.JSONObject");
        }

        @Override // android.os.AsyncTask
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(JSONObject jSONObject) {
            super.onPostExecute(jSONObject);
            if (jSONObject.optInt("version") > C35151p0.f133867c.optInt("version")) {
                JSONObject unused = C35151p0.f133867c = jSONObject;
                this.f133871a.m104810K0("skip_url_format_key", C35151p0.f133867c.toString());
            }
        }

        public b(Context context) {
            this.f133872b = ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED;
            this.f133871a = C35121b0.m104788z(context);
        }
    }

    public C35151p0(Context context) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        this.f133870b = jSONObject;
        try {
            jSONObject.putOpt("version", 0);
            JSONArray jSONArray = new JSONArray();
            jSONObject.putOpt("uri_skip_list", jSONArray);
            jSONArray.put("^fb\\d+:((?!campaign_ids).)*$");
            jSONArray.put("^li\\d+:");
            jSONArray.put("^pdk\\d+:");
            jSONArray.put("^twitterkit-.*:");
            jSONArray.put("^com\\.googleusercontent\\.apps\\.\\d+-.*:\\/oauth");
            jSONArray.put("^(?i)(?!(http|https):).*(:|:.*\\b)(password|o?auth|o?auth.?token|access|access.?token)\\b");
            jSONArray.put("^(?i)((http|https):\\/\\/).*[\\/|?|#].*\\b(password|o?auth|o?auth.?token|access|access.?token)\\b");
        } catch (JSONException e14) {
            C35134i.m105067a(e14.getMessage());
        }
        f133867c = m105205f(context);
        this.f133869a = new ArrayList<>();
    }

    /* renamed from: d */
    public static C35151p0 m105202d(Context context) {
        if (f133868d == null) {
            f133868d = new C35151p0(context);
        }
        return f133868d;
    }

    /* renamed from: c */
    public void m105203c(Context context) {
        try {
            new b(context).m105021a(new Void[0]);
        } catch (Exception e14) {
            C35134i.m105067a(e14.getMessage());
        }
    }

    /* renamed from: e */
    public String m105204e(String str) {
        String string;
        try {
            JSONArray jSONArrayOptJSONArray = f133867c.optJSONArray("uri_skip_list");
            if (jSONArrayOptJSONArray != null) {
                for (int i14 = 0; i14 < jSONArrayOptJSONArray.length(); i14++) {
                    try {
                        string = jSONArrayOptJSONArray.getString(i14);
                    } catch (JSONException e14) {
                        C35134i.m105067a(e14.getMessage());
                    }
                    if (Pattern.compile(string).matcher(str).find()) {
                        break;
                    }
                }
                string = null;
            } else {
                string = null;
            }
            if (string == null) {
                if (this.f133869a.size() <= 0) {
                    return str;
                }
                Iterator<String> it = this.f133869a.iterator();
                while (it.hasNext()) {
                    if (str.matches(it.next())) {
                        return str;
                    }
                }
            }
            return string;
        } catch (Exception unused) {
            return str;
        }
    }

    /* renamed from: f */
    public final JSONObject m105205f(Context context) {
        C35121b0 c35121b0M104788z = C35121b0.m104788z(context);
        JSONObject jSONObject = new JSONObject();
        String strM104820T = c35121b0M104788z.m104820T("skip_url_format_key");
        if (TextUtils.isEmpty(strM104820T) || "bnc_no_value".equals(strM104820T)) {
            return this.f133870b;
        }
        try {
            return new JSONObject(strM104820T);
        } catch (JSONException e14) {
            C35134i.m105067a(e14.getMessage());
            return jSONObject;
        }
    }
}
