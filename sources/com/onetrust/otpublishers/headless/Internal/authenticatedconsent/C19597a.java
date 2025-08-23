package com.onetrust.otpublishers.headless.Internal.authenticatedconsent;

import android.content.Context;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import java.time.Instant;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.Internal.authenticatedconsent.a */
/* loaded from: classes11.dex */
public class C19597a {

    /* renamed from: a */
    public final Context f64935a;

    public C19597a(@NonNull Context context) {
        this.f64935a = context;
    }

    /* renamed from: a */
    public static long m55430a(String str) {
        if (C19598b.m55455u(str)) {
            return 0L;
        }
        return Long.parseLong(str);
    }

    /* renamed from: c */
    public static boolean m55431c(JSONObject jSONObject, boolean z14) throws JSONException {
        JSONObject jSONObject2 = jSONObject.getJSONObject("fetch");
        if (jSONObject2.has("preferences") && jSONObject2.getJSONArray("preferences").length() == 0) {
            return true;
        }
        return z14;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00da  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m55432b() {
        /*
            Method dump skipped, instructions count: 657
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Internal.authenticatedconsent.C19597a.m55432b():boolean");
    }

    /* renamed from: d */
    public final boolean m55433d(boolean z14, long j14, @NonNull JSONObject jSONObject) throws JSONException {
        long epochMilli;
        if (jSONObject.has("preferences")) {
            JSONArray jSONArray = jSONObject.getJSONArray("preferences");
            if (jSONArray.length() != 0) {
                long j15 = 0;
                for (int i14 = 0; i14 < jSONArray.length(); i14++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i14);
                    if (jSONObject2.has("consentDate")) {
                        String string = jSONObject2.getString("consentDate");
                        epochMilli = ("null".equalsIgnoreCase(string) || C19598b.m55455u(string)) ? -1L : Instant.parse(string).toEpochMilli();
                    } else {
                        epochMilli = 0;
                    }
                    if (epochMilli > j15) {
                        j15 = epochMilli;
                    }
                }
                OTLogger.m55341a(3, "authenticatedConsentFlow", "recent consented time stamp = " + j15);
                if (j14 > j15) {
                    return true;
                }
            }
        }
        return z14;
    }

    /* renamed from: e */
    public final boolean m55434e() {
        String string;
        try {
            string = new C19593d(this.f64935a, "OTT_DEFAULT_USER").m55392a().getString("OT_PROFILE_DATA", "");
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OneTrust", "error while getting profile data json, err: " + e14.getMessage());
        }
        JSONObject jSONObject = !C19598b.m55455u(string) ? new JSONObject(string) : new JSONObject();
        boolean zM55431c = false;
        if (jSONObject.has("fetch")) {
            try {
                zM55431c = m55431c(jSONObject, false);
            } catch (JSONException unused) {
                OTLogger.m55341a(6, "authenticatedConsentFlow", "Error on parsing profile data.");
            }
        }
        OTLogger.m55341a(3, "authenticatedConsentFlow", "New user profile flow = " + zM55431c);
        return zM55431c;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|2|(2:4|(1:6)(2:7|(2:9|10)))(10:12|(3:14|(4:19|(1:22)|23|(1:25))|26)|27|42|28|(1:30)(1:34)|35|(2:44|37)|40|41)|11|27|42|28|(0)(0)|35|(0)|40|41) */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00df, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00e0, code lost:
    
        com.onetrust.otpublishers.headless.Internal.Log.OTLogger.m55341a(6, "OneTrust", "error while getting profile data json, err: " + r0.getMessage());
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d9 A[Catch: JSONException -> 0x00df, TRY_LEAVE, TryCatch #0 {JSONException -> 0x00df, blocks: (B:28:0x00c9, B:30:0x00d9), top: B:42:0x00c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0107 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m55435f(java.lang.String r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Internal.authenticatedconsent.C19597a.m55435f(java.lang.String):boolean");
    }
}
