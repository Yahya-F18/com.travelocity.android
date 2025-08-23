package d03;

import j03.InterfaceC35906e;
import m03.InterfaceC45832a;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* compiled from: UniversalLoginModule_ProvidesNetworkingModuleFactory.java */
/* renamed from: d03.h */
/* loaded from: classes15.dex */
public final class C21048h implements InterfaceC86007c<InterfaceC35906e> {

    /* renamed from: a */
    public final C21044d f72728a;

    /* renamed from: b */
    public final InterfaceC83974a<InterfaceC45832a.a> f72729b;

    public C21048h(C21044d c21044d, InterfaceC83974a<InterfaceC45832a.a> interfaceC83974a) {
        this.f72728a = c21044d;
        this.f72729b = interfaceC83974a;
    }

    /* renamed from: a */
    public static C21048h m61838a(C21044d c21044d, InterfaceC83974a<InterfaceC45832a.a> interfaceC83974a) {
        return new C21048h(c21044d, interfaceC83974a);
    }

    /* renamed from: c */
    public static InterfaceC35906e m61839c(C21044d c21044d, InterfaceC45832a.a aVar) {
        return (InterfaceC35906e) C86010f.m270122e(c21044d.m61824d(aVar));
    }

    @Override // xt3.InterfaceC83974a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC35906e get() {
        return m61839c(this.f72728a, this.f72729b.get());
    }
}
