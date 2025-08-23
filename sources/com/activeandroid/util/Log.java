package com.activeandroid.util;

/* loaded from: classes12.dex */
public final class Log {
    private static boolean sEnabled = false;
    private static String sTag = "ActiveAndroid";

    private Log() {
    }

    /* renamed from: d */
    public static int m34664d(String str) {
        if (sEnabled) {
            return android.util.Log.d(sTag, str);
        }
        return 0;
    }

    /* renamed from: e */
    public static int m34668e(String str) {
        if (sEnabled) {
            return android.util.Log.e(sTag, str);
        }
        return 0;
    }

    /* renamed from: i */
    public static int m34672i(String str) {
        if (sEnabled) {
            return android.util.Log.i(sTag, str);
        }
        return 0;
    }

    public static boolean isEnabled() {
        return sEnabled;
    }

    public static boolean isLoggingEnabled() {
        return sEnabled;
    }

    public static void setEnabled(boolean z14) {
        sEnabled = z14;
    }

    /* renamed from: t */
    public static int m34676t(String str, Object... objArr) {
        if (sEnabled) {
            return android.util.Log.v("test", String.format(str, objArr));
        }
        return 0;
    }

    /* renamed from: v */
    public static int m34677v(String str) {
        if (sEnabled) {
            return android.util.Log.v(sTag, str);
        }
        return 0;
    }

    /* renamed from: w */
    public static int m34681w(String str) {
        if (sEnabled) {
            return android.util.Log.w(sTag, str);
        }
        return 0;
    }

    /* renamed from: d */
    public static int m34665d(String str, String str2) {
        if (sEnabled) {
            return android.util.Log.d(str, str2);
        }
        return 0;
    }

    /* renamed from: e */
    public static int m34669e(String str, String str2) {
        if (sEnabled) {
            return android.util.Log.e(str, str2);
        }
        return 0;
    }

    /* renamed from: i */
    public static int m34673i(String str, String str2) {
        if (sEnabled) {
            return android.util.Log.i(str, str2);
        }
        return 0;
    }

    /* renamed from: v */
    public static int m34678v(String str, String str2) {
        if (sEnabled) {
            return android.util.Log.v(str, str2);
        }
        return 0;
    }

    /* renamed from: w */
    public static int m34682w(String str, String str2) {
        if (sEnabled) {
            return android.util.Log.w(str, str2);
        }
        return 0;
    }

    /* renamed from: d */
    public static int m34667d(String str, Throwable th4) {
        if (sEnabled) {
            return android.util.Log.d(sTag, str, th4);
        }
        return 0;
    }

    /* renamed from: e */
    public static int m34671e(String str, Throwable th4) {
        if (sEnabled) {
            return android.util.Log.e(sTag, str, th4);
        }
        return 0;
    }

    /* renamed from: i */
    public static int m34675i(String str, Throwable th4) {
        if (sEnabled) {
            return android.util.Log.i(sTag, str, th4);
        }
        return 0;
    }

    /* renamed from: v */
    public static int m34680v(String str, Throwable th4) {
        if (sEnabled) {
            return android.util.Log.v(sTag, str, th4);
        }
        return 0;
    }

    /* renamed from: w */
    public static int m34684w(String str, Throwable th4) {
        if (sEnabled) {
            return android.util.Log.w(sTag, str, th4);
        }
        return 0;
    }

    /* renamed from: d */
    public static int m34666d(String str, String str2, Throwable th4) {
        if (sEnabled) {
            return android.util.Log.d(str, str2, th4);
        }
        return 0;
    }

    /* renamed from: e */
    public static int m34670e(String str, String str2, Throwable th4) {
        if (sEnabled) {
            return android.util.Log.e(str, str2, th4);
        }
        return 0;
    }

    /* renamed from: i */
    public static int m34674i(String str, String str2, Throwable th4) {
        if (sEnabled) {
            return android.util.Log.i(str, str2, th4);
        }
        return 0;
    }

    /* renamed from: v */
    public static int m34679v(String str, String str2, Throwable th4) {
        if (sEnabled) {
            return android.util.Log.v(str, str2, th4);
        }
        return 0;
    }

    /* renamed from: w */
    public static int m34683w(String str, String str2, Throwable th4) {
        if (sEnabled) {
            return android.util.Log.w(str, str2, th4);
        }
        return 0;
    }
}
