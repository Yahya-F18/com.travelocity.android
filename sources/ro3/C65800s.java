package ro3;

/* compiled from: ConfigurationConstants.java */
/* renamed from: ro3.s */
/* loaded from: classes10.dex */
public final class C65800s extends AbstractC65803v<Long> {

    /* renamed from: a */
    public static C65800s f264264a;

    /* renamed from: e */
    public static synchronized C65800s m206549e() {
        try {
            if (f264264a == null) {
                f264264a = new C65800s();
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f264264a;
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: a */
    public String mo206511a() {
        return "com.google.firebase.perf.TraceEventCountBackground";
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: c */
    public String mo206513c() {
        return "fpr_rl_trace_event_count_bg";
    }

    /* renamed from: d */
    public Long m206550d() {
        return 30L;
    }
}
