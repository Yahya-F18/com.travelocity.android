package com.expedia.bookings.platformfeatures;

/* loaded from: classes4.dex */
public class Log {
    private static boolean isEnabled = false;

    /* renamed from: d */
    public static void m41488d(String str) {
        if (isEnabled) {
            System.out.println(str);
        }
    }

    /* renamed from: e */
    public static void m41489e(String str) {
        if (isEnabled) {
            System.err.println(str);
        }
    }

    public static void setLoggingEnabled(boolean z14) {
        isEnabled = z14;
    }

    /* renamed from: v */
    public static void m41492v(String str) {
        if (isEnabled) {
            System.out.println(str);
        }
    }

    /* renamed from: w */
    public static void m41493w(String str, Throwable th4) {
        if (isEnabled) {
            System.err.println(str + "\n" + th4.toString());
        }
    }

    /* renamed from: e */
    public static void m41491e(String str, Throwable th4) {
        if (isEnabled) {
            System.err.println(str + "\n" + th4.toString());
        }
    }

    /* renamed from: e */
    public static void m41490e(String str, String str2) {
        if (isEnabled) {
            System.err.println(str + " : " + str2);
        }
    }
}
