package ro3;

/* compiled from: ConfigurationConstants.java */
/* renamed from: ro3.d */
/* loaded from: classes10.dex */
public final class C65785d extends AbstractC65803v<Boolean> {

    /* renamed from: a */
    public static C65785d f264248a;

    /* renamed from: e */
    public static synchronized C65785d m206512e() {
        try {
            if (f264248a == null) {
                f264248a = new C65785d();
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f264248a;
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: a */
    public String mo206511a() {
        return "com.google.firebase.perf.ExperimentTTID";
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: b */
    public String mo206508b() {
        return "experiment_app_start_ttid";
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: c */
    public String mo206513c() {
        return "fpr_experiment_app_start_ttid";
    }

    /* renamed from: d */
    public Boolean m206514d() {
        return Boolean.FALSE;
    }
}
