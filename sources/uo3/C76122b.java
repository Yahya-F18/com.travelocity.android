package uo3;

/* compiled from: ConsoleUrlGenerator.java */
/* renamed from: uo3.b */
/* loaded from: classes10.dex */
public final class C76122b {
    /* renamed from: a */
    public static String m238317a(String str, String str2, String str3) {
        return String.format("%s/troubleshooting/trace/DURATION_TRACE/%s?utm_source=%s&utm_medium=%s", m238320d(str, str2), str3, "perf-android-sdk", "android-ide");
    }

    /* renamed from: b */
    public static String m238318b(String str, String str2) {
        return String.format("%s/trends?utm_source=%s&utm_medium=%s", m238320d(str, str2), "perf-android-sdk", "android-ide");
    }

    /* renamed from: c */
    public static String m238319c(String str, String str2, String str3) {
        return String.format("%s/troubleshooting/trace/SCREEN_TRACE/%s?utm_source=%s&utm_medium=%s", m238320d(str, str2), str3, "perf-android-sdk", "android-ide");
    }

    /* renamed from: d */
    public static String m238320d(String str, String str2) {
        return String.format("%s/project/%s/performance/app/android:%s", "https://console.firebase.google.com", str, str2);
    }
}
