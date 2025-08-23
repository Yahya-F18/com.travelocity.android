package vk3;

import rk3.C65662d;
import rk3.InterfaceC65660b;
import wk3.AbstractC80002f;
import xt3.InterfaceC83974a;
import zk3.InterfaceC87970a;

/* compiled from: SchedulingConfigModule_ConfigFactory.java */
/* renamed from: vk3.g */
/* loaded from: classes10.dex */
public final class C78011g implements InterfaceC65660b<AbstractC80002f> {

    /* renamed from: a */
    public final InterfaceC83974a<InterfaceC87970a> f319430a;

    public C78011g(InterfaceC83974a<InterfaceC87970a> interfaceC83974a) {
        this.f319430a = interfaceC83974a;
    }

    /* renamed from: a */
    public static AbstractC80002f m245162a(InterfaceC87970a interfaceC87970a) {
        return (AbstractC80002f) C65662d.m205330d(AbstractC78010f.m245161a(interfaceC87970a));
    }

    /* renamed from: b */
    public static C78011g m245163b(InterfaceC83974a<InterfaceC87970a> interfaceC83974a) {
        return new C78011g(interfaceC83974a);
    }

    @Override // xt3.InterfaceC83974a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public AbstractC80002f get() {
        return m245162a(this.f319430a.get());
    }
}
