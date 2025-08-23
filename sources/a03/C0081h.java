package a03;

import uz2.InterfaceC76873n;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* compiled from: SharedUIMutationViewModelFactoryImpl_Factory.java */
/* renamed from: a03.h */
/* loaded from: classes2.dex */
public final class C0081h implements InterfaceC86007c<C0080g> {

    /* renamed from: a */
    public final InterfaceC83974a<InterfaceC76873n> f347a;

    public C0081h(InterfaceC83974a<InterfaceC76873n> interfaceC83974a) {
        this.f347a = interfaceC83974a;
    }

    /* renamed from: a */
    public static C0081h m224a(InterfaceC83974a<InterfaceC76873n> interfaceC83974a) {
        return new C0081h(interfaceC83974a);
    }

    /* renamed from: c */
    public static C0080g m225c(InterfaceC76873n interfaceC76873n) {
        return new C0080g(interfaceC76873n);
    }

    @Override // xt3.InterfaceC83974a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C0080g get() {
        return m225c(this.f347a.get());
    }
}
