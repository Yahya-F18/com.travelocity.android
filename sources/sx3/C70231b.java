package sx3;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import org.slf4j.ILoggerFactory;
import org.slf4j.impl.StaticLoggerBinder;
import tx3.C74384d;
import ux3.C76784c;
import ux3.C76786e;
import ux3.C76787f;
import ux3.C76788g;

/* compiled from: LoggerFactory.java */
/* renamed from: sx3.b */
/* loaded from: classes11.dex */
public final class C70231b {

    /* renamed from: a */
    public static volatile int f281310a;

    /* renamed from: b */
    public static final C76787f f281311b = new C76787f();

    /* renamed from: c */
    public static final C76784c f281312c = new C76784c();

    /* renamed from: d */
    public static boolean f281313d = C76788g.m240585f("slf4j.detectLoggerNameMismatch");

    /* renamed from: e */
    public static final String[] f281314e = {"1.6", "1.7"};

    /* renamed from: f */
    public static String f281315f = "org/slf4j/impl/StaticLoggerBinder.class";

    /* renamed from: a */
    public static final void m219075a() {
        Set<URL> setM219080f;
        try {
            if (m219086l()) {
                setM219080f = null;
            } else {
                setM219080f = m219080f();
                m219093s(setM219080f);
            }
            StaticLoggerBinder.getSingleton();
            f281310a = 3;
            m219092r(setM219080f);
            m219081g();
            m219090p();
            f281311b.m240576b();
        } catch (Exception e14) {
            m219079e(e14);
            throw new IllegalStateException("Unexpected initialization failure", e14);
        } catch (NoClassDefFoundError e15) {
            if (!m219087m(e15.getMessage())) {
                m219079e(e15);
                throw e15;
            }
            f281310a = 4;
            C76788g.m240582c("Failed to load class \"org.slf4j.impl.StaticLoggerBinder\".");
            C76788g.m240582c("Defaulting to no-operation (NOP) logger implementation");
            C76788g.m240582c("See http://www.slf4j.org/codes.html#StaticLoggerBinder for further details.");
        } catch (NoSuchMethodError e16) {
            String message = e16.getMessage();
            if (message != null && message.contains("org.slf4j.impl.StaticLoggerBinder.getSingleton()")) {
                f281310a = 2;
                C76788g.m240582c("slf4j-api 1.6.x (or later) is incompatible with this binding.");
                C76788g.m240582c("Your binding is version 1.5.5 or earlier.");
                C76788g.m240582c("Upgrade your binding to version 1.6.x.");
            }
            throw e16;
        }
    }

    /* renamed from: b */
    public static void m219076b(C74384d c74384d, int i14) {
        if (c74384d.m234426a().m240571k()) {
            m219077c(i14);
        } else {
            if (c74384d.m234426a().m240572l()) {
                return;
            }
            m219078d();
        }
    }

    /* renamed from: c */
    public static void m219077c(int i14) {
        C76788g.m240582c("A number (" + i14 + ") of logging calls during the initialization phase have been intercepted and are");
        C76788g.m240582c("now being replayed. These are subject to the filtering rules of the underlying logging system.");
        C76788g.m240582c("See also http://www.slf4j.org/codes.html#replay");
    }

    /* renamed from: d */
    public static void m219078d() {
        C76788g.m240582c("The following set of substitute loggers may have been accessed");
        C76788g.m240582c("during the initialization phase. Logging calls during this");
        C76788g.m240582c("phase were not honored. However, subsequent logging calls to these");
        C76788g.m240582c("loggers will work as normally expected.");
        C76788g.m240582c("See also http://www.slf4j.org/codes.html#substituteLogger");
    }

    /* renamed from: e */
    public static void m219079e(Throwable th4) {
        f281310a = 2;
        C76788g.m240583d("Failed to instantiate SLF4J LoggerFactory", th4);
    }

    /* renamed from: f */
    public static Set<URL> m219080f() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        try {
            ClassLoader classLoader = C70231b.class.getClassLoader();
            Enumeration<URL> systemResources = classLoader == null ? ClassLoader.getSystemResources(f281315f) : classLoader.getResources(f281315f);
            while (systemResources.hasMoreElements()) {
                linkedHashSet.add(systemResources.nextElement());
            }
            return linkedHashSet;
        } catch (IOException e14) {
            C76788g.m240583d("Error getting resources from path", e14);
            return linkedHashSet;
        }
    }

    /* renamed from: g */
    public static void m219081g() {
        C76787f c76787f = f281311b;
        synchronized (c76787f) {
            try {
                c76787f.m240579e();
                for (C76786e c76786e : c76787f.m240578d()) {
                    c76786e.m240575o(m219084j(c76786e.getName()));
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: h */
    public static ILoggerFactory m219082h() {
        if (f281310a == 0) {
            synchronized (C70231b.class) {
                try {
                    if (f281310a == 0) {
                        f281310a = 1;
                        m219089o();
                    }
                } finally {
                }
            }
        }
        int i14 = f281310a;
        if (i14 == 1) {
            return f281311b;
        }
        if (i14 == 2) {
            throw new IllegalStateException("org.slf4j.LoggerFactory in failed state. Original exception was thrown EARLIER. See also http://www.slf4j.org/codes.html#unsuccessfulInit");
        }
        if (i14 == 3) {
            return StaticLoggerBinder.getSingleton().getLoggerFactory();
        }
        if (i14 == 4) {
            return f281312c;
        }
        throw new IllegalStateException("Unreachable code");
    }

    /* renamed from: i */
    public static InterfaceC70230a m219083i(Class<?> cls) {
        Class<?> clsM240580a;
        InterfaceC70230a interfaceC70230aM219084j = m219084j(cls.getName());
        if (f281313d && (clsM240580a = C76788g.m240580a()) != null && m219088n(cls, clsM240580a)) {
            C76788g.m240582c(String.format("Detected logger name mismatch. Given name: \"%s\"; computed name: \"%s\".", interfaceC70230aM219084j.getName(), clsM240580a.getName()));
            C76788g.m240582c("See http://www.slf4j.org/codes.html#loggerNameMismatch for an explanation");
        }
        return interfaceC70230aM219084j;
    }

    /* renamed from: j */
    public static InterfaceC70230a m219084j(String str) {
        return m219082h().mo182479a(str);
    }

    /* renamed from: k */
    public static boolean m219085k(Set<URL> set) {
        return set.size() > 1;
    }

    /* renamed from: l */
    public static boolean m219086l() {
        String strM240586g = C76788g.m240586g("java.vendor.url");
        if (strM240586g == null) {
            return false;
        }
        return strM240586g.toLowerCase().contains("android");
    }

    /* renamed from: m */
    public static boolean m219087m(String str) {
        if (str == null) {
            return false;
        }
        return str.contains("org/slf4j/impl/StaticLoggerBinder") || str.contains("org.slf4j.impl.StaticLoggerBinder");
    }

    /* renamed from: n */
    public static boolean m219088n(Class<?> cls, Class<?> cls2) {
        return !cls2.isAssignableFrom(cls);
    }

    /* renamed from: o */
    public static final void m219089o() {
        m219075a();
        if (f281310a == 3) {
            m219094t();
        }
    }

    /* renamed from: p */
    public static void m219090p() {
        LinkedBlockingQueue<C74384d> linkedBlockingQueueM240577c = f281311b.m240577c();
        int size = linkedBlockingQueueM240577c.size();
        ArrayList<C74384d> arrayList = new ArrayList(128);
        int i14 = 0;
        while (linkedBlockingQueueM240577c.drainTo(arrayList, 128) != 0) {
            for (C74384d c74384d : arrayList) {
                m219091q(c74384d);
                int i15 = i14 + 1;
                if (i14 == 0) {
                    m219076b(c74384d, size);
                }
                i14 = i15;
            }
            arrayList.clear();
        }
    }

    /* renamed from: q */
    public static void m219091q(C74384d c74384d) {
        if (c74384d == null) {
            return;
        }
        C76786e c76786eM234426a = c74384d.m234426a();
        String name = c76786eM234426a.getName();
        if (c76786eM234426a.m240573m()) {
            throw new IllegalStateException("Delegate logger cannot be null at this state.");
        }
        if (c76786eM234426a.m240572l()) {
            return;
        }
        if (c76786eM234426a.m240571k()) {
            c76786eM234426a.m240574n(c74384d);
        } else {
            C76788g.m240582c(name);
        }
    }

    /* renamed from: r */
    public static void m219092r(Set<URL> set) {
        if (set == null || !m219085k(set)) {
            return;
        }
        C76788g.m240582c("Actual binding is of type [" + StaticLoggerBinder.getSingleton().getLoggerFactoryClassStr() + "]");
    }

    /* renamed from: s */
    public static void m219093s(Set<URL> set) {
        if (m219085k(set)) {
            C76788g.m240582c("Class path contains multiple SLF4J bindings.");
            Iterator<URL> it = set.iterator();
            while (it.hasNext()) {
                C76788g.m240582c("Found binding in [" + it.next() + "]");
            }
            C76788g.m240582c("See http://www.slf4j.org/codes.html#multiple_bindings for an explanation.");
        }
    }

    /* renamed from: t */
    public static final void m219094t() {
        try {
            String str = StaticLoggerBinder.REQUESTED_API_VERSION;
            boolean z14 = false;
            for (String str2 : f281314e) {
                if (str.startsWith(str2)) {
                    z14 = true;
                }
            }
            if (z14) {
                return;
            }
            C76788g.m240582c("The requested version " + str + " by your slf4j binding is not compatible with " + Arrays.asList(f281314e).toString());
            C76788g.m240582c("See http://www.slf4j.org/codes.html#version_mismatch for further details.");
        } catch (NoSuchFieldError unused) {
        } catch (Throwable th4) {
            C76788g.m240583d("Unexpected problem occured during version sanity check", th4);
        }
    }
}
