package ro3;

/* compiled from: ConfigurationConstants.java */
/* renamed from: ro3.l */
/* loaded from: classes10.dex */
public final class C65793l extends AbstractC65803v<Boolean> {

    /* renamed from: a */
    public static C65793l f264257a;

    /* renamed from: e */
    public static synchronized C65793l m206532e() {
        try {
            if (f264257a == null) {
                f264257a = new C65793l();
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f264257a;
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: a */
    public String mo206511a() {
        return "com.google.firebase.perf.SdkEnabled";
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: c */
    public String mo206513c() {
        return "fpr_enabled";
    }

    /* renamed from: d */
    public Boolean m206533d() {
        return Boolean.TRUE;
    }
}
