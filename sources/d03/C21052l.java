package d03;

import a13.InterfaceC0113a;
import b13.InterfaceC5857a;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* compiled from: UniversalLoginModule_ProvidesSocialModuleFactory.java */
/* renamed from: d03.l */
/* loaded from: classes15.dex */
public final class C21052l implements InterfaceC86007c<InterfaceC0113a> {

    /* renamed from: a */
    public final C21044d f72735a;

    /* renamed from: b */
    public final InterfaceC83974a<InterfaceC5857a.a> f72736b;

    public C21052l(C21044d c21044d, InterfaceC83974a<InterfaceC5857a.a> interfaceC83974a) {
        this.f72735a = c21044d;
        this.f72736b = interfaceC83974a;
    }

    /* renamed from: a */
    public static C21052l m61848a(C21044d c21044d, InterfaceC83974a<InterfaceC5857a.a> interfaceC83974a) {
        return new C21052l(c21044d, interfaceC83974a);
    }

    /* renamed from: c */
    public static InterfaceC0113a m61849c(C21044d c21044d, InterfaceC5857a.a aVar) {
        return (InterfaceC0113a) C86010f.m270122e(c21044d.m61828h(aVar));
    }

    @Override // xt3.InterfaceC83974a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC0113a get() {
        return m61849c(this.f72735a, this.f72736b.get());
    }
}
