package oz2;

import la.C43325c;
import okhttp3.OkHttpClient;
import p616ta.AbstractC71951p;
import tz2.AbstractC74583o;
import tz2.InterfaceC74570b;
import tz2.InterfaceC74589u;
import vz2.BatchingConfig;
import vz2.C78630a;
import vz2.C78632c;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* compiled from: SharedUIModule_ProvideApolloClientFactory.java */
/* renamed from: oz2.f */
/* loaded from: classes2.dex */
public final class C59122f implements InterfaceC86007c<C43325c> {

    /* renamed from: a */
    public final C59121e f235091a;

    /* renamed from: b */
    public final InterfaceC83974a<OkHttpClient> f235092b;

    /* renamed from: c */
    public final InterfaceC83974a<String> f235093c;

    /* renamed from: d */
    public final InterfaceC83974a<BatchingConfig> f235094d;

    /* renamed from: e */
    public final InterfaceC83974a<Boolean> f235095e;

    /* renamed from: f */
    public final InterfaceC83974a<AbstractC71951p> f235096f;

    /* renamed from: g */
    public final InterfaceC83974a<C78630a> f235097g;

    /* renamed from: h */
    public final InterfaceC83974a<C78632c> f235098h;

    /* renamed from: i */
    public final InterfaceC83974a<InterfaceC74570b> f235099i;

    /* renamed from: j */
    public final InterfaceC83974a<InterfaceC74589u> f235100j;

    /* renamed from: k */
    public final InterfaceC83974a<AbstractC74583o> f235101k;

    public C59122f(C59121e c59121e, InterfaceC83974a<OkHttpClient> interfaceC83974a, InterfaceC83974a<String> interfaceC83974a2, InterfaceC83974a<BatchingConfig> interfaceC83974a3, InterfaceC83974a<Boolean> interfaceC83974a4, InterfaceC83974a<AbstractC71951p> interfaceC83974a5, InterfaceC83974a<C78630a> interfaceC83974a6, InterfaceC83974a<C78632c> interfaceC83974a7, InterfaceC83974a<InterfaceC74570b> interfaceC83974a8, InterfaceC83974a<InterfaceC74589u> interfaceC83974a9, InterfaceC83974a<AbstractC74583o> interfaceC83974a10) {
        this.f235091a = c59121e;
        this.f235092b = interfaceC83974a;
        this.f235093c = interfaceC83974a2;
        this.f235094d = interfaceC83974a3;
        this.f235095e = interfaceC83974a4;
        this.f235096f = interfaceC83974a5;
        this.f235097g = interfaceC83974a6;
        this.f235098h = interfaceC83974a7;
        this.f235099i = interfaceC83974a8;
        this.f235100j = interfaceC83974a9;
        this.f235101k = interfaceC83974a10;
    }

    /* renamed from: a */
    public static C59122f m185011a(C59121e c59121e, InterfaceC83974a<OkHttpClient> interfaceC83974a, InterfaceC83974a<String> interfaceC83974a2, InterfaceC83974a<BatchingConfig> interfaceC83974a3, InterfaceC83974a<Boolean> interfaceC83974a4, InterfaceC83974a<AbstractC71951p> interfaceC83974a5, InterfaceC83974a<C78630a> interfaceC83974a6, InterfaceC83974a<C78632c> interfaceC83974a7, InterfaceC83974a<InterfaceC74570b> interfaceC83974a8, InterfaceC83974a<InterfaceC74589u> interfaceC83974a9, InterfaceC83974a<AbstractC74583o> interfaceC83974a10) {
        return new C59122f(c59121e, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10);
    }

    /* renamed from: c */
    public static C43325c m185012c(C59121e c59121e, OkHttpClient okHttpClient, String str, BatchingConfig batchingConfig, boolean z14, AbstractC71951p abstractC71951p, C78630a c78630a, C78632c c78632c, InterfaceC74570b interfaceC74570b, InterfaceC74589u interfaceC74589u, AbstractC74583o abstractC74583o) {
        return (C43325c) C86010f.m270122e(c59121e.m185004a(okHttpClient, str, batchingConfig, z14, abstractC71951p, c78630a, c78632c, interfaceC74570b, interfaceC74589u, abstractC74583o));
    }

    @Override // xt3.InterfaceC83974a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C43325c get() {
        return m185012c(this.f235091a, this.f235092b.get(), this.f235093c.get(), this.f235094d.get(), this.f235095e.get().booleanValue(), this.f235096f.get(), this.f235097g.get(), this.f235098h.get(), this.f235099i.get(), this.f235100j.get(), this.f235101k.get());
    }
}
