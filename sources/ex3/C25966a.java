package ex3;

import android.os.Build;
import androidx.annotation.NonNull;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.util.Collection;

/* compiled from: BoundaryInterfaceReflectionUtil.java */
/* renamed from: ex3.a */
/* loaded from: classes11.dex */
public class C25966a {
    /* renamed from: a */
    public static <T> T m76927a(@NonNull Class<T> cls, InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return cls.cast(Proxy.newProxyInstance(C25966a.class.getClassLoader(), new Class[]{cls}, invocationHandler));
    }

    /* renamed from: b */
    public static boolean m76928b(Collection<String> collection, String str) {
        if (collection.contains(str)) {
            return true;
        }
        if (!m76929c()) {
            return false;
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append(str);
        sb4.append(":dev");
        return collection.contains(sb4.toString());
    }

    /* renamed from: c */
    public static boolean m76929c() {
        String str = Build.TYPE;
        return "eng".equals(str) || "userdebug".equals(str);
    }
}
