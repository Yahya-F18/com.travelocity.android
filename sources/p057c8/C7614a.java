package p057c8;

import android.annotation.SuppressLint;
import android.os.Trace;
import android.util.Log;
import androidx.annotation.NonNull;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: Trace.java */
/* renamed from: c8.a */
/* loaded from: classes12.dex */
public final class C7614a {

    /* renamed from: a */
    public static long f39168a;

    /* renamed from: b */
    public static Method f39169b;

    /* renamed from: a */
    public static void m31701a(@NonNull String str) {
        C7615b.m31706a(str);
    }

    /* renamed from: b */
    public static void m31702b() {
        C7615b.m31707b();
    }

    /* renamed from: c */
    public static void m31703c(@NonNull String str, @NonNull Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (!(cause instanceof RuntimeException)) {
                throw new RuntimeException(cause);
            }
            throw ((RuntimeException) cause);
        }
        Log.v("Trace", "Unable to call " + str + " via reflection", exc);
    }

    @SuppressLint({"NewApi"})
    /* renamed from: d */
    public static boolean m31704d() {
        try {
            if (f39169b == null) {
                return Trace.isEnabled();
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        return m31705e();
    }

    /* renamed from: e */
    public static boolean m31705e() {
        try {
            if (f39169b == null) {
                f39168a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f39169b = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f39169b.invoke(null, Long.valueOf(f39168a))).booleanValue();
        } catch (Exception e14) {
            m31703c("isTagEnabled", e14);
            return false;
        }
    }
}
