package d03;

import k13.InterfaceC38615a;
import x13.InterfaceC81456a;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* compiled from: UniversalLoginModule_ProvidesUIModuleFactory.java */
/* renamed from: d03.n */
/* loaded from: classes15.dex */
public final class C21054n implements InterfaceC86007c<InterfaceC38615a> {

    /* renamed from: a */
    public final C21044d f72739a;

    /* renamed from: b */
    public final InterfaceC83974a<InterfaceC81456a.a> f72740b;

    public C21054n(C21044d c21044d, InterfaceC83974a<InterfaceC81456a.a> interfaceC83974a) {
        this.f72739a = c21044d;
        this.f72740b = interfaceC83974a;
    }

    /* renamed from: a */
    public static C21054n m61854a(C21044d c21044d, InterfaceC83974a<InterfaceC81456a.a> interfaceC83974a) {
        return new C21054n(c21044d, interfaceC83974a);
    }

    /* renamed from: c */
    public static InterfaceC38615a m61855c(C21044d c21044d, InterfaceC81456a.a aVar) {
        return (InterfaceC38615a) C86010f.m270122e(c21044d.m61830j(aVar));
    }

    @Override // xt3.InterfaceC83974a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC38615a get() {
        return m61855c(this.f72739a, this.f72740b.get());
    }
}
