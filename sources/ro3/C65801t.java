package ro3;

/* compiled from: ConfigurationConstants.java */
/* renamed from: ro3.t */
/* loaded from: classes10.dex */
public final class C65801t extends AbstractC65803v<Long> {

    /* renamed from: a */
    public static C65801t f264265a;

    /* renamed from: e */
    public static synchronized C65801t m206551e() {
        try {
            if (f264265a == null) {
                f264265a = new C65801t();
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f264265a;
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: a */
    public String mo206511a() {
        return "com.google.firebase.perf.TraceEventCountForeground";
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: c */
    public String mo206513c() {
        return "fpr_rl_trace_event_count_fg";
    }

    /* renamed from: d */
    public Long m206552d() {
        return 300L;
    }
}
