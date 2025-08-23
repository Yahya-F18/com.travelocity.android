package d03;

import h03.InterfaceC31154a;
import v03.InterfaceC77012r;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* compiled from: UniversalLoginModule_ProvidesSharedPreferencesProviderFactory.java */
/* renamed from: d03.k */
/* loaded from: classes15.dex */
public final class C21051k implements InterfaceC86007c<InterfaceC31154a> {

    /* renamed from: a */
    public final C21044d f72733a;

    /* renamed from: b */
    public final InterfaceC83974a<InterfaceC77012r> f72734b;

    public C21051k(C21044d c21044d, InterfaceC83974a<InterfaceC77012r> interfaceC83974a) {
        this.f72733a = c21044d;
        this.f72734b = interfaceC83974a;
    }

    /* renamed from: a */
    public static C21051k m61845a(C21044d c21044d, InterfaceC83974a<InterfaceC77012r> interfaceC83974a) {
        return new C21051k(c21044d, interfaceC83974a);
    }

    /* renamed from: c */
    public static InterfaceC31154a m61846c(C21044d c21044d, InterfaceC77012r interfaceC77012r) {
        return (InterfaceC31154a) C86010f.m270122e(c21044d.m61827g(interfaceC77012r));
    }

    @Override // xt3.InterfaceC83974a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC31154a get() {
        return m61846c(this.f72733a, this.f72734b.get());
    }
}
