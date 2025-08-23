package oz2;

import tz2.InterfaceC74582n;
import vz2.BatchingConfig;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* compiled from: SharedUIModule_ProvidesBatchingConfigFactory.java */
/* renamed from: oz2.j */
/* loaded from: classes2.dex */
public final class C59126j implements InterfaceC86007c<BatchingConfig> {

    /* renamed from: a */
    public final C59121e f235109a;

    /* renamed from: b */
    public final InterfaceC83974a<InterfaceC74582n> f235110b;

    public C59126j(C59121e c59121e, InterfaceC83974a<InterfaceC74582n> interfaceC83974a) {
        this.f235109a = c59121e;
        this.f235110b = interfaceC83974a;
    }

    /* renamed from: a */
    public static C59126j m185023a(C59121e c59121e, InterfaceC83974a<InterfaceC74582n> interfaceC83974a) {
        return new C59126j(c59121e, interfaceC83974a);
    }

    /* renamed from: c */
    public static BatchingConfig m185024c(C59121e c59121e, InterfaceC74582n interfaceC74582n) {
        return (BatchingConfig) C86010f.m270122e(c59121e.m185008e(interfaceC74582n));
    }

    @Override // xt3.InterfaceC83974a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public BatchingConfig get() {
        return m185024c(this.f235109a, this.f235110b.get());
    }
}
