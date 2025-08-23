package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReflectJavaRecordComponent.kt */
/* loaded from: classes11.dex */
public final class Java16RecordComponentsLoader {

    /* renamed from: a */
    @NotNull
    public static final Java16RecordComponentsLoader f161407a = new Java16RecordComponentsLoader();

    /* renamed from: b */
    public static Cache f161408b;

    /* compiled from: ReflectJavaRecordComponent.kt */
    public static final class Cache {

        /* renamed from: a */
        public final Method f161409a;

        /* renamed from: b */
        public final Method f161410b;

        public Cache(Method method, Method method2) {
            this.f161409a = method;
            this.f161410b = method2;
        }

        /* renamed from: a */
        public final Method m125346a() {
            return this.f161410b;
        }

        /* renamed from: b */
        public final Method m125347b() {
            return this.f161409a;
        }
    }

    /* renamed from: a */
    public final Cache m125342a(Object obj) {
        Class<?> cls = obj.getClass();
        try {
            return new Cache(cls.getMethod("getType", null), cls.getMethod("getAccessor", null));
        } catch (NoSuchMethodException unused) {
            return new Cache(null, null);
        }
    }

    /* renamed from: b */
    public final Cache m125343b(Object obj) {
        Cache cache = f161408b;
        if (cache != null) {
            return cache;
        }
        Cache cacheM125342a = m125342a(obj);
        f161408b = cacheM125342a;
        return cacheM125342a;
    }

    /* renamed from: c */
    public final Method m125344c(@NotNull Object recordComponent) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(recordComponent, "recordComponent");
        Method methodM125346a = m125343b(recordComponent).m125346a();
        if (methodM125346a == null) {
            return null;
        }
        Object objInvoke = methodM125346a.invoke(recordComponent, null);
        Intrinsics.m123813h(objInvoke, "null cannot be cast to non-null type java.lang.reflect.Method");
        return (Method) objInvoke;
    }

    /* renamed from: d */
    public final Class<?> m125345d(@NotNull Object recordComponent) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(recordComponent, "recordComponent");
        Method methodM125347b = m125343b(recordComponent).m125347b();
        if (methodM125347b == null) {
            return null;
        }
        Object objInvoke = methodM125347b.invoke(recordComponent, null);
        Intrinsics.m123813h(objInvoke, "null cannot be cast to non-null type java.lang.Class<*>");
        return (Class) objInvoke;
    }
}
