package ro3;

/* compiled from: ConfigurationConstants.java */
/* renamed from: ro3.k */
/* loaded from: classes10.dex */
public final class C65792k extends AbstractC65803v<String> {

    /* renamed from: a */
    public static C65792k f264256a;

    /* renamed from: e */
    public static synchronized C65792k m206530e() {
        try {
            if (f264256a == null) {
                f264256a = new C65792k();
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f264256a;
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: a */
    public String mo206511a() {
        return "com.google.firebase.perf.SdkDisabledVersions";
    }

    @Override // ro3.AbstractC65803v
    /* renamed from: c */
    public String mo206513c() {
        return "fpr_disabled_android_versions";
    }

    /* renamed from: d */
    public String m206531d() {
        return "";
    }
}
