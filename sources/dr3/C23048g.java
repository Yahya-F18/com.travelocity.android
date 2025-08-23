package dr3;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: OptionalMethod.java */
/* renamed from: dr3.g */
/* loaded from: classes11.dex */
public class C23048g<T> {

    /* renamed from: a */
    public final Class<?> f79888a;

    /* renamed from: b */
    public final String f79889b;

    /* renamed from: c */
    public final Class[] f79890c;

    public C23048g(Class<?> cls, String str, Class... clsArr) {
        this.f79888a = cls;
        this.f79889b = str;
        this.f79890c = clsArr;
    }

    /* renamed from: b */
    public static Method m67525b(Class<?> cls, String str, Class[] clsArr) throws NoSuchMethodException, SecurityException {
        try {
            Method method = cls.getMethod(str, clsArr);
            try {
                if ((method.getModifiers() & 1) == 0) {
                    return null;
                }
                return method;
            } catch (NoSuchMethodException unused) {
                return method;
            }
        } catch (NoSuchMethodException unused2) {
            return null;
        }
    }

    /* renamed from: a */
    public final Method m67526a(Class<?> cls) throws NoSuchMethodException, SecurityException {
        Class<?> cls2;
        String str = this.f79889b;
        if (str == null) {
            return null;
        }
        Method methodM67525b = m67525b(cls, str, this.f79890c);
        if (methodM67525b == null || (cls2 = this.f79888a) == null || cls2.isAssignableFrom(methodM67525b.getReturnType())) {
            return methodM67525b;
        }
        return null;
    }

    /* renamed from: c */
    public Object m67527c(T t14, Object... objArr) throws NoSuchMethodException, SecurityException, InvocationTargetException {
        Method methodM67526a = m67526a(t14.getClass());
        if (methodM67526a == null) {
            throw new AssertionError("Method " + this.f79889b + " not supported for object " + t14);
        }
        try {
            return methodM67526a.invoke(t14, objArr);
        } catch (IllegalAccessException e14) {
            AssertionError assertionError = new AssertionError("Unexpectedly could not call: " + methodM67526a);
            assertionError.initCause(e14);
            throw assertionError;
        }
    }

    /* renamed from: d */
    public Object m67528d(T t14, Object... objArr) throws NoSuchMethodException, SecurityException, InvocationTargetException {
        Method methodM67526a = m67526a(t14.getClass());
        if (methodM67526a == null) {
            return null;
        }
        try {
            return methodM67526a.invoke(t14, objArr);
        } catch (IllegalAccessException unused) {
            return null;
        }
    }

    /* renamed from: e */
    public Object m67529e(T t14, Object... objArr) {
        try {
            return m67528d(t14, objArr);
        } catch (InvocationTargetException e14) {
            Throwable targetException = e14.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    /* renamed from: f */
    public Object m67530f(T t14, Object... objArr) {
        try {
            return m67527c(t14, objArr);
        } catch (InvocationTargetException e14) {
            Throwable targetException = e14.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    /* renamed from: g */
    public boolean m67531g(T t14) {
        return m67526a(t14.getClass()) != null;
    }
}
