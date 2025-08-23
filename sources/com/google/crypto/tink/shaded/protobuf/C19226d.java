package com.google.crypto.tink.shaded.protobuf;

/* compiled from: Android.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.d */
/* loaded from: classes10.dex */
public final class C19226d {

    /* renamed from: a */
    public static final Class<?> f63468a = m52445a("libcore.io.Memory");

    /* renamed from: b */
    public static final boolean f63469b;

    static {
        f63469b = m52445a("org.robolectric.Robolectric") != null;
    }

    /* renamed from: a */
    public static <T> Class<T> m52445a(String str) {
        try {
            return (Class<T>) Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static Class<?> m52446b() {
        return f63468a;
    }

    /* renamed from: c */
    public static boolean m52447c() {
        return (f63468a == null || f63469b) ? false : true;
    }
}
