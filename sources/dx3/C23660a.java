package dx3;

/* compiled from: LangUtils.java */
/* renamed from: dx3.a */
/* loaded from: classes11.dex */
public final class C23660a {
    /* renamed from: a */
    public static boolean m69587a(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    /* renamed from: b */
    public static int m69588b(int i14, int i15) {
        return (i14 * 37) + i15;
    }

    /* renamed from: c */
    public static int m69589c(int i14, Object obj) {
        return m69588b(i14, obj != null ? obj.hashCode() : 0);
    }
}
