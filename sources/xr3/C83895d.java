package xr3;

/* compiled from: Preconditions.java */
/* renamed from: xr3.d */
/* loaded from: classes11.dex */
public final class C83895d {
    /* renamed from: a */
    public static void m264094a(boolean z14, String str, Object... objArr) {
        if (!z14) {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
    }

    /* renamed from: b */
    public static <T> T m264095b(T t14) {
        t14.getClass();
        return t14;
    }

    /* renamed from: c */
    public static <T> T m264096c(T t14, String str) {
        if (t14 != null) {
            return t14;
        }
        throw new NullPointerException(str);
    }

    /* renamed from: d */
    public static void m264097d(boolean z14, String str, Object... objArr) {
        if (!z14) {
            throw new IllegalStateException(String.format(str, objArr));
        }
    }
}
