package br3;

import android.content.Context;
import android.preference.PreferenceManager;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.gpp.C19846b;

/* renamed from: br3.d */
/* loaded from: classes11.dex */
public class C6930d {

    /* renamed from: a */
    public Context f36237a;

    public C6930d(@NonNull Context context) {
        this.f36237a = context;
    }

    /* renamed from: a */
    public void m29744a() {
        String str = "";
        try {
            Context context = this.f36237a;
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
                if ("USNATIONAL".equalsIgnoreCase(str)) {
                    String strM29745b = m29745b();
                    OTLogger.m55341a(4, "OneTrust", "Gpp - US NATIONAL String : " + strM29745b);
                    if (C19598b.m55455u(strM29745b)) {
                        return;
                    }
                    PreferenceManager.getDefaultSharedPreferences(this.f36237a).edit().putString(OTGppKeys.IAB_GPP_US_NAT_STRING, strM29745b).apply();
                }
            }
        } catch (Exception e14) {
            OTLogger.m55341a(6, "OneTrust", "computeUSNationalString failed:" + e14);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0294  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String m29745b() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 860
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: br3.C6930d.m29745b():java.lang.String");
    }
}
