package uz2;

import tz2.AbstractC74583o;
import tz2.InterfaceC74589u;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* compiled from: SharedUIRepoImpl_Factory.java */
/* renamed from: uz2.p */
/* loaded from: classes2.dex */
public final class C76875p implements InterfaceC86007c<C76874o> {

    /* renamed from: a */
    public final InterfaceC83974a<InterfaceC76870k> f312010a;

    /* renamed from: b */
    public final InterfaceC83974a<InterfaceC74589u> f312011b;

    /* renamed from: c */
    public final InterfaceC83974a<AbstractC74583o> f312012c;

    public C76875p(InterfaceC83974a<InterfaceC76870k> interfaceC83974a, InterfaceC83974a<InterfaceC74589u> interfaceC83974a2, InterfaceC83974a<AbstractC74583o> interfaceC83974a3) {
        this.f312010a = interfaceC83974a;
        this.f312011b = interfaceC83974a2;
        this.f312012c = interfaceC83974a3;
    }

    /* renamed from: a */
    public static C76875p m240802a(InterfaceC83974a<InterfaceC76870k> interfaceC83974a, InterfaceC83974a<InterfaceC74589u> interfaceC83974a2, InterfaceC83974a<AbstractC74583o> interfaceC83974a3) {
        return new C76875p(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    /* renamed from: c */
    public static C76874o m240803c(InterfaceC76870k interfaceC76870k, InterfaceC74589u interfaceC74589u, AbstractC74583o abstractC74583o) {
        return new C76874o(interfaceC76870k, interfaceC74589u, abstractC74583o);
    }

    @Override // xt3.InterfaceC83974a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C76874o get() {
        return m240803c(this.f312010a.get(), this.f312011b.get(), this.f312012c.get());
    }
}
