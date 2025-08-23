package ro3;

/* compiled from: ConfigurationConstants.java */
/* renamed from: ro3.c */
/* loaded from: classes10.dex */
public final class C65784c extends AbstractC65803v<Boolean> {

    /* renamed from: a */
    public static C65784c f264247a;

    /* renamed from: d */
    public static synchronized C65784c m206510d() {
        try {
            if (f264247a == null) {
                f264247a = new C65784c();
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f264247a;
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: a */
    public String mo206511a() {
        return "isEnabled";
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: b */
    public String mo206508b() {
        return "firebase_performance_collection_enabled";
    }
}
