package mm3;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: Throwables.java */
/* renamed from: mm3.a0 */
/* loaded from: classes10.dex */
public final class C52591a0 {

    /* renamed from: a */
    public static final Object f210572a;

    /* renamed from: b */
    public static final Method f210573b;

    /* renamed from: c */
    public static final Method f210574c;

    static {
        Object objM165206b = m165206b();
        f210572a = objM165206b;
        f210573b = objM165206b == null ? null : m165205a();
        f210574c = objM165206b != null ? m165208d(objM165206b) : null;
    }

    /* renamed from: a */
    public static Method m165205a() {
        return m165207c("getStackTraceElement", Throwable.class, Integer.TYPE);
    }

    /* renamed from: b */
    public static Object m165206b() {
        try {
            return Class.forName("sun.misc.SharedSecrets", false, null).getMethod("getJavaLangAccess", null).invoke(null, null);
        } catch (ThreadDeath e14) {
            throw e14;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static Method m165207c(String str, Class<?>... clsArr) throws ThreadDeath {
        try {
            return Class.forName("sun.misc.JavaLangAccess", false, null).getMethod(str, clsArr);
        } catch (ThreadDeath e14) {
            throw e14;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: d */
    public static Method m165208d(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            Method methodM165207c = m165207c("getStackTraceDepth", Throwable.class);
            if (methodM165207c == null) {
                return null;
            }
            methodM165207c.invoke(obj, new Throwable());
            return methodM165207c;
        } catch (IllegalAccessException | UnsupportedOperationException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: e */
    public static String m165209e(Throwable th4) {
        StringWriter stringWriter = new StringWriter();
        th4.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    /* renamed from: f */
    public static void m165210f(Throwable th4) {
        C52609q.m165296q(th4);
        if (th4 instanceof RuntimeException) {
            throw ((RuntimeException) th4);
        }
        if (th4 instanceof Error) {
            throw ((Error) th4);
        }
    }
}
