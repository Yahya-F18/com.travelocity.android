package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.expedia.offline.events.ConstantsKt;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19594e;
import com.onetrust.otpublishers.headless.Internal.Preferences.SharedPreferencesC19595f;
import com.onetrust.otpublishers.headless.Public.Keys.OTBroadcastServiceKeys;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.Internal.Helper.b0 */
/* loaded from: classes11.dex */
public class C19546b0 {

    /* renamed from: a */
    public SharedPreferences f64783a;

    /* renamed from: b */
    public C19594e f64784b;

    /* renamed from: c */
    public JSONObject f64785c = new JSONObject();

    /* renamed from: d */
    public Context f64786d;

    public C19546b0(@NonNull Context context) {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        this.f64786d = context;
        boolean z14 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (C19573z.m55339y(new C19593d(context, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z14 = true;
            sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            sharedPreferencesC19595f = null;
        }
        this.f64783a = z14 ? sharedPreferencesC19595f : sharedPreferences;
        this.f64784b = new C19594e(this.f64786d);
    }

    /* renamed from: a */
    public int m55089a(@NonNull String str, boolean z14) {
        String string = this.f64783a.getString("OT_INTERNAL_SDK_STATUS_MAP", "");
        OTLogger.m55341a(4, "SdkListHelper", "SDK Status Object - " + string);
        try {
            JSONObject jSONObject = this.f64785c;
            return (jSONObject == null || !jSONObject.has(str)) ? m55090b(str, z14, string) : this.f64785c.getInt(str);
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "SdkListHelper", "Error while getting sdk status " + e14.getMessage());
            return -1;
        }
    }

    /* renamed from: b */
    public final int m55090b(@NonNull String str, boolean z14, @NonNull String str2) {
        Integer numValueOf;
        if (C19598b.m55455u(str2)) {
            String strM55091c = m55091c(str);
            numValueOf = strM55091c != null ? Integer.valueOf(this.f64784b.m55400a(strM55091c)) : null;
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
            return -1;
        }
        JSONObject jSONObject = new JSONObject(str2);
        if (str2.contains(str)) {
            if (jSONObject.getInt(str) == 2) {
                return z14 ? 2 : 1;
            }
            OTLogger.m55341a(4, "SdkListHelper", "SDK_ID " + str + "  Status " + jSONObject.get(str));
            return jSONObject.getInt(str);
        }
        String strM55091c2 = m55091c(str);
        numValueOf = strM55091c2 != null ? Integer.valueOf(this.f64784b.m55400a(strM55091c2)) : null;
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        OTLogger.m55341a(4, "SdkListHelper", "Invalid SDK_ID passed - " + str);
        return -1;
    }

    /* renamed from: c */
    public String m55091c(@NonNull String str) {
        String str2 = "";
        try {
            JSONObject jSONObject = new JSONObject(this.f64783a.getString("OTT_INTERNAL_SDK_GROUP_MAP", ""));
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (jSONObject.get(next).toString().contains(str)) {
                    str2 = next;
                }
            }
            return str2;
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "SdkListHelper", "Error while fetching groupId by sdkId : " + e14.getMessage());
            return str2;
        }
    }

    /* renamed from: d */
    public void m55092d(@NonNull JSONObject jSONObject) throws JSONException {
        int iM55089a;
        JSONArray jSONArray = new JSONArray();
        if (jSONObject.getJSONObject("culture").getJSONObject("DomainData").has("Groups")) {
            JSONArray jSONArray2 = jSONObject.getJSONObject("culture").getJSONObject("DomainData").getJSONArray("Groups");
            if (jSONArray2.length() > 0) {
                String string = this.f64783a.getString("OTT_INTERNAL_SDK_GROUP_MAP", null);
                JSONObject jSONObject2 = !C19598b.m55455u(string) ? new JSONObject(string) : new JSONObject();
                String string2 = this.f64783a.getString("OT_INTERNAL_SDK_STATUS_MAP", "");
                JSONObject jSONObject3 = !C19598b.m55455u(string2) ? new JSONObject(string2) : new JSONObject();
                boolean zShouldShowBanner = new OTPublishersHeadlessSDK(this.f64786d).shouldShowBanner();
                for (int i14 = 0; i14 < jSONArray2.length(); i14++) {
                    ArrayList arrayList = new ArrayList();
                    if ((!jSONArray2.getJSONObject(i14).has("ShowSDKListLink") || jSONArray2.getJSONObject(i14).getBoolean("ShowSDKListLink")) && jSONArray2.getJSONObject(i14).getJSONArray("FirstPartyCookies").length() > 0) {
                        for (int i15 = 0; i15 < jSONArray2.getJSONObject(i14).getJSONArray("FirstPartyCookies").length(); i15++) {
                            String strOptString = jSONArray2.getJSONObject(i14).getJSONArray("FirstPartyCookies").getJSONObject(i15).optString("SdkId");
                            arrayList.add(strOptString);
                            if (jSONArray2.getJSONObject(i14).optString(ConstantsKt.STATUS).contains("always")) {
                                iM55089a = 2;
                            } else {
                                iM55089a = !zShouldShowBanner ? m55089a(strOptString, true) : -1;
                                if (zShouldShowBanner || -1 == iM55089a || 2 == iM55089a) {
                                    iM55089a = !jSONArray2.getJSONObject(i14).optString(ConstantsKt.STATUS).equals("inactive") ? 1 : 0;
                                }
                            }
                            jSONObject3.put(strOptString, iM55089a);
                            jSONObject2.put(jSONArray2.getJSONObject(i14).optString("CustomGroupId"), arrayList);
                        }
                        OTLogger.m55341a(4, "SdkListHelper", "Saving SDK Status map = " + jSONObject3);
                        this.f64783a.edit().putString("OT_INTERNAL_SDK_STATUS_MAP", jSONObject3.toString()).apply();
                        jSONArray.put(jSONObject2);
                    }
                }
                this.f64783a.edit().putString("OTT_INTERNAL_SDK_GROUP_MAP", jSONObject2.toString()).apply();
            }
        }
    }

    /* renamed from: e */
    public final void m55093e(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2) throws JSONException {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            int i14 = jSONObject.getInt(next);
            if (jSONObject2.has(next)) {
                int i15 = jSONObject2.getInt(next);
                Context context = this.f64786d;
                boolean z14 = false;
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                if (C19573z.m55339y(context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                    sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z14 = true;
                } else {
                    sharedPreferencesC19595f = null;
                }
                if (z14) {
                    sharedPreferences = sharedPreferencesC19595f;
                }
                String string = sharedPreferences.getString("OTT_LAST_GIVEN_CONSENT", "0");
                if (0 == (C19598b.m55455u(string) ? 0L : Long.parseLong(string))) {
                    jSONObject2.put(next, i14);
                    Context context2 = this.f64786d;
                    OTLogger.m55341a(4, "OTConsentChanges", "Sending " + next + " broadcast, value = " + i14);
                    Intent intent = new Intent(next);
                    intent.putExtra(OTBroadcastServiceKeys.EVENT_STATUS, i14);
                    intent.setPackage(context2.getApplicationContext().getPackageName());
                    context2.sendBroadcast(intent);
                } else if (i15 != i14) {
                    jSONObject2.put(next, i14);
                    Context context3 = this.f64786d;
                    OTLogger.m55341a(4, "OTConsentChanges", "Sending " + next + " broadcast, value = " + i14);
                    Intent intent2 = new Intent(next);
                    intent2.putExtra(OTBroadcastServiceKeys.EVENT_STATUS, i14);
                    intent2.setPackage(context3.getApplicationContext().getPackageName());
                    context3.sendBroadcast(intent2);
                }
            }
        }
    }

    /* renamed from: f */
    public JSONArray m55094f(@NonNull String str) {
        String string = this.f64783a.getString("OTT_INTERNAL_SDK_GROUP_MAP", "");
        JSONArray jSONArray = new JSONArray();
        if (!C19598b.m55455u(string)) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                if (jSONObject.has(str)) {
                    return new JSONArray(jSONObject.get(str).toString());
                }
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "SdkListHelper", "Error while fetching Sdks by group : " + e14.getMessage());
            }
        }
        return jSONArray;
    }

    /* renamed from: g */
    public boolean m55095g(@NonNull String str, boolean z14) {
        JSONArray jSONArrayM55094f = m55094f(str);
        boolean z15 = false;
        for (int i14 = 0; i14 < jSONArrayM55094f.length(); i14++) {
            try {
                m55097i(jSONArrayM55094f.get(i14).toString(), z14);
                z15 = true;
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "SdkListHelper", "Error while Updating consent of SDK " + e14.getMessage());
            }
        }
        return z15;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m55096h(@androidx.annotation.NonNull java.lang.String r4) {
        /*
            r3 = this;
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: org.json.JSONException -> Ld
            r0.<init>(r4)     // Catch: org.json.JSONException -> Ld
            org.json.JSONObject r4 = r3.f64785c     // Catch: org.json.JSONException -> Lb
            r3.m55093e(r4, r0)     // Catch: org.json.JSONException -> Lb
            goto L2a
        Lb:
            r4 = move-exception
            goto Lf
        Ld:
            r4 = move-exception
            r0 = 0
        Lf:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Error while Saving sdk status "
            r1.append(r2)
            java.lang.String r4 = r4.getMessage()
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r1 = 6
            java.lang.String r2 = "SdkListHelper"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.m55341a(r1, r2, r4)
        L2a:
            if (r0 == 0) goto L3f
            android.content.SharedPreferences r3 = r3.f64783a
            android.content.SharedPreferences$Editor r3 = r3.edit()
            java.lang.String r4 = r0.toString()
            java.lang.String r0 = "OT_INTERNAL_SDK_STATUS_MAP"
            android.content.SharedPreferences$Editor r3 = r3.putString(r0, r4)
            r3.apply()
        L3f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Internal.Helper.C19546b0.m55096h(java.lang.String):void");
    }

    /* renamed from: i */
    public void m55097i(String str, boolean z14) {
        try {
            JSONObject jSONObject = new JSONObject(this.f64783a.getString("OT_INTERNAL_SDK_STATUS_MAP", ""));
            if (!jSONObject.has(str) || 2 == jSONObject.getInt(str)) {
                return;
            }
            this.f64785c.put(str, z14 ? 1 : 0);
            OTLogger.m55341a(4, "SdkListHelper", "Updated SDK status for  - " + str + " To " + this.f64785c.get(str));
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "SdkListHelper", "Error while updating sdk status " + e14.getMessage());
        }
    }
}
