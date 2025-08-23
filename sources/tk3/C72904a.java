package tk3;

import android.util.Log;

/* compiled from: Logging.java */
/* renamed from: tk3.a */
/* loaded from: classes10.dex */
public final class C72904a {
    /* renamed from: a */
    public static void m229578a(String str, String str2, Object obj) {
        String strM229581d = m229581d(str);
        if (Log.isLoggable(strM229581d, 3)) {
            Log.d(strM229581d, String.format(str2, obj));
        }
    }

    /* renamed from: b */
    public static void m229579b(String str, String str2, Object... objArr) {
        String strM229581d = m229581d(str);
        if (Log.isLoggable(strM229581d, 3)) {
            Log.d(strM229581d, String.format(str2, objArr));
        }
    }

    /* renamed from: c */
    public static void m229580c(String str, String str2, Throwable th4) {
        String strM229581d = m229581d(str);
        if (Log.isLoggable(strM229581d, 6)) {
            Log.e(strM229581d, str2, th4);
        }
    }

    /* renamed from: d */
    public static String m229581d(String str) {
        return "TRuntime." + str;
    }

    /* renamed from: e */
    public static void m229582e(String str, String str2, Object obj) {
        String strM229581d = m229581d(str);
        if (Log.isLoggable(strM229581d, 4)) {
            Log.i(strM229581d, String.format(str2, obj));
        }
    }

    /* renamed from: f */
    public static void m229583f(String str, String str2, Object obj) {
        String strM229581d = m229581d(str);
        if (Log.isLoggable(strM229581d, 5)) {
            Log.w(strM229581d, String.format(str2, obj));
        }
    }
}
