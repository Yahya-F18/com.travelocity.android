package br3;

import android.content.Context;
import android.preference.PreferenceManager;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.gpp.C19846b;

/* renamed from: br3.b */
/* loaded from: classes11.dex */
public class C6928b {

    /* renamed from: a */
    public Context f36235a;

    public C6928b(@NonNull Context context) {
        this.f36235a = context;
    }

    /* renamed from: a */
    public void m29740a() {
        String str = "";
        try {
            Context context = this.f36235a;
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
                if ("COLORADO".equalsIgnoreCase(str)) {
                    String strM29741b = m29741b();
                    OTLogger.m55341a(4, "OneTrust", "Gpp - CPA (Colorado) String : " + strM29741b);
                    if (C19598b.m55455u(strM29741b)) {
                        return;
                    }
                    PreferenceManager.getDefaultSharedPreferences(this.f36235a).edit().putString(OTGppKeys.IAB_GPP_USCO_STRING, strM29741b).apply();
                }
            }
        } catch (Exception e14) {
            OTLogger.m55341a(6, "OneTrust", "computeColoradoString failed:" + e14);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0188  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String m29741b() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 535
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: br3.C6928b.m29741b():java.lang.String");
    }
}
