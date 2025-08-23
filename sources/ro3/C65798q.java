package ro3;

/* compiled from: ConfigurationConstants.java */
/* renamed from: ro3.q */
/* loaded from: classes10.dex */
public final class C65798q extends AbstractC65803v<Long> {

    /* renamed from: a */
    public static C65798q f264262a;

    /* renamed from: f */
    public static synchronized C65798q m206543f() {
        try {
            if (f264262a == null) {
                f264262a = new C65798q();
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f264262a;
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: a */
    public String mo206511a() {
        return "com.google.firebase.perf.SessionsMemoryCaptureFrequencyForegroundMs";
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: b */
    public String mo206508b() {
        return "sessions_memory_capture_frequency_fg_ms";
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: c */
    public String mo206513c() {
        return "fpr_session_gauge_memory_capture_frequency_fg_ms";
    }

    /* renamed from: d */
    public Long m206544d() {
        return 100L;
    }

    /* renamed from: e */
    public Long m206545e() {
        return Long.valueOf(m206544d().longValue() * 3);
    }
}
