package com.quantummetric.instrument.internal;

import androidx.compose.p019ui.graphics.ColorKt;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: com.quantummetric.instrument.internal.aa */
/* loaded from: classes11.dex */
public final class C19905aa {

    /* renamed from: a */
    private static Method f66538a = null;

    /* renamed from: b */
    private static Method f66539b = null;

    /* renamed from: c */
    private static boolean f66540c = false;

    /* renamed from: a */
    private static Class<?> m56159a(Class<?> cls) {
        return cls.isPrimitive() ? cls == Integer.TYPE ? Integer.class : cls == Boolean.TYPE ? Boolean.class : cls == Float.TYPE ? Float.class : cls == Long.TYPE ? Long.class : cls == Double.TYPE ? Double.class : cls == Short.TYPE ? Short.class : cls == Byte.TYPE ? Byte.class : cls == Character.TYPE ? Character.class : cls : cls;
    }

    /* renamed from: b */
    public static Object m56168b(Object obj, Class<?> cls, String... strArr) {
        try {
            return m56163a(obj, cls, strArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static Object m56160a(long j14) {
        try {
            Method method = f66538a;
            if (method != null) {
                return method.invoke(null, Long.valueOf(j14));
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* renamed from: b */
    public static Object m56169b(Object obj, String... strArr) {
        try {
            return m56164a(obj, strArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static Object m56161a(Object obj) {
        try {
            if (f66539b == null && !f66540c) {
                f66539b = m56166a("getConsumedScroll", obj.getClass(), new Object[0]);
            }
            Method method = f66539b;
            if (method != null) {
                return method.invoke(obj, null);
            }
            return null;
        } catch (Throwable unused) {
            f66540c = true;
            return null;
        }
    }

    /* renamed from: a */
    public static Object m56162a(Object obj, Class<?> cls) {
        if (obj == null) {
            return null;
        }
        try {
            for (Field field : obj.getClass().getDeclaredFields()) {
                if (field.getType() == cls) {
                    field.setAccessible(true);
                    return field.get(obj);
                }
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static Object m56163a(Object obj, Class<?> cls, String... strArr) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        int i14 = 0;
        while (i14 < strArr.length) {
            Field declaredField = i14 == 0 ? cls.getDeclaredField(strArr[i14]) : obj.getClass().getDeclaredField(strArr[i14]);
            declaredField.setAccessible(true);
            obj = declaredField.get(obj);
            i14++;
        }
        return obj;
    }

    /* renamed from: a */
    public static Object m56164a(Object obj, String... strArr) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        for (String str : strArr) {
            Field declaredField = obj.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            obj = declaredField.get(obj);
        }
        return obj;
    }

    /* renamed from: a */
    public static <T> T m56165a(String str, Class cls, Object obj, Object... objArr) throws SecurityException {
        try {
            Method methodM56166a = m56166a(str, cls, objArr);
            methodM56166a.setAccessible(true);
            return (T) methodM56166a.invoke(obj, objArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    private static Method m56166a(String str, Class cls, Object... objArr) throws NoSuchMethodException, SecurityException {
        int i14;
        if (objArr.length == 0) {
            return cls.getDeclaredMethod(str, null);
        }
        for (Method method : cls.getDeclaredMethods()) {
            if (method.getName().equals(str)) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == objArr.length) {
                    for (0; i14 < parameterTypes.length; i14 + 1) {
                        i14 = m56159a(parameterTypes[i14]).isInstance(objArr[i14]) ? i14 + 1 : 0;
                    }
                    return method;
                }
                continue;
            }
        }
        return null;
    }

    /* renamed from: a */
    public static void m56167a() {
        try {
            for (Method method : ColorKt.class.getDeclaredMethods()) {
                if (method.getName().contains("toArgb")) {
                    f66538a = method;
                    return;
                }
            }
        } catch (Throwable unused) {
        }
    }
}
