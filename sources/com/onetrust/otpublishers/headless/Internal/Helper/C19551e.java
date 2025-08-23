package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import androidx.annotation.NonNull;
import com.activeandroid.annotation.Table;
import com.expedia.bookings.utils.ClientLogConstants;
import com.expedia.offline.events.ConstantsKt;
import com.google.android.gms.common.Scopes;
import com.onetrust.otpublishers.headless.Internal.C19596a;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Models.C19577d;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19594e;
import com.onetrust.otpublishers.headless.Internal.Preferences.SharedPreferencesC19595f;
import com.onetrust.otpublishers.headless.Public.Keys.OTBroadcastServiceKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABCCPAKeys;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import com.onetrust.otpublishers.headless.gpp.C19846b;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19830f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.Internal.Helper.e */
/* loaded from: classes11.dex */
public class C19551e {

    /* renamed from: a */
    public Context f64798a;

    /* renamed from: b */
    public final C19593d f64799b;

    /* renamed from: c */
    public final C19594e f64800c;

    /* renamed from: d */
    public final C19577d f64801d;

    /* renamed from: f */
    public JSONArray f64803f;

    /* renamed from: g */
    public JSONArray f64804g;

    /* renamed from: h */
    public boolean f64805h;

    /* renamed from: i */
    public C19555h f64806i = new C19555h();

    /* renamed from: e */
    public boolean f64802e = false;

    public C19551e(@NonNull Context context) {
        this.f64798a = context;
        this.f64799b = new C19593d(context, "OTT_DEFAULT_USER");
        this.f64800c = new C19594e(context);
        this.f64801d = new C19577d(context);
    }

    /* renamed from: D */
    public static void m55126D(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2) throws JSONException {
        m55127E(jSONObject, jSONObject2, "PcTextColor");
        m55127E(jSONObject, jSONObject2, "PcButtonColor");
        m55127E(jSONObject, jSONObject2, "PcButtonColor");
        m55127E(jSONObject, jSONObject2, "PcButtonTextColor");
        m55127E(jSONObject, jSONObject2, "PcBackgroundColor");
        m55127E(jSONObject, jSONObject2, "PcMenuColor");
        m55127E(jSONObject, jSONObject2, "PcMenuHighLightColor");
        m55127E(jSONObject, jSONObject2, "PcLinksTextColor");
        m55127E(jSONObject, jSONObject2, "OptanonLogo");
        m55134l(jSONObject, jSONObject2, "ShowCookieList");
        m55134l(jSONObject, jSONObject2, "PCShowCookieHost");
        m55134l(jSONObject, jSONObject2, "PCShowCookieDuration");
        m55134l(jSONObject, jSONObject2, "PCShowCookieType");
        m55134l(jSONObject, jSONObject2, "PCShowCookieCategory");
        m55127E(jSONObject, jSONObject2, "BConsentText");
        m55127E(jSONObject, jSONObject2, "BLegitInterestText");
        if (jSONObject2.has("PCShowCookieDescription") && !jSONObject2.isNull("PCShowCookieDescription")) {
            jSONObject.put("PCShowCookieDescription", jSONObject2.get("PCShowCookieDescription").toString());
        }
        m55127E(jSONObject, jSONObject2, "AllowHostOptOut");
        m55127E(jSONObject, jSONObject2, "IabLegalTextUrl");
        jSONObject.put("BConsentPurposesText", jSONObject2.optString("BConsentPurposesText", ""));
        jSONObject.put("BLegitimateInterestPurposesText", jSONObject2.optString("BLegitimateInterestPurposesText", ""));
        jSONObject.put("BSpecialFeaturesText", jSONObject2.optString("BSpecialFeaturesText", ""));
        jSONObject.put("BSpecialPurposesText", jSONObject2.optString("BSpecialPurposesText", ""));
        jSONObject.put("BFeaturesText", jSONObject2.optString("BFeaturesText", ""));
    }

    /* renamed from: E */
    public static void m55127E(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull String str) throws JSONException {
        if (jSONObject2.has(str)) {
            try {
                jSONObject.put(str, jSONObject2.getString(str));
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "OTData", "Error in appending pc data key. key = " + str + "Error message : " + e14.getMessage());
            }
        }
    }

    /* renamed from: I */
    public static void m55128I(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2) throws JSONException {
        m55127E(jSONObject, jSONObject2, "MainText");
        m55127E(jSONObject, jSONObject2, "MainInfoText");
        m55127E(jSONObject, jSONObject2, "AboutText");
        m55127E(jSONObject, jSONObject2, "AboutLink");
        m55127E(jSONObject, jSONObject2, "AlwaysActiveText");
        m55127E(jSONObject, jSONObject2, "VendorLevelOptOut");
        m55127E(jSONObject, jSONObject2, "PreferenceCenterPosition");
        m55127E(jSONObject, jSONObject2, "PreferenceCenterConfirmText");
        m55127E(jSONObject, jSONObject2, "VendorListText");
        m55127E(jSONObject, jSONObject2, "PCGrpDescLinkPosition");
        m55127E(jSONObject, jSONObject2, "ThirdPartyCookieListText");
        m55127E(jSONObject, jSONObject2, "PreferenceCenterManagePreferencesText");
        m55134l(jSONObject, jSONObject2, "ShowPreferenceCenterCloseButton");
        m55127E(jSONObject, jSONObject2, "CloseText");
        m55127E(jSONObject, jSONObject2, "AddLinksToCookiepedia");
        m55127E(jSONObject, jSONObject2, "CookieListEnabled");
        m55127E(jSONObject, jSONObject2, "Center");
        m55127E(jSONObject, jSONObject2, "Panel");
        m55127E(jSONObject, jSONObject2, "Popup");
        m55127E(jSONObject, jSONObject2, "List");
        m55127E(jSONObject, jSONObject2, "Tab");
        m55127E(jSONObject, jSONObject2, "PCFirstPartyCookieListText");
        m55127E(jSONObject, jSONObject2, "PCViewCookiesText");
        m55127E(jSONObject, jSONObject2, "PCenterBackText");
        m55127E(jSONObject, jSONObject2, "PCenterVendorsListText");
        m55127E(jSONObject, jSONObject2, "PCIABVendorsText");
        m55127E(jSONObject, jSONObject2, "PCenterViewPrivacyPolicyText");
        m55127E(jSONObject, jSONObject2, "PCenterClearFiltersText");
        m55127E(jSONObject, jSONObject2, "PCenterApplyFiltersText");
        m55127E(jSONObject, jSONObject2, "PCenterAllowAllConsentText");
        m55127E(jSONObject, jSONObject2, "PCenterRejectAllButtonText");
        m55134l(jSONObject, jSONObject2, "PCenterShowRejectAllButton");
        m55127E(jSONObject, jSONObject2, "ConfirmText");
        m55127E(jSONObject, jSONObject2, "PCenterCookiesListText");
        m55127E(jSONObject, jSONObject2, "PCenterCancelFiltersText");
        m55134l(jSONObject, jSONObject2, "PCenterEnableAccordion");
        m55134l(jSONObject, jSONObject2, "IsIabEnabled");
        m55127E(jSONObject, jSONObject2, "PCGrpDescType");
        m55127E(jSONObject, jSONObject2, "PCVendorFullLegalText");
        m55127E(jSONObject, jSONObject2, "IabType");
        m55127E(jSONObject, jSONObject2, "PCenterVendorListDescText");
        m55127E(jSONObject, jSONObject2, "PCPrivacyLinkActionAriaLabel");
        m55127E(jSONObject, jSONObject2, "PCLogoScreenReader");
        m55127E(jSONObject, jSONObject2, "PCDSIDCopyAriaLabel");
        m55127E(jSONObject, jSONObject2, "CloseText");
        m55127E(jSONObject, jSONObject2, "PCenterVendorListSearch");
        m55127E(jSONObject, jSONObject2, "PCenterCookieListSearch");
        m55127E(jSONObject, jSONObject2, "PCenterVendorListFilterAria");
        m55127E(jSONObject, jSONObject2, "PCenterCookieListFilterAria");
        m55127E(jSONObject, jSONObject2, "PCVendorListFilterUnselectedAriaLabel");
        m55127E(jSONObject, jSONObject2, "PCVendorListFilterSelectedAriaLabel");
        m55127E(jSONObject, jSONObject2, "PCIllusText");
        jSONObject.put("PCenterViewPrivacyPolicyText", jSONObject2.optString("PCenterViewPrivacyPolicyText", ""));
        jSONObject.put("PCenterVendorListLifespan", jSONObject2.optString("PCenterVendorListLifespan", ""));
        jSONObject.put("PCenterVendorListDisclosure", jSONObject2.optString("PCenterVendorListDisclosure", ""));
        jSONObject.put("PCenterVendorListNonCookieUsage", jSONObject2.optString("PCenterVendorListNonCookieUsage", ""));
        jSONObject.put("PCenterVendorListLifespanDay", jSONObject2.optString("PCenterVendorListLifespanDay", ""));
        jSONObject.put("PCenterVendorListLifespanDays", jSONObject2.optString("PCenterVendorListLifespanDays", ""));
        jSONObject.put("PCenterVendorListLifespanMonth", jSONObject2.optString("PCenterVendorListLifespanMonth", ""));
        jSONObject.put("PCenterVendorListLifespanMonths", jSONObject2.optString("PCenterVendorListLifespanMonths", ""));
        jSONObject.put("PCenterVendorListStorageIdentifier", jSONObject2.optString("PCenterVendorListStorageIdentifier", ""));
        jSONObject.put("PCenterVendorListStorageType", jSONObject2.optString("PCenterVendorListStorageType", ""));
        jSONObject.put("PCenterVendorListStorageDomain", jSONObject2.optString("PCenterVendorListStorageDomain", ""));
        jSONObject.put("PCenterVendorListStoragePurposes", jSONObject2.optString("PCenterVendorListStoragePurposes", ""));
        jSONObject.put("UseGoogleVendors", jSONObject2.optBoolean("UseGoogleVendors", false));
        jSONObject.put("PCVLSDomainsUsed", jSONObject2.optString("PCVLSDomainsUsed", ""));
        jSONObject.put("PCVLSUse", jSONObject2.optString("PCVLSUse", ""));
        jSONObject.put("PCVListDataDeclarationText", jSONObject2.optString("PCVListDataDeclarationText", ""));
        jSONObject.put("PCVListDataRetentionText", jSONObject2.optString("PCVListDataRetentionText", ""));
        jSONObject.put("PCVListStdRetentionText", jSONObject2.optString("PCVListStdRetentionText", ""));
        jSONObject.put("PCIABVendorLegIntClaimText", jSONObject2.optString("PCIABVendorLegIntClaimText", ""));
        jSONObject.put("SDKLanguageCode", C19568u.m55271x(jSONObject2));
        jSONObject.put("PCVendorsCountText", jSONObject2.optString("PCVendorsCountText", ""));
    }

    /* renamed from: a */
    public static int m55129a(@NonNull String str) {
        if ("OPT_OUT".equalsIgnoreCase(str) || "PENDING".equalsIgnoreCase(str) || "EXPIRED".equalsIgnoreCase(str) || "WITHDRAWN".equalsIgnoreCase(str)) {
            return 0;
        }
        return "ACTIVE".equalsIgnoreCase(str) ? 1 : -1;
    }

    /* renamed from: d */
    public static void m55130d(@NonNull String str, @NonNull JSONObject jSONObject) throws JSONException {
        boolean zEquals = str.equals("purposeLegitimateInterests");
        JSONObject jSONObject2 = jSONObject.getJSONObject(str);
        JSONArray jSONArrayNames = jSONObject2.names();
        if (jSONArrayNames != null) {
            for (int i14 = 0; i14 < jSONObject2.length(); i14++) {
                jSONObject2.put(jSONArrayNames.getString(i14), zEquals ? 1 : 0);
            }
            jSONObject.put(str, jSONObject2);
        }
    }

    /* renamed from: e */
    public static void m55131e(@NonNull JSONArray jSONArray, JSONArray jSONArray2) throws JSONException {
        for (int i14 = 0; i14 < jSONArray2.length(); i14++) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Name", jSONArray2.getJSONObject(i14).getString("Name"));
            jSONObject.put("SdkId", jSONArray2.getJSONObject(i14).getString("SdkId"));
            jSONObject.put("Description", jSONArray2.getJSONObject(i14).getString("Description"));
            jSONArray.put(jSONObject);
        }
    }

    /* renamed from: h */
    public static void m55132h(@NonNull JSONArray jSONArray, @NonNull JSONArray jSONArray2, @NonNull JSONObject jSONObject, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, int i14, @NonNull JSONObject jSONObject2, @NonNull JSONArray jSONArray3) throws JSONException {
        String strOptString;
        if (C19598b.m55455u(jSONArray2.getJSONObject(i14).optString("PurposeId"))) {
            strOptString = "OT_PURPOSE_ID_" + i14;
        } else {
            jSONObject2.put(Table.DEFAULT_ID_NAME, jSONArray2.getJSONObject(i14).optString("PurposeId"));
            jSONObject2.put("TransactionType", oTPublishersHeadlessSDK.getConsentStatusForGroupId(jSONArray2.getJSONObject(i14).optString("CustomGroupId"), jSONArray2.getJSONObject(i14).getString(ConstantsKt.STATUS)) == 0 ? "NOTGIVEN" : "CONFIRMED");
            jSONArray.put(jSONObject2);
            strOptString = jSONArray2.getJSONObject(i14).optString("PurposeId");
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(Table.DEFAULT_ID_NAME, jSONArray2.getJSONObject(i14).optString("PurposeId"));
            jSONObject3.put("TransactionType", jSONArray2.getJSONObject(i14).getString(ConstantsKt.STATUS).equals("inactive") ? "NOTGIVEN" : "CONFIRMED");
            jSONArray3.put(jSONObject3);
        }
        jSONObject.put(strOptString, jSONArray2.getJSONObject(i14).optString("CustomGroupId", ""));
    }

    /* renamed from: k */
    public static void m55133k(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2) throws JSONException {
        if (jSONObject2.has("IsIabEnabled") && jSONObject2.has("IabType")) {
            jSONObject.put("IsIabEnabled", jSONObject2.getBoolean("IsIabEnabled"));
            jSONObject.put("IabType", jSONObject2.getString("IabType"));
            if (!jSONObject2.getBoolean("IsIabEnabled") || "".equals(jSONObject2.getString("IabType"))) {
                return;
            }
            m55127E(jSONObject, jSONObject2, "BannerDPDTitle");
            if (!jSONObject2.has("BannerDPDDescription") || jSONObject2.isNull("BannerDPDDescription")) {
                return;
            }
            jSONObject.put("BannerDPDDescription", jSONObject2.get("BannerDPDDescription").toString());
        }
    }

    /* renamed from: l */
    public static void m55134l(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull String str) throws JSONException {
        if (jSONObject2.has(str)) {
            try {
                jSONObject.put(str, jSONObject2.getBoolean(str));
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "OTData", "Error in appending pc boolean data. key = " + str + "Error message : " + e14.getMessage());
            }
        }
    }

    /* renamed from: n */
    public static void m55135n(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull JSONObject jSONObject3, @NonNull String str) throws JSONException {
        jSONObject.put(str.toLowerCase(Locale.ENGLISH), -1);
        if (jSONObject3.getString(ConstantsKt.STATUS).contains("always")) {
            jSONObject2.put(str, jSONObject3.getString(ConstantsKt.STATUS));
        }
    }

    /* renamed from: q */
    public static boolean m55136q(@NonNull SharedPreferences sharedPreferences, @NonNull JSONObject jSONObject, boolean z14, @NonNull String str) {
        if (jSONObject.has(str) || z14) {
            return z14;
        }
        sharedPreferences.edit().putBoolean("OT_HAS_GROUP_CONFIG_CHANGED", true).apply();
        return true;
    }

    /* renamed from: w */
    public static boolean m55137w(@NonNull JSONObject jSONObject, @NonNull String str, @NonNull String str2, @NonNull String str3, boolean z14) throws JSONException {
        int iM55129a = m55129a(str2);
        if (iM55129a == -1 || iM55129a == jSONObject.getInt(str3)) {
            return z14;
        }
        OTLogger.m55341a(4, "OTData", "Status setting to " + iM55129a + ", groupID = " + str3 + ", purpose id = " + str);
        jSONObject.put(str3, iM55129a);
        return true;
    }

    /* renamed from: x */
    public static boolean m55138x(@NonNull JSONObject jSONObject, @NonNull String str, @NonNull String str2, boolean z14) throws JSONException {
        int iM55129a = m55129a(str2);
        if (!jSONObject.has(str) || iM55129a == -1 || iM55129a == jSONObject.getInt(str)) {
            return z14;
        }
        OTLogger.m55341a(4, "OTData", "Parent status setting to " + iM55129a + ", groupID = " + str);
        jSONObject.put(str, iM55129a);
        return true;
    }

    /* renamed from: A */
    public final void m55139A() throws JSONException {
        String string = this.f64799b.m55392a().getString("OTT_CONSENT_STATUS", "");
        String string2 = this.f64799b.m55392a().getString("OTT_ALWAYS_ACTIVE_GROUPS", "");
        String string3 = this.f64799b.m55392a().getString("OT_INTERNAL_SDK_STATUS_MAP", "");
        try {
            JSONObject jSONObject = new JSONObject();
            if (!C19598b.m55455u(string)) {
                jSONObject = new JSONObject(string);
            }
            if (!C19598b.m55455u(string2)) {
                JSONArray jSONArrayNames = new JSONObject(string2).names();
                if (!C19596a.m55427c(jSONArrayNames)) {
                    for (int i14 = 0; i14 < jSONArrayNames.length(); i14++) {
                        jSONObject.put(jSONArrayNames.getString(i14), 1);
                    }
                }
            }
            new C19556i(this.f64798a).m55204b(jSONObject);
            if (C19598b.m55455u(string3)) {
                return;
            }
            Context context = this.f64798a;
            JSONObject jSONObject2 = new JSONObject(string3);
            if (C19596a.m55428d(jSONObject2)) {
                return;
            }
            try {
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    int i15 = jSONObject2.getInt(next);
                    if (2 == i15) {
                        i15 = 1;
                    }
                    OTLogger.m55341a(4, "OTConsentChanges", "Sending " + next + " broadcast, value = " + i15);
                    Intent intent = new Intent(next);
                    intent.putExtra(OTBroadcastServiceKeys.EVENT_STATUS, i15);
                    intent.setPackage(context.getApplicationContext().getPackageName());
                    context.sendBroadcast(intent);
                }
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "OTConsentChanges", "error in broadcasting SDK status. err = " + e14.getMessage() + " changedConsents = " + jSONObject2.toString());
            }
        } catch (JSONException e15) {
            OTLogger.m55341a(6, "OTData", "error while broadcasting default consent values : " + e15.getMessage());
        }
    }

    /* renamed from: B */
    public final void m55140B(@NonNull JSONArray jSONArray, boolean z14, @NonNull JSONObject jSONObject) throws JSONException {
        for (int i14 = 0; i14 < jSONArray.length(); i14++) {
            m55150i(jSONArray, jSONObject, i14);
        }
        if (z14) {
            return;
        }
        this.f64799b.m55392a().edit().putString("OTT_CONSENT_STATUS", jSONObject.toString()).apply();
        String string = this.f64799b.m55392a().getString("OT_IAB_DEFAULT_AVL", "");
        if (C19598b.m55455u(string)) {
            return;
        }
        this.f64799b.m55392a().edit().putString("OT_IAB_ACTIVE_VENDORLIST", string).apply();
    }

    /* renamed from: C */
    public final void m55141C(@NonNull JSONObject jSONObject) throws JSONException {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        boolean z14;
        JSONObject jSONObject2 = jSONObject.getJSONObject("culture");
        if (jSONObject2.has(ClientLogConstants.MOBILE_DATA)) {
            JSONObject jSONObject3 = jSONObject2.getJSONObject(ClientLogConstants.MOBILE_DATA);
            if (!this.f64806i.m55202k(this.f64799b) || jSONObject3.optJSONObject("ccpaData").optBoolean("computeCCPA")) {
                return;
            }
            Context context = this.f64798a;
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            SharedPreferences sharedPreferencesM55392a = new C19593d(context, "OTT_DEFAULT_USER", false).m55392a();
            Boolean bool = Boolean.FALSE;
            if (C19573z.m55339y(sharedPreferencesM55392a.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
            SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (C19573z.m55339y(new C19593d(context, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                z14 = true;
            } else {
                sharedPreferencesC19595f = null;
                z14 = false;
            }
            new C19846b(context);
            if (z14) {
                sharedPreferences2 = sharedPreferencesC19595f;
            }
            if (!sharedPreferences2.getBoolean("OT_GPP_IS_ENABLED", false)) {
                defaultSharedPreferences.edit().remove(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING).apply();
                return;
            }
            SharedPreferences defaultSharedPreferences2 = PreferenceManager.getDefaultSharedPreferences(context);
            if (defaultSharedPreferences2.contains(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING)) {
                defaultSharedPreferences2.edit().remove(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING).apply();
            }
        }
    }

    /* renamed from: F */
    public boolean m55142F(@NonNull String str, boolean z14) {
        if (!z14) {
            return false;
        }
        try {
            if (m55159v(new JSONObject(str))) {
                return false;
            }
            new C19569v(this.f64798a).m55301j();
            return true;
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OTData", "Error while parsing ottWholeData, error = " + e14.getMessage());
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00fc  */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m55143G(@androidx.annotation.NonNull java.lang.String r17, boolean r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 497
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Internal.Helper.C19551e.m55143G(java.lang.String, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m55144H(@androidx.annotation.NonNull org.json.JSONObject r7) throws org.json.JSONException {
        /*
            r6 = this;
            java.lang.String r0 = "enableConsent"
            java.lang.String r1 = "general"
            java.lang.String r2 = "googleAd"
            java.lang.String r3 = "prompts"
            r4 = 0
            boolean r5 = r7.has(r3)     // Catch: org.json.JSONException -> L28
            if (r5 == 0) goto L4a
            org.json.JSONObject r7 = r7.getJSONObject(r3)     // Catch: org.json.JSONException -> L28
            boolean r3 = r7.has(r2)     // Catch: org.json.JSONException -> L28
            if (r3 == 0) goto L2a
            org.json.JSONObject r7 = r7.getJSONObject(r2)     // Catch: org.json.JSONException -> L28
            boolean r2 = r7.has(r1)     // Catch: org.json.JSONException -> L28
            if (r2 == 0) goto L2a
            org.json.JSONObject r7 = r7.getJSONObject(r1)     // Catch: org.json.JSONException -> L28
            goto L2b
        L28:
            r7 = move-exception
            goto L2f
        L2a:
            r7 = r4
        L2b:
            if (r7 == 0) goto L4a
            r4 = r7
            goto L4a
        L2f:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Error in  parse GoogleAddGeneralData , message = "
            r1.append(r2)
            java.lang.String r7 = r7.getMessage()
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            r1 = 4
            java.lang.String r2 = "AppDataParser"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.m55341a(r1, r2, r7)
        L4a:
            if (r4 == 0) goto L87
            boolean r7 = r4.has(r0)     // Catch: org.json.JSONException -> L6b
            if (r7 == 0) goto L87
            boolean r7 = r4.getBoolean(r0)     // Catch: org.json.JSONException -> L6b
            if (r7 == 0) goto L87
            android.content.Context r7 = r6.f64798a     // Catch: org.json.JSONException -> L6b
            boolean r7 = com.onetrust.otpublishers.headless.Internal.C19598b.m55458z(r7)     // Catch: org.json.JSONException -> L6b
            if (r7 == 0) goto L87
            com.onetrust.otpublishers.headless.Internal.Helper.s r7 = new com.onetrust.otpublishers.headless.Internal.Helper.s     // Catch: org.json.JSONException -> L6b
            r7.<init>()     // Catch: org.json.JSONException -> L6b
            android.content.Context r6 = r6.f64798a     // Catch: org.json.JSONException -> L6b
            r7.m55258e(r6, r4)     // Catch: org.json.JSONException -> L6b
            goto L87
        L6b:
            r6 = move-exception
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r0 = "Error on checking google add consent logging state. Error = "
            r7.append(r0)
            java.lang.String r6 = r6.getMessage()
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            r7 = 6
            java.lang.String r0 = "GoogleAdInfo"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.m55341a(r7, r0, r6)
        L87:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Internal.Helper.C19551e.m55144H(org.json.JSONObject):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0148 A[LOOP:1: B:40:0x0140->B:42:0x0148, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01b2  */
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m55145J(@androidx.annotation.NonNull org.json.JSONObject r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 695
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Internal.Helper.C19551e.m55145J(org.json.JSONObject):void");
    }

    @NonNull
    /* renamed from: b */
    public JSONArray m55146b(@NonNull List<String> list, @NonNull JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray2 = new JSONArray();
            for (int i14 = 0; i14 < jSONArray.length(); i14++) {
                try {
                    C19830f.m56070d(jSONArray, jSONArray2, i14, new JSONObject());
                } catch (JSONException e14) {
                    OTLogger.m55341a(6, "OTSDKListFilter", "Error on parsing Categories list. Error msg = " + e14.getMessage());
                }
            }
            for (int i15 = 0; i15 < jSONArray2.length(); i15++) {
                if (jSONArray2.getJSONObject(i15).has("CustomGroupId")) {
                    arrayList.add(jSONArray2.getJSONObject(i15).getString("CustomGroupId"));
                }
            }
        } catch (JSONException e15) {
            OTLogger.m55341a(6, "OTData", "error while computing all categories e:" + e15.toString());
        }
        if (list.isEmpty()) {
            list = arrayList;
        }
        JSONArray jSONArray3 = new JSONArray();
        for (int i16 = 0; i16 < list.size(); i16++) {
            try {
                m55149g(jSONArray, jSONArray3, list.get(i16).trim());
            } catch (JSONException e16) {
                OTLogger.m55341a(6, "OTData", "Error on parsing SDK list. Error msg = " + e16.getMessage());
            }
        }
        OTLogger.m55341a(3, "ContentValues", "getSDKList Final: " + jSONArray3);
        return jSONArray3;
    }

    /* renamed from: c */
    public void m55147c() {
        String string = this.f64799b.m55392a().getString("OTT_IAB_CONSENTABLE_PURPOSES", "");
        if (C19598b.m55455u(string)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            if (jSONObject.has("purposes")) {
                m55130d("purposes", jSONObject);
            }
            if (jSONObject.has("purposeLegitimateInterests")) {
                m55130d("purposeLegitimateInterests", jSONObject);
            }
            if (jSONObject.has("special_feature_opt_ins")) {
                m55130d("special_feature_opt_ins", jSONObject);
            }
            this.f64799b.m55392a().edit().putString("OTT_IAB_CONSENTABLE_PURPOSES", jSONObject.toString()).apply();
            OTLogger.m55341a(3, "OTData", "iab related values cleared on auto re-consent");
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OTData", "Error when setting IAB default values on auto reconsent," + e14.toString());
        }
    }

    /* renamed from: f */
    public final void m55148f(@NonNull JSONArray jSONArray, @NonNull JSONArray jSONArray2, int i14) throws JSONException {
        JSONObject jSONObject = jSONArray2.getJSONObject(i14);
        if (jSONObject.has("SubGroups")) {
            if (jSONObject.getBoolean("ShowInPopup")) {
                jSONArray.put(jSONObject);
                return;
            }
            return;
        }
        JSONObject jSONObject2 = jSONArray2.getJSONObject(i14);
        if (jSONObject2.getString("Type").equals("COOKIE") && jSONObject2.getString("Parent").isEmpty()) {
            if (jSONObject2.getJSONArray("FirstPartyCookies").length() <= 0) {
                return;
            }
        } else if (!jSONObject2.getBoolean("IsIabPurpose") || !jSONObject2.getString("Parent").isEmpty() || !jSONObject2.getBoolean("ShowInPopup") || !C19555h.m55197j(jSONObject2, this.f64805h)) {
            return;
        }
        jSONArray.put(jSONObject2);
    }

    /* renamed from: g */
    public void m55149g(@NonNull JSONArray jSONArray, @NonNull JSONArray jSONArray2, @NonNull String str) throws JSONException {
        for (int i14 = 0; i14 < jSONArray.length(); i14++) {
            JSONArray jSONArray3 = jSONArray.getJSONObject(i14).getJSONArray("FirstPartyCookies");
            String strOptString = jSONArray.getJSONObject(i14).optString("CustomGroupId", "");
            JSONObject jSONObject = jSONArray.getJSONObject(i14);
            if (strOptString.equals(str)) {
                m55131e(jSONArray2, jSONArray3);
                if (!jSONObject.has("SubGroups") || jSONObject.optBoolean("ShowSubgroup")) {
                    return;
                }
                for (int i15 = 0; i15 < jSONObject.getJSONArray("SubGroups").length(); i15++) {
                    m55131e(jSONArray2, jSONObject.getJSONArray("SubGroups").getJSONObject(i15).getJSONArray("FirstPartyCookies"));
                }
                return;
            }
            if (jSONObject.has("SubGroups") && !C19596a.m55427c(jSONObject.getJSONArray("SubGroups"))) {
                for (int i16 = 0; i16 < jSONObject.getJSONArray("SubGroups").length(); i16++) {
                    JSONObject jSONObject2 = jSONObject.getJSONArray("SubGroups").getJSONObject(i16);
                    if (str.equalsIgnoreCase(jSONObject2.optString("CustomGroupId", ""))) {
                        m55131e(jSONArray2, jSONObject2.getJSONArray("FirstPartyCookies"));
                    }
                }
            }
        }
    }

    /* renamed from: i */
    public void m55150i(@NonNull JSONArray jSONArray, @NonNull JSONObject jSONObject, int i14) throws JSONException {
        JSONObject jSONObject2 = jSONArray.getJSONObject(i14);
        boolean zEquals = jSONObject2.getString(ConstantsKt.STATUS).equals("inactive");
        int i15 = !zEquals ? 1 : 0;
        String strOptString = jSONObject2.optString("Parent");
        if (jSONObject2.getBoolean("IsIabPurpose") && jSONObject2.getBoolean("ShowInPopup") && C19555h.m55197j(jSONObject2, this.f64805h)) {
            jSONObject.put(jSONObject2.optString("CustomGroupId"), i15);
            boolean zM55406g = this.f64800c.m55406g(strOptString);
            if (C19598b.m55455u(strOptString) || !zEquals || zM55406g || strOptString.startsWith("IABV2") || strOptString.startsWith("IAB2V2") || strOptString.startsWith("ISFV2") || strOptString.startsWith("ISF2V2")) {
                return;
            }
            jSONObject.put(strOptString, i15);
        }
    }

    /* renamed from: j */
    public void m55151j(@NonNull JSONArray jSONArray, boolean z14, @NonNull JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject(this.f64799b.m55392a().getString("OTT_CONSENT_STATUS", "{}"));
            if (!z14) {
                m55147c();
                jSONObject = jSONObject2;
            }
            if (jSONArray.length() > 0) {
                m55140B(jSONArray, z14, jSONObject);
            }
        } catch (Exception e14) {
            OTLogger.m55341a(6, "OTData", "error while clearing IAB values on re-consent, err : " + e14.getMessage());
        }
        C19567t c19567t = new C19567t(this.f64798a);
        OTLogger.m55341a(3, "GoogleVendorHelper", "Resetting user consent on Google vendor list.");
        C19593d c19593d = new C19593d(c19567t.f64841a, "OTT_DEFAULT_USER");
        String string = c19593d.m55392a().getString("OT_GOOGLE_GVL_COMPLETE_OBJECT", null);
        JSONObject jSONObject3 = new JSONObject();
        if (C19598b.m55455u(string)) {
            return;
        }
        try {
            jSONObject3 = new JSONObject(string);
        } catch (JSONException e15) {
            OTLogger.m55341a(6, "GoogleVendorHelper", "Error on parsing google vendors on clearUserConsent, error = " + e15.getMessage());
        }
        c19567t.m55262c(c19567t.f64841a, c19593d, new JSONObject(), jSONObject3);
    }

    /* renamed from: m */
    public final void m55152m(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull JSONArray jSONArray, @NonNull JSONArray jSONArray2, @NonNull JSONObject jSONObject3, boolean z14, @NonNull JSONObject jSONObject4) throws JSONException {
        if (jSONObject3.has("CustomGroupId")) {
            String string = jSONObject3.getString("CustomGroupId");
            if (C19598b.m55455u(string)) {
                return;
            }
            m55135n(jSONObject, jSONObject4, jSONObject3, string);
            if (jSONObject3.has("SubGroups")) {
                JSONArray jSONArray3 = jSONObject3.getJSONArray("SubGroups");
                for (int i14 = 0; i14 < jSONArray3.length(); i14++) {
                    JSONObject jSONObject5 = jSONArray3.getJSONObject(i14);
                    if (jSONObject5.has("CustomGroupId")) {
                        m55135n(jSONObject, jSONObject4, jSONObject5, jSONObject5.getString("CustomGroupId"));
                    }
                }
            }
            if (z14 && jSONObject3.optString("Parent").isEmpty() && jSONObject3.getJSONArray("FirstPartyCookies").length() == 0 && !C19598b.m55455u(jSONObject3.optString("PurposeId"))) {
                JSONObject jSONObject6 = new JSONObject();
                String strOptString = jSONObject3.optString("PurposeId");
                String str = jSONObject3.optString(ConstantsKt.STATUS).contains("always") ? "NO_CHOICE" : new OTPublishersHeadlessSDK(this.f64798a).getConsentStatusForGroupId(jSONObject3.optString("CustomGroupId"), jSONObject3.optString(ConstantsKt.STATUS)) == 0 ? "NOTGIVEN" : "CONFIRMED";
                if (C19598b.m55455u(strOptString)) {
                    return;
                }
                for (int i15 = 0; i15 < jSONArray.length(); i15++) {
                    JSONObject jSONObject7 = jSONArray.getJSONObject(i15);
                    if (jSONObject7.has(Table.DEFAULT_ID_NAME) && strOptString.equalsIgnoreCase(jSONObject7.getString(Table.DEFAULT_ID_NAME))) {
                        return;
                    }
                }
                if (C19555h.m55197j(jSONObject3, this.f64805h)) {
                    jSONObject6.put(Table.DEFAULT_ID_NAME, strOptString);
                    jSONObject6.put("TransactionType", str);
                    if (!jSONObject3.optString(ConstantsKt.STATUS).contains("always")) {
                        jSONObject2.put(jSONObject3.optString("PurposeId"), string);
                    }
                    jSONArray.put(jSONObject6);
                    jSONArray2.put(jSONObject6);
                }
            }
        }
    }

    /* renamed from: o */
    public void m55153o(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull JSONObject jSONObject3, @NonNull JSONArray jSONArray) throws JSONException {
        jSONObject.getJSONObject("consentPayload").put("purposes", jSONArray);
        jSONObject2.getJSONObject("consentPayload").put("purposes", jSONArray);
        this.f64799b.m55392a().edit().putString("OTT_CONSENT_LOG_DATA", jSONObject.toString()).apply();
        this.f64799b.m55392a().edit().putString("OT_CL_DEFAULT_PAYLOAD", jSONObject2.toString()).apply();
        this.f64799b.m55392a().edit().putString("OTT_INTERNAL_PURPOSE_GROUP_MAP", jSONObject3.toString()).apply();
    }

    /* renamed from: p */
    public void m55154p(boolean z14) {
        OTLogger.m55341a(3, "ContentValues", "saveSyncNotificationShowFlag: " + z14);
        this.f64799b.m55392a().edit().putInt("OT_SHOW_SYNC_NOTIFICATION", z14 ? 12 : 10).apply();
    }

    /* renamed from: r */
    public boolean m55155r(@NonNull SharedPreferences sharedPreferences, @NonNull JSONObject jSONObject, boolean z14, JSONObject jSONObject2, String str) {
        if (str != null) {
            String strOptString = jSONObject2.optString(str.toLowerCase(Locale.ROOT));
            OTLogger.m55341a(3, "OTData", "hasGrpConfigChanged: group type - " + strOptString + "group -" + str);
            if (!C19598b.m55455u(strOptString) && !"BRANCH".equalsIgnoreCase(strOptString) && !strOptString.equalsIgnoreCase("IAB2_STACK") && !strOptString.equalsIgnoreCase("IAB2V2_STACK")) {
                return m55136q(sharedPreferences, jSONObject, z14, str);
            }
        }
        return z14;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(32:0|2|(32:4|(1:6)(1:7)|(1:9)|10|(3:19|20|(0)(2:24|(0)(1:28)))(4:14|(0)(1:18)|20|(1:22))|31|401|32|(8:34|386|35|(25:37|38|403|39|361|40|41|351|42|43|363|44|45|(2:365|47)(1:52)|53|(5:55|56|367|57|58)|370|72|(1:79)(1:76)|80|81|349|82|(1:84)|(1:90))(1:71)|64|370|72|(8:74|79|80|81|349|82|(0)|(2:88|90))(0))(1:95)|99|411|100|(1:102)|106|107|(2:388|109)|113|116|(3:405|118|(1:120))|124|382|125|(2:127|(18:129|130|395|131|132|415|133|134|357|135|(4:137|391|138|139)(1:144)|140|374|145|146|(2:148|(3:150|(1:152)|153))|156|(6:158|(4:160|161|369|162)(1:166)|(2:355|168)|376|172|(2:174|(5:176|177|178|(1:180)|181)))(0))(1:196))(0)|198|(1:202)|203|397|204|205|390|206|(30:208|209|240|(4:409|242|(1:244)|245)(1:245)|248|(7:380|250|251|353|252|(4:254|255|359|256)(1:262)|263)(1:268)|269|(3:384|271|(2:273|(2:275|276)(1:279))(1:281))(0)|282|(3:393|284|(1:286))|290|347|291|(2:293|(1:295))|299|(1:301)|302|(6:304|407|305|(3:308|309|306)|417|312)|(6:314|(1:316)|317|(1:319)(3:320|(0)(1:323)|324)|322|324)(1:325)|326|(1:328)(1:329)|330|(1:332)(1:333)|334|378|335|(1:339)|343|(1:345)|346)(40:212|213|413|214|215|399|216|(2:218|219)(3:222|(3:225|372|223)|418)|228|(1:232)|239|209|240|(0)(0)|248|(0)(0)|269|(0)(0)|282|(0)|290|347|291|(0)|299|(0)|302|(0)|(0)(0)|326|(0)(0)|330|(0)(0)|334|378|335|(2:337|339)|343|(0)|346))(1:30)|29|31|401|32|(0)(0)|99|411|100|(0)|106|107|(0)|113|116|(0)|124|382|125|(0)(0)|198|(2:200|202)|203|397|204|205|390|206|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x03cd, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0410, code lost:
    
        com.onetrust.otpublishers.headless.Internal.Log.OTLogger.m55341a(r2, r15, "Error on parsing preference center data. Error msg = " + r0.getMessage());
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x061b, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x061c, code lost:
    
        r9 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x06a0, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x06a1, code lost:
    
        r18 = r9;
        r23 = r11;
        r8 = r16;
        r16 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x0712, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x0713, code lost:
    
        r21 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x02bc, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x02bd, code lost:
    
        r16 = "DomainData";
        r15 = "OTData";
        r14 = r35;
        r26 = r2;
        r28 = "";
        r5 = "culture";
        r2 = 6;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x03c5 A[Catch: JSONException -> 0x03cd, TRY_LEAVE, TryCatch #33 {JSONException -> 0x03cd, blocks: (B:100:0x02e8, B:102:0x03c5, B:107:0x03d1, B:113:0x0400, B:112:0x03e0, B:109:0x03d7), top: B:411:0x02e8, inners: #21 }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x047e A[Catch: JSONException -> 0x061b, TryCatch #18 {JSONException -> 0x061b, blocks: (B:125:0x0473, B:127:0x047e, B:129:0x0488), top: B:382:0x0473 }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x061f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0651  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0691 A[Catch: JSONException -> 0x06a0, TryCatch #22 {JSONException -> 0x06a0, blocks: (B:206:0x068b, B:208:0x0691, B:212:0x06ab), top: B:390:0x068b }] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x06ab A[Catch: JSONException -> 0x06a0, TRY_LEAVE, TryCatch #22 {JSONException -> 0x06a0, blocks: (B:206:0x068b, B:208:0x0691, B:212:0x06ab), top: B:390:0x068b }] */
    /* JADX WARN: Removed duplicated region for block: B:245:0x074b  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0824  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0878  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x08d8 A[Catch: Exception -> 0x08ef, TryCatch #0 {Exception -> 0x08ef, blocks: (B:291:0x08cf, B:293:0x08d8, B:295:0x08e3), top: B:347:0x08cf }] */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0912  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0929  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0998  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0a0f  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0a25  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0a28  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0a32  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0a34  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0a43 A[Catch: JSONException -> 0x0a5a, TryCatch #16 {JSONException -> 0x0a5a, blocks: (B:335:0x0a38, B:337:0x0a43, B:339:0x0a4f), top: B:378:0x0a38 }] */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0ac0  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x077c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0839 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:388:0x03d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0883 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:405:0x044a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:409:0x073e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x022f A[Catch: Exception -> 0x0223, TryCatch #12 {Exception -> 0x0223, blocks: (B:72:0x0204, B:74:0x0210, B:76:0x021a, B:80:0x0234, B:79:0x022f), top: B:370:0x0204 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0257 A[Catch: Exception -> 0x026f, TryCatch #1 {Exception -> 0x026f, blocks: (B:82:0x024c, B:84:0x0257, B:88:0x0274, B:90:0x027c), top: B:349:0x024c }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02a8  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m55156s(@androidx.annotation.NonNull java.lang.String r31, com.onetrust.otpublishers.headless.Public.OTCallback r32, @androidx.annotation.NonNull com.onetrust.otpublishers.headless.Public.Response.OTResponse r33, @androidx.annotation.NonNull com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r34, boolean r35) {
        /*
            Method dump skipped, instructions count: 2765
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Internal.Helper.C19551e.m55156s(java.lang.String, com.onetrust.otpublishers.headless.Public.OTCallback, com.onetrust.otpublishers.headless.Public.Response.OTResponse, com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK, boolean):boolean");
    }

    /* renamed from: t */
    public final boolean m55157t(@NonNull String str, OTCallback oTCallback, @NonNull OTResponse oTResponse, boolean z14) {
        boolean zM55160y = false;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("domain")) {
                String strOptString = jSONObject.getJSONObject("domain").getJSONObject("ruleDetails").optString("type", "");
                C19555h c19555h = this.f64806i;
                C19593d c19593d = this.f64799b;
                c19555h.getClass();
                c19593d.m55392a().edit().putString("OT_TEMPLATE_TYPE", strOptString).apply();
                boolean zOptBoolean = jSONObject.getJSONObject("domain").optBoolean("AuthenticatedConsent");
                C19594e c19594e = this.f64800c;
                c19594e.getClass();
                OTLogger.m55341a(3, "authenticatedConsentFlow", "saveAuthenticatedConsentFlag = " + zOptBoolean);
                c19594e.f64930a.m55392a().edit().putBoolean("OT_AUTHENTICATED_CONSENT_SERVER_FLAG", zOptBoolean).apply();
            }
            if (!jSONObject.has("culture")) {
                return false;
            }
            zM55160y = m55160y(jSONObject, z14);
            m55141C(jSONObject);
            return zM55160y;
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OTData", "error in formatting ott data with err = " + e14.getMessage());
            return zM55160y;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0058 A[Catch: Exception -> 0x0032, TRY_LEAVE, TryCatch #2 {Exception -> 0x0032, blocks: (B:8:0x001c, B:10:0x002c, B:17:0x0052, B:19:0x0058, B:16:0x004d, B:15:0x0035), top: B:35:0x001c, outer: #1, inners: #0 }] */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m55158u(@androidx.annotation.NonNull java.lang.String r6, boolean r7) {
        /*
            r5 = this;
            java.lang.String r0 = "OneTrust"
            java.lang.String r1 = ""
            r2 = 0
            if (r7 == 0) goto Lb4
            r7 = 6
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: org.json.JSONException -> L99
            r3.<init>(r6)     // Catch: org.json.JSONException -> L99
            boolean r6 = r5.m55159v(r3)     // Catch: org.json.JSONException -> L99
            if (r6 == 0) goto Lb4
            android.content.Context r6 = r5.f64798a     // Catch: org.json.JSONException -> L99
            com.onetrust.otpublishers.headless.Internal.Preferences.d r3 = new com.onetrust.otpublishers.headless.Internal.Preferences.d     // Catch: org.json.JSONException -> L99
            java.lang.String r4 = "OTT_DEFAULT_USER"
            r3.<init>(r6, r4)     // Catch: org.json.JSONException -> L99
            android.content.SharedPreferences r6 = r3.m55392a()     // Catch: java.lang.Exception -> L32
            java.lang.String r3 = "OTT_CULTURE_DOMAIN_DATA"
            java.lang.String r6 = r6.getString(r3, r1)     // Catch: java.lang.Exception -> L32
            boolean r3 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r6)     // Catch: java.lang.Exception -> L32
            if (r3 != 0) goto L4d
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Exception -> L32 org.json.JSONException -> L34
            r3.<init>(r6)     // Catch: java.lang.Exception -> L32 org.json.JSONException -> L34
            goto L52
        L32:
            r6 = move-exception
            goto L5d
        L34:
            r6 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L32
            r3.<init>()     // Catch: java.lang.Exception -> L32
            java.lang.String r4 = "error while returning culture domain data, err: "
            r3.append(r4)     // Catch: java.lang.Exception -> L32
            java.lang.String r6 = r6.getMessage()     // Catch: java.lang.Exception -> L32
            r3.append(r6)     // Catch: java.lang.Exception -> L32
            java.lang.String r6 = r3.toString()     // Catch: java.lang.Exception -> L32
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.m55341a(r7, r0, r6)     // Catch: java.lang.Exception -> L32
        L4d:
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Exception -> L32
            r3.<init>()     // Catch: java.lang.Exception -> L32
        L52:
            int r6 = r3.length()     // Catch: java.lang.Exception -> L32
            if (r6 <= 0) goto L76
            java.lang.String r1 = r3.toString()     // Catch: java.lang.Exception -> L32
            goto L76
        L5d:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: org.json.JSONException -> L99
            r3.<init>()     // Catch: org.json.JSONException -> L99
            java.lang.String r4 = "empty data as SDK not yet initialized "
            r3.append(r4)     // Catch: org.json.JSONException -> L99
            java.lang.String r6 = r6.getMessage()     // Catch: org.json.JSONException -> L99
            r3.append(r6)     // Catch: org.json.JSONException -> L99
            java.lang.String r6 = r3.toString()     // Catch: org.json.JSONException -> L99
            r3 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.m55341a(r3, r0, r6)     // Catch: org.json.JSONException -> L99
        L76:
            boolean r6 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r1)     // Catch: org.json.JSONException -> L99
            if (r6 == 0) goto L7d
            return r2
        L7d:
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: org.json.JSONException -> L99
            r6.<init>(r1)     // Catch: org.json.JSONException -> L99
            com.onetrust.otpublishers.headless.Internal.Helper.e r0 = new com.onetrust.otpublishers.headless.Internal.Helper.e     // Catch: org.json.JSONException -> L99
            android.content.Context r5 = r5.f64798a     // Catch: org.json.JSONException -> L99
            r0.<init>(r5)     // Catch: org.json.JSONException -> L99
            java.lang.String r5 = "Groups"
            org.json.JSONArray r5 = r6.getJSONArray(r5)     // Catch: org.json.JSONException -> L99
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: org.json.JSONException -> L99
            r6.<init>()     // Catch: org.json.JSONException -> L99
            r0.m55151j(r5, r2, r6)     // Catch: org.json.JSONException -> L99
            r5 = 1
            return r5
        L99:
            r5 = move-exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r0 = "Error on cleanUpIabIfPurposeIfConsentExpired, error: "
            r6.append(r0)
            java.lang.String r5 = r5.getMessage()
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            java.lang.String r6 = "OTData"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.m55341a(r7, r6, r5)
        Lb4:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Internal.Helper.C19551e.m55158u(java.lang.String, boolean):boolean");
    }

    /* renamed from: v */
    public boolean m55159v(@NonNull JSONObject jSONObject) throws JSONException {
        if (!jSONObject.has(Scopes.PROFILE)) {
            return false;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject(Scopes.PROFILE);
        if (!jSONObject2.has("sync")) {
            return false;
        }
        JSONObject jSONObject3 = jSONObject2.getJSONObject("sync");
        if (jSONObject3.has("shouldShowBannerAsConsentExpired")) {
            return jSONObject3.getBoolean("shouldShowBannerAsConsentExpired");
        }
        return false;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(19:4|(3:6|(1:11)(1:10)|12)(1:14)|13|15|(1:20)(1:19)|21|(2:23|(11:25|(5:365|28|(6:30|369|31|(1:33)(1:36)|37|374)(2:39|373)|43|26)|371|44|(4:47|(5:375|49|(1:378)(2:53|(3:380|55|384)(2:379|56))|57|383)(1:382)|381|45)|376|58|(1:60)(1:62)|61|63|(2:64|(4:66|(2:68|(1:76)(7:72|73|74|75|161|(4:163|(1:168)(1:167)|169|(1:390)(2:177|391))(2:178|386)|179))(1:77)|78|(8:80|(1:82)(5:84|85|112|117|(1:159)(5:121|(2:123|(14:125|(1:127)(1:128)|129|(1:131)(1:132)|133|(3:136|(1:138)(1:139)|140)|141|(1:145)|146|74|75|161|(0)(0)|179)(1:147))(1:149)|148|150|(5:155|(1:157)(1:158)|161|(0)(0)|179)(5:154|75|161|(0)(0)|179)))|83|74|75|161|(0)(0)|179)(7:160|73|74|75|161|(0)(0)|179))(18:385|180|(1:182)(1:183)|(1:185)|186|(1:188)|189|190|194|(2:196|(18:198|(1:200)|201|(2:204|202)|392|205|(1:207)(1:208)|209|(10:212|(1:222)(6:216|(2:218|(2:220|235)(1:221))|237|(4:240|(1:397)(2:244|395)|245|238)|394|246)|223|(7:233|(1:236)|235|237|(1:238)|394|246)(1:225)|226|237|(1:238)|394|246|210)|393|247|(1:251)|252|(6:254|(1:256)(1:257)|258|(2:260|(6:262|(2:264|(1:268))|269|(1:271)|272|(1:274)))|275|(14:277|(1:279)(1:280)|281|(1:283)(1:284)|285|(4:288|(2:290|(2:292|(2:294|399)(1:402))(1:401))(1:400)|295|286)|398|296|(2:298|(2:300|(1:302)))|303|(3:305|(2:308|306)|403)|309|361|310)(0))|363|314|(1:316)|320)(1:321))(0)|322|(1:324)(5:325|367|326|(7:328|(1:330)(1:333)|(1:335)|336|(1:338)(1:339)|(1:341)|342)|343)|346|359|347|(1:351)|355|356)))(1:191))(1:193)|192|190|194|(0)(0)|322|(0)(0)|346|359|347|(2:349|351)|355|356) */
    /* JADX WARN: Code restructure failed: missing block: B:353:0x0c84, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:354:0x0c85, code lost:
    
        com.onetrust.otpublishers.headless.Internal.Log.OTLogger.m55341a(6, "AppDataParser", "error while formatting groups with err = " + r0.getMessage());
     */
    /* JADX WARN: Removed duplicated region for block: B:163:0x056f  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x05f3  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0774  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x088f  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0a3c  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0b2c  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0b4d  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0b6b  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m55160y(@androidx.annotation.NonNull org.json.JSONObject r54, boolean r55) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 3302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Internal.Helper.C19551e.m55160y(org.json.JSONObject, boolean):boolean");
    }

    /* renamed from: z */
    public boolean m55161z(boolean z14, boolean z15, boolean z16) {
        SharedPreferences.Editor editorPutBoolean;
        if (z16) {
            if (z14 && !z15) {
                m55147c();
                z14 = false;
            }
            this.f64799b.m55392a().edit().putBoolean("IS_IAB2_V2_TEMPLATE", true).apply();
            editorPutBoolean = this.f64799b.m55392a().edit().putBoolean("IS_IAB2_V0_TEMPLATE", false);
        } else {
            if (z14 && z15) {
                m55147c();
                z14 = false;
            }
            this.f64799b.m55392a().edit().putBoolean("IS_IAB2_V0_TEMPLATE", true).apply();
            editorPutBoolean = this.f64799b.m55392a().edit().putBoolean("IS_IAB2_V2_TEMPLATE", false);
        }
        editorPutBoolean.apply();
        return z14;
    }
}
