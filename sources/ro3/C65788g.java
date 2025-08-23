package ro3;

/* compiled from: ConfigurationConstants.java */
/* renamed from: ro3.g */
/* loaded from: classes10.dex */
public final class C65788g extends AbstractC65803v<Long> {

    /* renamed from: a */
    public static C65788g f264252a;

    /* renamed from: e */
    public static synchronized C65788g m206521e() {
        try {
            if (f264252a == null) {
                f264252a = new C65788g();
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f264252a;
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: a */
    public String mo206511a() {
        return "com.google.firebase.perf.NetworkEventCountBackground";
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: c */
    public String mo206513c() {
        return "fpr_rl_network_event_count_bg";
    }

    /* renamed from: d */
    public Long m206522d() {
        return 70L;
    }
}
