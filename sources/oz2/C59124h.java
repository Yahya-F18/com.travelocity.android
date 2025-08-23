package oz2;

import okhttp3.OkHttpClient;
import tz2.InterfaceC74584p;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* compiled from: SharedUIModule_ProvideHttpClientFactory.java */
/* renamed from: oz2.h */
/* loaded from: classes2.dex */
public final class C59124h implements InterfaceC86007c<OkHttpClient> {

    /* renamed from: a */
    public final C59121e f235105a;

    /* renamed from: b */
    public final InterfaceC83974a<InterfaceC74584p> f235106b;

    public C59124h(C59121e c59121e, InterfaceC83974a<InterfaceC74584p> interfaceC83974a) {
        this.f235105a = c59121e;
        this.f235106b = interfaceC83974a;
    }

    /* renamed from: a */
    public static C59124h m185017a(C59121e c59121e, InterfaceC83974a<InterfaceC74584p> interfaceC83974a) {
        return new C59124h(c59121e, interfaceC83974a);
    }

    /* renamed from: c */
    public static OkHttpClient m185018c(C59121e c59121e, InterfaceC74584p interfaceC74584p) {
        return (OkHttpClient) C86010f.m270122e(c59121e.m185006c(interfaceC74584p));
    }

    @Override // xt3.InterfaceC83974a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public OkHttpClient get() {
        return m185018c(this.f235105a, this.f235106b.get());
    }
}
