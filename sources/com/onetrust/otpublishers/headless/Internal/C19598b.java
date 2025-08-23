package com.onetrust.otpublishers.headless.Internal;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.preference.PreferenceManager;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import ar3.C5144j;
import com.onetrust.otpublishers.headless.Internal.Helper.C19548c0;
import com.onetrust.otpublishers.headless.Internal.Helper.C19551e;
import com.onetrust.otpublishers.headless.Internal.Helper.C19573z;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19594e;
import com.onetrust.otpublishers.headless.Internal.Preferences.SharedPreferencesC19595f;
import com.onetrust.otpublishers.headless.Internal.profile.C19602d;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProfileSyncParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTSdkParams;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABCCPAKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import com.onetrust.otpublishers.headless.gpp.C19846b;
import com.onetrust.otpublishers.headless.p157UI.fragment.OTBannerFragment;
import com.onetrust.otpublishers.headless.p157UI.fragment.OTSDKListFragment;
import com.onetrust.otpublishers.headless.p157UI.fragment.OTVendorListFragment;
import com.onetrust.otpublishers.headless.p157UI.fragment.ViewOnClickListenerC19744f1;
import com.onetrust.otpublishers.headless.p157UI.fragment.ViewOnClickListenerC19747g0;
import com.onetrust.otpublishers.headless.p157UI.fragment.ViewOnClickListenerC19759j0;
import com.onetrust.otpublishers.headless.p157UI.fragment.ViewOnClickListenerC19771m0;
import com.onetrust.otpublishers.headless.p157UI.fragment.ViewOnClickListenerC19821y2;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19827c;
import com.salesforce.marketingcloud.sfmcsdk.components.http.NetworkManager;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p499p.C59133d;

/* renamed from: com.onetrust.otpublishers.headless.Internal.b */
/* loaded from: classes11.dex */
public class C19598b {
    /* renamed from: A */
    public static boolean m55436A(@NonNull String str) {
        return str.equals("IAB2_SPL_PURPOSE") || str.equals("IAB2V2_SPL_PURPOSE");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0092 A[RETURN] */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean m55437C(java.lang.String r12) {
        /*
            boolean r0 = m55455u(r12)
            r1 = 0
            if (r0 != 0) goto Lb0
            int r0 = r12.length()
            r2 = 3
            if (r0 != r2) goto L10
            goto Lb0
        L10:
            java.util.HashSet r0 = new java.util.HashSet
            java.lang.String[] r3 = java.util.Locale.getISOLanguages()
            java.util.List r3 = java.util.Arrays.asList(r3)
            r0.<init>(r3)
            java.util.HashSet r3 = new java.util.HashSet
            java.lang.String[] r4 = java.util.Locale.getISOCountries()
            java.util.List r4 = java.util.Arrays.asList(r4)
            r3.<init>(r4)
            java.util.HashSet r4 = new java.util.HashSet
            java.util.Locale[] r5 = java.util.Locale.getAvailableLocales()
            int r6 = r5.length
            r7 = 1
            int r6 = r6 + r7
            java.lang.String[] r6 = new java.lang.String[r6]
            r8 = r1
        L36:
            int r9 = r5.length
            java.lang.String r10 = "-"
            if (r8 >= r9) goto L50
            r9 = r5[r8]
            java.lang.String r9 = r9.toString()
            java.lang.String r11 = "_"
            java.lang.String r9 = r9.replace(r11, r10)
            java.lang.String r9 = r9.trim()
            r6[r8] = r9
            int r8 = r8 + 1
            goto L36
        L50:
            java.util.List r5 = java.util.Arrays.asList(r6)
            r4.<init>(r5)
            boolean r5 = r12.contains(r10)
            if (r5 != 0) goto L70
            java.util.Locale r2 = java.util.Locale.ENGLISH
            java.lang.String r12 = r12.toLowerCase(r2)
            boolean r2 = r4.contains(r12)
            if (r2 != 0) goto L92
            boolean r12 = r0.contains(r12)
            if (r12 == 0) goto L95
            goto L92
        L70:
            java.lang.String[] r4 = r12.split(r10)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L93
            r4 = r4[r7]     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L93
            java.util.Locale r5 = java.util.Locale.ENGLISH     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L93
            java.lang.String r4 = r4.toUpperCase(r5)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L93
            java.lang.String[] r12 = r12.split(r10)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L93
            r12 = r12[r1]     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L93
            java.lang.String r12 = r12.toLowerCase(r5)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L93
            boolean r12 = r0.contains(r12)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L93
            if (r12 == 0) goto L95
            boolean r12 = r3.contains(r4)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L93
            if (r12 == 0) goto L95
        L92:
            return r7
        L93:
            r12 = move-exception
            goto L96
        L95:
            return r1
        L96:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r3 = "Exception while validating language code, err: "
            r0.append(r3)
            java.lang.String r12 = r12.getMessage()
            r0.append(r12)
            java.lang.String r12 = r0.toString()
            java.lang.String r0 = "OTUtils"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.m55341a(r2, r0, r12)
        Lb0:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Internal.C19598b.m55437C(java.lang.String):boolean");
    }

    @NonNull
    /* renamed from: D */
    public static SimpleDateFormat m55438D(String str) {
        return new SimpleDateFormat(str, Locale.getDefault(Locale.Category.FORMAT));
    }

    /* renamed from: b */
    public static int m55439b(@NonNull JSONArray jSONArray, int i14) {
        for (int i15 = 0; i15 < jSONArray.length(); i15++) {
            if (i14 == jSONArray.getInt(i15)) {
                return i15;
            }
        }
        return -1;
    }

    @NonNull
    /* renamed from: c */
    public static String m55440c(boolean z14) {
        return z14 ? "Iab2V2Data" : "IabV2Data";
    }

    /* renamed from: d */
    public static Date m55441d(@NonNull String str) {
        try {
            return new Date(str);
        } catch (Exception e14) {
            OTLogger.m55341a(6, "OTUtils", "Error on converting tc string date on update, message = " + e14.getMessage());
            return null;
        }
    }

    /* renamed from: e */
    public static Date m55442e(@NonNull String str, @NonNull String str2) {
        String str3;
        try {
            return new SimpleDateFormat(str2).parse(str);
        } catch (ParseException e14) {
            str3 = "Error on converting tc string date, message = " + e14.getMessage();
            OTLogger.m55341a(6, "OTUtils", str3);
            return null;
        } catch (Exception e15) {
            str3 = "Error on converting date. Error msg = " + e15.getMessage();
            OTLogger.m55341a(6, "OTUtils", str3);
            return null;
        }
    }

    @NonNull
    /* renamed from: f */
    public static Date m55443f(Date date) {
        Date date2 = new Date();
        return new Date(date2.getTime() - (date2.getTime() % NetworkManager.MAX_SERVER_RETRY));
    }

    /* renamed from: i */
    public static void m55444i(@NonNull Context context, @NonNull JSONObject jSONObject) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).edit();
        editorEdit.putString("OTT_UX_PARAMS_JSON", jSONObject.toString());
        editorEdit.apply();
    }

    /* renamed from: j */
    public static void m55445j(@NonNull JSONArray jSONArray, @NonNull Context context, boolean z14) {
        boolean zM55396C = new C19594e(context).m55396C();
        if (z14) {
            OTLogger.m55341a(3, "OTUtils", "Clearing IAB data from storage as saved TC string got expired");
            new C19551e(context).m55151j(jSONArray, false, new JSONObject());
            C19548c0.m55103b(zM55396C).m55116i(context);
            C19846b c19846b = new C19846b(context);
            if (c19846b.f66454b.isEmpty()) {
                c19846b.m56118h();
            }
            if (c19846b.f66454b.keySet().isEmpty()) {
                return;
            }
            for (String str : c19846b.f66454b.keySet()) {
                if (!m55455u(str) && (str.startsWith("IABGPP_TCFEU2_") || str.equalsIgnoreCase(OTGppKeys.IAB_GPP_TCFEU2_STRING))) {
                    c19846b.f66455c.m55383a(str);
                }
            }
        }
    }

    /* renamed from: k */
    public static boolean m55446k(Fragment fragment, @NonNull String str) {
        if (str.equals("LAYER_1")) {
            return (fragment instanceof OTBannerFragment) || (fragment instanceof ViewOnClickListenerC19759j0) || (fragment instanceof C5144j);
        }
        if (str.equals("LAYER_2")) {
            return (fragment instanceof ViewOnClickListenerC19747g0) || (fragment instanceof OTVendorListFragment);
        }
        if (str.equals("LAYER_3")) {
            return (fragment instanceof ViewOnClickListenerC19821y2) || (fragment instanceof OTSDKListFragment) || (fragment instanceof ViewOnClickListenerC19771m0) || (fragment instanceof ViewOnClickListenerC19744f1);
        }
        return false;
    }

    /* renamed from: l */
    public static boolean m55447l(@NonNull FragmentActivity fragmentActivity, @NonNull String str) {
        Fragment fragmentM18177o0 = fragmentActivity.getSupportFragmentManager().m18177o0(str);
        return m55446k(fragmentM18177o0, "LAYER_1") || m55446k(fragmentM18177o0, "LAYER_2") || m55446k(fragmentM18177o0, "LAYER_3");
    }

    /* renamed from: m */
    public static boolean m55448m(String str, boolean z14) {
        return m55455u(str) ? z14 : Boolean.parseBoolean(str);
    }

    /* renamed from: n */
    public static boolean m55449n(JSONArray jSONArray, JSONObject jSONObject, long j14, Context context) {
        if (-1 != j14 && !C19573z.m55337w(context)) {
            int days = (int) TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis() - j14);
            if (jSONObject != null && jSONObject.has("IABReconsentFrequencyDays")) {
                try {
                    boolean z14 = days > jSONObject.getInt("IABReconsentFrequencyDays");
                    m55445j(jSONArray, context, z14);
                    return z14;
                } catch (JSONException e14) {
                    OTLogger.m55341a(6, "OTUtils", "Error on getting IAB reconsent frequency days,  message = " + e14.getMessage());
                }
            }
        }
        return false;
    }

    /* renamed from: p */
    public static JSONObject m55450p(String str) {
        if (str == null) {
            return null;
        }
        try {
            return new JSONObject(str);
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OTUtils", "Error in converting stringJSONObjectValue : " + str + " to JSONObject. Error msg = " + e14.getMessage());
            return null;
        }
    }

    /* renamed from: q */
    public static void m55451q(@NonNull Context context, @NonNull String str) {
        String str2;
        try {
            Uri uri = Uri.parse(str);
            C59133d c59133dM185043b = new C59133d.b().m185043b();
            if (C19827c.m56039j(context, "OT_BANNERloadExternalURL")) {
                c59133dM185043b.m185040a(context, uri);
            }
        } catch (ActivityNotFoundException unused) {
            str2 = "Could not load the url : URL passed may be invalid " + str;
            OTLogger.m55341a(6, "OneTrust", str2);
        } catch (Exception unused2) {
            str2 = "Could not find class androidx.browser.customtabs.CustomTabsIntent$Builder, add implementation 'androidx.browser:browser:{version}' to gradle file";
            OTLogger.m55341a(6, "OneTrust", str2);
        }
    }

    /* renamed from: r */
    public static boolean m55452r(@NonNull String str, String str2) {
        if (m55455u(str2)) {
            return false;
        }
        Locale locale = Locale.ENGLISH;
        return new JSONObject(str2.toLowerCase(locale)).has(str.toLowerCase(locale));
    }

    @NonNull
    /* renamed from: s */
    public static OTSdkParams m55453s(@NonNull Context context) {
        SharedPreferencesC19595f sharedPreferencesC19595f;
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
        String string = sharedPreferences.getString("OTT_REGION_CODE", null);
        String string2 = sharedPreferences.getString("OTT_COUNTRY_CODE", null);
        String string3 = sharedPreferences.getString("OTT_CREATE_CONSENT_PROFILE_STRING", null);
        String string4 = sharedPreferences.getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
        String string5 = sharedPreferences.getString("OTT_DATA_SUBJECT_IDENTIFIER", null);
        String string6 = sharedPreferences.getString("OTT_IDENTIFIER_TYPE", null);
        String string7 = sharedPreferences.getString("OTT_PROFILE_SYNC_PROFILE_AUTH", null);
        String string8 = sharedPreferences.getString("OTT_PROFILE_TENANT_ID", null);
        String string9 = sharedPreferences.getString("OTT_PROFILE_SYNC_GROUP_ID", null);
        OTProfileSyncParams.OTProfileSyncParamsBuilder oTProfileSyncParamsBuilderNewInstance = OTProfileSyncParams.OTProfileSyncParamsBuilder.newInstance();
        if (string4 != null) {
            oTProfileSyncParamsBuilderNewInstance = oTProfileSyncParamsBuilderNewInstance.setSyncProfile(string4);
        }
        if (string5 != null) {
            oTProfileSyncParamsBuilderNewInstance = oTProfileSyncParamsBuilderNewInstance.setIdentifier(string5);
        }
        if (string6 != null) {
            oTProfileSyncParamsBuilderNewInstance = oTProfileSyncParamsBuilderNewInstance.setIdentifierType(string6);
        }
        if (string7 != null) {
            oTProfileSyncParamsBuilderNewInstance = oTProfileSyncParamsBuilderNewInstance.setSyncProfileAuth(string7);
        }
        if (string8 != null) {
            oTProfileSyncParamsBuilderNewInstance = oTProfileSyncParamsBuilderNewInstance.setTenantId(string8);
        }
        if (string9 != null) {
            oTProfileSyncParamsBuilderNewInstance = oTProfileSyncParamsBuilderNewInstance.setSyncGroupId(string9);
        }
        OTSdkParams.SdkParamsBuilder profileSyncParams = OTSdkParams.SdkParamsBuilder.newInstance().setProfileSyncParams(oTProfileSyncParamsBuilderNewInstance.build());
        if (string3 != null) {
            profileSyncParams = profileSyncParams.shouldCreateProfile(string3);
        }
        String string10 = sharedPreferences.getString("OTT_SDK_API_VERSION", null);
        if (string10 != null) {
            profileSyncParams = profileSyncParams.setAPIVersion(string10);
        }
        if (string != null) {
            profileSyncParams = profileSyncParams.setOTRegionCode(string);
        }
        if (string2 != null) {
            profileSyncParams = profileSyncParams.setOTCountryCode(string2);
        }
        return profileSyncParams.build();
    }

    /* renamed from: t */
    public static void m55454t(@NonNull Context context, @NonNull String str) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).edit();
        editorEdit.putString("OT_UX_SDK_THEME", str);
        editorEdit.apply();
    }

    /* renamed from: u */
    public static boolean m55455u(String str) {
        return str == null || str.length() == 0;
    }

    /* renamed from: w */
    public static boolean m55456w(String str) {
        if (m55455u(str)) {
            return false;
        }
        return "IAB2V2".equalsIgnoreCase(str);
    }

    /* renamed from: y */
    public static boolean m55457y(@NonNull String str) {
        return str.equals("IAB2_FEATURE") || str.equals("IAB2V2_FEATURE");
    }

    /* renamed from: z */
    public static boolean m55458z(@NonNull Context context) throws PackageManager.NameNotFoundException {
        boolean z14;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096);
            if (packageInfo != null) {
                String[] strArr = packageInfo.requestedPermissions;
                if (strArr == null) {
                    OTLogger.m55341a(3, "OTUtils", "App requestedPermissionsList is empty.");
                } else {
                    for (String str : strArr) {
                        if ("com.google.android.gms.permission.AD_ID".equalsIgnoreCase(str)) {
                            z14 = true;
                            break;
                        }
                    }
                }
                z14 = false;
                OTLogger.m55341a(3, "GoogleAdInfo", "Is appRequestedGoogleAdPermission = " + z14);
                return z14;
            }
        } catch (PackageManager.NameNotFoundException e14) {
            OTLogger.m55341a(6, "GoogleAdInfo", "Issue on reading PackageInfo for google ad permission. Error = " + e14.getMessage());
        }
        return false;
    }

    /* renamed from: B */
    public boolean m55459B(@NonNull Context context) {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        boolean z14;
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
        return sharedPreferences.getBoolean("IS_IAB2_TEMPLATE", false);
    }

    /* renamed from: E */
    public boolean m55460E(@NonNull Context context) {
        boolean z14;
        SharedPreferencesC19595f sharedPreferencesC19595f;
        String string = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
        if (m55455u(string)) {
            string = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
        }
        boolean zEqualsIgnoreCase = OTThemeConstants.OT_THEME_APP_COMPACT_LIGHT_NO_ACTION_BAR.equalsIgnoreCase(string);
        if (!zEqualsIgnoreCase) {
            String string2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
            if (m55455u(string2)) {
                string2 = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            }
            zEqualsIgnoreCase = OTThemeConstants.OT_THEME_APP_COMPACT_LIGHT_NO_ACTION_BAR_LANDSCAPE_FULL_SCREEN.equalsIgnoreCase(string2);
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (C19573z.m55339y(context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z14 = true;
        } else {
            z14 = false;
            sharedPreferencesC19595f = null;
        }
        if (z14) {
            sharedPreferences = sharedPreferencesC19595f;
        }
        String string3 = sharedPreferences.getString("OT_MOBILE_DATA_OVERRIDE_THEME", null);
        if (!m55455u(string3)) {
            OTLogger.m55341a(3, "OTUtils", "Mobile data, overrideTheme = " + string3);
            if (OTThemeConstants.NO_SDK_THEME_OVERRIDE.equalsIgnoreCase(string3)) {
                return false;
            }
            if (OTThemeConstants.OT_THEME_APP_COMPACT_LIGHT_NO_ACTION_BAR.equalsIgnoreCase(string3)) {
                return true;
            }
        }
        return zEqualsIgnoreCase;
    }

    /* renamed from: F */
    public void m55461F(Context context) {
        try {
            new C19602d(context).m55488l();
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OneTrust", "Error on clearing multi-profile files. Error = " + e14.getMessage());
        }
        m55464h(context, "OTT_DEFAULT_USER");
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        new C19593d(context, "OTT_DEFAULT_USER");
        if (defaultSharedPreferences.contains(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING)) {
            defaultSharedPreferences.edit().remove(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING).apply();
            OTLogger.m55341a(4, "IABCCPA_Consent", "CCPA String deleted");
        }
        new C19846b(context).m56112a();
        SharedPreferences defaultSharedPreferences2 = PreferenceManager.getDefaultSharedPreferences(context);
        if (defaultSharedPreferences2.contains(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT)) {
            defaultSharedPreferences2.edit().remove(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT).apply();
        }
        boolean zM55396C = new C19594e(context).m55396C();
        if (!m55455u(C19548c0.m55103b(zM55396C).m55117p(context).toString())) {
            C19548c0.m55103b(zM55396C).m55116i(context);
        }
        m55463g(context, -1);
    }

    @NonNull
    /* renamed from: a */
    public int m55462a(@NonNull Context context) {
        SharedPreferencesC19595f sharedPreferencesC19595f;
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
        return sharedPreferences.getInt("OneTrustBannerShownToUser", -1);
    }

    @NonNull
    /* renamed from: g */
    public void m55463g(@NonNull Context context, int i14) {
        SharedPreferencesC19595f sharedPreferencesC19595f;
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
        sharedPreferences.edit().putInt("OneTrustBannerShownToUser", i14).apply();
    }

    /* renamed from: h */
    public void m55464h(@NonNull Context context, @NonNull String str) {
        context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + str, 0).edit().clear().apply();
    }

    @NonNull
    /* renamed from: o */
    public String m55465o(@NonNull Context context) {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        String string = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_TCFEU2_STRING, "");
        if (m55455u(string)) {
            string = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_TCSTRING, "");
        }
        return m55455u(string) ? "" : string;
    }

    @NonNull
    /* renamed from: v */
    public String m55466v(@NonNull Context context) {
        SharedPreferencesC19595f sharedPreferencesC19595f;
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
        String string = sharedPreferences.getString("OT_SCRIPT_TYPE", "");
        return m55455u(string) ? "" : string;
    }

    @NonNull
    /* renamed from: x */
    public String m55467x(@NonNull Context context) {
        SharedPreferencesC19595f sharedPreferencesC19595f;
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
        String string = sharedPreferences.getString("OT_SYNC_GROUP_ID", "");
        return m55455u(string) ? "" : string;
    }
}
