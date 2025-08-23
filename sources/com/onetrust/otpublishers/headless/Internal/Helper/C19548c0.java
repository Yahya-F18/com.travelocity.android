package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.Base64;
import androidx.annotation.NonNull;
import com.expedia.flights.shared.FlightsConstants;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Internal.Preferences.SharedPreferencesC19595f;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.gpp.C19846b;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.Internal.Helper.c0 */
/* loaded from: classes11.dex */
public class C19548c0 {

    /* renamed from: a */
    public static C19548c0 f64788a;

    /* renamed from: b */
    public static ArrayList<String> f64789b;

    /* renamed from: c */
    public static boolean f64790c;

    /* renamed from: a */
    public static int m55102a(JSONArray jSONArray) throws JSONException {
        int i14 = 0;
        for (int i15 = 0; i15 < jSONArray.length(); i15++) {
            try {
                if (jSONArray.getInt(i15) > i14) {
                    i14 = jSONArray.getInt(i15);
                }
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "TCF2Encoder", "error while getting max int : " + e14.getMessage());
            }
        }
        return i14;
    }

    /* renamed from: b */
    public static synchronized C19548c0 m55103b(boolean z14) {
        try {
            if (f64788a == null) {
                f64790c = z14;
                f64788a = new C19548c0();
                ArrayList<String> arrayList = new ArrayList<>(Arrays.asList("IABTCF_CmpSdkID.int", "IABTCF_CmpSdkVersion.int", "IABTCF_PolicyVersion.int", "IABTCF_gdprApplies.int", "IABTCF_PublisherCC.string", "IABTCF_PurposeOneTreatment.int", "IABTCF_TCString.string", "IABTCF_VendorConsents.string", "IABTCF_VendorLegitimateInterests.string", "IABTCF_PurposeConsents.string", "IABTCF_PurposeLegitimateInterests.string", "IABTCF_SpecialFeaturesOptIns.string", "IABTCF_PublisherConsent.string", "IABTCF_PublisherLegitimateInterests.string", "IABTCF_PublisherCustomPurposesConsents.string", "IABTCF_PublisherCustomPurposesLegitimateInterests.string", "IABTCF_PublisherRestrictions1.string", "IABTCF_PublisherRestrictions2.string", "IABTCF_PublisherRestrictions3.string", "IABTCF_PublisherRestrictions4.string", "IABTCF_PublisherRestrictions5.string", "IABTCF_PublisherRestrictions6.string", "IABTCF_PublisherRestrictions7.string", "IABTCF_PublisherRestrictions8.string", "IABTCF_PublisherRestrictions9.string", "IABTCF_PublisherRestrictions10.string"));
                f64789b = arrayList;
                arrayList.add(f64790c ? "IABTCF_UseNonStandardTexts.int" : "IABTCF_UseNonStandardStacks.int");
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f64788a;
    }

    /* renamed from: c */
    public static String m55104c(Integer num, Integer num2) {
        String binaryString = Integer.toBinaryString(num.intValue());
        StringBuilder sb4 = new StringBuilder();
        for (int iIntValue = num2.intValue() - binaryString.length(); iIntValue > 0; iIntValue--) {
            sb4.append('0');
        }
        sb4.append(binaryString);
        return sb4.toString();
    }

    /* renamed from: d */
    public static String m55105d(String str) {
        int length = str.length() % 8;
        if (length > 0) {
            StringBuilder sb4 = new StringBuilder(str);
            for (int i14 = 8 - length; i14 > 0; i14--) {
                sb4.append('0');
            }
            str = sb4.toString();
        }
        int length2 = str.length() / 8;
        byte[] bArr = new byte[length2];
        for (int i15 = 0; i15 < length2; i15++) {
            int i16 = i15 * 8;
            bArr[i15] = Integer.valueOf(Integer.parseInt(str.substring(i16, i16 + 8), 2)).byteValue();
        }
        return new String(Base64.encode(bArr, 2)).replace(FlightsConstants.PLUS_OPERATOR, FlightsConstants.MINUS_OPERATOR).replace(AgentHeaderCreator.AGENT_DIVIDER, "_").replace("=", "");
    }

    @NonNull
    /* renamed from: e */
    public static String m55106e(@NonNull Date date, @NonNull Integer num) {
        String binaryString = Long.toBinaryString(date.getTime() / 100);
        StringBuilder sb4 = new StringBuilder();
        for (int iIntValue = num.intValue() - binaryString.length(); iIntValue > 0; iIntValue--) {
            sb4.append('0');
        }
        sb4.append(binaryString);
        return sb4.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x04a9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x029f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0347 A[Catch: Exception -> 0x0360, JSONException -> 0x0367, TryCatch #10 {JSONException -> 0x0367, Exception -> 0x0360, blocks: (B:56:0x033c, B:58:0x0347, B:60:0x0358, B:65:0x036e, B:66:0x0376, B:68:0x037c, B:70:0x0390, B:72:0x0396, B:78:0x03a4), top: B:120:0x033c }] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String m55107g(org.json.JSONObject r35, android.content.SharedPreferences.Editor r36, boolean r37, boolean r38) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Internal.Helper.C19548c0.m55107g(org.json.JSONObject, android.content.SharedPreferences$Editor, boolean, boolean):java.lang.String");
    }

    /* renamed from: h */
    public static JSONObject m55108h(@NonNull Context context, @NonNull SharedPreferences sharedPreferences) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Map<String, Integer> map = new C19846b(context).f66454b;
        if (!map.keySet().isEmpty()) {
            for (String str : map.keySet()) {
                if (!C19598b.m55455u(str) && (str.startsWith("IABGPP_TCFEU2_") || str.equals(OTGppKeys.IAB_GPP_TCFEU2_STRING))) {
                    Integer num = map.get(str);
                    if (Objects.equals(num, C19846b.f66451d)) {
                        jSONObject.put(str, sharedPreferences.getInt(str, -1));
                    } else if (Objects.equals(num, C19846b.f66452e)) {
                        jSONObject.put(str, sharedPreferences.getString(str, ""));
                    }
                }
            }
        }
        return jSONObject;
    }

    /* renamed from: j */
    public static void m55109j(SharedPreferences.Editor editor) {
        editor.remove("IABTCF_PublisherRestrictions1");
        editor.remove("IABTCF_PublisherRestrictions2");
        editor.remove("IABTCF_PublisherRestrictions3");
        editor.remove("IABTCF_PublisherRestrictions4");
        editor.remove("IABTCF_PublisherRestrictions5");
        editor.remove("IABTCF_PublisherRestrictions6");
        editor.remove("IABTCF_PublisherRestrictions7");
        editor.remove("IABTCF_PublisherRestrictions8");
        editor.remove("IABTCF_PublisherRestrictions9");
        editor.remove("IABTCF_PublisherRestrictions10");
        editor.apply();
    }

    /* renamed from: k */
    public static void m55110k(JSONObject jSONObject, SharedPreferences.Editor editor, String str, String str2, String str3, String str4, String str5) throws JSONException {
        int i14;
        String str6;
        editor.putInt(OTIABTCFKeys.IABTCF_GDPRAPPLIES, jSONObject.getInt("gdprApplies"));
        editor.putInt(OTIABTCFKeys.IABTCF_CMPSDKID, jSONObject.getInt("CmpId"));
        editor.putInt(OTIABTCFKeys.IABTCF_CMPSDKVERSION, jSONObject.getInt("CmpVersion"));
        editor.putInt(OTIABTCFKeys.IABTCF_POLICYVERSION, jSONObject.getInt("TcfPolicyVersion"));
        if (f64790c) {
            i14 = jSONObject.getInt("UseNonStandardStacks");
            str6 = OTIABTCFKeys.IABTCF_USENONSTANDARDTEXTS;
        } else {
            i14 = jSONObject.getInt("UseNonStandardStacks");
            str6 = OTIABTCFKeys.IABTCF_USENONSTANDARDSTACKS;
        }
        editor.putInt(str6, i14);
        editor.putString(OTIABTCFKeys.IABTCF_SPECIALFEATURESOPTINS, str);
        editor.putString(OTIABTCFKeys.IABTCF_PURPOSECONSENTS, str2);
        editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERCONSENT, str2);
        editor.putString(OTIABTCFKeys.IABTCF_PURPOSELEGITIMATEINTERESTS, str3);
        editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERLEGITIMATEINTERESTS, str3);
        editor.putInt(OTIABTCFKeys.IABTCF_PURPOSEONETREATMENT, jSONObject.getInt("PurposeOneTreatment"));
        editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERCC, jSONObject.getString("PublisherCC"));
        editor.putString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, str4);
        editor.putString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, str5);
    }

    /* renamed from: l */
    public static boolean m55111l(JSONArray jSONArray, Integer num) {
        for (int i14 = 0; i14 < jSONArray.length(); i14++) {
            try {
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "TCF2Encoder", "error while getting Array Integer : " + e14.getMessage());
            }
            if (jSONArray.getInt(i14) == num.intValue()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: m */
    public static String m55112m(String str) {
        String upperCase = str.toUpperCase(Locale.ENGLISH);
        StringBuilder sb4 = new StringBuilder();
        ArrayList arrayList = new ArrayList(Arrays.asList("A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z"));
        for (int i14 = 0; i14 < upperCase.length(); i14++) {
            sb4.append(m55104c(Integer.valueOf(arrayList.indexOf(String.valueOf(upperCase.charAt(i14)))), 6));
        }
        return sb4.toString();
    }

    /* renamed from: n */
    public static String m55113n(JSONArray jSONArray, Integer num) {
        StringBuilder sb4 = new StringBuilder();
        int i14 = 0;
        while (i14 < num.intValue()) {
            i14++;
            sb4.append(m55111l(jSONArray, Integer.valueOf(i14)) ? "1" : "0");
        }
        return sb4.toString();
    }

    /* renamed from: o */
    public static String m55114o(JSONObject jSONObject, SharedPreferences.Editor editor, boolean z14, boolean z15) throws JSONException {
        String str;
        String str2;
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(m55104c(3, 3));
        jSONArray.put(m55113n(jSONObject.getJSONArray("PurposesConsent"), 24));
        jSONArray.put(m55113n(jSONObject.getJSONArray("PurposesLITransparency"), 24));
        int i14 = jSONObject.getInt("NumCustomPurposes");
        jSONArray.put(m55104c(Integer.valueOf(i14), 6));
        if (z14) {
            str2 = OTGppKeys.IAB_GPP_PUBLISHERCUSTOMPURPOSESCONSENTS;
            str = OTGppKeys.IAB_GPP_PUBLISHERCUSTOMPURPOSESLEGITIMATEINTERESTS;
        } else {
            str = OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESLEGITIMATEINTERESTS;
            str2 = OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESCONSENTS;
        }
        if (i14 > 0) {
            jSONArray.put(m55113n(jSONObject.getJSONArray("CustomPurposesConsent"), Integer.valueOf(i14)));
            editor.putString(str2, jSONArray.getString(jSONArray.length() - 1));
            if (z14 && z15) {
                editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESCONSENTS, jSONArray.getString(jSONArray.length() - 1));
            }
            jSONArray.put(m55113n(jSONObject.getJSONArray("CustomPurposesLITransparency"), Integer.valueOf(i14)));
            editor.putString(str, jSONArray.getString(jSONArray.length() - 1));
            if (z14 && z15) {
                editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESLEGITIMATEINTERESTS, jSONArray.getString(jSONArray.length() - 1));
            }
        } else {
            editor.putString(str2, "");
            editor.putString(str, "");
            if (z14 && z15) {
                editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESCONSENTS, "");
                editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESLEGITIMATEINTERESTS, "");
            }
        }
        return m55105d(jSONArray.toString().replace(",", "").replace("\"", "").replace("[", "").replace("]", ""));
    }

    /* renamed from: f */
    public String m55115f(JSONObject jSONObject, Context context) {
        SharedPreferences.Editor editorEdit;
        boolean z14;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        SharedPreferences.Editor editor = null;
        SharedPreferencesC19595f sharedPreferencesC19595f = null;
        try {
            editorEdit = defaultSharedPreferences.edit();
        } catch (Throwable th4) {
            th = th4;
        }
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (C19573z.m55339y(new C19593d(context, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z14 = true;
            } else {
                z14 = false;
            }
            new C19846b(context);
            if (z14) {
                sharedPreferences = sharedPreferencesC19595f;
            }
            boolean z15 = sharedPreferences.getBoolean("OT_GPP_IS_ENABLED", false);
            boolean zContains = defaultSharedPreferences.contains(OTIABTCFKeys.IABTCF_TCSTRING);
            String str = m55107g(jSONObject, editorEdit, z15, zContains) + TypeaheadConstants.DOT_VALUE + m55114o(jSONObject, editorEdit, z15, zContains);
            editorEdit.putString(z15 ? OTGppKeys.IAB_GPP_TCFEU2_STRING : OTIABTCFKeys.IABTCF_TCSTRING, str);
            if (z15 && zContains) {
                editorEdit.putString(OTIABTCFKeys.IABTCF_TCSTRING, str);
            }
            editorEdit.apply();
            return str;
        } catch (Throwable th5) {
            th = th5;
            editor = editorEdit;
            if (editor != null) {
                editor.apply();
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0025 A[PHI: r3
  0x0025: PHI (r3v2 java.lang.String) = (r3v0 java.lang.String), (r3v1 java.lang.String) binds: [B:6:0x0023, B:9:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m55116i(android.content.Context r6) {
        /*
            r5 = this;
            android.content.SharedPreferences r5 = android.preference.PreferenceManager.getDefaultSharedPreferences(r6)
            android.content.SharedPreferences$Editor r5 = r5.edit()
            java.util.ArrayList<java.lang.String> r6 = com.onetrust.otpublishers.headless.Internal.Helper.C19548c0.f64789b
            java.util.Iterator r6 = r6.iterator()
            java.lang.String r0 = ""
            r1 = r0
        L11:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L37
            java.lang.Object r2 = r6.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r3 = ".int"
            boolean r4 = r2.endsWith(r3)
            if (r4 == 0) goto L2a
        L25:
            java.lang.String r1 = r2.replace(r3, r0)
            goto L33
        L2a:
            java.lang.String r3 = ".string"
            boolean r4 = r2.endsWith(r3)
            if (r4 == 0) goto L33
            goto L25
        L33:
            r5.remove(r1)
            goto L11
        L37:
            java.lang.String r6 = "IABTCF_UseNonStandardStacks"
            r5.remove(r6)
            java.lang.String r6 = "IABTCF_UseNonStandardTexts"
            r5.remove(r6)
            r5.apply()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Internal.Helper.C19548c0.m55116i(android.content.Context):void");
    }

    /* renamed from: p */
    public JSONObject m55117p(Context context) throws JSONException {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        boolean z14;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        JSONObject jSONObject = new JSONObject();
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (C19573z.m55339y(new C19593d(context, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z14 = true;
        } else {
            sharedPreferencesC19595f = null;
            z14 = false;
        }
        new C19846b(context);
        if (z14) {
            sharedPreferences = sharedPreferencesC19595f;
        }
        try {
            if (sharedPreferences.getBoolean("OT_GPP_IS_ENABLED", false)) {
                return m55108h(context, defaultSharedPreferences);
            }
            Iterator<String> it = f64789b.iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next.endsWith(".int")) {
                    String strReplace = next.replace(".int", "");
                    jSONObject.put(strReplace, defaultSharedPreferences.getInt(strReplace, -1));
                } else if (next.endsWith(".string")) {
                    String strReplace2 = next.replace(".string", "");
                    jSONObject.put(strReplace2, defaultSharedPreferences.getString(strReplace2, ""));
                }
            }
            return jSONObject;
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "TCF2Encoder", "error while getting all string : " + e14.getMessage());
            return jSONObject;
        }
    }

    /* renamed from: q */
    public void m55118q(@NonNull Context context) {
        String str;
        String str2;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        defaultSharedPreferences.edit().putInt(OTGppKeys.IAB_GPP_GDPRAPPLIES, defaultSharedPreferences.getInt(OTIABTCFKeys.IABTCF_GDPRAPPLIES, -1)).apply();
        defaultSharedPreferences.edit().putInt(OTGppKeys.IAB_GPP_CMPSDKID, defaultSharedPreferences.getInt(OTIABTCFKeys.IABTCF_CMPSDKID, -1)).apply();
        defaultSharedPreferences.edit().putInt(OTGppKeys.IAB_GPP_CMPSDKVERSION, defaultSharedPreferences.getInt(OTIABTCFKeys.IABTCF_CMPSDKVERSION, -1)).apply();
        defaultSharedPreferences.edit().putInt(OTGppKeys.IAB_GPP_POLICYVERSION, defaultSharedPreferences.getInt(OTIABTCFKeys.IABTCF_POLICYVERSION, -1)).apply();
        if (f64790c) {
            str = OTGppKeys.IAB_GPP_USENONSTANDARDTEXTS;
            str2 = OTIABTCFKeys.IABTCF_USENONSTANDARDTEXTS;
        } else {
            str = OTGppKeys.IAB_GPP_USENONSTANDARDSTACKS;
            str2 = OTIABTCFKeys.IABTCF_USENONSTANDARDSTACKS;
        }
        defaultSharedPreferences.edit().putInt(str, defaultSharedPreferences.getInt(str2, -1)).apply();
        defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_SPECIALFEATURESOPTINS, defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_SPECIALFEATURESOPTINS, "")).apply();
        defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_TCFEU2_STRING, defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_TCSTRING, "")).apply();
        defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_PURPOSECONSENTS, defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_PURPOSECONSENTS, "")).apply();
        defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_PUBLISHERCONSENT, defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_PUBLISHERCONSENT, "")).apply();
        defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_PURPOSELEGITIMATEINTERESTS, defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_PURPOSELEGITIMATEINTERESTS, "")).apply();
        defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_PUBLISHERLEGITIMATEINTERESTS, defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_PUBLISHERLEGITIMATEINTERESTS, "")).apply();
        defaultSharedPreferences.edit().putInt(OTGppKeys.IAB_GPP_PURPOSEONETREATMENT, defaultSharedPreferences.getInt(OTIABTCFKeys.IABTCF_PURPOSEONETREATMENT, -1)).apply();
        defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_PUBLISHERCC, defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_PUBLISHERCC, "")).apply();
        defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_VENDORCONSENTS, defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "")).apply();
        defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "")).apply();
        for (int i14 = 1; i14 <= 10; i14++) {
            String str3 = OTIABTCFKeys.IABTCF_PUBLISHERRESTRICTIONS + i14;
            if (defaultSharedPreferences.contains(str3)) {
                defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_PUBLISHERRESTRICTIONS + i14, defaultSharedPreferences.getString(str3, "")).apply();
            }
        }
    }
}
