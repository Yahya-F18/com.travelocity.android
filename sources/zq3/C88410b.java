package zq3;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.C19596a;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Helper.C19573z;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Internal.Preferences.SharedPreferencesC19595f;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19648f;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: zq3.b */
/* loaded from: classes11.dex */
public final class C88410b {

    /* renamed from: w */
    public static C88410b f365932w;

    /* renamed from: a */
    public JSONObject f365933a;

    /* renamed from: o */
    public boolean f365947o;

    /* renamed from: s */
    public boolean f365951s;

    /* renamed from: t */
    public boolean f365952t;

    /* renamed from: b */
    public String f365934b = "On";

    /* renamed from: c */
    public String f365935c = "Off";

    /* renamed from: d */
    public String f365936d = "SUB-CATEGORIES";

    /* renamed from: e */
    public String f365937e = "";

    /* renamed from: f */
    public String f365938f = "";

    /* renamed from: g */
    public String f365939g = "";

    /* renamed from: h */
    public String f365940h = "";

    /* renamed from: i */
    public String f365941i = "";

    /* renamed from: j */
    public String f365942j = "";

    /* renamed from: k */
    public String f365943k = "";

    /* renamed from: l */
    public String f365944l = "";

    /* renamed from: m */
    public String f365945m = "";

    /* renamed from: n */
    public String f365946n = "";

    /* renamed from: p */
    public String f365948p = "";

    /* renamed from: q */
    public String f365949q = "";

    /* renamed from: r */
    public boolean f365950r = true;

    /* renamed from: u */
    public C19648f f365953u = new C19648f();

    /* renamed from: v */
    public C19648f f365954v = new C19648f();

    @NonNull
    /* renamed from: a */
    public static C19648f m278129a(@NonNull JSONObject jSONObject) {
        C19648f c19648f = new C19648f();
        if (jSONObject.has("color")) {
            c19648f.f65299b = jSONObject.getString("color");
        }
        if (jSONObject.has(OTUXParamsKeys.OT_UX_TEXT_COLOR)) {
            c19648f.f65300c = jSONObject.getString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
        }
        return c19648f;
    }

    /* renamed from: b */
    public static synchronized C88410b m278130b() {
        try {
            if (f365932w == null) {
                f365932w = new C88410b();
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f365932w;
    }

    /* renamed from: c */
    public void m278131c(@NonNull Context context) {
        String str;
        String str2;
        String str3;
        SharedPreferencesC19595f sharedPreferencesC19595f;
        boolean z14;
        JSONObject jSONObjectOptJSONObject;
        try {
            JSONObject jSONObject = this.f365933a;
            if (jSONObject != null) {
                str = "showFilterIcon";
                str2 = OTVendorListMode.GENERAL;
                str3 = "vendorListData";
            } else {
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                str = "showFilterIcon";
                SharedPreferences sharedPreferencesM55392a = new C19593d(context, "OTT_DEFAULT_USER", false).m55392a();
                Boolean bool = Boolean.FALSE;
                boolean zM55339y = C19573z.m55339y(sharedPreferencesM55392a.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false);
                str2 = OTVendorListMode.GENERAL;
                if (zM55339y) {
                    str3 = "vendorListData";
                    sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z14 = true;
                } else {
                    str3 = "vendorListData";
                    sharedPreferencesC19595f = null;
                    z14 = false;
                }
                new C19593d(context, "OTT_DEFAULT_USER");
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                SharedPreferencesC19595f sharedPreferencesC19595f2 = sharedPreferencesC19595f;
                if (C19573z.m55339y(new C19593d(context, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                    new SharedPreferencesC19595f(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
                if (z14) {
                    sharedPreferences = sharedPreferencesC19595f2;
                }
                String string = sharedPreferences.getString("OT_OTT_DATA", null);
                jSONObject = !C19598b.m55455u(string) ? new JSONObject(string) : null;
            }
            this.f365933a = jSONObject;
            if (C19596a.m55428d(jSONObject)) {
                return;
            }
            JSONObject jSONObjectOptJSONObject2 = this.f365933a.optJSONObject("preferenceCenterData");
            if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.has("purposeList") && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("purposeList")) != null) {
                this.f365934b = jSONObjectOptJSONObject.optString("ActiveText");
                this.f365935c = jSONObjectOptJSONObject.optString("InactiveText");
                this.f365936d = jSONObjectOptJSONObject.optString("SubCategoryHeaderText");
                this.f365947o = jSONObjectOptJSONObject.optBoolean("InteractionChoiceIsConsentShow");
                OTLogger.m55341a(3, "OTTDataParser", "isInteractionChoiceIsConsent: " + this.f365947o);
                this.f365948p = jSONObjectOptJSONObject.optString("InteractionChoiceText");
            }
            JSONObject jSONObject2 = this.f365933a.getJSONObject("bannerData");
            m278132d(jSONObject2, true);
            if (jSONObject2.has(OTUXParamsKeys.OT_UX_BUTTONS)) {
                JSONObject jSONObject3 = jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_BUTTONS);
                if (jSONObject3.has(OTUXParamsKeys.OT_UX_SHOW_PREFERENCES)) {
                    this.f365954v = m278129a(jSONObject3.getJSONObject(OTUXParamsKeys.OT_UX_SHOW_PREFERENCES));
                }
                if (jSONObject3.has(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST)) {
                    this.f365953u = m278129a(jSONObject3.getJSONObject(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST));
                }
            }
            JSONObject jSONObject4 = this.f365933a.getJSONObject("preferenceCenterData");
            m278132d(jSONObject4, false);
            if (jSONObject4.has("menu")) {
                JSONObject jSONObject5 = jSONObject4.getJSONObject("menu");
                this.f365941i = jSONObject5.optString("color");
                this.f365942j = jSONObject5.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
                this.f365943k = jSONObject5.optString("focusColor");
                this.f365944l = jSONObject5.optString("focusTextColor");
                this.f365945m = jSONObject5.optString("activeColor");
                this.f365946n = jSONObject5.optString("activeTextColor");
            }
            JSONObject jSONObject6 = this.f365933a;
            String str4 = str3;
            if (jSONObject6.has(str4)) {
                JSONObject jSONObject7 = jSONObject6.getJSONObject(str4);
                String str5 = str2;
                if (jSONObject7.has(str5)) {
                    JSONObject jSONObject8 = jSONObject7.getJSONObject(str5);
                    String str6 = str;
                    if (jSONObject8.has(str6)) {
                        this.f365950r = jSONObject8.getBoolean(str6);
                    }
                }
            }
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OneTrust", "Error while parsing OTT data, error: " + e14.getMessage());
        }
    }

    /* renamed from: d */
    public final void m278132d(@NonNull JSONObject jSONObject, boolean z14) throws JSONException {
        if (jSONObject.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(OTVendorListMode.GENERAL);
            if (!z14) {
                this.f365939g = jSONObject2.optString("buttonFocusColor");
                this.f365940h = jSONObject2.optString("buttonFocusTextColor");
                this.f365952t = jSONObject2.optBoolean("buttonBorderShow");
            } else {
                this.f365937e = jSONObject2.optString("buttonFocusColor");
                this.f365938f = jSONObject2.optString("buttonFocusTextColor");
                this.f365949q = jSONObject2.optString("layout", "right");
                this.f365951s = jSONObject2.optBoolean("buttonBorderShow");
            }
        }
    }
}
