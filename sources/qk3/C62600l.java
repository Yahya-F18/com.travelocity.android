package qk3;

import android.content.Context;
import rk3.InterfaceC65660b;
import xt3.InterfaceC83974a;

/* compiled from: MetadataBackendRegistry_Factory.java */
/* renamed from: qk3.l */
/* loaded from: classes10.dex */
public final class C62600l implements InterfaceC65660b<C62599k> {

    /* renamed from: a */
    public final InterfaceC83974a<Context> f249278a;

    /* renamed from: b */
    public final InterfaceC83974a<C62597i> f249279b;

    public C62600l(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<C62597i> interfaceC83974a2) {
        this.f249278a = interfaceC83974a;
        this.f249279b = interfaceC83974a2;
    }

    /* renamed from: a */
    public static C62600l m194867a(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<C62597i> interfaceC83974a2) {
        return new C62600l(interfaceC83974a, interfaceC83974a2);
    }

    /* renamed from: c */
    public static C62599k m194868c(Context context, Object obj) {
        return new C62599k(context, (C62597i) obj);
    }

    @Override // xt3.InterfaceC83974a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C62599k get() {
        return m194868c(this.f249278a.get(), this.f249279b.get());
    }
}
