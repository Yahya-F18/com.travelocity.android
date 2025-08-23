package com.expedia.bookings.dagger;

import com.expedia.bookings.services.HTMLServices;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.DeepLinkRouterModule_ProvideHtmlServices$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10800x91d2b13f implements InterfaceC86007c<HTMLServices> {
    private final InterfaceC83974a<Interceptor> interceptorProvider;
    private final DeepLinkRouterModule module;
    private final InterfaceC83974a<OkHttpClient> okHttpClientProvider;

    public C10800x91d2b13f(DeepLinkRouterModule deepLinkRouterModule, InterfaceC83974a<OkHttpClient> interfaceC83974a, InterfaceC83974a<Interceptor> interfaceC83974a2) {
        this.module = deepLinkRouterModule;
        this.okHttpClientProvider = interfaceC83974a;
        this.interceptorProvider = interfaceC83974a2;
    }

    public static C10800x91d2b13f create(DeepLinkRouterModule deepLinkRouterModule, InterfaceC83974a<OkHttpClient> interfaceC83974a, InterfaceC83974a<Interceptor> interfaceC83974a2) {
        return new C10800x91d2b13f(deepLinkRouterModule, interfaceC83974a, interfaceC83974a2);
    }

    public static HTMLServices provideHtmlServices$project_travelocityRelease(DeepLinkRouterModule deepLinkRouterModule, OkHttpClient okHttpClient, Interceptor interceptor) {
        return (HTMLServices) C86010f.m270122e(deepLinkRouterModule.provideHtmlServices$project_travelocityRelease(okHttpClient, interceptor));
    }

    @Override // xt3.InterfaceC83974a
    public HTMLServices get() {
        return provideHtmlServices$project_travelocityRelease(this.module, this.okHttpClientProvider.get(), this.interceptorProvider.get());
    }
}
