package oz2;

import la.C43325c;
import tz2.InterfaceC74582n;
import uz2.InterfaceC76867h;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* compiled from: SharedUIModule_ProvideGraphQLClientFactory.java */
/* renamed from: oz2.g */
/* loaded from: classes2.dex */
public final class C59123g implements InterfaceC86007c<InterfaceC76867h> {

    /* renamed from: a */
    public final C59121e f235102a;

    /* renamed from: b */
    public final InterfaceC83974a<C43325c> f235103b;

    /* renamed from: c */
    public final InterfaceC83974a<InterfaceC74582n> f235104c;

    public C59123g(C59121e c59121e, InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<InterfaceC74582n> interfaceC83974a2) {
        this.f235102a = c59121e;
        this.f235103b = interfaceC83974a;
        this.f235104c = interfaceC83974a2;
    }

    /* renamed from: a */
    public static C59123g m185014a(C59121e c59121e, InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<InterfaceC74582n> interfaceC83974a2) {
        return new C59123g(c59121e, interfaceC83974a, interfaceC83974a2);
    }

    /* renamed from: c */
    public static InterfaceC76867h m185015c(C59121e c59121e, C43325c c43325c, InterfaceC74582n interfaceC74582n) {
        return (InterfaceC76867h) C86010f.m270122e(c59121e.m185005b(c43325c, interfaceC74582n));
    }

    @Override // xt3.InterfaceC83974a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC76867h get() {
        return m185015c(this.f235102a, this.f235103b.get(), this.f235104c.get());
    }
}
