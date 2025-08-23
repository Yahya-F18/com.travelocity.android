package ro3;

/* compiled from: ConfigurationConstants.java */
/* renamed from: ro3.p */
/* loaded from: classes10.dex */
public final class C65797p extends AbstractC65803v<Long> {

    /* renamed from: a */
    public static C65797p f264261a;

    /* renamed from: e */
    public static synchronized C65797p m206541e() {
        try {
            if (f264261a == null) {
                f264261a = new C65797p();
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f264261a;
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: a */
    public String mo206511a() {
        return "com.google.firebase.perf.SessionsMemoryCaptureFrequencyBackgroundMs";
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: b */
    public String mo206508b() {
        return "sessions_memory_capture_frequency_bg_ms";
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: c */
    public String mo206513c() {
        return "fpr_session_gauge_memory_capture_frequency_bg_ms";
    }

    /* renamed from: d */
    public Long m206542d() {
        return 0L;
    }
}
