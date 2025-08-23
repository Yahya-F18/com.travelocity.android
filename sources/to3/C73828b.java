package to3;

import ro3.C65782a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* compiled from: FirebasePerformanceModule_ProvidesConfigResolverFactory.java */
/* renamed from: to3.b */
/* loaded from: classes10.dex */
public final class C73828b implements InterfaceC86007c<C65782a> {

    /* renamed from: a */
    public final C73827a f298295a;

    public C73828b(C73827a c73827a) {
        this.f298295a = c73827a;
    }

    /* renamed from: a */
    public static C73828b m232889a(C73827a c73827a) {
        return new C73828b(c73827a);
    }

    /* renamed from: c */
    public static C65782a m232890c(C73827a c73827a) {
        return (C65782a) C86010f.m270122e(c73827a.m232882a());
    }

    @Override // xt3.InterfaceC83974a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C65782a get() {
        return m232890c(this.f298295a);
    }
}
