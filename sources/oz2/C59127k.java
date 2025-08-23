package oz2;

import android.content.Context;
import p616ta.AbstractC71951p;
import tz2.InterfaceC74582n;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* compiled from: SharedUIModule_ProvidesNormalizedCacheFactoryFactory.java */
/* renamed from: oz2.k */
/* loaded from: classes2.dex */
public final class C59127k implements InterfaceC86007c<AbstractC71951p> {

    /* renamed from: a */
    public final C59121e f235111a;

    /* renamed from: b */
    public final InterfaceC83974a<InterfaceC74582n> f235112b;

    /* renamed from: c */
    public final InterfaceC83974a<Context> f235113c;

    public C59127k(C59121e c59121e, InterfaceC83974a<InterfaceC74582n> interfaceC83974a, InterfaceC83974a<Context> interfaceC83974a2) {
        this.f235111a = c59121e;
        this.f235112b = interfaceC83974a;
        this.f235113c = interfaceC83974a2;
    }

    /* renamed from: a */
    public static C59127k m185026a(C59121e c59121e, InterfaceC83974a<InterfaceC74582n> interfaceC83974a, InterfaceC83974a<Context> interfaceC83974a2) {
        return new C59127k(c59121e, interfaceC83974a, interfaceC83974a2);
    }

    /* renamed from: c */
    public static AbstractC71951p m185027c(C59121e c59121e, InterfaceC74582n interfaceC74582n, Context context) {
        return (AbstractC71951p) C86010f.m270122e(c59121e.m185009f(interfaceC74582n, context));
    }

    @Override // xt3.InterfaceC83974a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC71951p get() {
        return m185027c(this.f235111a, this.f235112b.get(), this.f235113c.get());
    }
}
