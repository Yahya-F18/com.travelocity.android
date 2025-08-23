package ro3;

/* compiled from: ConfigurationConstants.java */
/* renamed from: ro3.u */
/* loaded from: classes10.dex */
public final class C65802u extends AbstractC65803v<Double> {

    /* renamed from: a */
    public static C65802u f264266a;

    /* renamed from: f */
    public static synchronized C65802u m206553f() {
        try {
            if (f264266a == null) {
                f264266a = new C65802u();
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f264266a;
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: a */
    public String mo206511a() {
        return "com.google.firebase.perf.TraceSamplingRate";
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: c */
    public String mo206513c() {
        return "fpr_vc_trace_sampling_rate";
    }

    /* renamed from: d */
    public Double m206554d() {
        return Double.valueOf(1.0d);
    }

    /* renamed from: e */
    public Double m206555e() {
        return Double.valueOf(m206554d().doubleValue() / 1000.0d);
    }
}
