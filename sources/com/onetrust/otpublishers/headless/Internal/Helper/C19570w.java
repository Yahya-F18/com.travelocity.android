package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19594e;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* renamed from: com.onetrust.otpublishers.headless.Internal.Helper.w */
/* loaded from: classes11.dex */
public class C19570w {

    /* renamed from: a */
    public final C19594e f64849a;

    /* renamed from: b */
    public final Context f64850b;

    public C19570w(@NonNull Context context) {
        this.f64850b = context;
        this.f64849a = new C19594e(context);
    }

    /* renamed from: d */
    public static void m55302d(@NonNull JSONObject jSONObject, String str, boolean z14, @NonNull String str2, @NonNull String str3) throws JSONException {
        if (str != null) {
            int i14 = 0;
            while (i14 < str.length()) {
                int i15 = i14 + 1;
                jSONObject.put((z14 ? str2 : str3) + i15, Integer.parseInt(str.substring(i14, i15)));
                i14 = i15;
            }
        }
    }

    /* renamed from: a */
    public void m55303a(String str) {
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                C19564q c19564q = new C19564q(this.f64850b);
                c19564q.m55252b(1, jSONObject.optString("country"), jSONObject.optString("state"));
                c19564q.m55252b(3, jSONObject.optString("country"), jSONObject.optString("state"));
                OTLogger.m55341a(2, "OTSDKMigration", "Saving Consent given location from Web SDK, country : " + jSONObject.optString("country") + "state : " + jSONObject.optString("state"));
            } catch (Exception e14) {
                OTLogger.m55341a(3, "OTSDKMigration", "Error while migrating consent given location, err : " + e14.getMessage());
            }
        }
    }

    /* renamed from: b */
    public void m55304b(@NonNull JSONObject jSONObject) {
        this.f64849a.m55402c(1);
        JSONObject jSONObject2 = new JSONObject();
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.f64850b);
        SharedPreferences sharedPreferences = this.f64850b.getSharedPreferences("com.onetrust.otpublisherssdk.Internal.preference", 0);
        String string = defaultSharedPreferences.getString("optanonCookieConsentGroups", "");
        String string2 = defaultSharedPreferences.getString("completeOptanonCookie", "");
        String string3 = defaultSharedPreferences.getString("OTuserConsentGivenLocation", "");
        int i14 = sharedPreferences.getInt("OT_BANNER_SHOWN_TO_USER", -1);
        String string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_SPECIALFEATURESOPTINS, "");
        String string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_PURPOSECONSENTS, "");
        String string6 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_PURPOSELEGITIMATEINTERESTS, "");
        String string7 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
        String string8 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
        try {
            JSONObject jSONObject3 = new JSONObject();
            if (!C19598b.m55455u(string)) {
                jSONObject3 = new JSONObject(string);
            }
            JSONArray jSONArray = new JSONArray(new JSONTokener(string2).nextValue().toString());
            int i15 = 0;
            while (true) {
                if (i15 >= jSONArray.length()) {
                    break;
                }
                if (jSONArray.getJSONObject(i15).optString("name", "").equals("OptanonAlertBoxClosed")) {
                    jSONObject2 = jSONArray.getJSONObject(i15);
                    break;
                }
                i15++;
            }
            JSONObject jSONObject4 = jSONObject2;
            m55306e(jSONObject4);
            m55303a(string3);
            C19598b c19598b = new C19598b();
            if (c19598b.m55462a(this.f64850b) < 1 && i14 == 1) {
                c19598b.m55463g(this.f64850b, 1);
            }
            JSONArray jSONArrayNames = jSONObject3.names();
            if (jSONArrayNames != null) {
                for (int i16 = 0; i16 < jSONArrayNames.length(); i16++) {
                    jSONObject.put(jSONArrayNames.getString(i16), Integer.parseInt(jSONObject3.getString(jSONArrayNames.getString(i16))));
                }
            }
            m55305c(jSONObject, string4, string5, string6, string7, string8, jSONObject4);
            if (this.f64849a.m55419t() != 6) {
                this.f64849a.m55402c(3);
            }
        } catch (JSONException e14) {
            this.f64849a.m55402c(2);
            OTLogger.m55341a(6, "OneTrust", "error while syncing data from Web SDK, err: " + e14.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x01c8  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m55305c(@androidx.annotation.NonNull org.json.JSONObject r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, @androidx.annotation.NonNull org.json.JSONObject r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 563
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Internal.Helper.C19570w.m55305c(org.json.JSONObject, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, org.json.JSONObject):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004d  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m55306e(@androidx.annotation.NonNull org.json.JSONObject r7) throws org.json.JSONException, java.text.ParseException {
        /*
            r6 = this;
            java.lang.String r0 = "value"
            boolean r1 = r7.has(r0)
            if (r1 == 0) goto L61
            java.lang.String r7 = r7.getString(r0)
            boolean r0 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r7)
            if (r0 != 0) goto L61
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            java.lang.String r1 = "yyyy-MM-dd'T'HH:mm:ss"
            r0.<init>(r1)
            java.lang.String r1 = "UTC"
            java.util.TimeZone r1 = java.util.TimeZone.getTimeZone(r1)
            r0.setTimeZone(r1)
            java.lang.String r1 = "OTSDKMigration"
            r2 = -1
            if (r7 == 0) goto L4d
            java.util.Date r7 = r0.parse(r7)     // Catch: java.text.ParseException -> L33
            if (r7 == 0) goto L4d
            long r4 = r7.getTime()     // Catch: java.text.ParseException -> L33
            goto L4e
        L33:
            r7 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r4 = "Error while migrating consent given time, err : "
            r0.append(r4)
            java.lang.String r7 = r7.getMessage()
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            r0 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.m55341a(r0, r1, r7)
        L4d:
            r4 = r2
        L4e:
            int r7 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r7 == 0) goto L5b
            com.onetrust.otpublishers.headless.Internal.Preferences.e r6 = r6.f64849a
            java.lang.String r7 = java.lang.String.valueOf(r4)
            r6.m55414o(r7)
        L5b:
            java.lang.String r6 = "Saving Consent given time from WebSDK"
            r7 = 2
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.m55341a(r7, r1, r6)
        L61:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Internal.Helper.C19570w.m55306e(org.json.JSONObject):void");
    }
}
