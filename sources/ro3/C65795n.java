package ro3;

/* compiled from: ConfigurationConstants.java */
/* renamed from: ro3.n */
/* loaded from: classes10.dex */
public final class C65795n extends AbstractC65803v<Long> {

    /* renamed from: a */
    public static C65795n f264259a;

    /* renamed from: f */
    public static synchronized C65795n m206536f() {
        try {
            if (f264259a == null) {
                f264259a = new C65795n();
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f264259a;
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: a */
    public String mo206511a() {
        return "com.google.firebase.perf.SessionsCpuCaptureFrequencyForegroundMs";
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: b */
    public String mo206508b() {
        return "sessions_cpu_capture_frequency_fg_ms";
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: c */
    public String mo206513c() {
        return "fpr_session_gauge_cpu_capture_frequency_fg_ms";
    }

    /* renamed from: d */
    public Long m206537d() {
        return 100L;
    }

    /* renamed from: e */
    public Long m206538e() {
        return Long.valueOf(m206537d().longValue() * 3);
    }
}
