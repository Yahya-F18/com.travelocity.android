package com.onetrust.otpublishers.headless.p157UI.mobiledatautils;

import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.UI.mobiledatautils.b */
/* loaded from: classes11.dex */
public class C19826b {

    /* renamed from: a */
    public int f66252a;

    public C19826b(int i14) {
        this.f66252a = i14;
    }

    /* renamed from: a */
    public String m56028a(String str) {
        return !C19598b.m55455u(str) ? str : String.valueOf(2);
    }

    @NonNull
    /* renamed from: b */
    public String m56029b(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4) {
        return !C19598b.m55455u(str) ? str : !C19598b.m55455u(str2) ? str2 : this.f66252a == 11 ? str4 : str3;
    }

    @NonNull
    /* renamed from: c */
    public String m56030c(String str, @NonNull String str2, JSONObject jSONObject) {
        return (str == null || C19598b.m55455u(str)) ? jSONObject != null ? jSONObject.optString(str2) : "#E8E8E8" : str;
    }
}
