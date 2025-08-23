package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReflectJavaClass.kt */
/* loaded from: classes11.dex */
public final class Java16SealedRecordLoader {

    /* renamed from: a */
    @NotNull
    public static final Java16SealedRecordLoader f161411a = new Java16SealedRecordLoader();

    /* renamed from: b */
    public static Cache f161412b;

    /* compiled from: ReflectJavaClass.kt */
    public static final class Cache {

        /* renamed from: a */
        public final Method f161413a;

        /* renamed from: b */
        public final Method f161414b;

        /* renamed from: c */
        public final Method f161415c;

        /* renamed from: d */
        public final Method f161416d;

        public Cache(Method method, Method method2, Method method3, Method method4) {
            this.f161413a = method;
            this.f161414b = method2;
            this.f161415c = method3;
            this.f161416d = method4;
        }

        /* renamed from: a */
        public final Method m125354a() {
            return this.f161414b;
        }

        /* renamed from: b */
        public final Method m125355b() {
            return this.f161416d;
        }

        /* renamed from: c */
        public final Method m125356c() {
            return this.f161415c;
        }

        /* renamed from: d */
        public final Method m125357d() {
            return this.f161413a;
        }
    }

    /* renamed from: a */
    public final Cache m125348a() {
        try {
            return new Cache(Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null));
        } catch (NoSuchMethodException unused) {
            return new Cache(null, null, null, null);
        }
    }

    /* renamed from: b */
    public final Cache m125349b() {
        Cache cache = f161412b;
        if (cache != null) {
            return cache;
        }
        Cache cacheM125348a = m125348a();
        f161412b = cacheM125348a;
        return cacheM125348a;
    }

    /* renamed from: c */
    public final Class<?>[] m125350c(@NotNull Class<?> clazz) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Method methodM125354a = m125349b().m125354a();
        if (methodM125354a == null) {
            return null;
        }
        Object objInvoke = methodM125354a.invoke(clazz, null);
        Intrinsics.m123813h(objInvoke, "null cannot be cast to non-null type kotlin.Array<java.lang.Class<*>>");
        return (Class[]) objInvoke;
    }

    /* renamed from: d */
    public final Object[] m125351d(@NotNull Class<?> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Method methodM125355b = m125349b().m125355b();
        if (methodM125355b == null) {
            return null;
        }
        return (Object[]) methodM125355b.invoke(clazz, null);
    }

    /* renamed from: e */
    public final Boolean m125352e(@NotNull Class<?> clazz) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Method methodM125356c = m125349b().m125356c();
        if (methodM125356c == null) {
            return null;
        }
        Object objInvoke = methodM125356c.invoke(clazz, null);
        Intrinsics.m123813h(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
        return (Boolean) objInvoke;
    }

    /* renamed from: f */
    public final Boolean m125353f(@NotNull Class<?> clazz) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Method methodM125357d = m125349b().m125357d();
        if (methodM125357d == null) {
            return null;
        }
        Object objInvoke = methodM125357d.invoke(clazz, null);
        Intrinsics.m123813h(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
        return (Boolean) objInvoke;
    }
}
