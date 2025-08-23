package br3;

import android.content.Context;
import android.preference.PreferenceManager;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.gpp.C19846b;

/* renamed from: br3.c */
/* loaded from: classes11.dex */
public class C6929c {

    /* renamed from: a */
    public Context f36236a;

    public C6929c(@NonNull Context context) {
        this.f36236a = context;
    }

    /* renamed from: a */
    public void m29742a() {
        String str = "";
        try {
            Context context = this.f36236a;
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
                if ("CTDPA".equalsIgnoreCase(str)) {
                    String strM29743b = m29743b();
                    OTLogger.m55341a(4, "OneTrust", "Gpp - CTDPA (Connecticut) String : " + strM29743b);
                    if (C19598b.m55455u(strM29743b)) {
                        return;
                    }
                    PreferenceManager.getDefaultSharedPreferences(this.f36236a).edit().putString(OTGppKeys.IAB_GPP_USCT_STRING, strM29743b).apply();
                }
            }
        } catch (Exception e14) {
            OTLogger.m55341a(6, "OneTrust", "computeConnecticutString failed:" + e14);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0108  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String m29743b() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: br3.C6929c.m29743b():java.lang.String");
    }
}
