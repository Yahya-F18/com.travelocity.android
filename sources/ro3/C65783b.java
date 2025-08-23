package ro3;

/* compiled from: ConfigurationConstants.java */
/* renamed from: ro3.b */
/* loaded from: classes10.dex */
public final class C65783b extends AbstractC65803v<Boolean> {

    /* renamed from: a */
    public static C65783b f264246a;

    /* renamed from: e */
    public static synchronized C65783b m206507e() {
        try {
            if (f264246a == null) {
                f264246a = new C65783b();
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f264246a;
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: b */
    public String mo206508b() {
        return "firebase_performance_collection_deactivated";
    }

    /* renamed from: d */
    public Boolean m206509d() {
        return Boolean.FALSE;
    }
}
