package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.expedia.flights.shared.FlightsConstants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Models.C19577d;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19594e;
import com.onetrust.otpublishers.headless.Internal.Preferences.SharedPreferencesC19595f;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.Internal.Helper.u */
/* loaded from: classes11.dex */
public class C19568u {

    /* renamed from: a */
    public Context f64844a;

    public C19568u(@NonNull Context context) {
        this.f64844a = context;
    }

    @NonNull
    /* renamed from: h */
    public static JSONArray m55266h(@NonNull JSONArray jSONArray, int i14) {
        jSONArray.remove(i14);
        return jSONArray;
    }

    /* renamed from: l */
    public static void m55267l(@NonNull C19593d c19593d, @NonNull JSONObject jSONObject) {
        if (C19598b.m55455u(c19593d.m55392a().getString("OT_IAB_DEFAULT_AVL", ""))) {
            c19593d.m55392a().edit().putString("OT_IAB_DEFAULT_AVL", jSONObject.toString()).apply();
        }
    }

    /* renamed from: o */
    public static void m55268o(@NonNull String str, @NonNull JSONObject jSONObject) throws JSONException {
        OTLogger.m55341a(4, "IABHelper", str);
        JSONArray jSONArrayNames = jSONObject.names();
        if (jSONArrayNames != null) {
            for (int i14 = 0; i14 < jSONArrayNames.length(); i14++) {
                try {
                    String string = jSONArrayNames.getString(i14);
                    OTLogger.m55341a(4, "IABHelper", string + ": " + jSONObject.getString(string));
                } catch (JSONException e14) {
                    OTLogger.m55341a(5, "IABHelper", "error while logging IAB encoder details : " + e14.getMessage());
                }
            }
        }
    }

    /* renamed from: p */
    public static void m55269p(@NonNull JSONObject jSONObject, @NonNull String str, @NonNull String str2, @NonNull String str3) throws JSONException {
        JSONObject jSONObject2 = jSONObject.getJSONObject(str2);
        if (jSONObject2.has(str3)) {
            JSONArray jSONArray = jSONObject2.getJSONArray(str3);
            if (C19598b.m55439b(jSONArray, Integer.parseInt(str)) == -1) {
                jSONArray.put(str);
                jSONObject2.put(str3, jSONArray);
                jSONObject.put(str2, jSONObject2);
            }
        }
    }

    @NonNull
    /* renamed from: s */
    public static String m55270s(@NonNull String str) {
        try {
            return str.contains("_") ? str.split("_")[1] : "";
        } catch (Exception e14) {
            OTLogger.m55341a(6, "IABHelper", "error while getting the iab group id " + e14.getMessage());
            return "";
        }
    }

    @NonNull
    /* renamed from: x */
    public static String m55271x(@NonNull JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        if (!jSONObject.has("Language") || jSONObject.isNull("Language")) {
            return "en";
        }
        try {
            jSONObject2 = jSONObject.getJSONObject("Language");
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "IABHelper", "Error while getting lang, err" + e14.toString());
        }
        String strOptString = C19598b.m55455u(jSONObject2.optString("Culture")) ? "en" : jSONObject2.optString("Culture");
        return (strOptString.length() <= 2 || !strOptString.contains(FlightsConstants.MINUS_OPERATOR)) ? strOptString : strOptString.split(FlightsConstants.MINUS_OPERATOR)[0].toLowerCase(Locale.ENGLISH);
    }

    @NonNull
    /* renamed from: y */
    public static JSONObject m55272y(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject.has("publisher")) {
            JSONObject jSONObject3 = jSONObject.getJSONObject("publisher");
            if (jSONObject3.has("restrictions")) {
                return jSONObject3.getJSONObject("restrictions");
            }
        }
        return jSONObject2;
    }

    /* renamed from: a */
    public int m55273a(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull C19593d c19593d, boolean z14) {
        JSONObject jSONObject;
        boolean zM55352c;
        String string = c19593d.m55392a().getString("OTT_IAB_CONSENTABLE_PURPOSES", "");
        String string2 = new C19593d(this.f64844a, "OTT_DEFAULT_USER").m55392a().getString("OTT_CULTURE_DOMAIN_DATA", "");
        if (C19598b.m55455u(string2)) {
            jSONObject = new JSONObject();
        } else {
            try {
                jSONObject = new JSONObject(string2);
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "OneTrust", "error while returning culture domain data, err: " + e14.getMessage());
            }
        }
        try {
            zM55352c = new C19577d(this.f64844a).m55352c(jSONObject);
        } catch (JSONException e15) {
            OTLogger.m55341a(3, "IABHelper", "error on checking reconsent for IAB status, " + e15.toString());
            zM55352c = false;
        }
        boolean zEqualsIgnoreCase = AppMeasurementSdk.ConditionalUserProperty.ACTIVE.equalsIgnoreCase(str3);
        try {
            JSONObject jSONObject2 = new JSONObject(string);
            if (jSONObject2.getJSONObject(str2).has(str)) {
                return !zM55352c ? jSONObject2.getJSONObject(str2).getInt(str) : zEqualsIgnoreCase ? 1 : 0;
            }
            if (z14) {
                return zEqualsIgnoreCase ? 1 : 0;
            }
            return -1;
        } catch (JSONException e16) {
            OTLogger.m55341a(3, "IABHelper", "unable to get iab consent status" + e16.toString());
            return zEqualsIgnoreCase ? 1 : 0;
        }
    }

    /* renamed from: b */
    public String m55274b() {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        String str;
        Context context = this.f64844a;
        boolean z14 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (C19573z.m55339y(new C19593d(context, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z14 = true;
            sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            sharedPreferencesC19595f = null;
        }
        if (z14) {
            sharedPreferences = sharedPreferencesC19595f;
        }
        String string = sharedPreferences.getString("OT_IAB_ACTIVE_VENDORLIST", "");
        if (C19598b.m55455u(string)) {
            str = "Vendor List is empty";
        } else {
            str = "Saved IAB Active Vendor List : " + string;
        }
        OTLogger.m55341a(3, "IABHelper", str);
        return string;
    }

    @NonNull
    /* renamed from: c */
    public final String m55275c(@NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK, @NonNull Map<String, String> map) {
        JSONObject vendorsByPurpose = !map.isEmpty() ? oTPublishersHeadlessSDK.getOtVendorUtils().getVendorsByPurpose(map, oTPublishersHeadlessSDK.getVendorListUI(OTVendorListMode.IAB)) : null;
        return vendorsByPurpose != null ? String.valueOf(vendorsByPurpose.length()) : "";
    }

    @NonNull
    /* renamed from: d */
    public String m55276d(@NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK, @NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2) throws JSONException {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        String strOptString = jSONObject.optString("CustomGroupId");
        try {
            if (!jSONObject.optString("Type").equalsIgnoreCase("IAB2_STACK") && !jSONObject.optString("Type").equalsIgnoreCase("IAB2V2_STACK") && jSONObject.getBoolean("IsIabPurpose")) {
                map.put(strOptString, jSONObject.optString("Type", ""));
            }
            if (jSONObject.has("SubGroups")) {
                JSONArray jSONArray = jSONObject.getJSONArray("SubGroups");
                int length = jSONArray.length();
                for (int i14 = 0; i14 < length; i14++) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i14);
                    if (jSONObject3.getBoolean("IsIabPurpose")) {
                        map.put(jSONObject3.getString("CustomGroupId"), jSONObject3.getString("Type"));
                        map2.put(jSONObject3.getString("CustomGroupId"), jSONObject3.getString("Type"));
                    }
                }
            }
            if (!map2.isEmpty()) {
                for (Map.Entry entry : map2.entrySet()) {
                    HashMap map3 = new HashMap();
                    map3.put((String) entry.getKey(), (String) entry.getValue());
                    jSONObject2.put((String) entry.getKey(), m55275c(oTPublishersHeadlessSDK, map3));
                }
            }
            return m55275c(oTPublishersHeadlessSDK, map);
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "IABHelper", "error in parsing vendor list link on setCategoriesForVendorList, returning empty string." + e14.getMessage());
            return "";
        }
    }

    @NonNull
    /* renamed from: e */
    public Date m55277e(@NonNull C19593d c19593d) {
        Date dateM55443f = C19598b.m55443f(null);
        SharedPreferences.Editor editorEdit = c19593d.m55392a().edit();
        editorEdit.putString("OT_IAB_TCStr_LastUpdated", dateM55443f.toString());
        editorEdit.putLong("OT_IAB_TC_STR_LAST_UPDATED_IN_MILLISECONDS", dateM55443f.getTime()).apply();
        OTLogger.m55341a(3, "IABHelper", "Tc string updating date timestamp = " + dateM55443f.getTime());
        return dateM55443f;
    }

    @NonNull
    /* renamed from: f */
    public Date m55278f(@NonNull C19593d c19593d, Date date) {
        SharedPreferences.Editor editorEdit = c19593d.m55392a().edit();
        editorEdit.putString("OT_IAB_TCStr_Created", date.toString());
        editorEdit.putLong("OT_IAB_TC_STR_CREATED_IN_MILLISECONDS", date.getTime()).apply();
        OTLogger.m55341a(3, "IABHelper", "Tc string Created date timestamp = " + date.getTime());
        return date;
    }

    /* renamed from: g */
    public JSONArray m55279g(@NonNull String str) throws JSONException, NumberFormatException {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        boolean z14;
        JSONObject jSONObject;
        int i14;
        JSONArray jSONArray;
        JSONArray jSONArray2 = new JSONArray();
        JSONArray jSONArray3 = new JSONArray();
        Context context = this.f64844a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (C19573z.m55339y(new C19593d(context, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z14 = true;
        } else {
            sharedPreferencesC19595f = null;
            z14 = false;
        }
        if (z14) {
            sharedPreferences = sharedPreferencesC19595f;
        }
        String string = sharedPreferences.getString("OTT_CULTURE_DOMAIN_DATA", "");
        if (C19598b.m55455u(string)) {
            jSONObject = new JSONObject();
        } else {
            try {
                jSONObject = new JSONObject(string);
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "OneTrust", "error while returning culture domain data, err: " + e14.getMessage());
            }
        }
        try {
            boolean zM55087g = new C19543a().m55087g(jSONObject);
            JSONObject jSONObject2 = new JSONObject(m55274b());
            for (int i15 = 0; i15 < jSONObject2.length(); i15++) {
                String string2 = jSONObject2.names().get(i15).toString();
                JSONObject jSONObject3 = jSONObject2.getJSONObject(string2);
                if (C19598b.m55455u(str)) {
                    if (jSONObject3.getInt(OTVendorUtils.CONSENT_TYPE) == 1) {
                        i14 = Integer.parseInt(string2);
                        jSONArray = jSONArray2;
                        jSONArray.put(i14);
                    }
                } else if (jSONObject3.getInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE) == 1 || (jSONObject3.getJSONArray("purposes").length() == 0 && jSONObject3.getJSONArray("legIntPurposes").length() == 0 && jSONObject3.getJSONArray("specialPurposes").length() > 0 && zM55087g)) {
                    i14 = Integer.parseInt(string2);
                    jSONArray = jSONArray3;
                    jSONArray.put(i14);
                }
            }
        } catch (Exception e15) {
            OTLogger.m55341a(6, "IABHelper", "error in getting vendor ids : " + e15.getMessage());
        }
        OTLogger.m55341a(3, "IABHelper", "vendor consent " + jSONArray2.toString() + "vendor legInt " + jSONArray3.toString());
        return C19598b.m55455u(str) ? jSONArray2 : jSONArray3;
    }

    /* renamed from: i */
    public JSONArray m55280i(@NonNull JSONObject jSONObject) {
        JSONArray jSONArray = new JSONArray();
        for (int i14 = 0; i14 < jSONObject.length(); i14++) {
            try {
                if (jSONObject.getInt(jSONObject.names().get(i14).toString()) != 0) {
                    jSONArray.put(Integer.parseInt(jSONObject.names().get(i14).toString()));
                }
            } catch (Exception e14) {
                OTLogger.m55341a(6, "IABHelper", "error in getting purpose ids : " + e14.getMessage());
            }
        }
        OTLogger.m55341a(3, "IABHelper", "purposes consent " + jSONArray.toString());
        return jSONArray;
    }

    /* renamed from: j */
    public JSONObject m55281j(@NonNull Context context, boolean z14) throws JSONException {
        String str;
        JSONObject jSONObject;
        C19593d c19593d;
        C19594e c19594e;
        int i14;
        SharedPreferencesC19595f sharedPreferencesC19595f;
        boolean z15;
        try {
            C19593d c19593d2 = new C19593d(context, "OTT_DEFAULT_USER");
            int i15 = c19593d2.m55392a().getInt("OT_IAB_TCFPOLICY_VERSION", 0);
            int i16 = c19593d2.m55392a().getInt("OT_DOMAIN_DATA_IAB_VENDOR_LIST_VERSION", 0);
            int i17 = c19593d2.m55392a().getInt("OT_IAB_PURPOSEONETREATMENT", 1);
            Date dateM55277e = m55277e(c19593d2);
            jSONObject = null;
            try {
                Date dateM55278f = m55278f(c19593d2, dateM55277e);
                JSONObject jSONObject2 = new JSONObject(c19593d2.m55392a().getString("OTT_IAB_CONSENTABLE_PURPOSES", ""));
                C19594e c19594e2 = new C19594e(context);
                JSONObject jSONObjectM55415p = c19594e2.m55415p();
                if (i16 == 0) {
                    C19543a.m55081c(context, c19593d2, jSONObjectM55415p);
                    c19593d = c19593d2;
                    c19594e = c19594e2;
                    i14 = c19593d.m55392a().getInt("OT_DOMAIN_DATA_IAB_VENDOR_LIST_VERSION", 0);
                } else {
                    c19593d = c19593d2;
                    c19594e = c19594e2;
                    i14 = i16;
                }
                JSONObject jSONObjectM55411l = c19594e.m55411l();
                String strM55271x = m55271x(jSONObjectM55411l);
                try {
                    JSONObject jSONObjectM55272y = m55272y(jSONObjectM55411l);
                    boolean zM55397D = c19594e.m55397D();
                    String strM55440c = C19598b.m55440c(zM55397D);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("Version", 2);
                    jSONObject3.put("Created", dateM55278f);
                    jSONObject3.put("LastUpdated", dateM55277e);
                    jSONObject3.put("CmpId", Integer.parseInt(jSONObjectM55415p.getJSONObject(strM55440c).getString("cmpId")));
                    jSONObject3.put("CmpVersion", Integer.parseInt(jSONObjectM55415p.getJSONObject(strM55440c).getString("cmpVersion")));
                    jSONObject3.put("ConsentScreen", Integer.parseInt(jSONObjectM55415p.getJSONObject(strM55440c).getString("consentScreen")));
                    jSONObject3.put("ConsentLanguage", strM55271x);
                    jSONObject3.put("PublisherCC", jSONObjectM55411l.optString("PublisherCC"));
                    jSONObject3.put("VendorListVersion", i14);
                    jSONObject3.put("TcfPolicyVersion", i15);
                    jSONObject3.put("PurposesConsent", m55280i(jSONObject2.getJSONObject("purposes")));
                    jSONObject3.put("PurposesLITransparency", m55287t(jSONObject2.getJSONObject("purposeLegitimateInterests")));
                    jSONObject3.put("SpecialFeatureOptins", m55289v(jSONObject2.getJSONObject("special_feature_opt_ins")));
                    jSONObject3.put("VendorConsents", m55279g(""));
                    jSONObject3.put("VendorLegitimateInterest", m55279g("legInt"));
                    jSONObject3.put("OOBVendorsAllowed", new JSONArray());
                    jSONObject3.put("DisclosedVendors", new JSONArray());
                    jSONObject3.put("AllowedVendors", new JSONArray());
                    jSONObject3.put("NumCustomPurposes", 0);
                    jSONObject3.put("CustomPurposesConsent", new JSONArray());
                    jSONObject3.put("CustomPurposesLITransparency", new JSONArray());
                    jSONObject3.put("PurposeOneTreatment", i17);
                    jSONObject3.put("IsServiceSpecific", 1);
                    jSONObject3.put("UseNonStandardStacks", jSONObjectM55411l.optBoolean("UseNonStandardStacks") ? 1 : 0);
                    SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    if (C19573z.m55339y(new C19593d(context, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                        sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z15 = true;
                    } else {
                        sharedPreferencesC19595f = null;
                        z15 = false;
                    }
                    if (z15) {
                        sharedPreferences = sharedPreferencesC19595f;
                    }
                    jSONObject3.put("gdprApplies", sharedPreferences.getBoolean("IS_IAB2_TEMPLATE", false) ? 1 : 0);
                    str = "IABHelper";
                    try {
                        OTLogger.m55341a(4, str, "PublisherRestrictions = " + jSONObjectM55272y);
                        jSONObject3.put("PublisherRestrictions", jSONObjectM55272y);
                        int iM55290w = m55290w(m55274b());
                        OTLogger.m55341a(4, str, "maxVendorIDFromVendorList = " + iM55290w);
                        jSONObject3.put("maxVendorIDFromVendorList", iM55290w);
                        m55268o("IAB Encoder Input : ", jSONObject3);
                        OTLogger.m55341a(4, str, "IAB Encoded String : " + C19548c0.m55103b(zM55397D).m55115f(jSONObject3, context));
                        m55268o("IAB Encoded Output : ", C19548c0.m55103b(zM55397D).m55117p(context));
                        c19593d.m55392a().edit().putBoolean("OT_SAVED_TC_STRING_TYPE_DEFAULT", z14).apply();
                        return null;
                    } catch (Exception e14) {
                        e = e14;
                        OTLogger.m55341a(6, str, "error while constructing IAB encoder input " + e.getMessage());
                        return jSONObject;
                    }
                } catch (Exception e15) {
                    e = e15;
                    str = "IABHelper";
                }
            } catch (Exception e16) {
                e = e16;
                str = "IABHelper";
            }
        } catch (Exception e17) {
            e = e17;
            str = "IABHelper";
            jSONObject = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0136 A[Catch: Exception -> 0x007b, TryCatch #0 {Exception -> 0x007b, blocks: (B:3:0x0019, B:7:0x005a, B:11:0x0075, B:19:0x00a2, B:20:0x00ae, B:26:0x00d7, B:27:0x00f6, B:24:0x00b9, B:28:0x00fb, B:30:0x010d, B:32:0x0113, B:34:0x011f, B:36:0x0125, B:38:0x0130, B:40:0x0149, B:42:0x01aa, B:44:0x01da, B:47:0x01ef, B:57:0x0211, B:61:0x021d, B:65:0x0227, B:67:0x025c, B:68:0x025f, B:70:0x0281, B:50:0x01f6, B:52:0x0200, B:39:0x0136, B:16:0x007f, B:18:0x009d), top: B:74:0x0019, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01da A[Catch: Exception -> 0x007b, TryCatch #0 {Exception -> 0x007b, blocks: (B:3:0x0019, B:7:0x005a, B:11:0x0075, B:19:0x00a2, B:20:0x00ae, B:26:0x00d7, B:27:0x00f6, B:24:0x00b9, B:28:0x00fb, B:30:0x010d, B:32:0x0113, B:34:0x011f, B:36:0x0125, B:38:0x0130, B:40:0x0149, B:42:0x01aa, B:44:0x01da, B:47:0x01ef, B:57:0x0211, B:61:0x021d, B:65:0x0227, B:67:0x025c, B:68:0x025f, B:70:0x0281, B:50:0x01f6, B:52:0x0200, B:39:0x0136, B:16:0x007f, B:18:0x009d), top: B:74:0x0019, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x025c A[Catch: Exception -> 0x007b, TryCatch #0 {Exception -> 0x007b, blocks: (B:3:0x0019, B:7:0x005a, B:11:0x0075, B:19:0x00a2, B:20:0x00ae, B:26:0x00d7, B:27:0x00f6, B:24:0x00b9, B:28:0x00fb, B:30:0x010d, B:32:0x0113, B:34:0x011f, B:36:0x0125, B:38:0x0130, B:40:0x0149, B:42:0x01aa, B:44:0x01da, B:47:0x01ef, B:57:0x0211, B:61:0x021d, B:65:0x0227, B:67:0x025c, B:68:0x025f, B:70:0x0281, B:50:0x01f6, B:52:0x0200, B:39:0x0136, B:16:0x007f, B:18:0x009d), top: B:74:0x0019, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0281 A[Catch: Exception -> 0x007b, TRY_LEAVE, TryCatch #0 {Exception -> 0x007b, blocks: (B:3:0x0019, B:7:0x005a, B:11:0x0075, B:19:0x00a2, B:20:0x00ae, B:26:0x00d7, B:27:0x00f6, B:24:0x00b9, B:28:0x00fb, B:30:0x010d, B:32:0x0113, B:34:0x011f, B:36:0x0125, B:38:0x0130, B:40:0x0149, B:42:0x01aa, B:44:0x01da, B:47:0x01ef, B:57:0x0211, B:61:0x021d, B:65:0x0227, B:67:0x025c, B:68:0x025f, B:70:0x0281, B:50:0x01f6, B:52:0x0200, B:39:0x0136, B:16:0x007f, B:18:0x009d), top: B:74:0x0019, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m55282k(@androidx.annotation.NonNull android.content.Context r22, @androidx.annotation.NonNull java.lang.String r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 689
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Internal.Helper.C19568u.m55282k(android.content.Context, java.lang.String):void");
    }

    /* renamed from: m */
    public final void m55283m(@NonNull C19593d c19593d, boolean z14, @NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull JSONObject jSONObject3, @NonNull String str) throws JSONException {
        String str2;
        boolean z15;
        boolean z16;
        if (jSONObject3.length() > 0) {
            OTLogger.m55341a(3, "IABHelper", "domain id contains overridden vendors");
            JSONArray jSONArrayNames = jSONObject3.names();
            if (jSONArrayNames != null) {
                for (int i14 = 0; i14 < jSONArrayNames.length(); i14++) {
                    String string = jSONArrayNames.getString(i14);
                    if (jSONObject2.has(string)) {
                        JSONObject jSONObject4 = jSONObject3.getJSONObject(string);
                        if (jSONObject4.getBoolean(AppMeasurementSdk.ConditionalUserProperty.ACTIVE)) {
                            JSONObject jSONObject5 = jSONObject2.getJSONObject(string);
                            if (jSONObject4.has("disabledCP") && jSONObject5.has("purposes")) {
                                JSONArray jSONArray = jSONObject4.getJSONArray("disabledCP");
                                JSONArray jSONArray2 = jSONObject5.getJSONArray("purposes");
                                z15 = false;
                                for (int i15 = 0; i15 < jSONArray.length(); i15++) {
                                    int iM55439b = C19598b.m55439b(jSONArray2, jSONArray.getInt(i15));
                                    if (iM55439b > -1) {
                                        jSONArray2 = m55266h(jSONArray2, iM55439b);
                                        z15 = true;
                                    }
                                }
                                if (z15) {
                                    jSONObject5.put("purposes", jSONArray2);
                                }
                            } else {
                                z15 = false;
                            }
                            if (jSONObject4.has("disabledLIP") && jSONObject5.has("legIntPurposes")) {
                                JSONArray jSONArray3 = jSONObject4.getJSONArray("disabledLIP");
                                JSONArray jSONArray4 = jSONObject5.getJSONArray("legIntPurposes");
                                z16 = false;
                                for (int i16 = 0; i16 < jSONArray3.length(); i16++) {
                                    int iM55439b2 = C19598b.m55439b(jSONArray4, jSONArray3.getInt(i16));
                                    if (iM55439b2 > -1) {
                                        jSONArray4 = m55266h(jSONArray4, iM55439b2);
                                        z16 = true;
                                    }
                                }
                                if (z16) {
                                    jSONObject5.put("legIntPurposes", jSONArray4);
                                }
                            } else {
                                z16 = false;
                            }
                            if (z15 || z16) {
                                jSONObject2.put(string, jSONObject5);
                            }
                        } else {
                            jSONObject2.remove(string);
                        }
                    }
                }
                m55286r(jSONObject2, jSONObject, jSONObject3, str, z14);
            }
            OTLogger.m55341a(4, "IABHelper", "IAB TCF Active Vendor list, applied overridden  vendors rules : " + jSONObject2.length() + " " + jSONObject2);
            str2 = "IAB TCF Active Vendor list,  applied toggle state : " + jSONObject2.length() + " " + jSONObject2;
        } else {
            OTLogger.m55341a(3, "IABHelper", "domain id using global vendor list");
            m55286r(jSONObject2, jSONObject, jSONObject3, str, z14);
            str2 = "IAB TCF Active Vendor list : " + jSONObject2.length() + " " + jSONObject2.toString();
        }
        OTLogger.m55341a(4, "IABHelper", str2);
        c19593d.m55392a().edit().putString("OT_IAB_ACTIVE_VENDORLIST", jSONObject2.toString()).apply();
        m55267l(c19593d, jSONObject2);
    }

    /* renamed from: n */
    public void m55284n(@NonNull C19594e c19594e, @NonNull JSONArray jSONArray) throws JSONException {
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = new OTPublishersHeadlessSDK(this.f64844a);
        JSONObject jSONObject = new JSONObject();
        for (int i14 = 0; i14 < jSONArray.length(); i14++) {
            try {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i14);
                jSONObject.put(jSONObject2.getString("CustomGroupId"), m55276d(oTPublishersHeadlessSDK, jSONObject2, jSONObject));
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "IAB2V2Flow", "Error on parsing vendor count for categories : " + e14.getMessage());
            }
        }
        JSONObject vendorListUI = oTPublishersHeadlessSDK.getVendorListUI(OTVendorListMode.IAB);
        if (vendorListUI != null) {
            try {
                jSONObject.put("activeIabVendorsCount", String.valueOf(vendorListUI.length()));
            } catch (JSONException e15) {
                OTLogger.m55341a(6, "IAB2V2Flow", "Error on setting active vendors count : " + e15.getMessage());
            }
        }
        OTLogger.m55341a(3, "IAB2V2Flow", "Setting vendorCountForCategoryString = " + jSONObject);
        c19594e.f64930a.m55392a().edit().putString("OT_VENDOR_COUNT_FOR_CATEGORIES", jSONObject.toString()).apply();
    }

    /* renamed from: q */
    public final void m55285q(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2) throws JSONException {
        JSONArray jSONArrayNames;
        String str;
        if (jSONObject.length() > 0) {
            OTLogger.m55341a(3, "IABHelper", "domain id contains publisher restriction.");
            JSONArray jSONArrayNames2 = jSONObject.names();
            if (jSONArrayNames2 != null) {
                for (int i14 = 0; i14 < jSONArrayNames2.length(); i14++) {
                    String string = jSONArrayNames2.getString(i14);
                    JSONObject jSONObject3 = jSONObject.getJSONObject(string);
                    if (jSONObject3.length() != 0 && (jSONArrayNames = jSONObject3.names()) != null) {
                        for (int i15 = 0; i15 < jSONArrayNames.length(); i15++) {
                            String string2 = jSONArrayNames.getString(i15);
                            int i16 = jSONObject3.getInt(string2);
                            if (i16 != 0) {
                                if (i16 == 1) {
                                    if (jSONObject2.has(string2)) {
                                        str = "purposes";
                                        m55269p(jSONObject2, string, string2, str);
                                    }
                                } else if (i16 == 2 && jSONObject2.has(string2)) {
                                    str = "legIntPurposes";
                                    m55269p(jSONObject2, string, string2, str);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e0 A[PHI: r7
  0x00e0: PHI (r7v25 int) = (r7v30 int), (r7v31 int) binds: [B:34:0x00de, B:21:0x009d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0129 A[PHI: r7
  0x0129: PHI (r7v10 int) = (r7v42 int), (r7v43 int), (r7v44 int) binds: [B:68:0x017f, B:64:0x016e, B:50:0x0127] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0182 A[PHI: r7
  0x0182: PHI (r7v8 int) = (r7v48 int), (r7v49 int), (r7v50 int) binds: [B:68:0x017f, B:64:0x016e, B:50:0x0127] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m55286r(@androidx.annotation.NonNull org.json.JSONObject r17, @androidx.annotation.NonNull org.json.JSONObject r18, @androidx.annotation.NonNull org.json.JSONObject r19, @androidx.annotation.NonNull java.lang.String r20, boolean r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Internal.Helper.C19568u.m55286r(org.json.JSONObject, org.json.JSONObject, org.json.JSONObject, java.lang.String, boolean):void");
    }

    /* renamed from: t */
    public JSONArray m55287t(@NonNull JSONObject jSONObject) {
        JSONArray jSONArray = new JSONArray();
        for (int i14 = 0; i14 < jSONObject.length(); i14++) {
            try {
                if (jSONObject.getInt(jSONObject.names().get(i14).toString()) != 0) {
                    jSONArray.put(Integer.parseInt(jSONObject.names().get(i14).toString()));
                }
            } catch (Exception e14) {
                OTLogger.m55341a(6, "IABHelper", "error in getting legInt ids : " + e14.getMessage());
            }
        }
        OTLogger.m55341a(3, "IABHelper", "legInt consent " + jSONArray.toString());
        return jSONArray;
    }

    /* renamed from: u */
    public String m55288u(@NonNull String str) {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        Context context = this.f64844a;
        boolean z14 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (C19573z.m55339y(new C19593d(context, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z14 = true;
            sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            sharedPreferencesC19595f = null;
        }
        if (z14) {
            sharedPreferences = sharedPreferencesC19595f;
        }
        try {
            JSONObject jSONObject = new JSONObject(sharedPreferences.getString("OT_IAB_PURPOSE_TYPES", ""));
            if (jSONObject.has(str)) {
                OTLogger.m55341a(3, "IABHelper", "IAB type of " + str + ": " + jSONObject.getString(str));
                return jSONObject.getString(str);
            }
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "IABHelper", "Error while getting IAB type of updated group : " + e14.getMessage());
        }
        return "";
    }

    /* renamed from: v */
    public JSONArray m55289v(@NonNull JSONObject jSONObject) {
        JSONArray jSONArray = new JSONArray();
        for (int i14 = 0; i14 < jSONObject.length(); i14++) {
            try {
                if (jSONObject.getInt(jSONObject.names().get(i14).toString()) != 0) {
                    jSONArray.put(Integer.parseInt(jSONObject.names().get(i14).toString()));
                }
            } catch (Exception e14) {
                OTLogger.m55341a(6, "IABHelper", "error in getting specialFeatureOptIns ids : " + e14.getMessage());
            }
        }
        OTLogger.m55341a(3, "IABHelper", "specialFeatureOptIns consent " + jSONArray.toString());
        return jSONArray;
    }

    /* renamed from: w */
    public int m55290w(String str) throws NumberFormatException {
        OTLogger.m55341a(3, "IABHelper", "active vendorList = " + str);
        int i14 = 0;
        if (C19598b.m55455u(str)) {
            return 0;
        }
        JSONArray jSONArrayNames = new JSONObject(str).names();
        if (jSONArrayNames != null) {
            int i15 = 0;
            while (i14 < jSONArrayNames.length()) {
                int i16 = Integer.parseInt(jSONArrayNames.getString(i14));
                if (i16 > i15) {
                    i15 = i16;
                }
                i14++;
            }
            i14 = i15;
        }
        OTLogger.m55341a(4, "IABHelper", "maximumVendorId = " + i14);
        return i14;
    }

    /* renamed from: z */
    public boolean m55291z(@NonNull String str) {
        boolean z14 = false;
        if (!C19598b.m55455u(m55288u(str)) && (m55288u(str).equals("purposes") || m55288u(str).equals("special_feature_opt_ins"))) {
            z14 = true;
        }
        OTLogger.m55341a(3, "IABHelper", "IAB group " + str + " : " + z14);
        return z14;
    }
}
