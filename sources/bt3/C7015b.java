package bt3;

import java.util.Objects;
import zs3.InterfaceC88514d;

/* compiled from: ObjectHelper.java */
/* renamed from: bt3.b */
/* loaded from: classes11.dex */
public final class C7015b {

    /* renamed from: a */
    public static final InterfaceC88514d<Object, Object> f36653a = new a();

    /* compiled from: ObjectHelper.java */
    /* renamed from: bt3.b$a */
    public static final class a implements InterfaceC88514d<Object, Object> {
        @Override // zs3.InterfaceC88514d
        public boolean test(Object obj, Object obj2) {
            return Objects.equals(obj, obj2);
        }
    }

    /* renamed from: a */
    public static <T> InterfaceC88514d<T, T> m29941a() {
        return (InterfaceC88514d<T, T>) f36653a;
    }

    /* renamed from: b */
    public static int m29942b(int i14, String str) {
        if (i14 > 0) {
            return i14;
        }
        throw new IllegalArgumentException(str + " > 0 required but it was " + i14);
    }

    /* renamed from: c */
    public static long m29943c(long j14, String str) {
        if (j14 > 0) {
            return j14;
        }
        throw new IllegalArgumentException(str + " > 0 required but it was " + j14);
    }
}
