package com.affirm.android;

import android.util.Log;

/* loaded from: classes12.dex */
final class AffirmLog {
    private static final String TAG = "Affirm";
    private static int logLevel = Integer.MAX_VALUE;

    private AffirmLog() {
    }

    /* renamed from: d */
    public static void m34691d(String str, Throwable th4) {
        log(3, str, th4);
    }

    /* renamed from: e */
    public static void m34693e(String str, Throwable th4) {
        log(6, str, th4);
    }

    public static int getLogLevel() {
        return logLevel;
    }

    /* renamed from: i */
    public static void m34695i(String str, Throwable th4) {
        log(4, str, th4);
    }

    private static void log(int i14, String str, Throwable th4) {
        if (i14 >= logLevel) {
            if (th4 == null) {
                Log.println(i14, TAG, str);
                return;
            }
            Log.println(i14, TAG, str + '\n' + Log.getStackTraceString(th4));
        }
    }

    public static void setLogLevel(int i14) {
        logLevel = i14;
    }

    /* renamed from: v */
    public static void m34697v(String str, Throwable th4) {
        log(2, str, th4);
    }

    /* renamed from: w */
    public static void m34699w(String str, Throwable th4) {
        log(5, str, th4);
    }

    /* renamed from: d */
    public static void m34690d(String str) {
        m34691d(str, null);
    }

    /* renamed from: e */
    public static void m34692e(String str) {
        m34693e(str, null);
    }

    /* renamed from: i */
    public static void m34694i(String str) {
        m34695i(str, null);
    }

    /* renamed from: v */
    public static void m34696v(String str) {
        m34697v(str, null);
    }

    /* renamed from: w */
    public static void m34698w(String str) {
        m34699w(str, null);
    }
}
