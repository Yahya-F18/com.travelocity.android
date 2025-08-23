package zt3;

import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: FactoryFinder.java */
/* renamed from: zt3.a */
/* loaded from: classes11.dex */
public final class C88552a {

    /* renamed from: a */
    public static final Logger f366461a = Logger.getLogger(C88552a.class.getName());

    /* compiled from: FactoryFinder.java */
    /* renamed from: zt3.a$a */
    public static class a implements PrivilegedAction<ClassLoader> {
        @Override // java.security.PrivilegedAction
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ClassLoader run() {
            try {
                return Thread.currentThread().getContextClassLoader();
            } catch (SecurityException e14) {
                C88552a.f366461a.log(Level.WARNING, "Unable to get context classloader instance.", (Throwable) e14);
                return null;
            }
        }
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0061: MOVE (r4 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:98), block:B:23:0x0061 */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0199 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00df A[Catch: all -> 0x010f, Exception -> 0x0112, TRY_LEAVE, TryCatch #17 {Exception -> 0x0112, all -> 0x010f, blocks: (B:40:0x00d4, B:42:0x00df), top: B:113:0x00d4 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0153 A[Catch: SecurityException -> 0x0158, TRY_LEAVE, TryCatch #11 {SecurityException -> 0x0158, blocks: (B:67:0x014d, B:69:0x0153), top: B:102:0x014d }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object m278438b(java.lang.String r11, java.lang.String r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 453
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zt3.C88552a.m278438b(java.lang.String, java.lang.String):java.lang.Object");
    }

    /* renamed from: c */
    public static ClassLoader m278439c() {
        return (ClassLoader) AccessController.doPrivileged(new a());
    }

    /* renamed from: d */
    public static Object m278440d(String str, ClassLoader classLoader) throws ClassNotFoundException {
        Class<?> cls;
        try {
            try {
                if (classLoader == null) {
                    cls = Class.forName(str);
                } else {
                    try {
                        cls = Class.forName(str, false, classLoader);
                    } catch (ClassNotFoundException e14) {
                        f366461a.log(Level.FINE, "Unable to load provider class " + str + " using custom classloader " + classLoader.getClass().getName() + " trying again with current classloader.", (Throwable) e14);
                        cls = Class.forName(str);
                    }
                }
                return cls.newInstance();
            } catch (ClassNotFoundException e15) {
                throw e15;
            }
        } catch (Exception e16) {
            throw new ClassNotFoundException("Provider " + str + " could not be instantiated: " + e16, e16);
        }
    }
}
