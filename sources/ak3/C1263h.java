package ak3;

import bj3.AbstractC6655f;
import com.expedia.p125lx.common.MapConstants;
import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.C34834w;
import java.io.Closeable;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import jj3.C37014j;
import jj3.InterfaceC37005a;
import okhttp3.HttpUrl;

/* compiled from: ClassUtil.java */
/* renamed from: ak3.h */
/* loaded from: classes10.dex */
public final class C1263h {

    /* renamed from: a */
    public static final Class<?> f6410a = Object.class;

    /* renamed from: b */
    public static final Annotation[] f6411b = new Annotation[0];

    /* renamed from: c */
    public static final a[] f6412c = new a[0];

    /* renamed from: d */
    public static final Iterator<?> f6413d = Collections.emptyIterator();

    /* compiled from: ClassUtil.java */
    /* renamed from: ak3.h$a */
    public static final class a {

        /* renamed from: a */
        public final Constructor<?> f6414a;

        /* renamed from: b */
        public transient Annotation[] f6415b;

        /* renamed from: c */
        public transient Annotation[][] f6416c;

        /* renamed from: d */
        public int f6417d = -1;

        public a(Constructor<?> constructor) {
            this.f6414a = constructor;
        }

        /* renamed from: a */
        public Constructor<?> m3921a() {
            return this.f6414a;
        }

        /* renamed from: b */
        public Annotation[] m3922b() {
            Annotation[] annotationArr = this.f6415b;
            if (annotationArr != null) {
                return annotationArr;
            }
            Annotation[] declaredAnnotations = this.f6414a.getDeclaredAnnotations();
            this.f6415b = declaredAnnotations;
            return declaredAnnotations;
        }

        /* renamed from: c */
        public Class<?> m3923c() {
            return this.f6414a.getDeclaringClass();
        }

        /* renamed from: d */
        public int m3924d() {
            int i14 = this.f6417d;
            if (i14 >= 0) {
                return i14;
            }
            int parameterCount = this.f6414a.getParameterCount();
            this.f6417d = parameterCount;
            return parameterCount;
        }

        /* renamed from: e */
        public Annotation[][] m3925e() {
            Annotation[][] annotationArr = this.f6416c;
            if (annotationArr != null) {
                return annotationArr;
            }
            Annotation[][] parameterAnnotations = this.f6414a.getParameterAnnotations();
            this.f6416c = parameterAnnotations;
            return parameterAnnotations;
        }
    }

    /* compiled from: ClassUtil.java */
    /* renamed from: ak3.h$b */
    public static class b {

        /* renamed from: e */
        public static final b f6418e = new b();

        /* renamed from: a */
        public final Field f6419a;

        /* renamed from: b */
        public final Field f6420b;

        /* renamed from: c */
        public final String f6421c;

        /* renamed from: d */
        public final String f6422d;

        public b() throws Exception {
            String string;
            Field fieldM3926d;
            String string2;
            Field fieldM3926d2 = null;
            try {
                fieldM3926d = m3926d(EnumSet.class, "elementType", Class.class);
                string = null;
            } catch (Exception e14) {
                string = e14.toString();
                fieldM3926d = null;
            }
            this.f6419a = fieldM3926d;
            this.f6421c = string;
            try {
                fieldM3926d2 = m3926d(EnumMap.class, "keyType", Class.class);
                string2 = null;
            } catch (Exception e15) {
                string2 = e15.toString();
            }
            this.f6420b = fieldM3926d2;
            this.f6422d = string2;
        }

        /* renamed from: d */
        public static Field m3926d(Class<?> cls, String str, Class<?> cls2) throws Exception {
            for (Field field : cls.getDeclaredFields()) {
                if (str.equals(field.getName()) && field.getType() == cls2) {
                    field.setAccessible(true);
                    return field;
                }
            }
            throw new IllegalStateException(String.format("No field named '%s' in class '%s'", str, cls.getTypeName()));
        }

        /* renamed from: a */
        public Class<? extends Enum<?>> m3927a(EnumMap<?, ?> enumMap) {
            Field field = this.f6420b;
            if (field != null) {
                return (Class) m3929c(enumMap, field);
            }
            throw new IllegalStateException("Cannot figure out type parameter for `EnumMap` (odd JDK platform?), problem: " + this.f6422d);
        }

        /* renamed from: b */
        public Class<? extends Enum<?>> m3928b(EnumSet<?> enumSet) {
            Field field = this.f6419a;
            if (field != null) {
                return (Class) m3929c(enumSet, field);
            }
            throw new IllegalStateException("Cannot figure out type parameter for `EnumSet` (odd JDK platform?), problem: " + this.f6421c);
        }

        /* renamed from: c */
        public final Object m3929c(Object obj, Field field) {
            try {
                return field.get(obj);
            } catch (Exception e14) {
                throw new IllegalArgumentException(e14);
            }
        }
    }

    /* renamed from: A */
    public static a[] m3854A(Class<?> cls) throws SecurityException {
        if (cls.isInterface() || m3871R(cls)) {
            return f6412c;
        }
        Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
        int length = declaredConstructors.length;
        a[] aVarArr = new a[length];
        for (int i14 = 0; i14 < length; i14++) {
            aVarArr[i14] = new a(declaredConstructors[i14]);
        }
        return aVarArr;
    }

    /* renamed from: B */
    public static Class<?> m3855B(Class<?> cls) {
        if (m3871R(cls)) {
            return null;
        }
        return cls.getEnclosingClass();
    }

    /* renamed from: C */
    public static Type[] m3856C(Class<?> cls) {
        return cls.getGenericInterfaces();
    }

    /* renamed from: D */
    public static Type m3857D(Class<?> cls) {
        return cls.getGenericSuperclass();
    }

    /* renamed from: E */
    public static Class<?> m3858E(Class<?> cls) {
        if (!Modifier.isStatic(cls.getModifiers())) {
            try {
                if (m3862I(cls)) {
                    return null;
                }
                return m3855B(cls);
            } catch (SecurityException unused) {
            }
        }
        return null;
    }

    /* renamed from: F */
    public static Throwable m3859F(Throwable th4) {
        while (th4.getCause() != null) {
            th4 = th4.getCause();
        }
        return th4;
    }

    /* renamed from: G */
    public static String m3860G(AbstractC34821j abstractC34821j) {
        if (abstractC34821j == null) {
            return "[null]";
        }
        StringBuilder sb4 = new StringBuilder(80);
        sb4.append('`');
        sb4.append(abstractC34821j.mo49470c());
        sb4.append('`');
        return sb4.toString();
    }

    /* renamed from: H */
    public static boolean m3861H(Object obj, Class<?> cls) {
        return obj != null && obj.getClass() == cls;
    }

    /* renamed from: I */
    public static boolean m3862I(Class<?> cls) {
        return (m3871R(cls) || cls.getEnclosingMethod() == null) ? false : true;
    }

    /* renamed from: J */
    public static boolean m3863J(Class<?> cls) {
        return cls == Void.class || cls == Void.TYPE || cls == C37014j.class;
    }

    /* renamed from: K */
    public static boolean m3864K(Class<?> cls) {
        return (cls.getModifiers() & 1536) == 0;
    }

    /* renamed from: L */
    public static boolean m3865L(Class<?> cls) {
        return Enum.class.isAssignableFrom(cls);
    }

    /* renamed from: M */
    public static boolean m3866M(Class<?> cls) {
        String name = cls.getName();
        return name.startsWith("java.") || name.startsWith("javax.");
    }

    /* renamed from: N */
    public static boolean m3867N(Class<?> cls) {
        return cls.getAnnotation(InterfaceC37005a.class) != null;
    }

    /* renamed from: O */
    public static boolean m3868O(Object obj) {
        return obj == null || m3867N(obj.getClass());
    }

    /* renamed from: P */
    public static String m3869P(Class<?> cls, boolean z14) {
        try {
            boolean zIsStatic = Modifier.isStatic(cls.getModifiers());
            if (!zIsStatic && m3862I(cls)) {
                return "local/anonymous";
            }
            if (z14 || zIsStatic) {
                return null;
            }
            if (m3855B(cls) != null) {
                return "non-static member class";
            }
            return null;
        } catch (NullPointerException | SecurityException unused) {
            return null;
        }
    }

    /* renamed from: Q */
    public static boolean m3870Q(Class<?> cls) {
        return (Modifier.isStatic(cls.getModifiers()) || m3855B(cls) == null) ? false : true;
    }

    /* renamed from: R */
    public static boolean m3871R(Class<?> cls) {
        return cls == f6410a || cls.isPrimitive();
    }

    /* renamed from: S */
    public static boolean m3872S(Class<?> cls) {
        String name = cls.getName();
        return name.startsWith("net.sf.cglib.proxy.") || name.startsWith("org.hibernate.proxy.");
    }

    /* renamed from: T */
    public static boolean m3873T(Class<?> cls) {
        Class<? super Object> superclass = cls.getSuperclass();
        return superclass != null && "com.android.tools.r8.RecordTag".equals(superclass.getName());
    }

    /* renamed from: U */
    public static String m3874U(C34834w c34834w) {
        return c34834w == null ? "[null]" : m3886d(c34834w.m104188c());
    }

    /* renamed from: V */
    public static String m3875V(String str) {
        return str == null ? "[null]" : m3886d(str);
    }

    /* renamed from: W */
    public static String m3876W(InterfaceC1273r interfaceC1273r) {
        return interfaceC1273r == null ? "[null]" : m3886d(interfaceC1273r.getName());
    }

    /* renamed from: X */
    public static String m3877X(Class<?> cls) {
        if (cls == null) {
            return "[null]";
        }
        int i14 = 0;
        while (cls.isArray()) {
            i14++;
            cls = cls.getComponentType();
        }
        String simpleName = cls.isPrimitive() ? cls.getSimpleName() : cls.getName();
        if (i14 > 0) {
            StringBuilder sb4 = new StringBuilder(simpleName);
            do {
                sb4.append(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
                i14--;
            } while (i14 > 0);
            simpleName = sb4.toString();
        }
        return m3888e(simpleName);
    }

    /* renamed from: Y */
    public static <T> T m3878Y(T t14, T t15) {
        return t14 == null ? t15 : t14;
    }

    /* renamed from: Z */
    public static String m3879Z(String str) {
        return str == null ? "" : str;
    }

    /* renamed from: a */
    public static void m3880a(Class<?> cls, Class<?> cls2, Collection<Class<?>> collection, boolean z14) {
        if (cls == cls2 || cls == null || cls == Object.class) {
            return;
        }
        if (z14) {
            if (collection.contains(cls)) {
                return;
            } else {
                collection.add(cls);
            }
        }
        for (Class<?> cls3 : m3884c(cls)) {
            m3880a(cls3, cls2, collection, true);
        }
        m3880a(cls.getSuperclass(), cls2, collection, true);
    }

    /* renamed from: a0 */
    public static String m3881a0(Object obj) {
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    /* renamed from: b */
    public static Method[] m3882b(Class<?> cls, Throwable th4) throws IllegalArgumentException {
        throw new IllegalArgumentException(String.format("Failed on call to `getDeclaredMethods()` on class `%s`, problem: (%s) %s", cls.getName(), th4.getClass().getName(), th4.getMessage()), th4);
    }

    /* renamed from: b0 */
    public static Class<?> m3883b0(Class<?> cls) {
        if (cls.isPrimitive()) {
            return cls;
        }
        if (cls == Integer.class) {
            return Integer.TYPE;
        }
        if (cls == Long.class) {
            return Long.TYPE;
        }
        if (cls == Boolean.class) {
            return Boolean.TYPE;
        }
        if (cls == Double.class) {
            return Double.TYPE;
        }
        if (cls == Float.class) {
            return Float.TYPE;
        }
        if (cls == Byte.class) {
            return Byte.TYPE;
        }
        if (cls == Short.class) {
            return Short.TYPE;
        }
        if (cls == Character.class) {
            return Character.TYPE;
        }
        return null;
    }

    /* renamed from: c */
    public static Class<?>[] m3884c(Class<?> cls) {
        return cls.getInterfaces();
    }

    /* renamed from: c0 */
    public static String m3885c0(Object obj, String str) {
        return obj == null ? str : String.format("\"%s\"", obj);
    }

    /* renamed from: d */
    public static String m3886d(String str) {
        if (str == null) {
            return "[null]";
        }
        StringBuilder sb4 = new StringBuilder(str.length() + 2);
        sb4.append('\'');
        sb4.append(str);
        sb4.append('\'');
        return sb4.toString();
    }

    /* renamed from: d0 */
    public static Class<?> m3887d0(AbstractC34821j abstractC34821j) {
        if (abstractC34821j == null) {
            return null;
        }
        return abstractC34821j.m104054r();
    }

    /* renamed from: e */
    public static String m3888e(String str) {
        if (str == null) {
            return "[null]";
        }
        StringBuilder sb4 = new StringBuilder(str.length() + 2);
        sb4.append('`');
        sb4.append(str);
        sb4.append('`');
        return sb4.toString();
    }

    /* renamed from: e0 */
    public static void m3889e0(Throwable th4) {
        m3891f0(th4, th4.getMessage());
    }

    /* renamed from: f */
    public static String m3890f(Class<?> cls) {
        if (cls.isAnnotation()) {
            return "annotation";
        }
        if (cls.isArray()) {
            return "array";
        }
        if (Enum.class.isAssignableFrom(cls)) {
            return "enum";
        }
        if (cls.isPrimitive()) {
            return "primitive";
        }
        return null;
    }

    /* renamed from: f0 */
    public static void m3891f0(Throwable th4, String str) {
        m3899j0(th4);
        m3895h0(th4);
        throw new IllegalArgumentException(str, th4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public static void m3892g(Member member, boolean z14) throws SecurityException {
        AccessibleObject accessibleObject = (AccessibleObject) member;
        try {
            Class<?> declaringClass = member.getDeclaringClass();
            if (Modifier.isPublic(member.getModifiers()) && Modifier.isPublic(declaringClass.getModifiers()) && (!z14 || m3866M(declaringClass))) {
                return;
            }
            accessibleObject.setAccessible(true);
        } catch (SecurityException e14) {
            if (accessibleObject.isAccessible()) {
                return;
            }
            throw new IllegalArgumentException("Cannot access " + member + " (from class " + member.getDeclaringClass().getName() + "; failed to set access: " + e14.getMessage());
        } catch (RuntimeException e15) {
            if (!"InaccessibleObjectException".equals(e15.getClass().getSimpleName())) {
                throw e15;
            }
            throw new IllegalArgumentException(String.format("Failed to call `setAccess()` on %s '%s' (of class %s) due to `%s`, problem: %s", member.getClass().getSimpleName(), member.getName(), m3877X(member.getDeclaringClass()), e15.getClass().getName(), e15.getMessage()), e15);
        }
    }

    /* renamed from: g0 */
    public static <T> T m3893g0(AbstractC34818g abstractC34818g, IOException iOException) throws JsonMappingException {
        if (iOException instanceof JsonMappingException) {
            throw ((JsonMappingException) iOException);
        }
        throw JsonMappingException.m49477m(abstractC34818g, iOException.getMessage()).m49486q(iOException);
    }

    /* renamed from: h */
    public static String m3894h(Object obj) {
        if (obj == null) {
            return "[null]";
        }
        return m3877X(obj instanceof Class ? (Class) obj : obj.getClass());
    }

    /* renamed from: h0 */
    public static Throwable m3895h0(Throwable th4) {
        if (th4 instanceof Error) {
            throw ((Error) th4);
        }
        return th4;
    }

    /* renamed from: i */
    public static Class<?> m3896i(Object obj) {
        if (obj == null) {
            return null;
        }
        return obj.getClass();
    }

    /* renamed from: i0 */
    public static Throwable m3897i0(Throwable th4) throws IOException {
        if (th4 instanceof IOException) {
            throw ((IOException) th4);
        }
        return th4;
    }

    /* renamed from: j */
    public static void m3898j(AbstractC6655f abstractC6655f, Closeable closeable, Exception exc) throws IOException {
        if (abstractC6655f != null) {
            abstractC6655f.mo4082l(AbstractC6655f.b.AUTO_CLOSE_JSON_CONTENT);
            try {
                abstractC6655f.close();
            } catch (Exception e14) {
                exc.addSuppressed(e14);
            }
        }
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e15) {
                exc.addSuppressed(e15);
            }
        }
        m3897i0(exc);
        m3899j0(exc);
        throw new RuntimeException(exc);
    }

    /* renamed from: j0 */
    public static Throwable m3899j0(Throwable th4) {
        if (th4 instanceof RuntimeException) {
            throw ((RuntimeException) th4);
        }
        return th4;
    }

    /* renamed from: k */
    public static void m3900k(AbstractC6655f abstractC6655f, Exception exc) throws IOException {
        abstractC6655f.mo4082l(AbstractC6655f.b.AUTO_CLOSE_JSON_CONTENT);
        try {
            abstractC6655f.close();
        } catch (Exception e14) {
            exc.addSuppressed(e14);
        }
        m3897i0(exc);
        m3899j0(exc);
        throw new RuntimeException(exc);
    }

    /* renamed from: k0 */
    public static Throwable m3901k0(Throwable th4) throws IOException {
        return m3897i0(m3859F(th4));
    }

    /* renamed from: l */
    public static <T> T m3902l(Class<T> cls, boolean z14) throws NoSuchMethodException, SecurityException, IllegalArgumentException {
        Constructor constructorM3911q = m3911q(cls, z14);
        if (constructorM3911q == null) {
            throw new IllegalArgumentException("Class " + cls.getName() + " has no default (no arg) constructor");
        }
        try {
            return (T) constructorM3911q.newInstance(null);
        } catch (Exception e14) {
            m3905m0(e14, "Failed to instantiate class " + cls.getName() + ", problem: " + e14.getMessage());
            return null;
        }
    }

    /* renamed from: l0 */
    public static void m3903l0(Throwable th4) {
        m3889e0(m3859F(th4));
    }

    /* renamed from: m */
    public static Object m3904m(Class<?> cls) {
        if (cls == Integer.TYPE) {
            return 0;
        }
        if (cls == Long.TYPE) {
            return 0L;
        }
        if (cls == Boolean.TYPE) {
            return Boolean.FALSE;
        }
        if (cls == Double.TYPE) {
            return Double.valueOf(MapConstants.DEFAULT_COORDINATE);
        }
        if (cls == Float.TYPE) {
            return Float.valueOf(0.0f);
        }
        if (cls == Byte.TYPE) {
            return (byte) 0;
        }
        if (cls == Short.TYPE) {
            return (short) 0;
        }
        if (cls == Character.TYPE) {
            return (char) 0;
        }
        throw new IllegalArgumentException("Class " + cls.getName() + " is not a primitive type");
    }

    /* renamed from: m0 */
    public static void m3905m0(Throwable th4, String str) {
        m3891f0(m3859F(th4), str);
    }

    /* renamed from: n */
    public static <T> Iterator<T> m3906n() {
        return (Iterator<T>) f6413d;
    }

    /* renamed from: n0 */
    public static void m3907n0(Class<?> cls, Object obj, String str) {
        if (obj.getClass() != cls) {
            throw new IllegalStateException(String.format("Sub-class %s (of class %s) must override method '%s'", obj.getClass().getName(), cls.getName(), str));
        }
    }

    /* renamed from: o */
    public static String m3908o(Throwable th4) {
        return th4 instanceof JacksonException ? ((JacksonException) th4).mo49462b() : (!(th4 instanceof InvocationTargetException) || th4.getCause() == null) ? th4.getMessage() : th4.getCause().getMessage();
    }

    /* renamed from: o0 */
    public static Class<?> m3909o0(Class<?> cls) {
        if (cls == Integer.TYPE) {
            return Integer.class;
        }
        if (cls == Long.TYPE) {
            return Long.class;
        }
        if (cls == Boolean.TYPE) {
            return Boolean.class;
        }
        if (cls == Double.TYPE) {
            return Double.class;
        }
        if (cls == Float.TYPE) {
            return Float.class;
        }
        if (cls == Byte.TYPE) {
            return Byte.class;
        }
        if (cls == Short.TYPE) {
            return Short.class;
        }
        if (cls == Character.TYPE) {
            return Character.class;
        }
        throw new IllegalArgumentException("Class " + cls.getName() + " is not a primitive type");
    }

    /* renamed from: p */
    public static Annotation[] m3910p(Class<?> cls) {
        return m3871R(cls) ? f6411b : cls.getDeclaredAnnotations();
    }

    /* renamed from: q */
    public static <T> Constructor<T> m3911q(Class<T> cls, boolean z14) throws NoSuchMethodException, SecurityException, IllegalArgumentException {
        try {
            Constructor<T> declaredConstructor = cls.getDeclaredConstructor(null);
            if (z14) {
                m3892g(declaredConstructor, z14);
                return declaredConstructor;
            }
            if (Modifier.isPublic(declaredConstructor.getModifiers())) {
                return declaredConstructor;
            }
            throw new IllegalArgumentException("Default constructor for " + cls.getName() + " is not accessible (non-public?): not allowed to try modify access via Reflection: cannot instantiate type");
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (Exception e14) {
            m3905m0(e14, "Failed to find default constructor of class " + cls.getName() + ", problem: " + e14.getMessage());
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: r */
    public static Class<? extends Enum<?>> m3912r(Class<?> cls) {
        return cls.getSuperclass() != Enum.class ? cls.getSuperclass() : cls;
    }

    /* renamed from: s */
    public static Class<? extends Enum<?>> m3913s(Enum<?> r04) {
        return r04.getDeclaringClass();
    }

    /* renamed from: t */
    public static Class<? extends Enum<?>> m3914t(EnumMap<?, ?> enumMap) {
        return !enumMap.isEmpty() ? m3913s((Enum) enumMap.keySet().iterator().next()) : b.f6418e.m3927a(enumMap);
    }

    /* renamed from: u */
    public static Class<? extends Enum<?>> m3915u(EnumSet<?> enumSet) {
        return !enumSet.isEmpty() ? m3913s((Enum) enumSet.iterator().next()) : b.f6418e.m3928b(enumSet);
    }

    /* renamed from: v */
    public static <T extends Annotation> Enum<?> m3916v(Class<Enum<?>> cls, Class<T> cls2) {
        for (Field field : cls.getDeclaredFields()) {
            if (field.isEnumConstant() && field.getAnnotation(cls2) != null) {
                String name = field.getName();
                for (Enum<?> r84 : cls.getEnumConstants()) {
                    if (name.equals(r84.name())) {
                        return r84;
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: w */
    public static List<Class<?>> m3917w(Class<?> cls, Class<?> cls2, boolean z14) {
        if (cls == null || cls == cls2 || cls == Object.class) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(8);
        m3880a(cls, cls2, arrayList, z14);
        return arrayList;
    }

    /* renamed from: x */
    public static List<Class<?>> m3918x(Class<?> cls, Class<?> cls2, boolean z14) {
        ArrayList arrayList = new ArrayList(8);
        if (cls != null && cls != cls2) {
            if (z14) {
                arrayList.add(cls);
            }
            while (true) {
                cls = cls.getSuperclass();
                if (cls == null || cls == cls2) {
                    break;
                }
                arrayList.add(cls);
            }
        }
        return arrayList;
    }

    /* renamed from: y */
    public static String m3919y(Object obj) {
        if (obj == null) {
            return "unknown";
        }
        return m3877X(obj instanceof Class ? (Class) obj : obj.getClass());
    }

    /* renamed from: z */
    public static Method[] m3920z(Class<?> cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e14) {
            ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
            if (contextClassLoader == null) {
                return m3882b(cls, e14);
            }
            try {
                try {
                    return contextClassLoader.loadClass(cls.getName()).getDeclaredMethods();
                } catch (Throwable th4) {
                    return m3882b(cls, th4);
                }
            } catch (ClassNotFoundException e15) {
                e14.addSuppressed(e15);
                return m3882b(cls, e14);
            }
        } catch (Throwable th5) {
            return m3882b(cls, th5);
        }
    }
}
