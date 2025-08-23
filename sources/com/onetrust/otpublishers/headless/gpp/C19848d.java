package com.onetrust.otpublishers.headless.gpp;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Helper.C19546b0;
import com.onetrust.otpublishers.headless.Internal.Helper.C19573z;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19594e;
import com.onetrust.otpublishers.headless.Internal.Preferences.SharedPreferencesC19595f;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.gpp.d */
/* loaded from: classes11.dex */
public class C19848d {

    /* renamed from: a */
    public Context f66459a;

    /* renamed from: b */
    public C19593d f66460b;

    public C19848d(Context context) {
        this.f66459a = context;
        this.f66460b = new C19593d(context, "OTT_DEFAULT_USER");
    }

    @NonNull
    /* renamed from: e */
    public static StringBuilder m56127e(@NonNull Map<String, Integer> map, @NonNull String[] strArr) {
        StringBuilder sb4 = new StringBuilder();
        for (String str : strArr) {
            Integer num = map.get(str);
            if (num != null) {
                sb4.append(C19850f.m56136a(num.intValue(), 2));
            }
        }
        return sb4;
    }

    /* renamed from: a */
    public int m56128a(String str) {
        int i14;
        if (!m56132f(str)) {
            return 0;
        }
        Context context = this.f66459a;
        JSONObject jSONObject = new JSONObject();
        new JSONObject();
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (C19573z.m55339y(new C19593d(context, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        }
        C19594e c19594e = new C19594e(context);
        new C19546b0(context);
        try {
            i14 = jSONObject.has(str) ? jSONObject.getInt(str) : c19594e.m55400a(str);
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "CustomGroupDetails", "Error while getting updated value of Purpose Consent " + e14.getMessage());
            i14 = -1;
        }
        return i14 == 1 ? 2 : 1;
    }

    /* renamed from: b */
    public int m56129b(String str, String str2) {
        return (m56132f(str) || m56132f(str2)) ? 1 : 0;
    }

    /* renamed from: c */
    public int m56130c(boolean z14) {
        return z14 ? 1 : 2;
    }

    /* renamed from: d */
    public String m56131d(@NonNull C19593d c19593d) {
        String string = c19593d.m55392a().getString("OT_TEMPLATE_TYPE", "");
        return c19593d.m55392a().getBoolean("OT_USE_GPP_USNATIONAL", false) ? "USNATIONAL" : C19598b.m55455u(string) ? "" : string;
    }

    /* renamed from: f */
    public boolean m56132f(@NonNull String str) {
        return !C19598b.m55455u(str) && C19598b.m55452r(str, this.f66460b.m55392a().getString("OT_UI_VALID_GROUP_IDS", ""));
    }

    /* renamed from: g */
    public boolean m56133g(@NonNull String str) {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        boolean z14;
        Context context = this.f66459a;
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
        return (sharedPreferences.getBoolean("OT_GPP_IS_ENABLED", false) && str.equalsIgnoreCase(m56131d(this.f66460b))) ? false : true;
    }
}
