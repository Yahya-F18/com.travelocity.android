package wk3;

import java.util.concurrent.Executor;
import rk3.InterfaceC65660b;
import xk3.InterfaceC83159d;
import xt3.InterfaceC83974a;
import yk3.InterfaceC85694a;

/* compiled from: WorkInitializer_Factory.java */
/* renamed from: wk3.w */
/* loaded from: classes10.dex */
public final class C80019w implements InterfaceC65660b<C80018v> {

    /* renamed from: a */
    public final InterfaceC83974a<Executor> f330177a;

    /* renamed from: b */
    public final InterfaceC83974a<InterfaceC83159d> f330178b;

    /* renamed from: c */
    public final InterfaceC83974a<InterfaceC80020x> f330179c;

    /* renamed from: d */
    public final InterfaceC83974a<InterfaceC85694a> f330180d;

    public C80019w(InterfaceC83974a<Executor> interfaceC83974a, InterfaceC83974a<InterfaceC83159d> interfaceC83974a2, InterfaceC83974a<InterfaceC80020x> interfaceC83974a3, InterfaceC83974a<InterfaceC85694a> interfaceC83974a4) {
        this.f330177a = interfaceC83974a;
        this.f330178b = interfaceC83974a2;
        this.f330179c = interfaceC83974a3;
        this.f330180d = interfaceC83974a4;
    }

    /* renamed from: a */
    public static C80019w m252385a(InterfaceC83974a<Executor> interfaceC83974a, InterfaceC83974a<InterfaceC83159d> interfaceC83974a2, InterfaceC83974a<InterfaceC80020x> interfaceC83974a3, InterfaceC83974a<InterfaceC85694a> interfaceC83974a4) {
        return new C80019w(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    /* renamed from: c */
    public static C80018v m252386c(Executor executor, InterfaceC83159d interfaceC83159d, InterfaceC80020x interfaceC80020x, InterfaceC85694a interfaceC85694a) {
        return new C80018v(executor, interfaceC83159d, interfaceC80020x, interfaceC85694a);
    }

    @Override // xt3.InterfaceC83974a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C80018v get() {
        return m252386c(this.f330177a.get(), this.f330178b.get(), this.f330179c.get(), this.f330180d.get());
    }
}
