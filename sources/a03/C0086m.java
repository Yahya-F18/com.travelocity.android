package a03;

import uz2.InterfaceC76873n;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* compiled from: SharedUIMutationsViewModelFactoryImpl_Factory.java */
/* renamed from: a03.m */
/* loaded from: classes2.dex */
public final class C0086m implements InterfaceC86007c<C0085l> {

    /* renamed from: a */
    public final InterfaceC83974a<InterfaceC76873n> f376a;

    public C0086m(InterfaceC83974a<InterfaceC76873n> interfaceC83974a) {
        this.f376a = interfaceC83974a;
    }

    /* renamed from: a */
    public static C0086m m238a(InterfaceC83974a<InterfaceC76873n> interfaceC83974a) {
        return new C0086m(interfaceC83974a);
    }

    /* renamed from: c */
    public static C0085l m239c(InterfaceC76873n interfaceC76873n) {
        return new C0085l(interfaceC76873n);
    }

    @Override // xt3.InterfaceC83974a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C0085l get() {
        return m239c(this.f376a.get());
    }
}
