package com.onetrust.otpublishers.headless.Public.uiutils;

import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Helper.C19563p;
import com.onetrust.otpublishers.headless.Internal.Helper.C19568u;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19591b;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class OTVendorUtils {
    public static final String CONSENT_TYPE = "consent";
    public static final String LEGITIMATE_CONSENT_TYPE = "legIntStatus";

    /* renamed from: a */
    public ItemListener f65068a;

    /* renamed from: b */
    public JSONObject f65069b;

    /* renamed from: c */
    public JSONObject f65070c;

    /* renamed from: d */
    public JSONObject f65071d;

    /* renamed from: e */
    public JSONObject f65072e;

    /* renamed from: f */
    public JSONObject f65073f;

    /* renamed from: g */
    public JSONObject f65074g;
    public C19563p generalVendorStatus;

    /* renamed from: h */
    public JSONObject f65075h;

    /* renamed from: i */
    public JSONObject f65076i;

    public interface ItemListener {
        void onItemClick(@NonNull String str, boolean z14);
    }

    public OTVendorUtils(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        this.f65069b = new JSONObject();
        this.f65071d = new JSONObject();
        if (jSONObject != null) {
            this.f65069b = jSONObject;
        }
        if (jSONObject2 != null) {
            this.f65071d = jSONObject2;
        }
        if (jSONObject3 != null) {
            this.f65073f = jSONObject3;
            this.generalVendorStatus = new C19563p(jSONObject3);
        }
    }

    /* renamed from: a */
    public final JSONObject m55565a(@NonNull String str) {
        if (OTVendorListMode.IAB.equalsIgnoreCase(str)) {
            return this.f65074g;
        }
        if (OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
            return this.f65075h;
        }
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            return this.f65076i;
        }
        return null;
    }

    /* renamed from: b */
    public final JSONObject m55568b(@NonNull String str) {
        JSONObject jSONObjectM55565a = m55565a(str);
        if (jSONObjectM55565a == null) {
            if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
                return this.f65071d;
            }
            if (OTVendorListMode.IAB.equalsIgnoreCase(str)) {
                return this.f65069b;
            }
            if (OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
                return this.f65073f;
            }
        }
        return jSONObjectM55565a;
    }

    public void clearValues(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        this.f65069b = jSONObject;
        this.f65070c = null;
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        this.f65071d = jSONObject2;
        this.f65072e = null;
        if (this.f65073f == null) {
            this.f65073f = new JSONObject();
            this.generalVendorStatus.f64835a = new JSONObject();
        } else {
            this.f65073f = jSONObject3;
            this.generalVendorStatus.f64835a = jSONObject3;
        }
        this.generalVendorStatus.m55250b(null);
    }

    @NonNull
    public JSONObject getVendorListWithUserSelection(@NonNull String str) {
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            JSONObject jSONObject = this.f65072e;
            return jSONObject == null ? this.f65071d : jSONObject;
        }
        if (OTVendorListMode.IAB.equalsIgnoreCase(str)) {
            JSONObject jSONObject2 = this.f65070c;
            return jSONObject2 == null ? this.f65069b : jSONObject2;
        }
        C19563p c19563p = this.generalVendorStatus;
        JSONObject jSONObject3 = c19563p.f64836b;
        return jSONObject3 == null ? c19563p.f64835a : jSONObject3;
    }

    public JSONObject getVendorListWithUserSelectionWithoutFallback(@NonNull String str) {
        return OTVendorListMode.GOOGLE.equalsIgnoreCase(str) ? this.f65072e : OTVendorListMode.IAB.equalsIgnoreCase(str) ? this.f65070c : this.generalVendorStatus.f64836b;
    }

    @NonNull
    public JSONObject getVendorsByPurpose(@NonNull Map<String, String> map, JSONObject jSONObject) {
        String str;
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String strM55270s = C19568u.m55270s(entry.getKey());
                String value = entry.getValue();
                value.getClass();
                switch (value) {
                    case "IAB2V2_FEATURE":
                    case "IAB2_FEATURE":
                        str = "features";
                        break;
                    case "IAB2_PURPOSE":
                    case "IAB2V2_PURPOSE":
                        str = "purposes";
                        break;
                    case "IAB2V2_SPL_FEATURE":
                    case "IAB2_SPL_FEATURE":
                        str = "specialFeatures";
                        break;
                    case "IAB2V2_STACK":
                    case "IAB2_STACK":
                        str = "stacks";
                        break;
                    case "IAB2V2_SPL_PURPOSE":
                    case "IAB2_SPL_PURPOSE":
                        str = "specialPurposes";
                        break;
                    default:
                        str = null;
                        break;
                }
                if (str != null) {
                    try {
                        m55564a(jSONObject, jSONObject2, strM55270s, str);
                    } catch (Exception e14) {
                        OTLogger.m55341a(6, "VendorArray", "Vendors purpose list data error " + e14.getMessage());
                    }
                }
            }
        }
        return jSONObject2;
    }

    @NonNull
    public JSONObject getVendorsListObject(@NonNull String str) {
        return OTVendorListMode.GOOGLE.equalsIgnoreCase(str) ? this.f65071d : OTVendorListMode.IAB.equalsIgnoreCase(str) ? this.f65069b : this.f65073f;
    }

    public boolean isAllVendorEnabled(@NonNull JSONObject jSONObject) throws JSONException {
        String string;
        JSONArray jSONArrayNames = jSONObject.names();
        if (jSONArrayNames == null) {
            return false;
        }
        for (int i14 = 0; i14 < jSONArrayNames.length(); i14++) {
            try {
                string = jSONArrayNames.getString(i14);
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "OneTrust", "Vendor list data error " + e14.getMessage());
            }
            if ("0".equalsIgnoreCase(jSONObject.getJSONObject(string).getString(CONSENT_TYPE))) {
                OTLogger.m55341a(4, "VendorArray", "consent status 0 for vendorID = " + string);
                return false;
            }
            continue;
        }
        return true;
    }

    public void refreshList(@NonNull String str) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str) && (jSONObject2 = this.f65072e) != null) {
            this.f65071d = jSONObject2;
        } else if (!OTVendorListMode.IAB.equalsIgnoreCase(str) || (jSONObject = this.f65070c) == null) {
            this.f65073f = this.generalVendorStatus.f64836b;
        } else {
            this.f65069b = jSONObject;
        }
    }

    public void saveVendorConsentStatus(@NonNull SharedPreferences sharedPreferences, JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject != null) {
            sharedPreferences.edit().putString("OT_IAB_ACTIVE_VENDORLIST", jSONObject.toString()).apply();
        }
        if (jSONObject2 != null) {
            sharedPreferences.edit().putString("OT_GOOGLE_ACTIVE_VENDOR_LIST", jSONObject2.toString()).apply();
        }
        C19563p c19563p = this.generalVendorStatus;
        c19563p.getClass();
        OTLogger.m55341a(4, "GeneralVendors", "General Vendors saved as " + c19563p.f64835a);
        sharedPreferences.edit().putString("OT_GENERAL_VENDORS", c19563p.f64835a.toString()).apply();
    }

    public void setFilteredList(@NotNull String str, @NotNull JSONObject jSONObject, boolean z14) {
        if (OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
            this.f65075h = jSONObject;
        } else if (OTVendorListMode.IAB.equalsIgnoreCase(str)) {
            this.f65074g = jSONObject;
        } else if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            this.f65076i = jSONObject;
        }
        if (z14) {
            updateSelectAllButtonStatus(str);
        }
    }

    public void setSelectAllButtonListener(ItemListener itemListener) {
        this.f65068a = itemListener;
    }

    public void setVendorsListObject(@NonNull String str, @NonNull JSONObject jSONObject, boolean z14) {
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            this.f65071d = jSONObject;
        } else if (OTVendorListMode.IAB.equalsIgnoreCase(str)) {
            this.f65069b = jSONObject;
        } else {
            this.f65073f = jSONObject;
        }
        if (z14) {
            updateSelectAllButtonStatus(str);
        }
    }

    public void updateAllGeneralVendorState(boolean z14, @NonNull String str, @NonNull JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONArray jSONArrayNames;
        if (jSONObject2 == null || (jSONArrayNames = jSONObject2.names()) == null) {
            return;
        }
        for (int i14 = 0; i14 < jSONArrayNames.length(); i14++) {
            try {
                String string = jSONArrayNames.getString(i14);
                if (jSONObject.has(string)) {
                    JSONObject jSONObject3 = jSONObject.getJSONObject(string);
                    updateGeneralVendorsConsent(z14, str, jSONObject3);
                    jSONObject.put(string, jSONObject3);
                }
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "VendorArray", "error in reading string from JSONObject, error = " + e14.getMessage());
            }
        }
    }

    public void updateAllVendorState(boolean z14, @NonNull String str, @NonNull JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONArray jSONArrayNames;
        if (jSONObject2 == null || (jSONArrayNames = jSONObject2.names()) == null) {
            return;
        }
        for (int i14 = 0; i14 < jSONArrayNames.length(); i14++) {
            try {
                String string = jSONArrayNames.getString(i14);
                if (jSONObject.has(string)) {
                    JSONObject jSONObject3 = jSONObject.getJSONObject(string);
                    updateVendorsConsent(z14, str, jSONObject3);
                    jSONObject.put(string, jSONObject3);
                }
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "VendorArray", "error in reading string from JSONObject, error = " + e14.getMessage());
            }
        }
    }

    public void updateAllVendorsConsentLocal(@NonNull String str, boolean z14) {
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            updateAllVendorState(z14, CONSENT_TYPE, this.f65071d, m55568b(str));
            return;
        }
        boolean zEqualsIgnoreCase = OTVendorListMode.IAB.equalsIgnoreCase(str);
        JSONObject jSONObjectM55568b = m55568b(str);
        if (zEqualsIgnoreCase) {
            updateAllVendorState(z14, CONSENT_TYPE, this.f65069b, jSONObjectM55568b);
        } else {
            updateAllGeneralVendorState(z14, CONSENT_TYPE, this.generalVendorStatus.f64835a, jSONObjectM55568b);
        }
    }

    public void updateGeneralVendorsConsent(boolean z14, @NonNull String str, @NonNull JSONObject jSONObject) throws JSONException {
        if (jSONObject.getInt(str) <= -1 || jSONObject.getInt(str) == 2) {
            return;
        }
        jSONObject.putOpt(str, z14 ? "1" : "0");
    }

    public void updateSelectAllButtonStatus(@NonNull String str) {
        JSONObject jSONObjectM55565a = m55565a(str);
        if (OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
            if (jSONObjectM55565a == null) {
                jSONObjectM55565a = this.f65073f;
            }
        } else if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            if (jSONObjectM55565a == null) {
                jSONObjectM55565a = this.f65071d;
            }
        } else if (jSONObjectM55565a == null) {
            jSONObjectM55565a = this.f65069b;
        }
        ItemListener itemListener = this.f65068a;
        if (itemListener != null) {
            itemListener.onItemClick(str, isAllVendorEnabled(jSONObjectM55565a));
        }
    }

    public void updateVendorConsentStatus(@NonNull String str, @NonNull String str2, boolean z14) {
        try {
            if (!m55567a(str, str2, false)) {
                OTLogger.m55341a(6, "VendorArray", "Not updated consent for Vendor (" + str2 + "), Consent not configured for this vendor Id.");
                return;
            }
            OTLogger.m55341a(4, "VendorArray", "Vendor (" + str2 + ") consent updated to " + z14 + TypeaheadConstants.DOT_VALUE);
            m55566a(str, CONSENT_TYPE, str2, z14);
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "VendorArray", "JSON exception on category status map put call. Error msg = " + e14.getMessage());
        }
    }

    public void updateVendorConsentStatusBasedOnCategoryStatus(@NonNull String str, @NonNull String str2, @NonNull String str3, boolean z14, @NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK) throws JSONException {
        if (OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
            HashMap map = new HashMap();
            map.put(str2, "COOKIE");
            JSONObject jSONObject = new JSONObject(str3);
            if (jSONObject.has(str2)) {
                JSONArray jSONArray = jSONObject.getJSONArray(str2);
                for (int i14 = 0; i14 < jSONArray.length(); i14++) {
                    map.put(jSONArray.get(i14).toString(), "COOKIE");
                }
            }
            JSONArray jSONArrayNames = C19591b.m55388b(map, oTPublishersHeadlessSDK.getVendorListUI(OTVendorListMode.GENERAL)).names();
            if (jSONArrayNames != null) {
                for (int i15 = 0; i15 < jSONArrayNames.length(); i15++) {
                    oTPublishersHeadlessSDK.updateVendorConsent(str, jSONArrayNames.getString(i15), z14);
                }
            }
        }
    }

    public void updateVendorLegitInterest(@NonNull String str, @NonNull String str2, boolean z14) {
        try {
            if (!m55567a(str, str2, true)) {
                OTLogger.m55341a(6, "VendorArray", "Not updated LI for Vendor (" + str2 + "), LI not configured for this vendor Id.");
                return;
            }
            m55566a(str, LEGITIMATE_CONSENT_TYPE, str2, z14);
            OTLogger.m55341a(4, "VendorArray", "Vendor (" + str2 + ")  legit interest updated to " + z14 + TypeaheadConstants.DOT_VALUE);
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "VendorArray", "JSON exception on category status map put call. Error msg = " + e14.getMessage());
        }
    }

    public void updateVendorObjectLocalState(@NonNull String str) {
        if (OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
            if (getVendorListWithUserSelectionWithoutFallback(str) == null) {
                C19563p c19563p = this.generalVendorStatus;
                new JSONObject();
                c19563p.f64836b = c19563p.f64835a;
                return;
            }
            return;
        }
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            if (getVendorListWithUserSelectionWithoutFallback(str) == null) {
                this.f65072e = this.f65071d;
            }
        } else if (OTVendorListMode.IAB.equalsIgnoreCase(str) && getVendorListWithUserSelectionWithoutFallback(str) == null) {
            this.f65070c = this.f65069b;
        }
    }

    public void updateVendorsConsent(boolean z14, @NonNull String str, @NonNull JSONObject jSONObject) throws JSONException {
        if (jSONObject.getInt(str) > -1) {
            jSONObject.putOpt(str, z14 ? "1" : "0");
        }
    }

    /* renamed from: a */
    public static void m55562a(@NonNull JSONObject jSONObject, @NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull JSONObject jSONObject2, @NonNull JSONArray jSONArray) throws JSONException {
        if (jSONObject2.getJSONArray(str2).length() > 0) {
            for (int i14 = 0; i14 < jSONArray.length(); i14++) {
                if (jSONArray.getString(i14).equals(str)) {
                    jSONObject.put(str3, jSONObject2);
                }
            }
        }
    }

    @NonNull
    public static JSONObject getVendorsListObject(@NonNull JSONObject jSONObject, @NonNull String str) {
        return jSONObject.has(str) ? jSONObject.getJSONObject(str) : new JSONObject();
    }

    /* renamed from: a */
    public static void m55563a(@NonNull JSONObject jSONObject, @NonNull String str, @NonNull String str2, boolean z14) throws JSONException {
        if (!jSONObject.has(str2)) {
            OTLogger.m55341a(5, "VendorArray", "update state called for non rendered vendorId.");
            return;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject(str2);
        jSONObject2.putOpt(str, z14 ? "1" : "0");
        jSONObject.put(str2, jSONObject2);
    }

    /* renamed from: a */
    public final boolean m55567a(@NonNull String str, @NonNull String str2, boolean z14) {
        try {
            JSONObject vendorListWithUserSelection = getVendorListWithUserSelection(str);
            if (vendorListWithUserSelection.has(str2) && z14) {
                if (vendorListWithUserSelection.getJSONObject(str2).getInt(LEGITIMATE_CONSENT_TYPE) > -1) {
                    return true;
                }
            } else if (vendorListWithUserSelection.has(str2) && !z14 && vendorListWithUserSelection.getJSONObject(str2).getInt(CONSENT_TYPE) > -1) {
                return true;
            }
            return false;
        } catch (Exception e14) {
            OTLogger.m55341a(6, "VendorArray", "unable to get vendor status " + e14.getMessage());
            return false;
        }
    }

    /* renamed from: a */
    public static void m55564a(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull String str, @NonNull String str2) throws JSONException {
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObject3 = jSONObject.getJSONObject(next);
            Objects.requireNonNull(str2);
            if (str2.equals("purposes")) {
                JSONObject jSONObject4 = jSONObject2;
                String str3 = str;
                String str4 = str2;
                m55562a(jSONObject4, str3, str4, next, jSONObject3, jSONObject3.getJSONArray("purposes"));
                if (jSONObject3.getJSONArray("legIntPurposes").length() > 0 && jSONObject3.getInt(LEGITIMATE_CONSENT_TYPE) >= 0) {
                    for (int i14 = 0; i14 < jSONObject3.getJSONArray("legIntPurposes").length(); i14++) {
                        if (jSONObject3.getJSONArray("legIntPurposes").getString(i14).equals(str3)) {
                            jSONObject4.put(next, jSONObject3);
                        }
                    }
                }
                jSONObject2 = jSONObject4;
                str = str3;
                str2 = str4;
            } else {
                String str5 = str2;
                m55562a(jSONObject2, str, str5, next, jSONObject3, jSONObject3.getJSONArray(str5));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m55566a(@androidx.annotation.NonNull java.lang.String r6, @androidx.annotation.NonNull java.lang.String r7, @androidx.annotation.NonNull java.lang.String r8, boolean r9) throws org.json.JSONException {
        /*
            r5 = this;
            org.json.JSONObject r0 = r5.getVendorsListObject(r6)
            boolean r1 = r0.has(r8)
            java.lang.String r2 = "general"
            if (r1 == 0) goto L3d
            org.json.JSONObject r1 = r0.getJSONObject(r8)
            java.lang.String r3 = "consent"
            boolean r3 = r3.equalsIgnoreCase(r7)
            if (r3 == 0) goto L2e
            boolean r3 = r2.equalsIgnoreCase(r6)
            if (r3 == 0) goto L2e
            boolean r3 = r1.has(r7)
            if (r3 == 0) goto L45
            int r3 = r1.getInt(r7)
            r4 = 2
            if (r3 == r4) goto L45
            if (r9 == 0) goto L36
            goto L30
        L2e:
            if (r9 == 0) goto L36
        L30:
            java.lang.String r3 = "1"
        L32:
            r1.putOpt(r7, r3)
            goto L39
        L36:
            java.lang.String r3 = "0"
            goto L32
        L39:
            r0.put(r8, r1)
            goto L45
        L3d:
            java.lang.String r0 = "VendorArray"
            java.lang.String r1 = "update state called for non rendered vendorId."
            r3 = 5
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.m55341a(r3, r0, r1)
        L45:
            boolean r0 = r2.equalsIgnoreCase(r6)
            if (r0 == 0) goto L62
            org.json.JSONObject r6 = r5.getVendorListWithUserSelectionWithoutFallback(r6)
            if (r6 != 0) goto L5c
            com.onetrust.otpublishers.headless.Internal.Helper.p r6 = r5.generalVendorStatus
            org.json.JSONObject r7 = new org.json.JSONObject
            r7.<init>()
            org.json.JSONObject r7 = r6.f64835a
            r6.f64836b = r7
        L5c:
            com.onetrust.otpublishers.headless.Internal.Helper.p r5 = r5.generalVendorStatus
            r5.m55249a(r8, r9)
            return
        L62:
            java.lang.String r0 = "google"
            boolean r0 = r0.equalsIgnoreCase(r6)
            if (r0 == 0) goto L7a
            org.json.JSONObject r6 = r5.getVendorListWithUserSelectionWithoutFallback(r6)
            if (r6 != 0) goto L74
            org.json.JSONObject r6 = r5.f65071d
            r5.f65072e = r6
        L74:
            org.json.JSONObject r5 = r5.f65072e
            m55563a(r5, r7, r8, r9)
            return
        L7a:
            java.lang.String r0 = "iab"
            boolean r0 = r0.equalsIgnoreCase(r6)
            if (r0 == 0) goto L91
            org.json.JSONObject r6 = r5.getVendorListWithUserSelectionWithoutFallback(r6)
            if (r6 != 0) goto L8c
            org.json.JSONObject r6 = r5.f65069b
            r5.f65070c = r6
        L8c:
            org.json.JSONObject r5 = r5.f65070c
            m55563a(r5, r7, r8, r9)
        L91:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils.m55566a(java.lang.String, java.lang.String, java.lang.String, boolean):void");
    }
}
