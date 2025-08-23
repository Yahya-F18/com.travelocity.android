package xk3;

import android.content.Context;
import rk3.InterfaceC65660b;
import xt3.InterfaceC83974a;

/* compiled from: SchemaManager_Factory.java */
/* renamed from: xk3.w0 */
/* loaded from: classes10.dex */
public final class C83198w0 implements InterfaceC65660b<C83196v0> {

    /* renamed from: a */
    public final InterfaceC83974a<Context> f343349a;

    /* renamed from: b */
    public final InterfaceC83974a<String> f343350b;

    /* renamed from: c */
    public final InterfaceC83974a<Integer> f343351c;

    public C83198w0(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<String> interfaceC83974a2, InterfaceC83974a<Integer> interfaceC83974a3) {
        this.f343349a = interfaceC83974a;
        this.f343350b = interfaceC83974a2;
        this.f343351c = interfaceC83974a3;
    }

    /* renamed from: a */
    public static C83198w0 m262534a(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<String> interfaceC83974a2, InterfaceC83974a<Integer> interfaceC83974a3) {
        return new C83198w0(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    /* renamed from: c */
    public static C83196v0 m262535c(Context context, String str, int i14) {
        return new C83196v0(context, str, i14);
    }

    @Override // xt3.InterfaceC83974a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C83196v0 get() {
        return m262535c(this.f343349a.get(), this.f343350b.get(), this.f343351c.get().intValue());
    }
}
