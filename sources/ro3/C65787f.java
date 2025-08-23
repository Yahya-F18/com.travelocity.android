package ro3;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import po3.C60762a;

/* compiled from: ConfigurationConstants.java */
/* renamed from: ro3.f */
/* loaded from: classes10.dex */
public final class C65787f extends AbstractC65803v<String> {

    /* renamed from: a */
    public static C65787f f264250a;

    /* renamed from: b */
    public static final Map<Long, String> f264251b = Collections.unmodifiableMap(new a());

    /* compiled from: ConfigurationConstants.java */
    /* renamed from: ro3.f$a */
    public class a extends HashMap<Long, String> {
        public a() {
            put(461L, "FIREPERF_AUTOPUSH");
            put(462L, "FIREPERF");
            put(675L, "FIREPERF_INTERNAL_LOW");
            put(676L, "FIREPERF_INTERNAL_HIGH");
        }
    }

    /* renamed from: e */
    public static synchronized C65787f m206517e() {
        try {
            if (f264250a == null) {
                f264250a = new C65787f();
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f264250a;
    }

    /* renamed from: f */
    public static String m206518f(long j14) {
        return f264251b.get(Long.valueOf(j14));
    }

    /* renamed from: g */
    public static boolean m206519g(long j14) {
        return f264251b.containsKey(Long.valueOf(j14));
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: a */
    public String mo206511a() {
        return "com.google.firebase.perf.LogSourceName";
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: c */
    public String mo206513c() {
        return "fpr_log_source";
    }

    /* renamed from: d */
    public String m206520d() {
        return C60762a.f241733c;
    }
}
