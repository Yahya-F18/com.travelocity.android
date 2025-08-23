package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Public.DataModel.OTGeolocationModel;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.Internal.Helper.q */
/* loaded from: classes11.dex */
public class C19564q {

    /* renamed from: a */
    public C19593d f64837a;

    public C19564q(@NonNull Context context) {
        this.f64837a = new C19593d(context, "OTT_DEFAULT_USER");
    }

    /* renamed from: a */
    public OTGeolocationModel m55251a(int i14) {
        SharedPreferences sharedPreferencesM55392a;
        String str;
        String string = "";
        if (i14 == 1) {
            sharedPreferencesM55392a = this.f64837a.m55392a();
            str = "OTT_USER_CONSENT_LOCATION";
        } else {
            if (i14 != 2) {
                if (i14 == 3) {
                    sharedPreferencesM55392a = this.f64837a.m55392a();
                    str = "OT_CONSENTED_LOCATION";
                }
                return m55253c(string);
            }
            sharedPreferencesM55392a = this.f64837a.m55392a();
            str = "OT_DATA_DOWNLOADED_GEO_LOCATION";
        }
        string = sharedPreferencesM55392a.getString(str, "");
        return m55253c(string);
    }

    /* renamed from: b */
    public OTGeolocationModel m55252b(int i14, @NonNull String str, @NonNull String str2) throws JSONException {
        SharedPreferences.Editor editorEdit;
        String string;
        String str3;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("country", str);
        jSONObject.put("state", str2);
        if (i14 == 1) {
            editorEdit = this.f64837a.m55392a().edit();
            string = jSONObject.toString();
            str3 = "OTT_USER_CONSENT_LOCATION";
        } else {
            if (i14 != 2) {
                if (i14 == 3) {
                    editorEdit = this.f64837a.m55392a().edit();
                    string = jSONObject.toString();
                    str3 = "OT_CONSENTED_LOCATION";
                }
                return m55253c(jSONObject.toString());
            }
            editorEdit = this.f64837a.m55392a().edit();
            string = jSONObject.toString();
            str3 = "OT_DATA_DOWNLOADED_GEO_LOCATION";
        }
        editorEdit.putString(str3, string).apply();
        return m55253c(jSONObject.toString());
    }

    /* renamed from: c */
    public OTGeolocationModel m55253c(String str) {
        if (C19598b.m55455u(str)) {
            return null;
        }
        OTGeolocationModel oTGeolocationModel = new OTGeolocationModel();
        try {
            JSONObject jSONObject = new JSONObject(str);
            oTGeolocationModel.country = jSONObject.optString("country");
            oTGeolocationModel.state = jSONObject.optString("state");
            return oTGeolocationModel;
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "GLDataHandler", "error in formatting ott data with err = " + e14.getMessage());
            return oTGeolocationModel;
        }
    }
}
