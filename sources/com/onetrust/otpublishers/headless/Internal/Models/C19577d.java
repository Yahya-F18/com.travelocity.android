package com.onetrust.otpublishers.headless.Internal.Models;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Helper.C19573z;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Internal.Preferences.SharedPreferencesC19595f;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.Internal.Models.d */
/* loaded from: classes11.dex */
public class C19577d {

    /* renamed from: a */
    public Context f64872a;

    /* renamed from: b */
    public SharedPreferences f64873b;

    public C19577d(@NonNull Context context) {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        this.f64872a = context;
        boolean z14 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (C19573z.m55339y(new C19593d(context, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z14 = true;
            sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            sharedPreferencesC19595f = null;
        }
        this.f64873b = z14 ? sharedPreferencesC19595f : sharedPreferences;
    }

    /* renamed from: a */
    public long m55350a() {
        String string = this.f64873b.getString("OTT_LAST_GIVEN_CONSENT", "0");
        if (C19598b.m55455u(string)) {
            return 0L;
        }
        return Long.parseLong(string);
    }

    /* renamed from: b */
    public void m55351b(@NonNull String str) {
        this.f64873b.edit().putString("OTT_LAST_RE_CONSENT_DATE", str).apply();
    }

    /* renamed from: c */
    public boolean m55352c(@NonNull JSONObject jSONObject) {
        String str;
        if (!jSONObject.has("LastReconsentDate")) {
            return false;
        }
        String string = !jSONObject.isNull("LastReconsentDate") ? jSONObject.get("LastReconsentDate").toString() : null;
        if (!C19598b.m55455u(string) && !jSONObject.isNull("LastReconsentDate")) {
            long j14 = Long.parseLong(string);
            long jM55350a = m55350a();
            long jM55354e = m55354e();
            if (jM55350a == 0 || j14 <= jM55350a) {
                str = (jM55350a == 0 && jM55354e != -1 && j14 > jM55354e) ? "Reconsent Status: Show Banner is enabled for current geolocation rule and previous lastReconsentDateFromServer is older than lastReconsentDateFromServer" : "Reconsent Status: Show Banner is enabled for current geolocation rule and user consent is older than lastReconsentDateFromServer";
            }
            OTLogger.m55341a(4, "ShowBanner", str);
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0088 A[Catch: Exception -> 0x0061, TRY_LEAVE, TryCatch #1 {Exception -> 0x0061, blocks: (B:8:0x004f, B:10:0x005b, B:17:0x0082, B:19:0x0088, B:16:0x007d, B:15:0x0064), top: B:133:0x004f, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a6  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int m55353d(org.json.JSONObject r22) {
        /*
            Method dump skipped, instructions count: 893
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Internal.Models.C19577d.m55353d(org.json.JSONObject):int");
    }

    /* renamed from: e */
    public long m55354e() {
        String string = this.f64873b.getString("OTT_LAST_RE_CONSENT_DATE", String.valueOf(-1L));
        if (!C19598b.m55455u(string)) {
            return Long.parseLong(string);
        }
        OTLogger.m55341a(4, "ShowBanner", "Last re-consent date not initialized, it will be set once OT SDK initialized.");
        return -1L;
    }
}
