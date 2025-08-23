package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import androidx.annotation.NonNull;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Internal.C19596a;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19594e;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19660r;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.Internal.Helper.o */
/* loaded from: classes11.dex */
public class C19562o {

    /* renamed from: a */
    public String f64831a;

    /* renamed from: b */
    public String f64832b;

    /* renamed from: c */
    public String f64833c;

    /* renamed from: d */
    public Context f64834d;

    public C19562o(@NonNull Context context) {
        this.f64834d = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int m55246a(@androidx.annotation.NonNull org.json.JSONObject r0, boolean r1, int r2, @androidx.annotation.NonNull com.onetrust.otpublishers.headless.Internal.Preferences.C19594e r3, @androidx.annotation.NonNull com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r4) {
        /*
            if (r1 == 0) goto L3b
            boolean r1 = r3.m55404e(r0)
            if (r1 == 0) goto La
            r0 = 2
            return r0
        La:
            boolean r1 = com.onetrust.otpublishers.headless.Internal.C19596a.m55428d(r0)
            r2 = 1
            if (r1 != 0) goto L2d
            java.lang.String r1 = "CookiesCategoryIds"
            boolean r3 = r0.has(r1)
            if (r3 == 0) goto L2d
            org.json.JSONArray r0 = r0.getJSONArray(r1)
            int r1 = r0.length()
            if (r1 <= 0) goto L2d
            int r1 = r0.length()
            int r1 = r1 - r2
            java.lang.String r0 = r0.getString(r1)
            goto L2f
        L2d:
            java.lang.String r0 = ""
        L2f:
            boolean r1 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r0)
            if (r1 == 0) goto L36
            return r2
        L36:
            int r0 = r4.getConsentStatusForGroupId(r0)
            return r0
        L3b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Internal.Helper.C19562o.m55246a(org.json.JSONObject, boolean, int, com.onetrust.otpublishers.headless.Internal.Preferences.e, com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK):int");
    }

    /* renamed from: c */
    public static void m55247c(boolean z14, boolean z15, @NonNull C19594e c19594e) throws JSONException {
        String str;
        StringBuilder sb4;
        boolean zM55390c = c19594e.f64931b.m55390c();
        boolean zM55391d = c19594e.f64931b.m55391d();
        if (zM55390c && zM55391d) {
            JSONObject jSONObjectM55389a = c19594e.f64931b.m55389a();
            new JSONObject();
            JSONArray jSONArrayNames = jSONObjectM55389a.names();
            if (C19596a.m55427c(jSONArrayNames)) {
                jSONObjectM55389a = null;
            } else {
                for (int i14 = 0; i14 < jSONArrayNames.length(); i14++) {
                    String string = jSONArrayNames.getString(i14);
                    if (jSONObjectM55389a.has(string)) {
                        try {
                            JSONObject jSONObject = jSONObjectM55389a.getJSONObject(string);
                            int iOptInt = jSONObject.optInt(OTVendorUtils.CONSENT_TYPE, -1);
                            if (-1 != iOptInt && 2 != iOptInt) {
                                jSONObject.put(OTVendorUtils.CONSENT_TYPE, String.valueOf(z14 ? 1 : 0));
                                OTLogger.m55341a(4, "GeneralVendors", "Consent updated for Vendor: " + string + " as " + z14);
                            }
                        } catch (JSONException e14) {
                            sb4 = new StringBuilder();
                            sb4.append("error while updating Vendor status:");
                            sb4.append(e14);
                        }
                    } else {
                        sb4 = new StringBuilder();
                        sb4.append("Given Vendor ID ");
                        sb4.append(string);
                        sb4.append(" does not match with any existing vendors. Please check and pass the correct Vendor ID");
                    }
                    OTLogger.m55341a(6, "GeneralVendors", sb4.toString());
                }
            }
            if (z15) {
                OTLogger.m55341a(4, "GeneralVendors", "General Vendors saved as :" + jSONObjectM55389a);
                return;
            }
            if (jSONObjectM55389a == null) {
                return;
            }
            c19594e.f64931b.f64923a.m55392a().edit().putString("OT_GENERAL_VENDORS", jSONObjectM55389a.toString()).apply();
            str = "General Vendors saved as :" + jSONObjectM55389a;
        } else {
            if (zM55391d) {
                OTLogger.m55341a(3, "GeneralVendors", "General Vendors consent not saved : No Vendors configured");
                return;
            }
            str = "General Vendors consent not saved : Vendor Opt-out disabled from admin settings";
        }
        OTLogger.m55341a(4, "GeneralVendors", str);
    }

    @NonNull
    /* renamed from: b */
    public C19562o m55248b() {
        try {
            JSONObject jSONObjectM55677h = new C19660r(this.f64834d).m55677h();
            if (jSONObjectM55677h.has("generalVendors")) {
                JSONObject jSONObject = jSONObjectM55677h.getJSONObject("generalVendors");
                if (jSONObject.has(OTVendorListMode.GENERAL)) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject(OTVendorListMode.GENERAL);
                    this.f64831a = jSONObject2.optString(TextNodeElement.JSON_PROPERTY_TEXT);
                    this.f64833c = jSONObject2.optString("vendorListPrivacyPolicyText");
                    this.f64832b = jSONObject2.optString("vendorListLabelText");
                    return this;
                }
            }
            return this;
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "GeneralVendors", "Error while parsing General Vendor labels:" + e14);
            return this;
        }
    }
}
