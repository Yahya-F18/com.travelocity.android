package oz2;

import tz2.InterfaceC74582n;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* compiled from: SharedUIModule_ProvidesServerUrlFactory.java */
/* renamed from: oz2.l */
/* loaded from: classes2.dex */
public final class C59128l implements InterfaceC86007c<String> {

    /* renamed from: a */
    public final C59121e f235114a;

    /* renamed from: b */
    public final InterfaceC83974a<InterfaceC74582n> f235115b;

    public C59128l(C59121e c59121e, InterfaceC83974a<InterfaceC74582n> interfaceC83974a) {
        this.f235114a = c59121e;
        this.f235115b = interfaceC83974a;
    }

    /* renamed from: a */
    public static C59128l m185029a(C59121e c59121e, InterfaceC83974a<InterfaceC74582n> interfaceC83974a) {
        return new C59128l(c59121e, interfaceC83974a);
    }

    /* renamed from: c */
    public static String m185030c(C59121e c59121e, InterfaceC74582n interfaceC74582n) {
        return (String) C86010f.m270122e(c59121e.m185010g(interfaceC74582n));
    }

    @Override // xt3.InterfaceC83974a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return m185030c(this.f235114a, this.f235115b.get());
    }
}
