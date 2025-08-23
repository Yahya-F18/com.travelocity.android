package to3;

import go3.InterfaceC30523b;
import mk3.InterfaceC52417j;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* compiled from: FirebasePerformanceModule_ProvidesTransportFactoryProviderFactory.java */
/* renamed from: to3.h */
/* loaded from: classes10.dex */
public final class C73834h implements InterfaceC86007c<InterfaceC30523b<InterfaceC52417j>> {

    /* renamed from: a */
    public final C73827a f298301a;

    public C73834h(C73827a c73827a) {
        this.f298301a = c73827a;
    }

    /* renamed from: a */
    public static C73834h m232907a(C73827a c73827a) {
        return new C73834h(c73827a);
    }

    /* renamed from: c */
    public static InterfaceC30523b<InterfaceC52417j> m232908c(C73827a c73827a) {
        return (InterfaceC30523b) C86010f.m270122e(c73827a.m232888g());
    }

    @Override // xt3.InterfaceC83974a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC30523b<InterfaceC52417j> get() {
        return m232908c(this.f298301a);
    }
}
