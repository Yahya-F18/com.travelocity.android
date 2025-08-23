package com.expedia.bookings.dagger;

import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.deeplinks.DeeplinkRedirectService;
import com.expedia.bookings.tnl.TnLProvider;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.DeepLinkRouterCommonModule_ProvideDeeplinkRedirectService$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10793xd4a501c4 implements InterfaceC86007c<DeeplinkRedirectService> {
    private final InterfaceC83974a<OkHttpClient> clientProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<Interceptor> interceptorProvider;
    private final DeepLinkRouterCommonModule module;
    private final InterfaceC83974a<TnLProvider> tnLProvider;

    public C10793xd4a501c4(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<OkHttpClient> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<Interceptor> interfaceC83974a3, InterfaceC83974a<TnLProvider> interfaceC83974a4) {
        this.module = deepLinkRouterCommonModule;
        this.clientProvider = interfaceC83974a;
        this.endpointProvider = interfaceC83974a2;
        this.interceptorProvider = interfaceC83974a3;
        this.tnLProvider = interfaceC83974a4;
    }

    public static C10793xd4a501c4 create(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<OkHttpClient> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<Interceptor> interfaceC83974a3, InterfaceC83974a<TnLProvider> interfaceC83974a4) {
        return new C10793xd4a501c4(deepLinkRouterCommonModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static DeeplinkRedirectService provideDeeplinkRedirectService$project_travelocityRelease(DeepLinkRouterCommonModule deepLinkRouterCommonModule, OkHttpClient okHttpClient, EndpointProviderInterface endpointProviderInterface, Interceptor interceptor, TnLProvider tnLProvider) {
        return (DeeplinkRedirectService) C86010f.m270122e(deepLinkRouterCommonModule.provideDeeplinkRedirectService$project_travelocityRelease(okHttpClient, endpointProviderInterface, interceptor, tnLProvider));
    }

    @Override // xt3.InterfaceC83974a
    public DeeplinkRedirectService get() {
        return provideDeeplinkRedirectService$project_travelocityRelease(this.module, this.clientProvider.get(), this.endpointProvider.get(), this.interceptorProvider.get(), this.tnLProvider.get());
    }
}
