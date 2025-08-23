package com.google.protobuf;

/* compiled from: Android.java */
/* renamed from: com.google.protobuf.d */
/* loaded from: classes11.dex */
public final class C19467d {

    /* renamed from: a */
    public static boolean f64358a;

    /* renamed from: b */
    public static final Class<?> f64359b = m54179a("libcore.io.Memory");

    /* renamed from: c */
    public static final boolean f64360c;

    static {
        f64360c = (f64358a || m54179a("org.robolectric.Robolectric") == null) ? false : true;
    }

    /* renamed from: a */
    public static <T> Class<T> m54179a(String str) {
        try {
            return (Class<T>) Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static Class<?> m54180b() {
        return f64359b;
    }

    /* renamed from: c */
    public static boolean m54181c() {
        if (f64358a) {
            return true;
        }
        return (f64359b == null || f64360c) ? false : true;
    }
}
