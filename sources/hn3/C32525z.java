package hn3;

/* compiled from: Preconditions.java */
/* renamed from: hn3.z */
/* loaded from: classes10.dex */
public final class C32525z {
    /* renamed from: a */
    public static void m96300a(boolean z14, String str) {
        if (!z14) {
            throw new IllegalArgumentException(str);
        }
    }

    /* renamed from: b */
    public static <T> T m96301b(T t14) {
        t14.getClass();
        return t14;
    }

    /* renamed from: c */
    public static <T> T m96302c(T t14, String str) {
        if (t14 != null) {
            return t14;
        }
        throw new NullPointerException(str);
    }

    /* renamed from: d */
    public static void m96303d(boolean z14, String str) {
        if (!z14) {
            throw new IllegalStateException(str);
        }
    }
}
