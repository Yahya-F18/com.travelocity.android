package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReflectJavaMember.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class Java8ParameterNamesLoader {

    /* renamed from: a */
    @NotNull
    public static final Java8ParameterNamesLoader f161417a = new Java8ParameterNamesLoader();

    /* renamed from: b */
    public static Cache f161418b;

    /* compiled from: ReflectJavaMember.kt */
    public static final class Cache {

        /* renamed from: a */
        public final Method f161419a;

        /* renamed from: b */
        public final Method f161420b;

        public Cache(Method method, Method method2) {
            this.f161419a = method;
            this.f161420b = method2;
        }

        /* renamed from: a */
        public final Method m125360a() {
            return this.f161420b;
        }

        /* renamed from: b */
        public final Method m125361b() {
            return this.f161419a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Cache m125358a(@NotNull Member member) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(member, "member");
        Class<?> cls = member.getClass();
        try {
            return new Cache(cls.getMethod("getParameters", null), ReflectClassUtilKt.m125371j(cls).loadClass("java.lang.reflect.Parameter").getMethod("getName", null));
        } catch (NoSuchMethodException unused) {
            return new Cache(null, null);
        }
    }

    /* renamed from: b */
    public final List<String> m125359b(@NotNull Member member) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Method methodM125360a;
        Intrinsics.checkNotNullParameter(member, "member");
        Cache cacheM125358a = f161418b;
        if (cacheM125358a == null) {
            synchronized (this) {
                cacheM125358a = f161418b;
                if (cacheM125358a == null) {
                    cacheM125358a = f161417a.m125358a(member);
                    f161418b = cacheM125358a;
                }
            }
        }
        Method methodM125361b = cacheM125358a.m125361b();
        if (methodM125361b == null || (methodM125360a = cacheM125358a.m125360a()) == null) {
            return null;
        }
        Object objInvoke = methodM125361b.invoke(member, null);
        Intrinsics.m123813h(objInvoke, "null cannot be cast to non-null type kotlin.Array<*>");
        Object[] objArr = (Object[]) objInvoke;
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            Object objInvoke2 = methodM125360a.invoke(obj, null);
            Intrinsics.m123813h(objInvoke2, "null cannot be cast to non-null type kotlin.String");
            arrayList.add((String) objInvoke2);
        }
        return arrayList;
    }
}
