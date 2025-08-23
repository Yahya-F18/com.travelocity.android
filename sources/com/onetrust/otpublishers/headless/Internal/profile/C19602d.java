package com.onetrust.otpublishers.headless.Internal.profile;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Helper.C19560m;
import com.onetrust.otpublishers.headless.Internal.Helper.C19567t;
import com.onetrust.otpublishers.headless.Internal.Helper.C19568u;
import com.onetrust.otpublishers.headless.Internal.Helper.C19573z;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Network.C19584g;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProfileSyncParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTRenameProfileParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTSdkParams;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseType;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.Internal.profile.d */
/* loaded from: classes11.dex */
public class C19602d {

    /* renamed from: a */
    public final C19593d f64943a;

    /* renamed from: b */
    public final C19600b f64944b;

    /* renamed from: c */
    public final Context f64945c;

    public C19602d(@NonNull Context context) {
        this.f64945c = context;
        C19593d c19593d = new C19593d(context, "OTT_DEFAULT_USER", false);
        this.f64943a = c19593d;
        this.f64944b = new C19600b(context, c19593d);
    }

    /* renamed from: h */
    public static boolean m55477h(@NonNull String str, @NonNull C19593d c19593d) throws JSONException {
        String string = c19593d.m55392a().getString("OT_MULTI_PROFILE_ID_MAP", null);
        JSONArray jSONArray = new JSONArray();
        if (!C19598b.m55455u(string)) {
            try {
                jSONArray = new JSONArray(string);
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "MultiprofileConsent", "Error on getting multi-profile id maps. Error = " + e14.getMessage());
            }
        }
        String lowerCase = str.toLowerCase(Locale.US);
        if (m55478j(jSONArray, lowerCase)) {
            return false;
        }
        OTLogger.m55341a(3, "MultiprofileConsent", "Adding profileID " + lowerCase + " to the profile map.");
        jSONArray.put(lowerCase);
        String string2 = c19593d.m55392a().getString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", null);
        JSONObject jSONObject = string2 != null ? new JSONObject(string2) : new JSONObject();
        String string3 = c19593d.m55392a().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
        if (!lowerCase.equalsIgnoreCase(string3)) {
            string3 = UUID.randomUUID().toString();
        }
        jSONObject.put(lowerCase, string3);
        c19593d.m55392a().edit().putString("OT_MULTI_PROFILE_ID_MAP", jSONArray.toString()).apply();
        c19593d.m55392a().edit().putString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", jSONObject.toString()).apply();
        return true;
    }

    /* renamed from: j */
    public static boolean m55478j(@NonNull JSONArray jSONArray, @NonNull String str) {
        return -1 != m55479k(jSONArray, str);
    }

    /* renamed from: k */
    public static int m55479k(@NonNull JSONArray jSONArray, @NonNull String str) {
        String lowerCase = str.toLowerCase(Locale.US);
        for (int i14 = 0; i14 < jSONArray.length(); i14++) {
            if (lowerCase.equalsIgnoreCase(jSONArray.getString(i14))) {
                return i14;
            }
        }
        return -1;
    }

    /* renamed from: a */
    public String m55480a(OTSdkParams oTSdkParams) {
        OTProfileSyncParams otProfileSyncParams;
        if (oTSdkParams != null && (otProfileSyncParams = oTSdkParams.getOtProfileSyncParams()) != null) {
            String identifier = otProfileSyncParams.getIdentifier();
            if (!C19598b.m55455u(identifier)) {
                return identifier;
            }
            if (identifier != null && identifier.isEmpty()) {
                return m55493q();
            }
        }
        return this.f64943a.m55392a().getString("OTT_DATA_SUBJECT_IDENTIFIER", null);
    }

    /* renamed from: b */
    public void m55481b() {
        C19593d c19593d = new C19593d(this.f64945c, "OTT_DEFAULT_USER", false);
        String string = c19593d.m55392a().getString("OT_MULTI_PROFILE_DELETE_ID", null);
        if (string == null || C19598b.m55455u(string)) {
            return;
        }
        try {
            m55486g(string);
            OTLogger.m55341a(4, "authenticatedConsentFlow", "Deleting the old profile : " + string);
            c19593d.m55392a().edit().remove("OT_MULTI_PROFILE_DELETE_ID").apply();
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "authenticatedConsentFlow", "Error on profile delete : " + string + " , error = " + e14.getMessage());
        }
    }

    /* renamed from: c */
    public final void m55482c(@NonNull String str, @NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        C19593d c19593d = new C19593d(this.f64945c, "OTT_DEFAULT_USER", false);
        Context context = this.f64945c;
        new C19584g(context).m55374p(null, C19573z.m55319e(c19593d), null, null, oTPublishersHeadlessSDK, false);
        new C19568u(context).m55282k(context, c19593d.m55392a().getString("OT_IAB_GLOBAL_VENDORLIST", ""));
        new C19567t(context).m55263d(context, c19593d.m55392a().getString("OT_GOOGLE_GVL_COMPLETE_OBJECT", null));
        OTLogger.m55341a(4, "MultiprofileConsent", "The user’s profile has been switched successfully. Profile switched to : " + str);
    }

    /* renamed from: d */
    public final void m55483d(@NonNull String str, @NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK, OTCallback oTCallback) {
        OTLogger.m55341a(3, "MultiprofileConsent", "Switch profile with data download failed, so switching profile without data download now.");
        m55482c(str, oTPublishersHeadlessSDK);
        if (oTCallback != null) {
            oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 9, this.f64945c.getResources().getString(C19617R.string.ott_data_parsed_with_existing_data), ""));
        }
    }

    /* renamed from: e */
    public boolean m55484e(@NonNull OTRenameProfileParams oTRenameProfileParams) {
        boolean z14;
        String string;
        String oldProfileID = oTRenameProfileParams.getOldProfileID();
        if (C19598b.m55455u(oldProfileID)) {
            OTLogger.m55341a(5, "OneTrust", "Empty oldProfileID passed,  using the generic profile Id as oldProfileID.");
            oldProfileID = m55491o();
            oTRenameProfileParams = OTRenameProfileParams.OTRenameProfileParamsBuilder.newInstance().setOldProfileID(oldProfileID).setNewProfileID(oTRenameProfileParams.getNewProfileID()).setIdentifierType(oTRenameProfileParams.getIdentifierType()).build();
        }
        String newProfileID = oTRenameProfileParams.getNewProfileID();
        if (C19598b.m55455u(oldProfileID)) {
            OTLogger.m55341a(5, "OneTrust", "Empty oldProfileID passed,  and no Active profile exist. Rename profile failed.");
        } else {
            if (!C19598b.m55455u(newProfileID)) {
                z14 = true;
                string = this.f64943a.m55392a().getString("OT_MULTI_PROFILE_ID_MAP", null);
                if (z14 && !C19598b.m55455u(string)) {
                    try {
                        return m55485f(oTRenameProfileParams, string);
                    } catch (JSONException e14) {
                        OTLogger.m55341a(6, "MultiprofileConsent", "JSON error on renameProfile. Error = " + e14.getMessage());
                    }
                }
                return false;
            }
            OTLogger.m55341a(5, "OneTrust", "Empty newProfileID passed,  Please pass a valid user ID to update.");
        }
        z14 = false;
        string = this.f64943a.m55392a().getString("OT_MULTI_PROFILE_ID_MAP", null);
        if (z14) {
            return m55485f(oTRenameProfileParams, string);
        }
        return false;
    }

    /* renamed from: f */
    public final boolean m55485f(@NonNull OTRenameProfileParams oTRenameProfileParams, String str) throws JSONException {
        boolean z14;
        boolean z15;
        JSONArray jSONArray = new JSONArray(str);
        String oldProfileID = oTRenameProfileParams.getOldProfileID();
        String newProfileID = oTRenameProfileParams.getNewProfileID();
        if (m55478j(jSONArray, oldProfileID)) {
            z14 = true;
        } else {
            OTLogger.m55341a(5, "MultiprofileConsent", "No user profile found with ID " + oldProfileID + ". Please pass a valid user ID to update");
            z14 = false;
        }
        if (m55478j(jSONArray, newProfileID)) {
            OTLogger.m55341a(5, "MultiprofileConsent", "Two users cannot have the same user ID " + newProfileID + ". Thus, pass a unique user ID");
            z15 = false;
        } else {
            z15 = true;
        }
        if (z14 && z15) {
            OTLogger.m55341a(5, "MultiprofileConsent", "Renaming profile ID from  " + oldProfileID + " , to " + newProfileID + " .");
            String strM55491o = m55491o();
            String strM55498v = m55498v();
            C19593d c19593d = this.f64943a;
            String string = c19593d.m55392a().getString("OT_MULTI_PROFILE_ID_MAP", null);
            JSONArray jSONArray2 = new JSONArray();
            if (!C19598b.m55455u(string)) {
                try {
                    jSONArray2 = new JSONArray(string);
                } catch (JSONException e14) {
                    OTLogger.m55341a(6, "MultiprofileConsent", "Error on getting multi-profile id maps. Error = " + e14.getMessage());
                }
            }
            Locale locale = Locale.US;
            String lowerCase = newProfileID.toLowerCase(locale);
            if (!m55478j(jSONArray2, lowerCase)) {
                String strM55492p = m55492p(oldProfileID.toLowerCase(locale));
                m55489m(oldProfileID);
                OTLogger.m55341a(3, "MultiprofileConsent", "Adding profileID " + lowerCase + " to the profile map.");
                jSONArray2.put(lowerCase);
                String string2 = c19593d.m55392a().getString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", null);
                JSONObject jSONObject = string2 != null ? new JSONObject(string2) : new JSONObject();
                jSONObject.put(lowerCase, strM55492p);
                c19593d.m55392a().edit().putString("OT_MULTI_PROFILE_ID_MAP", jSONArray2.toString()).apply();
                c19593d.m55392a().edit().putString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", jSONObject.toString()).apply();
                String oldProfileID2 = oTRenameProfileParams.getOldProfileID();
                String newProfileID2 = oTRenameProfileParams.getNewProfileID();
                if (oldProfileID2.equalsIgnoreCase(strM55491o)) {
                    this.f64944b.m55475a(newProfileID2);
                }
                if (oldProfileID2.equalsIgnoreCase(strM55498v)) {
                    this.f64943a.m55392a().edit().putString("OT_GENERIC_PROFILE_IDENTIFIER", "").apply();
                }
                try {
                    C19560m c19560m = new C19560m(this.f64945c);
                    c19560m.m55222c(this.f64945c, newProfileID2);
                    c19560m.m55221b(2);
                    String identifierType = oTRenameProfileParams.getIdentifierType();
                    C19593d c19593d2 = c19560m.f64823b.f64930a;
                    c19593d2.getClass();
                    if (C19598b.m55455u(identifierType)) {
                        return true;
                    }
                    c19593d2.m55392a().edit().putString("OTT_IDENTIFIER_TYPE", identifierType).apply();
                    return true;
                } catch (JSONException e15) {
                    OTLogger.m55341a(6, "MultiprofileConsent", "error in updating consent : " + e15.getMessage());
                }
            }
        }
        return false;
    }

    /* renamed from: g */
    public boolean m55486g(@NonNull String str) throws JSONException {
        String str2;
        String lowerCase = str.toLowerCase(Locale.US);
        String strM55494r = m55494r(lowerCase);
        boolean z14 = true;
        if (!C19598b.m55455u(strM55494r)) {
            String str3 = "com.onetrust.otpublishers.headless.preference.OTT_USER_" + strM55494r;
            this.f64945c.getSharedPreferences(str3, 0).edit().clear().apply();
            if (this.f64945c.deleteSharedPreferences(str3)) {
                OTLogger.m55341a(4, "MultiprofileConsent", "Profile file " + str3 + " deleted.");
                str2 = "Profile " + lowerCase + " deleted.";
            } else {
                OTLogger.m55341a(4, "MultiprofileConsent", "Failed to delete profile file " + str3 + " .");
                str2 = "Failed to delete profile " + lowerCase + " .";
                z14 = false;
            }
            OTLogger.m55341a(4, "MultiprofileConsent", str2);
        }
        m55489m(lowerCase);
        return z14;
    }

    /* renamed from: i */
    public boolean m55487i(@NonNull String str, @NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK, OTCallback oTCallback, boolean z14, String str2, String str3) {
        boolean zM55486g;
        String lowerCase = str.toLowerCase(Locale.US);
        try {
            zM55486g = m55486g(lowerCase);
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "MultiprofileConsent", "Exception on profile delete for id = " + lowerCase + " . Exception = " + e14.getMessage());
            zM55486g = false;
        }
        if (zM55486g) {
            if (lowerCase.equalsIgnoreCase(m55498v())) {
                this.f64943a.m55392a().edit().putString("OT_GENERIC_PROFILE_IDENTIFIER", "").apply();
            }
            if (lowerCase.equalsIgnoreCase(m55491o())) {
                this.f64943a.m55392a().edit().putString("OT_ACTIVE_PROFILE_ID", "".toLowerCase(Locale.US)).apply();
                m55490n(m55493q(), oTPublishersHeadlessSDK, oTCallback, z14, str2, str3);
            } else if (oTCallback != null) {
                oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 14, this.f64945c.getResources().getString(C19617R.string.ott_profile_delete_profile_success), ""));
            }
        } else if (oTCallback != null) {
            oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 13, this.f64945c.getResources().getString(C19617R.string.ott_profile_delete_profile_error), ""));
        }
        return zM55486g;
    }

    /* renamed from: l */
    public boolean m55488l() {
        String string = this.f64943a.m55392a().getString("OT_MULTI_PROFILE_ID_MAP", null);
        if (C19598b.m55455u(string)) {
            return true;
        }
        JSONArray jSONArray = new JSONArray(string);
        for (int i14 = 0; i14 < jSONArray.length(); i14++) {
            m55486g(jSONArray.getString(i14));
        }
        return true;
    }

    /* renamed from: m */
    public final boolean m55489m(@NonNull String str) {
        String string = this.f64943a.m55392a().getString("OT_MULTI_PROFILE_ID_MAP", null);
        String string2 = this.f64943a.m55392a().getString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", null);
        if (C19598b.m55455u(string) || C19598b.m55455u(string2)) {
            return false;
        }
        JSONArray jSONArray = new JSONArray(string);
        JSONObject jSONObject = new JSONObject(string2);
        int iM55479k = m55479k(jSONArray, str);
        if (-1 == iM55479k) {
            return false;
        }
        jSONObject.remove(jSONArray.getString(iM55479k));
        jSONArray.remove(iM55479k);
        this.f64943a.m55392a().edit().putString("OT_MULTI_PROFILE_ID_MAP", jSONArray.toString()).apply();
        this.f64943a.m55392a().edit().putString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", jSONObject.toString()).apply();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004f A[Catch: Exception -> 0x0029, TRY_LEAVE, TryCatch #0 {Exception -> 0x0029, blocks: (B:3:0x0013, B:5:0x0023, B:12:0x0049, B:14:0x004f, B:11:0x0044, B:10:0x002c), top: B:70:0x0013, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006c  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m55490n(@androidx.annotation.NonNull java.lang.String r15, @androidx.annotation.NonNull com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r16, com.onetrust.otpublishers.headless.Public.OTCallback r17, boolean r18, java.lang.String r19, java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 623
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Internal.profile.C19602d.m55490n(java.lang.String, com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK, com.onetrust.otpublishers.headless.Public.OTCallback, boolean, java.lang.String, java.lang.String):boolean");
    }

    /* renamed from: o */
    public String m55491o() {
        return this.f64943a.m55392a().getString("OT_ACTIVE_PROFILE_ID", "");
    }

    @NonNull
    /* renamed from: p */
    public String m55492p(@NonNull String str) throws JSONException {
        String strM55494r = m55494r(str);
        return strM55494r != null ? strM55494r : m55493q();
    }

    @NonNull
    /* renamed from: q */
    public String m55493q() {
        String string = this.f64943a.m55392a().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
        if (!C19598b.m55455u(string)) {
            return string;
        }
        String string2 = UUID.randomUUID().toString();
        m55499w(string2);
        return string2;
    }

    /* renamed from: r */
    public final String m55494r(@NonNull String str) throws JSONException {
        String string = this.f64943a.m55392a().getString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", null);
        if (!C19598b.m55455u(string)) {
            try {
                String string2 = new JSONObject(string).getString(str);
                if (!C19598b.m55455u(string2)) {
                    return string2;
                }
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "MultiprofileConsent", "Error on profile ID file name map. Error = " + e14.getMessage());
            }
        }
        Context context = this.f64945c;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        String string3 = sharedPreferences.getString("OT_MULTI_PROFILE_ID_MAP", null);
        String string4 = sharedPreferences.getString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", null);
        if (!C19598b.m55455u(string3) && C19598b.m55455u(string4) && context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getLong("OT_SDK_VERSION_CODE", 0L) < 63900) {
            try {
                this.f64945c.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OTT_USER_" + str, 0);
                return str;
            } catch (IllegalArgumentException e15) {
                OTLogger.m55341a(6, "MultiprofileConsent", "Error on file creation, file name = " + str);
                OTLogger.m55341a(6, "MultiprofileConsent", "Error on file creation, error = " + e15.getMessage());
            }
        }
        return null;
    }

    /* renamed from: s */
    public int m55495s() {
        String string = this.f64943a.m55392a().getString("OT_MULTI_PROFILE_ID_MAP", null);
        if (C19598b.m55455u(string)) {
            return -1;
        }
        try {
            return new JSONArray(string).length();
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "MultiprofileConsent", "Error on getting profilemap JSON. Error = " + e14.getMessage());
            return -1;
        }
    }

    /* renamed from: t */
    public boolean m55496t(String str) {
        if (str == null) {
            return false;
        }
        if (!C19598b.m55455u(this.f64943a.m55392a().getString("OT_MULTI_PROFILE_ID_MAP", null))) {
            try {
                return !m55478j(new JSONArray(r3), str);
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "MultiprofileConsent", "Error on getting profilemap. Error = " + e14.getMessage());
            }
        }
        return false;
    }

    /* renamed from: u */
    public int m55497u(String str) {
        String strM55491o = m55491o();
        if (!C19598b.m55455u(strM55491o) && strM55491o.equalsIgnoreCase(str)) {
            return 0;
        }
        if (!C19598b.m55455u(str)) {
            this.f64944b.m55476b(strM55491o, str, true, true);
            return 1;
        }
        if (str == null && C19598b.m55455u(strM55491o)) {
            this.f64944b.m55476b(strM55491o, m55493q(), false, false);
            return 2;
        }
        if (str == null && !C19598b.m55455u(strM55491o)) {
            return 3;
        }
        if (str == null || !str.isEmpty()) {
            return -1;
        }
        this.f64944b.m55476b(strM55491o, m55493q(), true, true);
        return 4;
    }

    /* renamed from: v */
    public String m55498v() {
        return this.f64943a.m55392a().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
    }

    /* renamed from: w */
    public void m55499w(@NonNull String str) {
        this.f64943a.m55392a().edit().putString("OT_GENERIC_PROFILE_IDENTIFIER", str).apply();
    }

    /* renamed from: x */
    public boolean m55500x() {
        return C19573z.m55339y(this.f64943a.m55392a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false);
    }
}
