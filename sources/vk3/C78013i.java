package vk3;

import android.content.Context;
import rk3.C65662d;
import rk3.InterfaceC65660b;
import wk3.AbstractC80002f;
import wk3.InterfaceC80020x;
import xk3.InterfaceC83159d;
import xt3.InterfaceC83974a;
import zk3.InterfaceC87970a;

/* compiled from: SchedulingModule_WorkSchedulerFactory.java */
/* renamed from: vk3.i */
/* loaded from: classes10.dex */
public final class C78013i implements InterfaceC65660b<InterfaceC80020x> {

    /* renamed from: a */
    public final InterfaceC83974a<Context> f319431a;

    /* renamed from: b */
    public final InterfaceC83974a<InterfaceC83159d> f319432b;

    /* renamed from: c */
    public final InterfaceC83974a<AbstractC80002f> f319433c;

    /* renamed from: d */
    public final InterfaceC83974a<InterfaceC87970a> f319434d;

    public C78013i(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<InterfaceC83159d> interfaceC83974a2, InterfaceC83974a<AbstractC80002f> interfaceC83974a3, InterfaceC83974a<InterfaceC87970a> interfaceC83974a4) {
        this.f319431a = interfaceC83974a;
        this.f319432b = interfaceC83974a2;
        this.f319433c = interfaceC83974a3;
        this.f319434d = interfaceC83974a4;
    }

    /* renamed from: a */
    public static C78013i m245166a(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<InterfaceC83159d> interfaceC83974a2, InterfaceC83974a<AbstractC80002f> interfaceC83974a3, InterfaceC83974a<InterfaceC87970a> interfaceC83974a4) {
        return new C78013i(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    /* renamed from: c */
    public static InterfaceC80020x m245167c(Context context, InterfaceC83159d interfaceC83159d, AbstractC80002f abstractC80002f, InterfaceC87970a interfaceC87970a) {
        return (InterfaceC80020x) C65662d.m205330d(AbstractC78012h.m245165a(context, interfaceC83159d, abstractC80002f, interfaceC87970a));
    }

    @Override // xt3.InterfaceC83974a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC80020x get() {
        return m245167c(this.f319431a.get(), this.f319432b.get(), this.f319433c.get(), this.f319434d.get());
    }
}
