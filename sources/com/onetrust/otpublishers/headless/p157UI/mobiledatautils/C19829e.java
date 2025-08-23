package com.onetrust.otpublishers.headless.p157UI.mobiledatautils;

import android.content.Context;
import android.os.Bundle;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.C19596a;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Helper.C19562o;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19657o;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19664v;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19665w;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.UI.mobiledatautils.e */
/* loaded from: classes11.dex */
public class C19829e {

    /* renamed from: b */
    public String f66296b;

    /* renamed from: c */
    public boolean f66297c;

    /* renamed from: d */
    public String f66298d;

    /* renamed from: e */
    public boolean f66299e;

    /* renamed from: f */
    public boolean f66300f;

    /* renamed from: g */
    public boolean f66301g;

    /* renamed from: h */
    public String f66302h;

    /* renamed from: i */
    public String f66303i;

    /* renamed from: k */
    public String f66305k;

    /* renamed from: l */
    public String f66306l;

    /* renamed from: m */
    public C19665w f66307m;

    /* renamed from: n */
    public C19664v f66308n;

    /* renamed from: o */
    public OTPublishersHeadlessSDK f66309o;

    /* renamed from: p */
    public Context f66310p;

    /* renamed from: a */
    public JSONObject f66295a = new JSONObject();

    /* renamed from: j */
    public boolean f66304j = false;

    /* renamed from: c */
    public static void m56056c(C19643c c19643c, JSONObject jSONObject, JSONObject jSONObject2, String str) {
        String strOptString = jSONObject.optString("GroupNameMobile");
        if (C19598b.m55455u(strOptString)) {
            strOptString = jSONObject.optString("GroupName");
        }
        c19643c.f65264e = strOptString;
        if (C19598b.m55455u(c19643c.f65262c)) {
            c19643c.f65262c = jSONObject2.optString(str);
        }
    }

    /* renamed from: d */
    public static void m56057d(C19657o c19657o, String str, JSONObject jSONObject, String str2) {
        if (C19598b.m55455u(c19657o.f65325a.f65262c)) {
            C19643c c19643c = c19657o.f65325a;
            String strOptString = jSONObject.optString(str2);
            if (!C19598b.m55455u(c19643c.f65262c)) {
                strOptString = c19643c.f65262c;
            }
            c19643c.f65262c = strOptString;
        }
        if (C19598b.m55455u(c19657o.f65325a.f65264e)) {
            c19657o.f65325a.f65264e = str;
        }
    }

    /* renamed from: e */
    public static void m56058e(@NonNull JSONObject jSONObject, @NonNull TextView textView, @NonNull TextView textView2, @NonNull String str, @NonNull C19562o c19562o) {
        if (!jSONObject.getBoolean("IsIabPurpose") && m56059f(jSONObject)) {
            if ("top".equalsIgnoreCase(str)) {
                textView2.setVisibility(0);
                textView = textView2;
            } else {
                textView.setVisibility(0);
            }
            textView.setText(c19562o.f64832b);
        }
    }

    /* renamed from: f */
    public static boolean m56059f(@NonNull JSONObject jSONObject) throws JSONException {
        boolean z14;
        boolean zM55427c = C19596a.m55427c(jSONObject.optJSONArray("GeneralVendorsIds"));
        if (!jSONObject.has("SubGroups") && !zM55427c) {
            return true;
        }
        if (!jSONObject.has("SubGroups") || jSONObject.getBoolean("IsIabPurpose")) {
            z14 = false;
        } else {
            JSONArray jSONArray = jSONObject.getJSONArray("SubGroups");
            z14 = false;
            for (int i14 = 0; i14 < jSONArray.length(); i14++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i14);
                if (jSONObject2.getBoolean("IsIabPurpose")) {
                    return false;
                }
                if (!C19596a.m55427c(jSONObject2.optJSONArray("GeneralVendorsIds"))) {
                    z14 = true;
                }
            }
        }
        return !zM55427c || z14;
    }

    /* renamed from: i */
    public static boolean m56060i(@NonNull JSONObject jSONObject) throws JSONException {
        if (jSONObject.has("ShowSDKListLink") && !jSONObject.getBoolean("ShowSDKListLink")) {
            return false;
        }
        if (!jSONObject.getBoolean("IsIabPurpose") && jSONObject.getJSONArray("FirstPartyCookies").length() > 0) {
            return true;
        }
        if (jSONObject.has("SubGroups")) {
            JSONArray jSONArray = jSONObject.getJSONArray("SubGroups");
            for (int i14 = 0; i14 < jSONArray.length(); i14++) {
                if (!jSONArray.getJSONObject(i14).getBoolean("IsIabPurpose")) {
                    return true;
                }
            }
        }
        return false;
    }

    @NonNull
    /* renamed from: a */
    public Bundle m56061a(@NonNull Map<String, String> map) throws JSONException {
        Bundle bundle = new Bundle();
        try {
            if (!this.f66295a.getBoolean("IsIabPurpose") && !C19596a.m55427c(this.f66295a.getJSONArray("GeneralVendorsIds"))) {
                map.put(this.f66298d, this.f66296b);
            }
            if (this.f66295a.has("SubGroups")) {
                JSONArray jSONArray = this.f66295a.getJSONArray("SubGroups");
                int length = jSONArray.length();
                for (int i14 = 0; i14 < length; i14++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i14);
                    if (!jSONObject.getBoolean("IsIabPurpose")) {
                        map.put(jSONObject.getString("CustomGroupId"), jSONObject.getString("Type"));
                    }
                }
            }
            bundle.putBoolean("IS_FILTERED_VENDOR_LIST", true);
            bundle.putString("PURPOSE_MAP", map.toString());
            return bundle;
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "PC Detail", "General vendor: error while setting filtered groups " + e14.getMessage());
            return bundle;
        }
    }

    @NonNull
    /* renamed from: b */
    public JSONObject m56062b() {
        return this.f66295a;
    }

    @NonNull
    /* renamed from: g */
    public Bundle m56063g(@NonNull Map<String, String> map) throws JSONException {
        Bundle bundle = new Bundle();
        try {
            if (!this.f66297c && this.f66295a.getBoolean("IsIabPurpose")) {
                map.put(this.f66298d, this.f66296b);
            }
            if (this.f66295a.has("SubGroups")) {
                JSONArray jSONArray = this.f66295a.getJSONArray("SubGroups");
                int length = jSONArray.length();
                for (int i14 = 0; i14 < length; i14++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i14);
                    if (jSONObject.getBoolean("IsIabPurpose")) {
                        map.put(jSONObject.getString("CustomGroupId"), jSONObject.getString("Type"));
                    }
                }
            }
            bundle.putBoolean("IS_FILTERED_VENDOR_LIST", true);
            bundle.putString("PURPOSE_MAP", map.toString());
            return bundle;
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "PC Detail", "error in parsing vendorlist link on setCategoriesForVendorList: " + e14.getMessage());
            return bundle;
        }
    }

    /* renamed from: h */
    public String m56064h() {
        return this.f66306l;
    }

    /* renamed from: j */
    public C19664v m56065j() {
        return this.f66308n;
    }

    /* renamed from: k */
    public C19665w m56066k() {
        return this.f66307m;
    }

    /* renamed from: l */
    public boolean m56067l() {
        return this.f66301g;
    }

    /* renamed from: m */
    public boolean m56068m() {
        return this.f66300f;
    }

    /* renamed from: n */
    public boolean m56069n() {
        return this.f66299e;
    }
}
