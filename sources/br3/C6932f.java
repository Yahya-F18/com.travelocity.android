package br3;

import android.content.Context;
import android.preference.PreferenceManager;
import androidx.annotation.NonNull;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.gpp.C19846b;
import com.onetrust.otpublishers.headless.gpp.C19848d;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: br3.f */
/* loaded from: classes11.dex */
public class C6932f {

    /* renamed from: a */
    public Context f36239a;

    public C6932f(@NonNull Context context) {
        this.f36239a = context;
    }

    @NonNull
    /* renamed from: a */
    public static StringBuilder m29748a(@NonNull JSONObject jSONObject, JSONObject jSONObject2, @NonNull C19848d c19848d) {
        int iM56128a;
        int iM56128a2;
        int iM56128a3;
        int iM56128a4;
        int iM56128a5;
        int iM56128a6;
        int iM56128a7;
        int iM56128a8;
        if (jSONObject.optBoolean("sensitiveDataProcessApplicable")) {
            iM56128a = c19848d.m56128a(jSONObject2.optString("race"));
            iM56128a3 = c19848d.m56128a(jSONObject2.optString("religion"));
            iM56128a4 = c19848d.m56128a(jSONObject2.optString(PlaceTypes.HEALTH));
            iM56128a5 = c19848d.m56128a(jSONObject2.optString("sexualOrientation"));
            iM56128a6 = c19848d.m56128a(jSONObject2.optString("immigration"));
            iM56128a7 = c19848d.m56128a(jSONObject2.optString("genetic"));
            iM56128a8 = c19848d.m56128a(jSONObject2.optString("biometric"));
            iM56128a2 = c19848d.m56128a(jSONObject2.optString("geolocation"));
        } else {
            iM56128a = 0;
            iM56128a2 = 0;
            iM56128a3 = 0;
            iM56128a4 = 0;
            iM56128a5 = 0;
            iM56128a6 = 0;
            iM56128a7 = 0;
            iM56128a8 = 0;
        }
        HashMap map = new HashMap();
        map.put("sdp1", Integer.valueOf(iM56128a));
        map.put("sdp2", Integer.valueOf(iM56128a3));
        map.put("sdp3", Integer.valueOf(iM56128a4));
        map.put("sdp4", Integer.valueOf(iM56128a5));
        map.put("sdp5", Integer.valueOf(iM56128a6));
        map.put("sdp6", Integer.valueOf(iM56128a7));
        map.put("sdp7", Integer.valueOf(iM56128a8));
        map.put("sdp8", Integer.valueOf(iM56128a2));
        return C19848d.m56127e(map, new String[]{"sdp1", "sdp2", "sdp3", "sdp4", "sdp5", "sdp6", "sdp7", "sdp8"});
    }

    /* renamed from: b */
    public void m29749b() {
        String str = "";
        try {
            Context context = this.f36239a;
            C19593d c19593d = new C19593d(context, "OTT_DEFAULT_USER");
            C19593d c19593d2 = new C19593d(context, "OTT_DEFAULT_USER");
            new C19846b(context);
            if (c19593d2.m55392a().getBoolean("OT_GPP_IS_ENABLED", false)) {
                String string = c19593d.m55392a().getString("OT_TEMPLATE_TYPE", "");
                if (!C19598b.m55455u(string)) {
                    str = string;
                }
                if (c19593d.m55392a().getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                    str = "USNATIONAL";
                }
                if ("CDPA".equalsIgnoreCase(str)) {
                    String strM29750c = m29750c();
                    OTLogger.m55341a(4, "OneTrust", "Gpp - CDPA (Virginia) String : " + strM29750c);
                    if (C19598b.m55455u(strM29750c)) {
                        return;
                    }
                    PreferenceManager.getDefaultSharedPreferences(this.f36239a).edit().putString(OTGppKeys.IAB_GPP_USVA_STRING, strM29750c).apply();
                }
            }
        } catch (Exception e14) {
            OTLogger.m55341a(6, "OneTrust", "computeVirginiaString failed:" + e14);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00da  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String m29750c() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: br3.C6932f.m29750c():java.lang.String");
    }
}
