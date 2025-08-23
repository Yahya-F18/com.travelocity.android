package qk3;

import android.content.Context;
import rk3.InterfaceC65660b;
import xt3.InterfaceC83974a;
import zk3.InterfaceC87970a;

/* compiled from: CreationContextFactory_Factory.java */
/* renamed from: qk3.j */
/* loaded from: classes10.dex */
public final class C62598j implements InterfaceC65660b<C62597i> {

    /* renamed from: a */
    public final InterfaceC83974a<Context> f249270a;

    /* renamed from: b */
    public final InterfaceC83974a<InterfaceC87970a> f249271b;

    /* renamed from: c */
    public final InterfaceC83974a<InterfaceC87970a> f249272c;

    public C62598j(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<InterfaceC87970a> interfaceC83974a2, InterfaceC83974a<InterfaceC87970a> interfaceC83974a3) {
        this.f249270a = interfaceC83974a;
        this.f249271b = interfaceC83974a2;
        this.f249272c = interfaceC83974a3;
    }

    /* renamed from: a */
    public static C62598j m194860a(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<InterfaceC87970a> interfaceC83974a2, InterfaceC83974a<InterfaceC87970a> interfaceC83974a3) {
        return new C62598j(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    /* renamed from: c */
    public static C62597i m194861c(Context context, InterfaceC87970a interfaceC87970a, InterfaceC87970a interfaceC87970a2) {
        return new C62597i(context, interfaceC87970a, interfaceC87970a2);
    }

    @Override // xt3.InterfaceC83974a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C62597i get() {
        return m194861c(this.f249270a.get(), this.f249271b.get(), this.f249272c.get());
    }
}
