package ro3;

/* compiled from: ConfigurationConstants.java */
/* renamed from: ro3.r */
/* loaded from: classes10.dex */
public final class C65799r extends AbstractC65803v<Double> {

    /* renamed from: a */
    public static C65799r f264263a;

    /* renamed from: f */
    public static synchronized C65799r m206546f() {
        try {
            if (f264263a == null) {
                f264263a = new C65799r();
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f264263a;
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: a */
    public String mo206511a() {
        return "com.google.firebase.perf.SessionSamplingRate";
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: b */
    public String mo206508b() {
        return "sessions_sampling_percentage";
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: c */
    public String mo206513c() {
        return "fpr_vc_session_sampling_rate";
    }

    /* renamed from: d */
    public Double m206547d() {
        return Double.valueOf(0.01d);
    }

    /* renamed from: e */
    public Double m206548e() {
        return Double.valueOf(m206547d().doubleValue() / 1000.0d);
    }
}
