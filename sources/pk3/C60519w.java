package pk3;

import rk3.InterfaceC65660b;
import vk3.InterfaceC78009e;
import wk3.C80014r;
import wk3.C80018v;
import xt3.InterfaceC83974a;
import zk3.InterfaceC87970a;

/* compiled from: TransportRuntime_Factory.java */
/* renamed from: pk3.w */
/* loaded from: classes10.dex */
public final class C60519w implements InterfaceC65660b<C60517u> {

    /* renamed from: a */
    public final InterfaceC83974a<InterfaceC87970a> f240630a;

    /* renamed from: b */
    public final InterfaceC83974a<InterfaceC87970a> f240631b;

    /* renamed from: c */
    public final InterfaceC83974a<InterfaceC78009e> f240632c;

    /* renamed from: d */
    public final InterfaceC83974a<C80014r> f240633d;

    /* renamed from: e */
    public final InterfaceC83974a<C80018v> f240634e;

    public C60519w(InterfaceC83974a<InterfaceC87970a> interfaceC83974a, InterfaceC83974a<InterfaceC87970a> interfaceC83974a2, InterfaceC83974a<InterfaceC78009e> interfaceC83974a3, InterfaceC83974a<C80014r> interfaceC83974a4, InterfaceC83974a<C80018v> interfaceC83974a5) {
        this.f240630a = interfaceC83974a;
        this.f240631b = interfaceC83974a2;
        this.f240632c = interfaceC83974a3;
        this.f240633d = interfaceC83974a4;
        this.f240634e = interfaceC83974a5;
    }

    /* renamed from: a */
    public static C60519w m189067a(InterfaceC83974a<InterfaceC87970a> interfaceC83974a, InterfaceC83974a<InterfaceC87970a> interfaceC83974a2, InterfaceC83974a<InterfaceC78009e> interfaceC83974a3, InterfaceC83974a<C80014r> interfaceC83974a4, InterfaceC83974a<C80018v> interfaceC83974a5) {
        return new C60519w(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    /* renamed from: c */
    public static C60517u m189068c(InterfaceC87970a interfaceC87970a, InterfaceC87970a interfaceC87970a2, InterfaceC78009e interfaceC78009e, C80014r c80014r, C80018v c80018v) {
        return new C60517u(interfaceC87970a, interfaceC87970a2, interfaceC78009e, c80014r, c80018v);
    }

    @Override // xt3.InterfaceC83974a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C60517u get() {
        return m189068c(this.f240630a.get(), this.f240631b.get(), this.f240632c.get(), this.f240633d.get(), this.f240634e.get());
    }
}
