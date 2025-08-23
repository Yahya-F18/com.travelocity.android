package androidx.datastore.preferences.protobuf;

/* compiled from: Android.java */
/* renamed from: androidx.datastore.preferences.protobuf.d */
/* loaded from: classes.dex */
public final class C3874d {

    /* renamed from: a */
    public static final Class<?> f21505a = m17113a("libcore.io.Memory");

    /* renamed from: b */
    public static final boolean f21506b;

    static {
        f21506b = m17113a("org.robolectric.Robolectric") != null;
    }

    /* renamed from: a */
    public static <T> Class<T> m17113a(String str) {
        try {
            return (Class<T>) Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static Class<?> m17114b() {
        return f21505a;
    }

    /* renamed from: c */
    public static boolean m17115c() {
        return (f21505a == null || f21506b) ? false : true;
    }
}
