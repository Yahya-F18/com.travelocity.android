package ro3;

/* compiled from: ConfigurationConstants.java */
/* renamed from: ro3.m */
/* loaded from: classes10.dex */
public final class C65794m extends AbstractC65803v<Long> {

    /* renamed from: a */
    public static C65794m f264258a;

    /* renamed from: e */
    public static synchronized C65794m m206534e() {
        try {
            if (f264258a == null) {
                f264258a = new C65794m();
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f264258a;
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: a */
    public String mo206511a() {
        return "com.google.firebase.perf.SessionsCpuCaptureFrequencyBackgroundMs";
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: b */
    public String mo206508b() {
        return "sessions_cpu_capture_frequency_bg_ms";
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: c */
    public String mo206513c() {
        return "fpr_session_gauge_cpu_capture_frequency_bg_ms";
    }

    /* renamed from: d */
    public Long m206535d() {
        return 0L;
    }
}
