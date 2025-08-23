package ro3;

/* compiled from: ConfigurationConstants.java */
/* renamed from: ro3.o */
/* loaded from: classes10.dex */
public final class C65796o extends AbstractC65803v<Long> {

    /* renamed from: a */
    public static C65796o f264260a;

    /* renamed from: e */
    public static synchronized C65796o m206539e() {
        try {
            if (f264260a == null) {
                f264260a = new C65796o();
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f264260a;
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: a */
    public String mo206511a() {
        return "com.google.firebase.perf.SessionsMaxDurationMinutes";
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: b */
    public String mo206508b() {
        return "sessions_max_length_minutes";
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: c */
    public String mo206513c() {
        return "fpr_session_max_duration_min";
    }

    /* renamed from: d */
    public Long m206540d() {
        return 240L;
    }
}
