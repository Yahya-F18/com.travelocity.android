package p668vb;

import android.util.Log;

/* renamed from: vb.a */
/* loaded from: classes12.dex */
public final class C77523a {

    /* renamed from: b */
    public static final C77523a f316094b = new C77523a();

    /* renamed from: a */
    public int f316095a = 5;

    /* renamed from: a */
    public static void m243259a(int i14, String str, String str2) {
        String strConcat = "ArkoseSDK:".concat(str);
        if (str2.length() <= 4000) {
            Log.println(i14, strConcat, str2);
            return;
        }
        int length = str2.length() / 4000;
        int i15 = 0;
        while (i15 <= length) {
            int i16 = i15 + 1;
            int i17 = i16 * 4000;
            if (i17 >= str2.length()) {
                Log.println(i14, strConcat, "Part " + i15 + ": " + str2.substring(i15 * 4000));
            } else {
                Log.println(i14, strConcat, "Part " + i15 + ": " + str2.substring(i15 * 4000, i17));
            }
            i15 = i16;
        }
    }

    /* renamed from: b */
    public final void m243260b(int i14, String str, String str2, Throwable... thArr) {
        if (i14 < this.f316095a) {
            return;
        }
        if (thArr.length <= 0) {
            m243259a(i14, str, str2);
            return;
        }
        m243259a(i14, str, str2 + '\n' + Log.getStackTraceString(thArr[0]));
    }
}
