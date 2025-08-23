package an3;

/* compiled from: SubtleUtil.java */
/* renamed from: an3.v */
/* loaded from: classes10.dex */
public class C1447v {
    /* renamed from: a */
    public static int m4589a() {
        try {
            return Class.forName("android.os.Build$VERSION").getDeclaredField("SDK_INT").getInt(null);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
            return -1;
        }
    }

    /* renamed from: b */
    public static boolean m4590b() throws ClassNotFoundException {
        try {
            Class.forName("android.app.Application", false, null);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
