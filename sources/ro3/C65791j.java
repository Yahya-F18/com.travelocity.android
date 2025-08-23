package ro3;

/* compiled from: ConfigurationConstants.java */
/* renamed from: ro3.j */
/* loaded from: classes10.dex */
public final class C65791j extends AbstractC65803v<Long> {

    /* renamed from: a */
    public static C65791j f264255a;

    /* renamed from: e */
    public static synchronized C65791j m206528e() {
        try {
            if (f264255a == null) {
                f264255a = new C65791j();
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f264255a;
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: a */
    public String mo206511a() {
        return "com.google.firebase.perf.TimeLimitSec";
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: c */
    public String mo206513c() {
        return "fpr_rl_time_limit_sec";
    }

    /* renamed from: d */
    public Long m206529d() {
        return 600L;
    }
}
