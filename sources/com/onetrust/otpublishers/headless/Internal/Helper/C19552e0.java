package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.onetrust.otpublishers.headless.Internal.C19596a;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Public.Keys.OTBroadcastServiceKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.Internal.Helper.e0 */
/* loaded from: classes11.dex */
public class C19552e0 {

    /* renamed from: a */
    public C19593d f64807a;

    /* renamed from: b */
    public C19596a f64808b = new C19596a();

    /* renamed from: c */
    public Context f64809c;

    /* renamed from: d */
    public JSONObject f64810d;

    /* renamed from: e */
    public JSONObject f64811e;

    /* renamed from: f */
    public JSONObject f64812f;

    public C19552e0(@NonNull Context context) {
        this.f64809c = context;
        this.f64807a = new C19593d(context, "OTT_DEFAULT_USER");
        m55167e();
    }

    /* renamed from: m */
    public static void m55162m(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull String str) throws JSONException {
        String strOptString;
        if (jSONObject2.has(str)) {
            jSONObject.put("userConsentStatus", jSONObject2.optJSONObject(str).optString("userConsentStatus"));
            strOptString = jSONObject2.optJSONObject(str).optString("transactionType");
        } else {
            strOptString = "OPT_OUT";
            jSONObject.put("userConsentStatus", "OPT_OUT");
        }
        jSONObject.put("transactionType", strOptString);
    }

    /* renamed from: a */
    public int m55163a(@NonNull String str, @NonNull String str2) {
        int iM55315a = C19573z.m55315a(this.f64812f, str.trim() + str2.trim());
        OTLogger.m55341a(4, "UCPurposesDataHandler", "UCP: Consent Status for Topic id " + str + " : " + iM55315a);
        return iM55315a;
    }

    /* renamed from: b */
    public int m55164b(@NonNull String str, @NonNull String str2, @NonNull String str3) {
        int iM55315a = C19573z.m55315a(this.f64811e, str.trim() + str2.trim() + str3.trim());
        OTLogger.m55341a(4, "UCPurposesDataHandler", "UCP: Consent Status for Custom Preference Options id " + str + " : " + iM55315a);
        return iM55315a;
    }

    /* renamed from: c */
    public JSONArray m55165c(@NonNull String str) throws JSONException {
        String string = this.f64807a.m55392a().getString("OT_UC_PURPOSES_CUSTOM_PREF_SERVER_DATA", "");
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject(string);
            for (int i14 = 0; i14 < jSONObject.length(); i14++) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(jSONObject.names().get(i14).toString());
                if (str.equals(jSONObject2.optString("purposeId"))) {
                    jSONArray.put(jSONObject2);
                }
            }
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "UCPurposesDataHandler", "Error in fetching CP data by purpose  :" + e14.getMessage());
        }
        OTLogger.m55341a(3, "UCPurposesDataHandler", "Custom Prefs by PurposeId :" + jSONArray);
        return jSONArray;
    }

    /* renamed from: d */
    public JSONArray m55166d(@NonNull JSONArray jSONArray, @NonNull String str, @NonNull JSONObject jSONObject, JSONArray jSONArray2, int i14) throws JSONException {
        JSONObject jSONObject2 = jSONObject.getJSONObject(jSONObject.names().get(i14).toString());
        OTLogger.m55341a(3, "UCPurposesDataHandler", "purposeObject :" + jSONObject2);
        String string = jSONObject.names().get(i14).toString();
        JSONArray jSONArrayM55180s = m55180s(string);
        JSONArray jSONArray3 = new JSONArray();
        JSONArray jSONArray4 = new JSONArray();
        JSONObject jSONObject3 = new JSONObject();
        for (int i15 = 0; i15 < jSONArrayM55180s.length(); i15++) {
            JSONObject jSONObject4 = jSONArrayM55180s.getJSONObject(i15);
            if (string.equals(jSONObject4.optString("purposeId"))) {
                jSONObject3.put("name", str);
                jSONArray4.put(jSONObject4);
                jSONObject3.put(UrlParamsAndKeys.optionsParam, jSONArray4);
            } else {
                JSONObject jSONObject5 = new JSONObject();
                JSONArray jSONArray5 = new JSONArray();
                jSONObject2.put("topics", jSONArray5);
                jSONObject3 = jSONObject5;
                jSONArray3 = jSONArray5;
            }
        }
        if (jSONObject3.length() > 0) {
            jSONArray3.put(jSONObject3);
        }
        jSONObject2.put("topics", jSONArray3);
        JSONArray jSONArrayM55165c = m55165c(string);
        JSONArray jSONArray6 = new JSONArray();
        JSONArray jSONArrayM55175n = jSONArray2;
        for (int i16 = 0; i16 < jSONArrayM55165c.length(); i16++) {
            JSONObject jSONObject6 = jSONArrayM55165c.getJSONObject(i16);
            String strOptString = jSONObject6.optString("id");
            JSONArray jSONArray7 = new JSONArray();
            if (string.equals(jSONObject6.optString("purposeId"))) {
                if (!C19598b.m55455u(strOptString)) {
                    strOptString = jSONObject6.optString("id");
                    jSONArrayM55175n = m55175n(strOptString);
                }
                if (jSONArrayM55175n != null) {
                    for (int i17 = 0; i17 < jSONArrayM55175n.length(); i17++) {
                        JSONObject jSONObject7 = jSONArrayM55175n.getJSONObject(i17);
                        if (strOptString != null && strOptString.equals(jSONObject7.optString("customPreferenceId"))) {
                            jSONArray7.put(jSONObject7);
                            jSONObject6.put("customPreferenceOptions", jSONArray7);
                        }
                    }
                }
                jSONArray6.put(jSONObject6);
                jSONObject2.put("customPreferences", jSONArray6);
            } else {
                jSONArray6 = new JSONArray();
            }
        }
        jSONObject2.put("customPreferences", jSONArray6);
        jSONArray.put(jSONObject2);
        return jSONArrayM55175n;
    }

    /* renamed from: e */
    public final void m55167e() {
        String string = this.f64807a.m55392a().getString("OT_UC_PURPOSES_PURPOSE_SERVER_DATA", "{}");
        String string2 = this.f64807a.m55392a().getString("OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA", "{}");
        String string3 = this.f64807a.m55392a().getString("OT_UC_PURPOSES_TOPIC_SERVER_DATA", "{}");
        try {
            this.f64810d = new JSONObject(string);
            this.f64811e = new JSONObject(string2);
            this.f64812f = new JSONObject(string3);
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "UCPurposesDataHandler", "Error in initializing user state object :" + e14.getMessage());
        }
    }

    /* renamed from: f */
    public void m55168f(@NonNull String str, @NonNull String str2, boolean z14) {
        JSONObject jSONObjectOptJSONObject;
        try {
            if (this.f64811e.has(str2) && (jSONObjectOptJSONObject = this.f64811e.optJSONObject(str2)) != null) {
                C19573z.m55309B(z14, jSONObjectOptJSONObject, "OPT_IN", "OPT_OUT", str, jSONObjectOptJSONObject.optString("customPreferenceId"));
            }
            OTLogger.m55341a(3, "UCPurposesDataHandler", "Updated CustomPref options object : " + this.f64811e.optJSONObject(str2));
            C19573z.m55334t(this.f64807a, this.f64810d, this.f64812f, this.f64811e);
            m55179r(this.f64811e);
            m55167e();
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "UCPurposesDataHandler", "Error in updating consent for CP options :" + e14.getMessage());
        }
    }

    /* renamed from: g */
    public void m55169g(@NonNull String str, @NonNull String str2, boolean z14, @NonNull String str3) {
        try {
            if (this.f64811e.has(str2)) {
                JSONObject jSONObjectOptJSONObject = this.f64811e.optJSONObject(str2);
                if (C19573z.m55309B(z14, jSONObjectOptJSONObject, "OPT_IN", "OPT_OUT", str, jSONObjectOptJSONObject.optString("customPreferenceId"))) {
                    OTLogger.m55341a(3, "UCPurposesDataHandler", "Updated Custom Preference options: " + str3 + " of Custom Preference Id: " + str + " with status: " + z14);
                    return;
                }
            }
            OTLogger.m55341a(5, "UCPurposesDataHandler", "Invalid id passed to update custom preference options");
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "UCPurposesDataHandler", "Error in updating consent for CP options :" + e14.getMessage());
        }
    }

    /* renamed from: h */
    public void m55170h(@NonNull String str, boolean z14) {
        try {
            if (C19573z.m55310C(z14, this.f64810d.optJSONObject(str), "ACTIVE", "OPT_OUT", this.f64810d, str)) {
                OTLogger.m55341a(3, "UCPurposesDataHandler", "Updated purpose id: " + str + " with status: " + z14);
                if (z14) {
                    return;
                }
                m55176o(str, this.f64807a.m55392a().getString("OT_UCP_PURPOSE_RELATION_DATA", "{}"));
            }
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "UCPurposesDataHandler", "Error in updating consent for purposes :" + e14.getMessage());
        }
    }

    /* renamed from: i */
    public final void m55171i(@NonNull JSONArray jSONArray, @NonNull JSONObject jSONObject, int i14) throws JSONException {
        JSONObject jSONObject2 = jSONArray.getJSONObject(i14);
        String strOptString = jSONObject2.optString("id");
        if (jSONObject2.has("customPreferences")) {
            JSONArray jSONArray2 = jSONObject2.getJSONArray("customPreferences");
            for (int i15 = 0; i15 < jSONArray2.length(); i15++) {
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = jSONArray2.getJSONObject(i15);
                this.f64808b.m55429b(jSONObject3, jSONObject4, "id");
                this.f64808b.m55429b(jSONObject3, jSONObject4, "name");
                this.f64808b.m55429b(jSONObject3, jSONObject4, "description");
                this.f64808b.m55429b(jSONObject3, jSONObject4, "selectionType");
                jSONObject3.put("selectionType", "MULTI_CHOICE");
                this.f64808b.m55429b(jSONObject3, jSONObject4, "displayAs");
                this.f64808b.m55429b(jSONObject3, jSONObject4, "required");
                jSONObject3.put("purposeId", strOptString);
                jSONObject.put(jSONObject4.optString("id"), jSONObject3);
            }
            OTLogger.m55341a(3, "UCPurposesDataHandler", "customPrefObjectToSave :" + jSONObject);
            this.f64807a.m55392a().edit().putString("OT_UC_PURPOSES_CUSTOM_PREF_SERVER_DATA", String.valueOf(jSONObject)).apply();
        }
    }

    /* renamed from: j */
    public void m55172j(@NonNull JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayNames;
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject.has(OTVendorListMode.GENERAL)) {
            jSONObject2.put(OTVendorListMode.GENERAL, jSONObject.getJSONObject(OTVendorListMode.GENERAL));
        }
        if (jSONObject.has("description")) {
            jSONObject2.put("description", jSONObject.getJSONObject("description"));
        }
        if (jSONObject.has("title")) {
            jSONObject2.put("title", jSONObject.getJSONObject("title"));
        }
        if (jSONObject.has(OTUXParamsKeys.OT_UX_BUTTONS)) {
            jSONObject2.put(OTUXParamsKeys.OT_UX_BUTTONS, jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_BUTTONS));
        }
        this.f64807a.m55392a().edit().putString("OT_UC_PURPOSES_UI_SERVER_DATA", String.valueOf(jSONObject2)).apply();
        OTLogger.m55341a(3, "UCPurposesDataHandler", "Saved server UCPurpose UI Data :" + this.f64807a.m55392a().getString("OT_UC_PURPOSES_UI_SERVER_DATA", ""));
        JSONObject jSONObject3 = new JSONObject();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("purposes");
        JSONObject jSONObject4 = this.f64810d;
        if (jSONArrayOptJSONArray != null) {
            int i14 = 0;
            while (i14 < jSONArrayOptJSONArray.length()) {
                JSONObject jSONObject5 = new JSONObject();
                JSONObject jSONObject6 = jSONArrayOptJSONArray.getJSONObject(i14);
                this.f64808b.m55429b(jSONObject5, jSONObject6, "id");
                this.f64808b.m55429b(jSONObject5, jSONObject6, "version");
                this.f64808b.m55429b(jSONObject5, jSONObject6, PillElement.JSON_PROPERTY_LABEL);
                this.f64808b.m55429b(jSONObject5, jSONObject6, "description");
                this.f64808b.m55429b(jSONObject5, jSONObject6, "status");
                this.f64808b.m55429b(jSONObject5, jSONObject6, "newVersionAvailable");
                this.f64808b.m55429b(jSONObject5, jSONObject6, "purposeType");
                this.f64808b.m55429b(jSONObject5, jSONObject6, "consentLifeSpan");
                this.f64808b.m55429b(jSONObject5, jSONObject6, "externalReference");
                this.f64808b.m55429b(jSONObject5, jSONObject6, "order");
                m55162m(jSONObject5, this.f64810d, jSONObject6.optString("id"));
                jSONObject5.put("defaultConsentStatus", "OPT_OUT");
                jSONObject4.put(jSONObject6.optString("id"), jSONObject5);
                i14++;
                jSONArrayOptJSONArray = jSONArrayOptJSONArray;
            }
            this.f64807a.m55392a().edit().putString("OT_UC_PURPOSES_PURPOSE_SERVER_DATA", String.valueOf(jSONObject4)).apply();
            OTLogger.m55341a(3, "UCPurposesDataHandler", "Saved UC Purpose Server Data :" + this.f64807a.m55392a().getString("OT_UC_PURPOSES_PURPOSE_SERVER_DATA", ""));
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("purposes");
        JSONObject jSONObject7 = new JSONObject();
        if (jSONArrayOptJSONArray2 != null) {
            for (int i15 = 0; i15 < jSONArrayOptJSONArray2.length(); i15++) {
                try {
                    m55178q(jSONArrayOptJSONArray2, jSONObject7, i15);
                } catch (JSONException e14) {
                    OTLogger.m55341a(6, "UCPurposesDataHandler", "Error in saving topics data :" + e14.getMessage());
                }
                OTLogger.m55341a(3, "UCPurposesDataHandler", "Saved server Topic Data :" + this.f64807a.m55392a().getString("OT_UC_PURPOSES_TOPIC_SERVER_DATA", ""));
            }
        }
        try {
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("purposes");
            JSONObject jSONObject8 = new JSONObject();
            if (jSONArrayOptJSONArray3 != null) {
                for (int i16 = 0; i16 < jSONArrayOptJSONArray3.length(); i16++) {
                    m55171i(jSONArrayOptJSONArray3, jSONObject8, i16);
                }
                OTLogger.m55341a(3, "UCPurposesDataHandler", "Saved server Custom Pref Data :" + this.f64807a.m55392a().getString("OT_UC_PURPOSES_CUSTOM_PREF_SERVER_DATA", ""));
            }
        } catch (JSONException e15) {
            OTLogger.m55341a(6, "UCPurposesDataHandler", "Error in saving custom pref data :" + e15.getMessage());
        }
        JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("purposes");
        JSONObject jSONObject9 = this.f64811e;
        if (jSONArrayOptJSONArray4 != null) {
            for (int i17 = 0; i17 < jSONArrayOptJSONArray4.length(); i17++) {
                try {
                    JSONObject jSONObject10 = jSONArrayOptJSONArray4.getJSONObject(i17);
                    String strOptString = jSONObject10.optString("id");
                    if (jSONObject10.has("customPreferences")) {
                        JSONArray jSONArray = jSONObject10.getJSONArray("customPreferences");
                        for (int i18 = 0; i18 < jSONArray.length(); i18++) {
                            m55173k(jSONObject9, jSONArray, i18, strOptString);
                        }
                    }
                } catch (JSONException e16) {
                    OTLogger.m55341a(6, "UCPurposesDataHandler", "Error in saving CP options data :" + e16.getMessage());
                }
                OTLogger.m55341a(3, "UCPurposesDataHandler", "Saved server Custom Pref options Data :" + this.f64807a.m55392a().getString("OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA", ""));
            }
        }
        m55167e();
        JSONArray jSONArrayOptJSONArray5 = jSONObject.optJSONArray("purposes");
        if (jSONArrayOptJSONArray5 != null) {
            for (int i19 = 0; i19 < jSONArrayOptJSONArray5.length(); i19++) {
                try {
                    m55174l(jSONArrayOptJSONArray5.getJSONObject(i19), jSONObject3);
                } catch (JSONException e17) {
                    OTLogger.m55341a(6, "UCPurposesDataHandler", "UCP: error while creating broadcasting object:" + e17.toString());
                }
            }
        }
        this.f64807a.m55392a().edit().putString("OT_UCP_PURPOSE_RELATION_DATA", jSONObject3.toString()).apply();
        Context context = this.f64809c;
        if (C19596a.m55428d(jSONObject3) || (jSONArrayNames = jSONObject3.names()) == null) {
            return;
        }
        for (int i24 = 0; i24 < jSONArrayNames.length(); i24++) {
            try {
                String string = jSONArrayNames.getString(i24);
                JSONObject jSONObject11 = jSONObject3.getJSONObject(string);
                OTLogger.m55341a(4, "OTConsentChanges", "UCP: Sending " + string + " broadcast, value = " + jSONObject11);
                Intent intent = new Intent(string);
                intent.putExtra(OTBroadcastServiceKeys.UCP_EVENT_STATUS, jSONObject11.toString());
                intent.setPackage(context.getApplicationContext().getPackageName());
                context.sendBroadcast(intent);
            } catch (JSONException e18) {
                OTLogger.m55341a(6, "OTConsentChanges", "UCP: Failed to broadcast UCP consent changes," + e18.toString());
                return;
            }
        }
    }

    /* renamed from: k */
    public final void m55173k(@NonNull JSONObject jSONObject, @NonNull JSONArray jSONArray, int i14, @NonNull String str) throws JSONException {
        JSONObject jSONObject2 = jSONArray.getJSONObject(i14);
        String strOptString = jSONObject2.optString("id");
        if (jSONObject2.has("customPreferenceOptions")) {
            JSONArray jSONArray2 = jSONObject2.getJSONArray("customPreferenceOptions");
            OTLogger.m55341a(3, "UCPurposesDataHandler", "customPrefArraylength() optionsArray :" + jSONArray2.length());
            for (int i15 = 0; i15 < jSONArray2.length(); i15++) {
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = jSONArray2.getJSONObject(i15);
                String str2 = jSONObject4.optString("id") + str + strOptString;
                this.f64808b.m55429b(jSONObject3, jSONObject4, "id");
                this.f64808b.m55429b(jSONObject3, jSONObject4, PillElement.JSON_PROPERTY_LABEL);
                jSONObject3.put("customPreferenceId", strOptString);
                jSONObject3.put("purposeOptionsId", str2);
                jSONObject3.put("purposeId", str);
                m55162m(jSONObject3, this.f64811e, str2);
                jSONObject.put(str2, jSONObject3);
            }
            this.f64807a.m55392a().edit().putString("OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA", String.valueOf(jSONObject)).apply();
        }
    }

    /* renamed from: l */
    public final void m55174l(@NonNull JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        String strOptString = jSONObject.optString("id");
        jSONObject3.put("status", m55182u(strOptString));
        if (jSONObject.has("topics")) {
            JSONArray jSONArray = jSONObject.getJSONObject("topics").getJSONArray(UrlParamsAndKeys.optionsParam);
            for (int i14 = 0; i14 < jSONArray.length(); i14++) {
                String strOptString2 = jSONArray.getJSONObject(i14).optString("id", "");
                int iM55163a = m55163a(strOptString2, strOptString);
                if (iM55163a == -1) {
                    iM55163a = 0;
                }
                jSONObject4.put(strOptString2, iM55163a);
            }
        }
        jSONObject3.put("topics", jSONObject4);
        JSONObject jSONObject5 = new JSONObject();
        if (jSONObject.has("customPreferences")) {
            JSONArray jSONArray2 = jSONObject.getJSONArray("customPreferences");
            for (int i15 = 0; i15 < jSONArray2.length(); i15++) {
                JSONObject jSONObject6 = jSONArray2.getJSONObject(i15);
                String string = jSONObject6.getString("id");
                JSONArray jSONArray3 = jSONObject6.getJSONArray("customPreferenceOptions");
                JSONObject jSONObject7 = new JSONObject();
                for (int i16 = 0; i16 < jSONArray3.length(); i16++) {
                    String string2 = jSONArray3.getJSONObject(i16).getString("id");
                    int iM55164b = m55164b(string2, strOptString, string);
                    if (iM55164b == -1) {
                        iM55164b = 0;
                    }
                    jSONObject7.put(string2, iM55164b);
                }
                jSONObject5.put(string, jSONObject7);
            }
        }
        jSONObject3.put("custom_preferences", jSONObject5);
        jSONObject2.put(strOptString, jSONObject3);
    }

    /* renamed from: n */
    public JSONArray m55175n(@NonNull String str) throws JSONException {
        String string = this.f64807a.m55392a().getString("OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA", "");
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject(string);
            for (int i14 = 0; i14 < jSONObject.length(); i14++) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(jSONObject.names().get(i14).toString());
                if (str.equals(jSONObject2.optString("customPreferenceId"))) {
                    jSONArray.put(jSONObject2);
                }
            }
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "UCPurposesDataHandler", "Error in fetching CP options data by purposeCPId  :" + e14.getMessage());
        }
        OTLogger.m55341a(3, "UCPurposesDataHandler", "Options by Purpose and CustomPrefId :" + jSONArray);
        return jSONArray;
    }

    /* renamed from: o */
    public final void m55176o(@NonNull String str, @NonNull String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject(str2);
        if (jSONObject.has(str)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            if (jSONObject2.has("topics") && !C19596a.m55428d(jSONObject2.getJSONObject("topics"))) {
                JSONArray jSONArrayNames = jSONObject2.getJSONObject("topics").names();
                for (int i14 = 0; i14 < jSONArrayNames.length(); i14++) {
                    String string = jSONArrayNames.getString(i14);
                    m55181t(string.trim() + str.trim(), string, false);
                }
            }
            JSONObject jSONObject3 = jSONObject2.getJSONObject("custom_preferences");
            if (C19596a.m55428d(jSONObject3)) {
                return;
            }
            for (int i15 = 0; i15 < jSONObject3.length(); i15++) {
                String string2 = jSONObject3.names().getString(i15);
                JSONObject jSONObject4 = jSONObject3.getJSONObject(string2);
                for (int i16 = 0; i16 < jSONObject4.length(); i16++) {
                    String string3 = jSONObject4.names().getString(i16);
                    m55169g(string2, string3.trim() + str.trim() + string2.trim(), false, string3);
                }
            }
        }
    }

    /* renamed from: p */
    public void m55177p(@NonNull String str, @NonNull String str2, boolean z14) {
        try {
            if (this.f64812f.has(str)) {
                JSONObject jSONObjectOptJSONObject = this.f64812f.optJSONObject(str);
                C19573z.m55309B(z14, jSONObjectOptJSONObject, "OPT_IN", "OPT_OUT", str2, jSONObjectOptJSONObject.optString("id"));
            }
            OTLogger.m55341a(3, "UCPurposesDataHandler", "Updated topic object : " + this.f64812f.optJSONObject(str));
            C19573z.m55334t(this.f64807a, this.f64810d, this.f64812f, this.f64811e);
            m55179r(this.f64812f);
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "UCPurposesDataHandler", "Error in updating consent for topics :" + e14.getMessage());
        }
    }

    /* renamed from: q */
    public final void m55178q(@NonNull JSONArray jSONArray, @NonNull JSONObject jSONObject, int i14) throws JSONException {
        JSONObject jSONObject2 = jSONArray.getJSONObject(i14);
        String strOptString = jSONObject2.optString("id");
        if (jSONObject2.has("topics")) {
            JSONObject jSONObject3 = jSONObject2.getJSONObject("topics");
            if (jSONObject3.has(UrlParamsAndKeys.optionsParam)) {
                JSONArray jSONArray2 = jSONObject3.getJSONArray(UrlParamsAndKeys.optionsParam);
                for (int i15 = 0; i15 < jSONArray2.length(); i15++) {
                    JSONObject jSONObject4 = new JSONObject();
                    JSONObject jSONObject5 = jSONArray2.getJSONObject(i15);
                    this.f64808b.m55429b(jSONObject4, jSONObject5, "id");
                    this.f64808b.m55429b(jSONObject4, jSONObject5, "name");
                    this.f64808b.m55429b(jSONObject4, jSONObject5, "integrationKey");
                    jSONObject4.put("purposeId", strOptString);
                    jSONObject4.put("purposeTopicId", jSONObject5.optString("id") + strOptString);
                    m55162m(jSONObject4, this.f64812f, jSONObject5.optString("id") + strOptString);
                    jSONObject.put(jSONObject5.optString("id") + strOptString, jSONObject4);
                }
                this.f64807a.m55392a().edit().putString("OT_UC_PURPOSES_TOPIC_SERVER_DATA", String.valueOf(jSONObject)).apply();
            }
        }
    }

    /* renamed from: r */
    public void m55179r(@NonNull JSONObject jSONObject) throws JSONException {
        SharedPreferences.Editor editorEdit;
        String strValueOf;
        String str;
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(itKeys.next());
            if (jSONObjectOptJSONObject != null) {
                try {
                    jSONObjectOptJSONObject.put("transactionType", jSONObjectOptJSONObject.optString("userConsentStatus"));
                } catch (JSONException e14) {
                    OTLogger.m55341a(6, "UCPurposesDataHandler", "Error while updating previous selection to latest selection :" + e14.getMessage());
                }
            }
        }
        if (jSONObject.equals(this.f64810d)) {
            editorEdit = this.f64807a.m55392a().edit();
            strValueOf = String.valueOf(this.f64810d);
            str = "OT_UC_PURPOSES_PURPOSE_SERVER_DATA";
        } else if (jSONObject.equals(this.f64812f)) {
            editorEdit = this.f64807a.m55392a().edit();
            strValueOf = String.valueOf(this.f64812f);
            str = "OT_UC_PURPOSES_TOPIC_SERVER_DATA";
        } else {
            if (!jSONObject.equals(this.f64811e)) {
                return;
            }
            editorEdit = this.f64807a.m55392a().edit();
            strValueOf = String.valueOf(this.f64811e);
            str = "OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA";
        }
        editorEdit.putString(str, strValueOf).apply();
    }

    /* renamed from: s */
    public JSONArray m55180s(@NonNull String str) throws JSONException {
        String string = this.f64807a.m55392a().getString("OT_UC_PURPOSES_TOPIC_SERVER_DATA", "");
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject(string);
            for (int i14 = 0; i14 < jSONObject.length(); i14++) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(jSONObject.names().get(i14).toString());
                if (str.equals(jSONObject2.optString("purposeId"))) {
                    jSONArray.put(jSONObject2);
                }
            }
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "UCPurposesDataHandler", "Error in fetching topics data by purpose :" + e14.getMessage());
        }
        OTLogger.m55341a(3, "UCPurposesDataHandler", "Topics by PurposeId :" + jSONArray);
        return jSONArray;
    }

    /* renamed from: t */
    public void m55181t(@NonNull String str, @NonNull String str2, boolean z14) {
        try {
            if (!this.f64812f.has(str)) {
                OTLogger.m55341a(5, "UCPurposesDataHandler", "Invalid id passed to update topics");
                return;
            }
            JSONObject jSONObjectOptJSONObject = this.f64812f.optJSONObject(str);
            C19573z.m55309B(z14, jSONObjectOptJSONObject, "OPT_IN", "OPT_OUT", str2, jSONObjectOptJSONObject.optString("id"));
            OTLogger.m55341a(3, "UCPurposesDataHandler", "Updated topic id: " + str2 + " with status: " + z14);
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "UCPurposesDataHandler", "Error in updating consent for topics :" + e14.getMessage());
        }
    }

    /* renamed from: u */
    public int m55182u(@NonNull String str) {
        int iM55315a = C19573z.m55315a(this.f64810d, str);
        OTLogger.m55341a(4, "UCPurposesDataHandler", "UCP: Consent Status for Purpose id " + str + " : " + iM55315a);
        return iM55315a;
    }
}
