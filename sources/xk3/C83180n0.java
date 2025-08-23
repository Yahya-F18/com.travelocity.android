package xk3;

import rk3.InterfaceC65660b;
import xt3.InterfaceC83974a;
import zk3.InterfaceC87970a;

/* compiled from: SQLiteEventStore_Factory.java */
/* renamed from: xk3.n0 */
/* loaded from: classes10.dex */
public final class C83180n0 implements InterfaceC65660b<C83178m0> {

    /* renamed from: a */
    public final InterfaceC83974a<InterfaceC87970a> f343318a;

    /* renamed from: b */
    public final InterfaceC83974a<InterfaceC87970a> f343319b;

    /* renamed from: c */
    public final InterfaceC83974a<AbstractC83161e> f343320c;

    /* renamed from: d */
    public final InterfaceC83974a<C83196v0> f343321d;

    /* renamed from: e */
    public final InterfaceC83974a<String> f343322e;

    public C83180n0(InterfaceC83974a<InterfaceC87970a> interfaceC83974a, InterfaceC83974a<InterfaceC87970a> interfaceC83974a2, InterfaceC83974a<AbstractC83161e> interfaceC83974a3, InterfaceC83974a<C83196v0> interfaceC83974a4, InterfaceC83974a<String> interfaceC83974a5) {
        this.f343318a = interfaceC83974a;
        this.f343319b = interfaceC83974a2;
        this.f343320c = interfaceC83974a3;
        this.f343321d = interfaceC83974a4;
        this.f343322e = interfaceC83974a5;
    }

    /* renamed from: a */
    public static C83180n0 m262520a(InterfaceC83974a<InterfaceC87970a> interfaceC83974a, InterfaceC83974a<InterfaceC87970a> interfaceC83974a2, InterfaceC83974a<AbstractC83161e> interfaceC83974a3, InterfaceC83974a<C83196v0> interfaceC83974a4, InterfaceC83974a<String> interfaceC83974a5) {
        return new C83180n0(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    /* renamed from: c */
    public static C83178m0 m262521c(InterfaceC87970a interfaceC87970a, InterfaceC87970a interfaceC87970a2, Object obj, Object obj2, InterfaceC83974a<String> interfaceC83974a) {
        return new C83178m0(interfaceC87970a, interfaceC87970a2, (AbstractC83161e) obj, (C83196v0) obj2, interfaceC83974a);
    }

    @Override // xt3.InterfaceC83974a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C83178m0 get() {
        return m262521c(this.f343318a.get(), this.f343319b.get(), this.f343320c.get(), this.f343321d.get(), this.f343322e);
    }
}
