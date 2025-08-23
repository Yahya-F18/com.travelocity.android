package ro3;

/* compiled from: ConfigurationConstants.java */
/* renamed from: ro3.i */
/* loaded from: classes10.dex */
public final class C65790i extends AbstractC65803v<Double> {

    /* renamed from: a */
    public static C65790i f264254a;

    /* renamed from: f */
    public static synchronized C65790i m206525f() {
        try {
            if (f264254a == null) {
                f264254a = new C65790i();
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f264254a;
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: a */
    public String mo206511a() {
        return "com.google.firebase.perf.NetworkRequestSamplingRate";
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: c */
    public String mo206513c() {
        return "fpr_vc_network_request_sampling_rate";
    }

    /* renamed from: d */
    public Double m206526d() {
        return Double.valueOf(1.0d);
    }

    /* renamed from: e */
    public Double m206527e() {
        return Double.valueOf(m206526d().doubleValue() / 1000.0d);
    }
}
