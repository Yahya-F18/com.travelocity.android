package ux3;

import com.salesforce.marketingcloud.storage.InterfaceC20301b;

/* compiled from: Util.java */
/* renamed from: ux3.g */
/* loaded from: classes11.dex */
public final class C76788g {

    /* renamed from: a */
    public static b f311521a = null;

    /* renamed from: b */
    public static boolean f311522b = false;

    /* compiled from: Util.java */
    /* renamed from: ux3.g$b */
    public static final class b extends SecurityManager {
        public b() {
        }

        @Override // java.lang.SecurityManager
        public Class<?>[] getClassContext() {
            return super.getClassContext();
        }
    }

    /* renamed from: a */
    public static Class<?> m240580a() {
        int i14;
        b bVarM240581b = m240581b();
        if (bVarM240581b == null) {
            return null;
        }
        Class<?>[] classContext = bVarM240581b.getClassContext();
        String name = C76788g.class.getName();
        int i15 = 0;
        while (i15 < classContext.length && !name.equals(classContext[i15].getName())) {
            i15++;
        }
        if (i15 >= classContext.length || (i14 = i15 + 2) >= classContext.length) {
            throw new IllegalStateException("Failed to find org.slf4j.helpers.Util or its caller in the stack; this should not happen");
        }
        return classContext[i14];
    }

    /* renamed from: b */
    public static b m240581b() {
        b bVar = f311521a;
        if (bVar != null) {
            return bVar;
        }
        if (f311522b) {
            return null;
        }
        b bVarM240584e = m240584e();
        f311521a = bVarM240584e;
        f311522b = true;
        return bVarM240584e;
    }

    /* renamed from: c */
    public static final void m240582c(String str) {
        System.err.println("SLF4J: " + str);
    }

    /* renamed from: d */
    public static final void m240583d(String str, Throwable th4) {
        System.err.println(str);
        System.err.println("Reported exception:");
        th4.printStackTrace();
    }

    /* renamed from: e */
    public static b m240584e() {
        try {
            return new b();
        } catch (SecurityException unused) {
            return null;
        }
    }

    /* renamed from: f */
    public static boolean m240585f(String str) {
        String strM240586g = m240586g(str);
        if (strM240586g == null) {
            return false;
        }
        return strM240586g.equalsIgnoreCase(InterfaceC20301b.a.f69438p);
    }

    /* renamed from: g */
    public static String m240586g(String str) {
        if (str == null) {
            throw new IllegalArgumentException("null input");
        }
        try {
            return System.getProperty(str);
        } catch (SecurityException unused) {
            return null;
        }
    }
}
