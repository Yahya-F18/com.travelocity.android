package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.activeandroid.annotation.Table;
import com.expedia.bookings.utils.ClientLogConstants;
import com.onetrust.otpublishers.headless.Internal.C19596a;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Models.C19574a;
import com.onetrust.otpublishers.headless.Internal.Models.C19575b;
import com.onetrust.otpublishers.headless.Internal.Models.C19577d;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19594e;
import com.onetrust.otpublishers.headless.Public.DataModel.OTCustomConfigurator;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProxyType;
import com.onetrust.otpublishers.headless.Public.OTNetworkRequestCallback;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19660r;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.Internal.Helper.g */
/* loaded from: classes11.dex */
public class C19554g {

    /* renamed from: a */
    public C19593d f64815a;

    public C19554g(@NonNull C19593d c19593d) {
        this.f64815a = c19593d;
    }

    /* renamed from: a */
    public static /* synthetic */ void m55183a(C19567t c19567t, String str, boolean z14) {
        if (z14) {
            return;
        }
        c19567t.m55265f(str, null);
    }

    /* renamed from: b */
    public static void m55184b(final String str, @NonNull final C19567t c19567t) {
        String proxyDomainURLString;
        MalformedURLException e14;
        OTLogger.m55341a(3, "AppDataParser", "IAB template and google vendors enabled, fetching global google vendors from url : " + str);
        OTNetworkRequestCallback oTNetworkRequestCallback = null;
        try {
            proxyDomainURLString = OTCustomConfigurator.getProxyDomainURLString(new OTProxyType.GoogleVendors(new URL(str)));
            if (!proxyDomainURLString.isEmpty()) {
                try {
                    OTNetworkRequestCallback oTNetworkRequestCallback2 = new OTNetworkRequestCallback() { // from class: com.onetrust.otpublishers.headless.Internal.Helper.f
                        @Override // com.onetrust.otpublishers.headless.Public.OTNetworkRequestCallback
                        public final void onCompletion(boolean z14) {
                            C19554g.m55183a(c19567t, str, z14);
                        }
                    };
                    str = proxyDomainURLString;
                    oTNetworkRequestCallback = oTNetworkRequestCallback2;
                } catch (MalformedURLException e15) {
                    e14 = e15;
                    OTLogger.m55341a(6, "AppDataParser", "Error on getting google vendor list url : " + e14.getMessage());
                    str = proxyDomainURLString;
                    c19567t.m55265f(str, oTNetworkRequestCallback);
                }
            }
        } catch (MalformedURLException e16) {
            proxyDomainURLString = str;
            e14 = e16;
        }
        c19567t.m55265f(str, oTNetworkRequestCallback);
    }

    /* renamed from: c */
    public static void m55185c(@NonNull JSONArray jSONArray, @NonNull JSONObject jSONObject, int i14, boolean z14) throws JSONException {
        if (!(jSONObject.getBoolean("IsIabPurpose") && jSONObject.getBoolean("ShowInPopup") && C19555h.m55197j(jSONObject, z14)) && jSONObject.getJSONArray("FirstPartyCookies").length() <= 0) {
            return;
        }
        if (jSONArray.getJSONObject(i14).has("SubGroups")) {
            jSONArray.getJSONObject(i14).getJSONArray("SubGroups").put(jSONObject);
            return;
        }
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put(jSONObject);
        jSONArray.getJSONObject(i14).put("SubGroups", jSONArray2);
    }

    /* renamed from: f */
    public static void m55186f(@NonNull JSONObject jSONObject, boolean z14) {
        JSONArray jSONArray = jSONObject.getJSONObject("culture").getJSONObject("DomainData").getJSONArray("Groups");
        for (int i14 = 0; i14 < jSONArray.length(); i14++) {
            if (!jSONArray.getJSONObject(i14).getString("Parent").isEmpty()) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i14);
                String string = jSONArray.getJSONObject(i14).getString("Parent");
                for (int i15 = 0; i15 < jSONArray.length(); i15++) {
                    try {
                        if (string.equals(jSONArray.getJSONObject(i15).optString("CustomGroupId"))) {
                            m55185c(jSONArray, jSONObject2, i15, z14);
                        }
                    } catch (JSONException e14) {
                        OTLogger.m55341a(6, "AppDataParser", "error while moving subgroups with err = " + e14.getMessage());
                    }
                }
            }
        }
    }

    /* renamed from: d */
    public void m55187d(@NonNull JSONObject jSONObject, @NonNull Context context, C19594e c19594e) throws JSONException {
        JSONObject jSONObject2;
        int iM55246a;
        if (jSONObject.has(ClientLogConstants.MOBILE_DATA)) {
            if (C19596a.m55428d(jSONObject.getJSONObject(ClientLogConstants.MOBILE_DATA))) {
                OTLogger.m55341a(3, "OneTrust", "Cannot parse General Vendor data because data is corrupt");
                return;
            }
            JSONObject jSONObjectM55677h = new C19660r(context).m55677h();
            if (jSONObjectM55677h.has("generalVendors")) {
                JSONObject jSONObject3 = jSONObjectM55677h.getJSONObject("generalVendors");
                if (jSONObject3.has(OTVendorListMode.GENERAL)) {
                    JSONObject jSONObject4 = jSONObject3.getJSONObject(OTVendorListMode.GENERAL);
                    boolean zOptBoolean = jSONObject4.optBoolean("show");
                    c19594e.f64931b.f64923a.m55392a().edit().putBoolean("OT_GENERAL_VENDORS_CONFIGURED", zOptBoolean).apply();
                    OTLogger.m55341a(3, "GeneralVendors", "General Vendors configured : " + zOptBoolean);
                    JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject("vendorDetails");
                    if (!zOptBoolean || C19596a.m55428d(jSONObjectOptJSONObject)) {
                        return;
                    }
                    boolean zOptBoolean2 = jSONObject4.optBoolean("vendorLevelOptOut");
                    c19594e.f64931b.f64923a.m55392a().edit().putBoolean("OT_GENERAL_VENDORS_TOGGLE_CONFIGURED", zOptBoolean2).apply();
                    OTLogger.m55341a(3, "GeneralVendors", "General Vendors toggle configured : " + zOptBoolean2);
                    OTPublishersHeadlessSDK oTPublishersHeadlessSDK = new OTPublishersHeadlessSDK(context);
                    try {
                        JSONArray jSONArrayNames = jSONObjectOptJSONObject.names();
                        if (C19596a.m55427c(jSONArrayNames)) {
                            return;
                        }
                        JSONObject jSONObjectM55389a = c19594e.f64931b.m55389a();
                        for (int i14 = 0; i14 < jSONArrayNames.length(); i14++) {
                            String string = jSONArrayNames.getString(i14);
                            JSONObject jSONObject5 = jSONObjectOptJSONObject.getJSONObject(string);
                            String string2 = jSONObject5.getString(Table.DEFAULT_ID_NAME);
                            if (!jSONObjectM55389a.has(string)) {
                                JSONArray jSONArrayNames2 = jSONObjectM55389a.names();
                                int i15 = 0;
                                while (true) {
                                    if (i15 >= jSONObjectM55389a.length()) {
                                        jSONObject2 = null;
                                        break;
                                    }
                                    JSONObject jSONObject6 = jSONObjectM55389a.getJSONObject(jSONArrayNames2.getString(i15));
                                    if (!C19596a.m55428d(jSONObject6) && jSONObject6.getString(Table.DEFAULT_ID_NAME).equalsIgnoreCase(string2)) {
                                        jSONObject2 = jSONObject6;
                                        break;
                                    }
                                    i15++;
                                }
                            } else {
                                jSONObject2 = jSONObjectM55389a.getJSONObject(string);
                            }
                            if (jSONObject2 == null) {
                                iM55246a = C19562o.m55246a(jSONObject5, zOptBoolean2, -1, c19594e, oTPublishersHeadlessSDK);
                            } else if (c19594e.m55404e(jSONObject2)) {
                                iM55246a = 2;
                            } else {
                                iM55246a = C19562o.m55246a(jSONObject5, jSONObject2.optInt(OTVendorUtils.CONSENT_TYPE) == -1 && zOptBoolean2, jSONObject2.optInt(OTVendorUtils.CONSENT_TYPE), c19594e, oTPublishersHeadlessSDK);
                            }
                            jSONObject5.put(OTVendorUtils.CONSENT_TYPE, String.valueOf(iM55246a));
                        }
                        OTLogger.m55341a(4, "GeneralVendors", "General Vendors saved as " + jSONObjectOptJSONObject);
                        c19594e.f64931b.f64923a.m55392a().edit().putString("OT_GENERAL_VENDORS", jSONObjectOptJSONObject.toString()).apply();
                    } catch (JSONException e14) {
                        OTLogger.m55341a(6, "GeneralVendors", "error while parsing General Vendor data: " + e14);
                    }
                }
            }
        }
    }

    /* renamed from: e */
    public void m55188e(@NonNull JSONObject jSONObject, @NonNull JSONArray jSONArray, @NonNull Context context) {
        String str;
        C19574a c19574a = new C19574a();
        C19575b c19575b = new C19575b();
        if (jSONObject.getJSONObject("culture").getJSONObject("CommonData").has("ConsentIntegration")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("culture").getJSONObject("CommonData").getJSONObject("ConsentIntegration");
            new C19593d(context, "OTT_DEFAULT_USER").m55392a().edit().putString("OT_CONSENT_INTEGRATION_DATA", jSONObject2.toString()).apply();
            if (jSONObject2.optString("ConsentApi") != null) {
                C19593d c19593d = new C19593d(context, "OTT_DEFAULT_USER");
                String str2 = "";
                String string = c19593d.m55392a().getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                if (string == null) {
                    string = "";
                }
                if (C19598b.m55455u(string)) {
                    SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    String string2 = sharedPreferences.getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                    if (C19598b.m55455u(string2)) {
                        string2 = UUID.randomUUID().toString();
                        sharedPreferences.edit().putString("OT_GENERIC_PROFILE_IDENTIFIER", string2).apply();
                    }
                    str2 = string2;
                    c19593d.m55392a().edit().putString("OTT_DATA_SUBJECT_IDENTIFIER", str2).apply();
                    c19593d.m55392a().edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1).apply();
                } else {
                    String string3 = c19593d.m55392a().getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                    if (string3 != null) {
                        str2 = string3;
                    }
                }
                c19575b.f64868c = str2;
                c19575b.f64867b = jSONArray;
                c19575b.f64866a = jSONObject2.optString("RequestInformation");
                c19574a.f64864a = jSONObject2.optString("ConsentApi");
                c19574a.f64865b = c19575b;
                try {
                    new C19560m(context).m55223d(c19574a);
                    return;
                } catch (Exception unused) {
                    str = "could not construct consent logging data";
                }
            } else {
                str = "error while constructing consent payload";
            }
            OTLogger.m55341a(4, "AppDataParser", str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00ad  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m55189g(boolean r8, @androidx.annotation.NonNull android.content.SharedPreferences r9, @androidx.annotation.NonNull org.json.JSONObject r10, @androidx.annotation.NonNull android.content.Context r11, @androidx.annotation.NonNull com.onetrust.otpublishers.headless.Internal.Preferences.C19594e r12, boolean r13, boolean r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 552
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Internal.Helper.C19554g.m55189g(boolean, android.content.SharedPreferences, org.json.JSONObject, android.content.Context, com.onetrust.otpublishers.headless.Internal.Preferences.e, boolean, boolean):void");
    }

    /* renamed from: h */
    public void m55190h(boolean z14, @NonNull SharedPreferences sharedPreferences, @NonNull JSONObject jSONObject, @NonNull C19577d c19577d) throws JSONException {
        if (jSONObject.has("DomainData")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("DomainData");
            m55191i(z14, "culture data : ", jSONObject2.toString());
            sharedPreferences.edit().putString("OTT_CULTURE_DOMAIN_DATA", jSONObject2.toString()).apply();
            if (jSONObject2.has("LastReconsentDate") && c19577d.m55354e() == -1) {
                String string = !jSONObject2.isNull("LastReconsentDate") ? jSONObject2.get("LastReconsentDate").toString() : "";
                OTLogger.m55341a(4, "ShowBanner", "Initializing the last re-consent date to - " + string);
                if (C19598b.m55455u(string) || jSONObject2.isNull("LastReconsentDate")) {
                    c19577d.f64873b.edit().putString("OTT_LAST_RE_CONSENT_DATE", "0").apply();
                } else {
                    c19577d.m55351b(string);
                }
            }
            sharedPreferences.edit().putBoolean("IS_IAB2_V2_TEMPLATE_FLAG", C19598b.m55456w(jSONObject2.optString("IabType"))).apply();
        }
    }

    /* renamed from: i */
    public void m55191i(boolean z14, @NonNull String str, @NonNull String str2) {
        if (z14) {
            OTLogger.m55341a(3, "AppDataParser", str + str2);
        }
    }
}
