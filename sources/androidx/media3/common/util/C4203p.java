package androidx.media3.common.util;

import android.text.TextUtils;
import android.util.Log;
import java.net.UnknownHostException;

/* compiled from: Log.java */
/* renamed from: androidx.media3.common.util.p */
/* loaded from: classes.dex */
public final class C4203p {

    /* renamed from: b */
    public static int f23055b = 0;

    /* renamed from: c */
    public static boolean f23056c = true;

    /* renamed from: a */
    public static final Object f23054a = new Object();

    /* renamed from: d */
    public static a f23057d = a.f23058a;

    /* compiled from: Log.java */
    /* renamed from: androidx.media3.common.util.p$a */
    public interface a {

        /* renamed from: a */
        public static final a f23058a = new C89264a();

        /* compiled from: Log.java */
        /* renamed from: androidx.media3.common.util.p$a$a, reason: collision with other inner class name */
        public class C89264a implements a {
            @Override // androidx.media3.common.util.C4203p.a
            /* renamed from: a */
            public void mo19344a(String str, String str2, Throwable th4) {
                Log.w(str, C4203p.m19335a(str2, th4));
            }

            @Override // androidx.media3.common.util.C4203p.a
            /* renamed from: b */
            public void mo19345b(String str, String str2, Throwable th4) {
                Log.d(str, C4203p.m19335a(str2, th4));
            }

            @Override // androidx.media3.common.util.C4203p.a
            /* renamed from: c */
            public void mo19346c(String str, String str2, Throwable th4) {
                Log.e(str, C4203p.m19335a(str2, th4));
            }

            @Override // androidx.media3.common.util.C4203p.a
            /* renamed from: d */
            public void mo19347d(String str, String str2, Throwable th4) {
                Log.i(str, C4203p.m19335a(str2, th4));
            }
        }

        /* renamed from: a */
        void mo19344a(String str, String str2, Throwable th4);

        /* renamed from: b */
        void mo19345b(String str, String str2, Throwable th4);

        /* renamed from: c */
        void mo19346c(String str, String str2, Throwable th4);

        /* renamed from: d */
        void mo19347d(String str, String str2, Throwable th4);
    }

    /* renamed from: a */
    public static String m19335a(String str, Throwable th4) {
        String strM19339e = m19339e(th4);
        if (TextUtils.isEmpty(strM19339e)) {
            return str;
        }
        return str + "\n  " + strM19339e.replace("\n", "\n  ") + '\n';
    }

    /* renamed from: b */
    public static void m19336b(String str, String str2) {
        synchronized (f23054a) {
            try {
                if (f23055b == 0) {
                    f23057d.mo19345b(str, str2, null);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: c */
    public static void m19337c(String str, String str2) {
        synchronized (f23054a) {
            try {
                if (f23055b <= 3) {
                    f23057d.mo19346c(str, str2, null);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: d */
    public static void m19338d(String str, String str2, Throwable th4) {
        synchronized (f23054a) {
            try {
                if (f23055b <= 3) {
                    f23057d.mo19346c(str, str2, th4);
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    /* renamed from: e */
    public static String m19339e(Throwable th4) {
        if (th4 == null) {
            return null;
        }
        synchronized (f23054a) {
            try {
                if (m19341g(th4)) {
                    return "UnknownHostException (no network)";
                }
                if (f23056c) {
                    return Log.getStackTraceString(th4).trim().replace("\t", "    ");
                }
                return th4.getMessage();
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    /* renamed from: f */
    public static void m19340f(String str, String str2) {
        synchronized (f23054a) {
            try {
                if (f23055b <= 1) {
                    f23057d.mo19347d(str, str2, null);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: g */
    public static boolean m19341g(Throwable th4) {
        while (th4 != null) {
            if (th4 instanceof UnknownHostException) {
                return true;
            }
            th4 = th4.getCause();
        }
        return false;
    }

    /* renamed from: h */
    public static void m19342h(String str, String str2) {
        synchronized (f23054a) {
            try {
                if (f23055b <= 2) {
                    f23057d.mo19344a(str, str2, null);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: i */
    public static void m19343i(String str, String str2, Throwable th4) {
        synchronized (f23054a) {
            try {
                if (f23055b <= 2) {
                    f23057d.mo19344a(str, str2, th4);
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }
}
