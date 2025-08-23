package com.onetrust.otpublishers.headless.Internal.profile;

import android.content.Context;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import java.util.Locale;
import org.json.JSONException;

/* renamed from: com.onetrust.otpublishers.headless.Internal.profile.b */
/* loaded from: classes11.dex */
public class C19600b {

    /* renamed from: a */
    public final C19593d f64937a;

    /* renamed from: b */
    public final Context f64938b;

    public C19600b(@NonNull Context context) {
        this.f64938b = context;
        this.f64937a = new C19593d(context, "OTT_DEFAULT_USER", false);
    }

    /* renamed from: a */
    public boolean m55475a(String str) {
        if (str == null || C19598b.m55455u(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.US);
        this.f64937a.m55392a().edit().putString("OT_ACTIVE_PROFILE_ID", lowerCase).apply();
        OTLogger.m55341a(3, "MultiProfileFile", "Active profile set to = " + lowerCase);
        return true;
    }

    /* renamed from: b */
    public boolean m55476b(String str, String str2, boolean z14, boolean z15) {
        OTLogger.m55341a(3, "MultiProfileFile", "setProfile called, currentActiveProfileId = " + str + " , newProfileID = " + str2 + " , backupDefaultSharedPreferenceData = " + z14 + ", restoreDefaultSharedPreferenceData = " + z15);
        if (str2 != null && !C19598b.m55455u(str2)) {
            String lowerCase = str2.toLowerCase(Locale.US);
            C19599a c19599a = new C19599a(this.f64938b);
            if (lowerCase.equalsIgnoreCase(str)) {
                z14 = false;
                z15 = false;
            }
            c19599a.m55471d(str, z14, z14);
            m55475a(lowerCase);
            try {
                if (C19602d.m55477h(str2, this.f64937a)) {
                    return true;
                }
                c19599a.m55470c(lowerCase, z15);
                return true;
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "MultiProfileFile", "Error on updating multi-profile id maps. Error = " + e14.getMessage());
            }
        }
        return false;
    }

    public C19600b(Context context, @NonNull C19593d c19593d) {
        this.f64938b = context;
        this.f64937a = c19593d;
    }
}
