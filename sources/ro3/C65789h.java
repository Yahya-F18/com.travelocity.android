package ro3;

/* compiled from: ConfigurationConstants.java */
/* renamed from: ro3.h */
/* loaded from: classes10.dex */
public final class C65789h extends AbstractC65803v<Long> {

    /* renamed from: a */
    public static C65789h f264253a;

    /* renamed from: e */
    public static synchronized C65789h m206523e() {
        try {
            if (f264253a == null) {
                f264253a = new C65789h();
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f264253a;
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: a */
    public String mo206511a() {
        return "com.google.firebase.perf.NetworkEventCountForeground";
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: c */
    public String mo206513c() {
        return "fpr_rl_network_event_count_fg";
    }

    /* renamed from: d */
    public Long m206524d() {
        return 700L;
    }
}
