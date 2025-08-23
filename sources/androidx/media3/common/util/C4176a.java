package androidx.media3.common.util;

import android.text.TextUtils;

/* compiled from: Assertions.java */
/* renamed from: androidx.media3.common.util.a */
/* loaded from: classes.dex */
public final class C4176a {
    /* renamed from: a */
    public static void m19070a(boolean z14) {
        if (!z14) {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: b */
    public static void m19071b(boolean z14, Object obj) {
        if (!z14) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    /* renamed from: c */
    public static int m19072c(int i14, int i15, int i16) {
        if (i14 < i15 || i14 >= i16) {
            throw new IndexOutOfBoundsException();
        }
        return i14;
    }

    /* renamed from: d */
    public static String m19073d(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException();
        }
        return str;
    }

    /* renamed from: e */
    public static <T> T m19074e(T t14) {
        t14.getClass();
        return t14;
    }

    /* renamed from: f */
    public static <T> T m19075f(T t14, Object obj) {
        if (t14 != null) {
            return t14;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    /* renamed from: g */
    public static void m19076g(boolean z14) {
        if (!z14) {
            throw new IllegalStateException();
        }
    }

    /* renamed from: h */
    public static void m19077h(boolean z14, Object obj) {
        if (!z14) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    /* renamed from: i */
    public static <T> T m19078i(T t14) {
        if (t14 != null) {
            return t14;
        }
        throw new IllegalStateException();
    }

    /* renamed from: j */
    public static <T> T m19079j(T t14, Object obj) {
        if (t14 != null) {
            return t14;
        }
        throw new IllegalStateException(String.valueOf(obj));
    }
}
