package rk3;

/* compiled from: Preconditions.java */
/* renamed from: rk3.d */
/* loaded from: classes10.dex */
public final class C65662d {
    /* renamed from: a */
    public static <T> void m205327a(T t14, Class<T> cls) {
        if (t14 != null) {
            return;
        }
        throw new IllegalStateException(cls.getCanonicalName() + " must be set");
    }

    /* renamed from: b */
    public static <T> T m205328b(T t14) {
        t14.getClass();
        return t14;
    }

    /* renamed from: c */
    public static <T> T m205329c(T t14, String str) {
        if (t14 != null) {
            return t14;
        }
        throw new NullPointerException(str);
    }

    /* renamed from: d */
    public static <T> T m205330d(T t14) {
        if (t14 != null) {
            return t14;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }
}
