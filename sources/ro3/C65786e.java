package ro3;

import com.expedia.p125lx.common.MapConstants;

/* compiled from: ConfigurationConstants.java */
/* renamed from: ro3.e */
/* loaded from: classes10.dex */
public final class C65786e extends AbstractC65803v<Double> {

    /* renamed from: a */
    public static C65786e f264249a;

    /* renamed from: e */
    public static synchronized C65786e m206515e() {
        try {
            if (f264249a == null) {
                f264249a = new C65786e();
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f264249a;
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: a */
    public String mo206511a() {
        return "com.google.firebase.perf.FragmentSamplingRate";
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: b */
    public String mo206508b() {
        return "fragment_sampling_percentage";
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: c */
    public String mo206513c() {
        return "fpr_vc_fragment_sampling_rate";
    }

    /* renamed from: d */
    public Double m206516d() {
        return Double.valueOf(MapConstants.DEFAULT_COORDINATE);
    }
}
