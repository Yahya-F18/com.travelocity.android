package p668vb;

import android.content.SharedPreferences;

/* renamed from: vb.b */
/* loaded from: classes12.dex */
public abstract class AbstractC77524b {

    /* renamed from: a */
    public static SharedPreferences f316096a;

    /* renamed from: a */
    public static String m243261a() {
        return f316096a.getString("mobile_sdk__device_cookies", null);
    }

    /* renamed from: b */
    public static void m243262b(String str, String str2) {
        SharedPreferences.Editor editorEdit = f316096a.edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }
}
