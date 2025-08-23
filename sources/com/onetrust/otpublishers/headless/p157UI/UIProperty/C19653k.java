package com.onetrust.otpublishers.headless.p157UI.UIProperty;

import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.UI.UIProperty.k */
/* loaded from: classes11.dex */
public class C19653k {
    @NonNull
    /* renamed from: a */
    public String m55657a(int i14, @NonNull String str, @NonNull String str2) {
        return i14 == 11 ? C19598b.m55455u(str2) ? "" : str2 : C19598b.m55455u(str) ? "" : str;
    }

    /* renamed from: b */
    public JSONObject m55658b(@NonNull JSONObject jSONObject, @NonNull String str, @NonNull String str2) throws JSONException {
        if (!jSONObject.has(str)) {
            return null;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject(str);
        if (jSONObject2.has(str2)) {
            return jSONObject2.getJSONObject(str2);
        }
        return null;
    }
}
