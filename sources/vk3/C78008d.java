package vk3;

import java.util.concurrent.Executor;
import qk3.InterfaceC62593e;
import rk3.InterfaceC65660b;
import wk3.InterfaceC80020x;
import xk3.InterfaceC83159d;
import xt3.InterfaceC83974a;
import yk3.InterfaceC85694a;

/* compiled from: DefaultScheduler_Factory.java */
/* renamed from: vk3.d */
/* loaded from: classes10.dex */
public final class C78008d implements InterfaceC65660b<C78007c> {

    /* renamed from: a */
    public final InterfaceC83974a<Executor> f319425a;

    /* renamed from: b */
    public final InterfaceC83974a<InterfaceC62593e> f319426b;

    /* renamed from: c */
    public final InterfaceC83974a<InterfaceC80020x> f319427c;

    /* renamed from: d */
    public final InterfaceC83974a<InterfaceC83159d> f319428d;

    /* renamed from: e */
    public final InterfaceC83974a<InterfaceC85694a> f319429e;

    public C78008d(InterfaceC83974a<Executor> interfaceC83974a, InterfaceC83974a<InterfaceC62593e> interfaceC83974a2, InterfaceC83974a<InterfaceC80020x> interfaceC83974a3, InterfaceC83974a<InterfaceC83159d> interfaceC83974a4, InterfaceC83974a<InterfaceC85694a> interfaceC83974a5) {
        this.f319425a = interfaceC83974a;
        this.f319426b = interfaceC83974a2;
        this.f319427c = interfaceC83974a3;
        this.f319428d = interfaceC83974a4;
        this.f319429e = interfaceC83974a5;
    }

    /* renamed from: a */
    public static C78008d m245158a(InterfaceC83974a<Executor> interfaceC83974a, InterfaceC83974a<InterfaceC62593e> interfaceC83974a2, InterfaceC83974a<InterfaceC80020x> interfaceC83974a3, InterfaceC83974a<InterfaceC83159d> interfaceC83974a4, InterfaceC83974a<InterfaceC85694a> interfaceC83974a5) {
        return new C78008d(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    /* renamed from: c */
    public static C78007c m245159c(Executor executor, InterfaceC62593e interfaceC62593e, InterfaceC80020x interfaceC80020x, InterfaceC83159d interfaceC83159d, InterfaceC85694a interfaceC85694a) {
        return new C78007c(executor, interfaceC62593e, interfaceC80020x, interfaceC83159d, interfaceC85694a);
    }

    @Override // xt3.InterfaceC83974a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C78007c get() {
        return m245159c(this.f319425a.get(), this.f319426b.get(), this.f319427c.get(), this.f319428d.get(), this.f319429e.get());
    }
}
