package p376ka;

import android.os.SystemClock;
import android.util.Log;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: VolleyLog.java */
/* renamed from: ka.n */
/* loaded from: classes12.dex */
public class C38993n {

    /* renamed from: a */
    public static String f151112a = "Volley";

    /* renamed from: b */
    public static boolean f151113b = Log.isLoggable("Volley", 2);

    /* renamed from: c */
    public static final String f151114c = C38993n.class.getName();

    /* compiled from: VolleyLog.java */
    /* renamed from: ka.n$a */
    public static class a {

        /* renamed from: c */
        public static final boolean f151115c = C38993n.f151113b;

        /* renamed from: a */
        public final List<C89875a> f151116a = new ArrayList();

        /* renamed from: b */
        public boolean f151117b = false;

        /* compiled from: VolleyLog.java */
        /* renamed from: ka.n$a$a, reason: collision with other inner class name */
        public static class C89875a {

            /* renamed from: a */
            public final String f151118a;

            /* renamed from: b */
            public final long f151119b;

            /* renamed from: c */
            public final long f151120c;

            public C89875a(String str, long j14, long j15) {
                this.f151118a = str;
                this.f151119b = j14;
                this.f151120c = j15;
            }
        }

        /* renamed from: a */
        public synchronized void m116496a(String str, long j14) {
            if (this.f151117b) {
                throw new IllegalStateException("Marker added to finished log");
            }
            this.f151116a.add(new C89875a(str, j14, SystemClock.elapsedRealtime()));
        }

        /* renamed from: b */
        public synchronized void m116497b(String str) {
            this.f151117b = true;
            long jM116498c = m116498c();
            if (jM116498c <= 0) {
                return;
            }
            long j14 = this.f151116a.get(0).f151120c;
            C38993n.m116491b("(%-4d ms) %s", Long.valueOf(jM116498c), str);
            for (C89875a c89875a : this.f151116a) {
                long j15 = c89875a.f151120c;
                C38993n.m116491b("(+%-4d) [%2d] %s", Long.valueOf(j15 - j14), Long.valueOf(c89875a.f151119b), c89875a.f151118a);
                j14 = j15;
            }
        }

        /* renamed from: c */
        public final long m116498c() {
            if (this.f151116a.size() == 0) {
                return 0L;
            }
            return this.f151116a.get(r4.size() - 1).f151120c - this.f151116a.get(0).f151120c;
        }

        public void finalize() throws Throwable {
            if (this.f151117b) {
                return;
            }
            m116497b("Request on the loose");
            C38993n.m116492c("Marker log finalized without finish() - uncaught exit point for request", new Object[0]);
        }
    }

    /* renamed from: a */
    public static String m116490a(String str, Object... objArr) {
        String str2;
        if (objArr != null) {
            str = String.format(Locale.US, str, objArr);
        }
        StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
        int i14 = 2;
        while (true) {
            if (i14 >= stackTrace.length) {
                str2 = "<unknown>";
                break;
            }
            if (!stackTrace[i14].getClassName().equals(f151114c)) {
                String className = stackTrace[i14].getClassName();
                String strSubstring = className.substring(className.lastIndexOf(46) + 1);
                str2 = strSubstring.substring(strSubstring.lastIndexOf(36) + 1) + TypeaheadConstants.DOT_VALUE + stackTrace[i14].getMethodName();
                break;
            }
            i14++;
        }
        return String.format(Locale.US, "[%d] %s: %s", Long.valueOf(Thread.currentThread().getId()), str2, str);
    }

    /* renamed from: b */
    public static void m116491b(String str, Object... objArr) {
        Log.d(f151112a, m116490a(str, objArr));
    }

    /* renamed from: c */
    public static void m116492c(String str, Object... objArr) {
        Log.e(f151112a, m116490a(str, objArr));
    }

    /* renamed from: d */
    public static void m116493d(Throwable th4, String str, Object... objArr) {
        Log.e(f151112a, m116490a(str, objArr), th4);
    }

    /* renamed from: e */
    public static void m116494e(String str, Object... objArr) {
        if (f151113b) {
            Log.v(f151112a, m116490a(str, objArr));
        }
    }

    /* renamed from: f */
    public static void m116495f(String str, Object... objArr) {
        Log.wtf(f151112a, m116490a(str, objArr));
    }
}
