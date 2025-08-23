package androidx.test.internal.util;

import android.util.Log;
import androidx.test.internal.util.ProcSummary;

/* loaded from: classes12.dex */
public final class LogUtil {

    /* renamed from: a */
    public static volatile String f26395a;

    public interface Supplier<T> {
        T get();
    }

    /* renamed from: a */
    public static boolean m22919a(String str, int i14) {
        if (str.length() > 23) {
            str = str.substring(0, 22);
        }
        return Log.isLoggable(str, i14);
    }

    /* renamed from: b */
    public static /* synthetic */ String m22920b(String str) {
        return str + " in " + m22923e();
    }

    /* renamed from: c */
    public static void m22921c(String str, Supplier<String> supplier, Object... objArr) {
        if (m22919a(str, 3)) {
            Log.d(str, String.format(supplier.get(), objArr));
        }
    }

    /* renamed from: d */
    public static void m22922d(String str, final String str2, Object... objArr) {
        m22921c(str, new Supplier() { // from class: androidx.test.internal.util.LogUtil$$ExternalSyntheticLambda0
            @Override // androidx.test.internal.util.LogUtil.Supplier
            public final Object get() {
                return LogUtil.m22920b(str2);
            }
        }, objArr);
    }

    /* renamed from: e */
    public static final String m22923e() {
        String str;
        String str2 = f26395a;
        if (str2 != null) {
            return str2;
        }
        try {
            str = ProcSummary.m22929c("self").f26402e;
        } catch (ProcSummary.SummaryException unused) {
            str = "unknown";
        }
        return (str.length() <= 64 || !str.contains("-classpath")) ? str : "robolectric";
    }
}
