package ir3;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: AnnotatedHandlerFinder.java */
/* renamed from: ir3.a */
/* loaded from: classes11.dex */
public final class C35450a {

    /* renamed from: a */
    public static final ConcurrentMap<Class<?>, Map<Class<?>, Method>> f135457a = new ConcurrentHashMap();

    /* renamed from: b */
    public static final ConcurrentMap<Class<?>, Map<Class<?>, Set<Method>>> f135458b = new ConcurrentHashMap();

    /* renamed from: a */
    public static Map<Class<?>, C35454e> m105875a(Object obj) throws SecurityException {
        Class<?> cls = obj.getClass();
        HashMap map = new HashMap();
        Map<Class<?>, Method> map2 = f135457a.get(cls);
        if (map2 == null) {
            map2 = new HashMap<>();
            m105878d(cls, map2);
        }
        if (!map2.isEmpty()) {
            for (Map.Entry<Class<?>, Method> entry : map2.entrySet()) {
                map.put(entry.getKey(), new C35454e(obj, entry.getValue()));
            }
        }
        return map;
    }

    /* renamed from: b */
    public static Map<Class<?>, Set<C35453d>> m105876b(Object obj) throws SecurityException {
        Class<?> cls = obj.getClass();
        HashMap map = new HashMap();
        Map<Class<?>, Set<Method>> map2 = f135458b.get(cls);
        if (map2 == null) {
            map2 = new HashMap<>();
            m105879e(cls, map2);
        }
        if (!map2.isEmpty()) {
            for (Map.Entry<Class<?>, Set<Method>> entry : map2.entrySet()) {
                HashSet hashSet = new HashSet();
                Iterator<Method> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    hashSet.add(new C35453d(obj, it.next()));
                }
                map.put(entry.getKey(), hashSet);
            }
        }
        return map;
    }

    /* renamed from: c */
    public static void m105877c(Class<?> cls, Map<Class<?>, Method> map, Map<Class<?>, Set<Method>> map2) throws SecurityException {
        for (Method method : cls.getDeclaredMethods()) {
            if (!method.isBridge()) {
                if (method.isAnnotationPresent(InterfaceC35457h.class)) {
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    if (parameterTypes.length != 1) {
                        throw new IllegalArgumentException("Method " + method + " has @Subscribe annotation but requires " + parameterTypes.length + " arguments.  Methods must require a single argument.");
                    }
                    Class<?> cls2 = parameterTypes[0];
                    if (cls2.isInterface()) {
                        throw new IllegalArgumentException("Method " + method + " has @Subscribe annotation on " + cls2 + " which is an interface.  Subscription must be on a concrete class type.");
                    }
                    if ((1 & method.getModifiers()) == 0) {
                        throw new IllegalArgumentException("Method " + method + " has @Subscribe annotation on " + cls2 + " but is not 'public'.");
                    }
                    Set<Method> hashSet = map2.get(cls2);
                    if (hashSet == null) {
                        hashSet = new HashSet<>();
                        map2.put(cls2, hashSet);
                    }
                    hashSet.add(method);
                } else if (method.isAnnotationPresent(InterfaceC35456g.class)) {
                    Class<?>[] parameterTypes2 = method.getParameterTypes();
                    if (parameterTypes2.length != 0) {
                        throw new IllegalArgumentException("Method " + method + "has @Produce annotation but requires " + parameterTypes2.length + " arguments.  Methods must require zero arguments.");
                    }
                    if (method.getReturnType() == Void.class) {
                        throw new IllegalArgumentException("Method " + method + " has a return type of void.  Must declare a non-void type.");
                    }
                    Class<?> returnType = method.getReturnType();
                    if (returnType.isInterface()) {
                        throw new IllegalArgumentException("Method " + method + " has @Produce annotation on " + returnType + " which is an interface.  Producers must return a concrete class type.");
                    }
                    if (returnType.equals(Void.TYPE)) {
                        throw new IllegalArgumentException("Method " + method + " has @Produce annotation but has no return type.");
                    }
                    if ((1 & method.getModifiers()) == 0) {
                        throw new IllegalArgumentException("Method " + method + " has @Produce annotation on " + returnType + " but is not 'public'.");
                    }
                    if (map.containsKey(returnType)) {
                        throw new IllegalArgumentException("Producer for type " + returnType + " has already been registered.");
                    }
                    map.put(returnType, method);
                } else {
                    continue;
                }
            }
        }
        f135457a.put(cls, map);
        f135458b.put(cls, map2);
    }

    /* renamed from: d */
    public static void m105878d(Class<?> cls, Map<Class<?>, Method> map) throws SecurityException {
        m105877c(cls, map, new HashMap());
    }

    /* renamed from: e */
    public static void m105879e(Class<?> cls, Map<Class<?>, Set<Method>> map) throws SecurityException {
        m105877c(cls, new HashMap(), map);
    }
}
