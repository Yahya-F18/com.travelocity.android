package a03;

import uz2.InterfaceC76873n;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* compiled from: SharedUIViewModelFactoryImpl_Factory.java */
/* renamed from: a03.q */
/* loaded from: classes2.dex */
public final class C0090q implements InterfaceC86007c<C0089p> {

    /* renamed from: a */
    public final InterfaceC83974a<InterfaceC76873n> f378a;

    public C0090q(InterfaceC83974a<InterfaceC76873n> interfaceC83974a) {
        this.f378a = interfaceC83974a;
    }

    /* renamed from: a */
    public static C0090q m246a(InterfaceC83974a<InterfaceC76873n> interfaceC83974a) {
        return new C0090q(interfaceC83974a);
    }

    /* renamed from: c */
    public static C0089p m247c(InterfaceC76873n interfaceC76873n) {
        return new C0089p(interfaceC76873n);
    }

    @Override // xt3.InterfaceC83974a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C0089p get() {
        return m247c(this.f378a.get());
    }
}
