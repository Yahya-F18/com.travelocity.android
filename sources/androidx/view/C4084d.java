package androidx.view;

import androidx.view.AbstractC4126q;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: ClassesInfoCache.java */
@Deprecated
/* renamed from: androidx.lifecycle.d */
/* loaded from: classes.dex */
public final class C4084d {

    /* renamed from: c */
    public static C4084d f22462c = new C4084d();

    /* renamed from: a */
    public final Map<Class<?>, a> f22463a = new HashMap();

    /* renamed from: b */
    public final Map<Class<?>, Boolean> f22464b = new HashMap();

    /* compiled from: ClassesInfoCache.java */
    @Deprecated
    /* renamed from: androidx.lifecycle.d$a */
    public static class a {

        /* renamed from: a */
        public final Map<AbstractC4126q.a, List<b>> f22465a = new HashMap();

        /* renamed from: b */
        public final Map<b, AbstractC4126q.a> f22466b;

        public a(Map<b, AbstractC4126q.a> map) {
            this.f22466b = map;
            for (Map.Entry<b, AbstractC4126q.a> entry : map.entrySet()) {
                AbstractC4126q.a value = entry.getValue();
                List<b> arrayList = this.f22465a.get(value);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.f22465a.put(value, arrayList);
                }
                arrayList.add(entry.getKey());
            }
        }

        /* renamed from: b */
        public static void m18651b(List<b> list, InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    list.get(size).m18653a(interfaceC4149x, aVar, obj);
                }
            }
        }

        /* renamed from: a */
        public void m18652a(InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            m18651b(this.f22465a.get(aVar), interfaceC4149x, aVar, obj);
            m18651b(this.f22465a.get(AbstractC4126q.a.ON_ANY), interfaceC4149x, aVar, obj);
        }
    }

    /* compiled from: ClassesInfoCache.java */
    @Deprecated
    /* renamed from: androidx.lifecycle.d$b */
    public static final class b {

        /* renamed from: a */
        public final int f22467a;

        /* renamed from: b */
        public final Method f22468b;

        public b(int i14, Method method) throws SecurityException {
            this.f22467a = i14;
            this.f22468b = method;
            method.setAccessible(true);
        }

        /* renamed from: a */
        public void m18653a(InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                int i14 = this.f22467a;
                if (i14 == 0) {
                    this.f22468b.invoke(obj, null);
                } else if (i14 == 1) {
                    this.f22468b.invoke(obj, interfaceC4149x);
                } else {
                    if (i14 != 2) {
                        return;
                    }
                    this.f22468b.invoke(obj, interfaceC4149x, aVar);
                }
            } catch (IllegalAccessException e14) {
                throw new RuntimeException(e14);
            } catch (InvocationTargetException e15) {
                throw new RuntimeException("Failed to call observer method", e15.getCause());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f22467a == bVar.f22467a && this.f22468b.getName().equals(bVar.f22468b.getName());
        }

        public int hashCode() {
            return (this.f22467a * 31) + this.f22468b.getName().hashCode();
        }
    }

    /* renamed from: a */
    public final a m18646a(Class<?> cls, Method[] methodArr) {
        int i14;
        a aVarM18648c;
        Class<? super Object> superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        if (superclass != null && (aVarM18648c = m18648c(superclass)) != null) {
            map.putAll(aVarM18648c.f22466b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry<b, AbstractC4126q.a> entry : m18648c(cls2).f22466b.entrySet()) {
                m18650e(map, entry.getKey(), entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = m18647b(cls);
        }
        boolean z14 = false;
        for (Method method : methodArr) {
            InterfaceC4110l0 interfaceC4110l0 = (InterfaceC4110l0) method.getAnnotation(InterfaceC4110l0.class);
            if (interfaceC4110l0 != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i14 = 0;
                } else {
                    if (!InterfaceC4149x.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i14 = 1;
                }
                AbstractC4126q.a aVarValue = interfaceC4110l0.value();
                if (parameterTypes.length > 1) {
                    if (!AbstractC4126q.a.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (aVarValue != AbstractC4126q.a.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i14 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                m18650e(map, new b(i14, method), aVarValue, cls);
                z14 = true;
            }
        }
        a aVar = new a(map);
        this.f22463a.put(cls, aVar);
        this.f22464b.put(cls, Boolean.valueOf(z14));
        return aVar;
    }

    /* renamed from: b */
    public final Method[] m18647b(Class<?> cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e14) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e14);
        }
    }

    /* renamed from: c */
    public a m18648c(Class<?> cls) {
        a aVar = this.f22463a.get(cls);
        return aVar != null ? aVar : m18646a(cls, null);
    }

    /* renamed from: d */
    public boolean m18649d(Class<?> cls) {
        Boolean bool = this.f22464b.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] methodArrM18647b = m18647b(cls);
        for (Method method : methodArrM18647b) {
            if (((InterfaceC4110l0) method.getAnnotation(InterfaceC4110l0.class)) != null) {
                m18646a(cls, methodArrM18647b);
                return true;
            }
        }
        this.f22464b.put(cls, Boolean.FALSE);
        return false;
    }

    /* renamed from: e */
    public final void m18650e(Map<b, AbstractC4126q.a> map, b bVar, AbstractC4126q.a aVar, Class<?> cls) {
        AbstractC4126q.a aVar2 = map.get(bVar);
        if (aVar2 == null || aVar == aVar2) {
            if (aVar2 == null) {
                map.put(bVar, aVar);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + bVar.f22468b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + aVar2 + ", new value " + aVar);
    }
}
