package yr3;

/* compiled from: Preconditions.java */
/* renamed from: yr3.f */
/* loaded from: classes11.dex */
public final class C86010f {
    /* renamed from: a */
    public static <T> void m270118a(T t14, Class<T> cls) {
        if (t14 != null) {
            return;
        }
        throw new IllegalStateException(cls.getCanonicalName() + " must be set");
    }

    /* renamed from: b */
    public static <T> T m270119b(T t14) {
        t14.getClass();
        return t14;
    }

    /* renamed from: c */
    public static <T> T m270120c(T t14, String str) {
        if (t14 != null) {
            return t14;
        }
        throw new NullPointerException(str);
    }

    /* renamed from: d */
    public static <T> T m270121d(T t14) {
        if (t14 != null) {
            return t14;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable component method");
    }

    /* renamed from: e */
    public static <T> T m270122e(T t14) {
        if (t14 != null) {
            return t14;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }
}
