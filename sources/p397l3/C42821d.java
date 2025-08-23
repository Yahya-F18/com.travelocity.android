package p397l3;

import androidx.annotation.NonNull;
import java.util.Objects;

/* compiled from: ObjectsCompat.java */
/* renamed from: l3.d */
/* loaded from: classes.dex */
public class C42821d {
    /* renamed from: a */
    public static boolean m135045a(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    /* renamed from: b */
    public static int m135046b(Object... objArr) {
        return Objects.hash(objArr);
    }

    @NonNull
    /* renamed from: c */
    public static <T> T m135047c(T t14) {
        t14.getClass();
        return t14;
    }

    @NonNull
    /* renamed from: d */
    public static <T> T m135048d(T t14, @NonNull String str) {
        if (t14 != null) {
            return t14;
        }
        throw new NullPointerException(str);
    }

    /* renamed from: e */
    public static String m135049e(Object obj, String str) {
        return obj != null ? obj.toString() : str;
    }
}
