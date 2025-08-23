package br3;

import android.content.Context;
import android.preference.PreferenceManager;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.gpp.C19848d;
import com.onetrust.otpublishers.headless.gpp.C19850f;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: br3.a */
/* loaded from: classes11.dex */
public class C6927a {

    /* renamed from: a */
    public Context f36234a;

    public C6927a(@NonNull Context context) {
        this.f36234a = context;
    }

    @NonNull
    /* renamed from: a */
    public static Map<String, Integer> m29736a(@NonNull JSONObject jSONObject, JSONObject jSONObject2, @NonNull C19848d c19848d) {
        int iM56128a;
        int iM56128a2;
        if (jSONObject.optBoolean("knownChildApplicable")) {
            iM56128a = c19848d.m56128a(jSONObject2.optString("knownChildSell"));
            iM56128a2 = c19848d.m56128a(jSONObject2.optString("knownChildSharePI"));
        } else {
            iM56128a = 0;
            iM56128a2 = 0;
        }
        HashMap map = new HashMap();
        map.put("knownChildSell", Integer.valueOf(iM56128a));
        map.put("knownChildShare", Integer.valueOf(iM56128a2));
        return map;
    }

    /* renamed from: c */
    public static void m29737c(Map<String, Integer> map, StringBuilder sb4, String[] strArr) {
        for (String str : strArr) {
            Integer num = map.get(str);
            if (num != null) {
                sb4.append(C19850f.m56136a(num.intValue(), 2));
            }
        }
    }

    /* renamed from: b */
    public void m29738b() {
        try {
            C19848d c19848d = new C19848d(this.f36234a);
            if (c19848d.m56133g("CPRA") && c19848d.m56133g("CCPA")) {
                return;
            }
            String strM29739d = m29739d();
            OTLogger.m55341a(4, "OneTrust", "Gpp - California/CPRA String : " + strM29739d);
            if (C19598b.m55455u(strM29739d)) {
                return;
            }
            PreferenceManager.getDefaultSharedPreferences(this.f36234a).edit().putString(OTGppKeys.IAB_GPP_CALIFORNIA_STRING, strM29739d).apply();
        } catch (Exception e14) {
            OTLogger.m55341a(6, "OneTrust", "compute California/CPRA String failed:" + e14);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x01db  */
    @androidx.annotation.NonNull
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String m29739d() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 627
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: br3.C6927a.m29739d():java.lang.String");
    }
}
