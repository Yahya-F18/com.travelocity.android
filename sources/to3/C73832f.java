package to3;

import com.google.firebase.perf.config.RemoteConfigManager;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* compiled from: FirebasePerformanceModule_ProvidesRemoteConfigManagerFactory.java */
/* renamed from: to3.f */
/* loaded from: classes10.dex */
public final class C73832f implements InterfaceC86007c<RemoteConfigManager> {

    /* renamed from: a */
    public final C73827a f298299a;

    public C73832f(C73827a c73827a) {
        this.f298299a = c73827a;
    }

    /* renamed from: a */
    public static C73832f m232901a(C73827a c73827a) {
        return new C73832f(c73827a);
    }

    /* renamed from: c */
    public static RemoteConfigManager m232902c(C73827a c73827a) {
        return (RemoteConfigManager) C86010f.m270122e(c73827a.m232886e());
    }

    @Override // xt3.InterfaceC83974a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public RemoteConfigManager get() {
        return m232902c(this.f298299a);
    }
}
