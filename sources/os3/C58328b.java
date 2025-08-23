package os3;

import ms3.InterfaceC53124b;

/* compiled from: ObjectHelper.java */
/* renamed from: os3.b */
/* loaded from: classes11.dex */
public final class C58328b {

    /* renamed from: a */
    public static final InterfaceC53124b<Object, Object> f232122a = new a();

    /* compiled from: ObjectHelper.java */
    /* renamed from: os3.b$a */
    public static final class a implements InterfaceC53124b<Object, Object> {
    }

    /* renamed from: a */
    public static int m182546a(int i14, int i15) {
        if (i14 < i15) {
            return -1;
        }
        return i14 > i15 ? 1 : 0;
    }

    /* renamed from: b */
    public static int m182547b(long j14, long j15) {
        if (j14 < j15) {
            return -1;
        }
        return j14 > j15 ? 1 : 0;
    }

    /* renamed from: c */
    public static <T> T m182548c(T t14, String str) {
        if (t14 != null) {
            return t14;
        }
        throw new NullPointerException(str);
    }
}
