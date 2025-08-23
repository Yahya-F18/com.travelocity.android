package to3;

import ep3.C25413o;
import go3.InterfaceC30523b;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* compiled from: FirebasePerformanceModule_ProvidesRemoteConfigComponentFactory.java */
/* renamed from: to3.e */
/* loaded from: classes10.dex */
public final class C73831e implements InterfaceC86007c<InterfaceC30523b<C25413o>> {

    /* renamed from: a */
    public final C73827a f298298a;

    public C73831e(C73827a c73827a) {
        this.f298298a = c73827a;
    }

    /* renamed from: a */
    public static C73831e m232898a(C73827a c73827a) {
        return new C73831e(c73827a);
    }

    /* renamed from: c */
    public static InterfaceC30523b<C25413o> m232899c(C73827a c73827a) {
        return (InterfaceC30523b) C86010f.m270122e(c73827a.m232885d());
    }

    @Override // xt3.InterfaceC83974a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC30523b<C25413o> get() {
        return m232899c(this.f298298a);
    }
}
