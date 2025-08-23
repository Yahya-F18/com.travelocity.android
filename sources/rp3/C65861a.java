package rp3;

import com.google.gson.JsonIOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: ReflectionHelper.java */
/* renamed from: rp3.a */
/* loaded from: classes10.dex */
public class C65861a {

    /* renamed from: a */
    public static final b f264504a;

    /* compiled from: ReflectionHelper.java */
    /* renamed from: rp3.a$b */
    public static abstract class b {
        public b() {
        }

        /* renamed from: a */
        public abstract Method mo206751a(Class<?> cls, Field field);

        /* renamed from: b */
        public abstract <T> Constructor<T> mo206752b(Class<T> cls);

        /* renamed from: c */
        public abstract String[] mo206753c(Class<?> cls);

        /* renamed from: d */
        public abstract boolean mo206754d(Class<?> cls);
    }

    /* compiled from: ReflectionHelper.java */
    /* renamed from: rp3.a$c */
    public static class c extends b {
        public c() {
            super();
        }

        @Override // rp3.C65861a.b
        /* renamed from: a */
        public Method mo206751a(Class<?> cls, Field field) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        @Override // rp3.C65861a.b
        /* renamed from: b */
        public <T> Constructor<T> mo206752b(Class<T> cls) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        @Override // rp3.C65861a.b
        /* renamed from: c */
        public String[] mo206753c(Class<?> cls) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        @Override // rp3.C65861a.b
        /* renamed from: d */
        public boolean mo206754d(Class<?> cls) {
            return false;
        }
    }

    /* compiled from: ReflectionHelper.java */
    /* renamed from: rp3.a$d */
    public static class d extends b {

        /* renamed from: a */
        public final Method f264505a;

        /* renamed from: b */
        public final Method f264506b;

        /* renamed from: c */
        public final Method f264507c;

        /* renamed from: d */
        public final Method f264508d;

        @Override // rp3.C65861a.b
        /* renamed from: a */
        public Method mo206751a(Class<?> cls, Field field) {
            try {
                return cls.getMethod(field.getName(), null);
            } catch (ReflectiveOperationException e14) {
                throw C65861a.m206741d(e14);
            }
        }

        @Override // rp3.C65861a.b
        /* renamed from: b */
        public <T> Constructor<T> mo206752b(Class<T> cls) {
            try {
                Object[] objArr = (Object[]) this.f264506b.invoke(cls, null);
                Class<?>[] clsArr = new Class[objArr.length];
                for (int i14 = 0; i14 < objArr.length; i14++) {
                    clsArr[i14] = (Class) this.f264508d.invoke(objArr[i14], null);
                }
                return cls.getDeclaredConstructor(clsArr);
            } catch (ReflectiveOperationException e14) {
                throw C65861a.m206741d(e14);
            }
        }

        @Override // rp3.C65861a.b
        /* renamed from: c */
        public String[] mo206753c(Class<?> cls) {
            try {
                Object[] objArr = (Object[]) this.f264506b.invoke(cls, null);
                String[] strArr = new String[objArr.length];
                for (int i14 = 0; i14 < objArr.length; i14++) {
                    strArr[i14] = (String) this.f264507c.invoke(objArr[i14], null);
                }
                return strArr;
            } catch (ReflectiveOperationException e14) {
                throw C65861a.m206741d(e14);
            }
        }

        @Override // rp3.C65861a.b
        /* renamed from: d */
        public boolean mo206754d(Class<?> cls) {
            try {
                return ((Boolean) this.f264505a.invoke(cls, null)).booleanValue();
            } catch (ReflectiveOperationException e14) {
                throw C65861a.m206741d(e14);
            }
        }

        public d() throws NoSuchMethodException, SecurityException {
            super();
            this.f264505a = Class.class.getMethod("isRecord", null);
            Method method = Class.class.getMethod("getRecordComponents", null);
            this.f264506b = method;
            Class<?> componentType = method.getReturnType().getComponentType();
            this.f264507c = componentType.getMethod("getName", null);
            this.f264508d = componentType.getMethod("getType", null);
        }
    }

    static {
        b cVar;
        try {
            cVar = new d();
        } catch (NoSuchMethodException unused) {
            cVar = new c();
        }
        f264504a = cVar;
    }

    /* renamed from: b */
    public static void m206739b(AccessibleObject accessibleObject, StringBuilder sb4) {
        sb4.append('(');
        Class<?>[] parameterTypes = accessibleObject instanceof Method ? ((Method) accessibleObject).getParameterTypes() : ((Constructor) accessibleObject).getParameterTypes();
        for (int i14 = 0; i14 < parameterTypes.length; i14++) {
            if (i14 > 0) {
                sb4.append(", ");
            }
            sb4.append(parameterTypes[i14].getSimpleName());
        }
        sb4.append(')');
    }

    /* renamed from: c */
    public static String m206740c(Constructor<?> constructor) {
        StringBuilder sb4 = new StringBuilder(constructor.getDeclaringClass().getName());
        m206739b(constructor, sb4);
        return sb4.toString();
    }

    /* renamed from: d */
    public static RuntimeException m206741d(ReflectiveOperationException reflectiveOperationException) {
        throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.10.1). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", reflectiveOperationException);
    }

    /* renamed from: e */
    public static RuntimeException m206742e(IllegalAccessException illegalAccessException) {
        throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", illegalAccessException);
    }

    /* renamed from: f */
    public static String m206743f(Field field) {
        return field.getDeclaringClass().getName() + "#" + field.getName();
    }

    /* renamed from: g */
    public static String m206744g(AccessibleObject accessibleObject, boolean z14) {
        String str;
        if (accessibleObject instanceof Field) {
            str = "field '" + m206743f((Field) accessibleObject) + "'";
        } else if (accessibleObject instanceof Method) {
            Method method = (Method) accessibleObject;
            StringBuilder sb4 = new StringBuilder(method.getName());
            m206739b(method, sb4);
            str = "method '" + method.getDeclaringClass().getName() + "#" + sb4.toString() + "'";
        } else if (accessibleObject instanceof Constructor) {
            str = "constructor '" + m206740c((Constructor) accessibleObject) + "'";
        } else {
            str = "<unknown AccessibleObject> " + accessibleObject.toString();
        }
        if (!z14 || !Character.isLowerCase(str.charAt(0))) {
            return str;
        }
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }

    /* renamed from: h */
    public static Method m206745h(Class<?> cls, Field field) {
        return f264504a.mo206751a(cls, field);
    }

    /* renamed from: i */
    public static <T> Constructor<T> m206746i(Class<T> cls) {
        return f264504a.mo206752b(cls);
    }

    /* renamed from: j */
    public static String[] m206747j(Class<?> cls) {
        return f264504a.mo206753c(cls);
    }

    /* renamed from: k */
    public static boolean m206748k(Class<?> cls) {
        return f264504a.mo206754d(cls);
    }

    /* renamed from: l */
    public static void m206749l(AccessibleObject accessibleObject) throws JsonIOException, SecurityException {
        try {
            accessibleObject.setAccessible(true);
        } catch (Exception e14) {
            throw new JsonIOException("Failed making " + m206744g(accessibleObject, false) + " accessible; either increase its visibility or write a custom TypeAdapter for its declaring type.", e14);
        }
    }

    /* renamed from: m */
    public static String m206750m(Constructor<?> constructor) throws SecurityException {
        try {
            constructor.setAccessible(true);
            return null;
        } catch (Exception e14) {
            return "Failed making constructor '" + m206740c(constructor) + "' accessible; either increase its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: " + e14.getMessage();
        }
    }
}
