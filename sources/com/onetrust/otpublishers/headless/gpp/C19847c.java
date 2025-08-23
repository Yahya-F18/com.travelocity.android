package com.onetrust.otpublishers.headless.gpp;

import android.content.Context;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.gpp.c */
/* loaded from: classes11.dex */
public class C19847c {

    /* renamed from: a */
    public C19593d f66456a;

    /* renamed from: b */
    public Context f66457b;

    /* renamed from: c */
    public C19846b f66458c;

    public C19847c(@NonNull Context context) {
        this.f66457b = context;
        this.f66456a = new C19593d(context, "OTT_DEFAULT_USER");
        this.f66458c = new C19846b(context);
    }

    /* renamed from: a */
    public static String m56120a(String str, String str2) {
        if (C19598b.m55455u(str)) {
            return str2;
        }
        return str2 + "~" + str;
    }

    @NonNull
    /* renamed from: b */
    public static String m56121b(String str, @NonNull ArrayList<Integer> arrayList, int i14, @NonNull String str2) {
        if (C19598b.m55455u(str)) {
            return str2;
        }
        arrayList.add(Integer.valueOf(i14));
        return str;
    }

    /* renamed from: e */
    public static void m56122e(String str, int i14, boolean z14, StringBuilder sb4) {
        if (str.equals(String.valueOf(i14)) && z14) {
            if (C19598b.m55455u(sb4.toString())) {
                sb4.append(str);
            } else {
                sb4.append("_");
                sb4.append(str);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0192  */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v41 */
    @androidx.annotation.NonNull
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String m56123c(@androidx.annotation.NonNull java.util.ArrayList<java.lang.Integer> r23) {
        /*
            Method dump skipped, instructions count: 824
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.gpp.C19847c.m56123c(java.util.ArrayList):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0128  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m56124d() {
        /*
            Method dump skipped, instructions count: 550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.gpp.C19847c.m56124d():void");
    }

    @NonNull
    /* renamed from: f */
    public JSONObject m56125f() {
        String string = this.f66456a.m55392a().getString("OT_GPP_DATA_BACKUP", "");
        if (!C19598b.m55455u(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "GPPStringHandler", "getGppBackUpData: " + e14);
            }
        }
        return new JSONObject();
    }

    /* renamed from: g */
    public boolean m56126g() {
        return this.f66456a.m55392a().getBoolean("OT_GPP_IS_ENABLED", false);
    }
}
