package com.onetrust.otpublishers.headless.p157UI.UIProperty;

import android.content.Context;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.UI.UIProperty.b */
/* loaded from: classes11.dex */
public class C19641b {

    /* renamed from: a */
    public Context f65253a;

    public C19641b(@NonNull Context context) {
        this.f65253a = context;
    }

    /* renamed from: a */
    public C19648f m55620a(@NonNull JSONObject jSONObject, @NonNull String str) {
        C19648f c19648f = new C19648f();
        try {
            if (!jSONObject.has(str)) {
                return c19648f;
            }
            c19648f.f65304g = jSONObject.getString(str);
            return c19648f;
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OneTrust", "Error in parsing button property :" + e14.getMessage());
            return c19648f;
        }
    }
}
