package oz2;

import tz2.InterfaceC74582n;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* compiled from: SharedUIModule_ProvidesAutoPersistedQueriesEnabledFactory.java */
/* renamed from: oz2.i */
/* loaded from: classes2.dex */
public final class C59125i implements InterfaceC86007c<Boolean> {

    /* renamed from: a */
    public final C59121e f235107a;

    /* renamed from: b */
    public final InterfaceC83974a<InterfaceC74582n> f235108b;

    public C59125i(C59121e c59121e, InterfaceC83974a<InterfaceC74582n> interfaceC83974a) {
        this.f235107a = c59121e;
        this.f235108b = interfaceC83974a;
    }

    /* renamed from: a */
    public static C59125i m185020a(C59121e c59121e, InterfaceC83974a<InterfaceC74582n> interfaceC83974a) {
        return new C59125i(c59121e, interfaceC83974a);
    }

    /* renamed from: c */
    public static boolean m185021c(C59121e c59121e, InterfaceC74582n interfaceC74582n) {
        return c59121e.m185007d(interfaceC74582n);
    }

    @Override // xt3.InterfaceC83974a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Boolean get() {
        return Boolean.valueOf(m185021c(this.f235107a, this.f235108b.get()));
    }
}
