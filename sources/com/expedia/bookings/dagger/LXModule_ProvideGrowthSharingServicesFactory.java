package com.expedia.bookings.dagger;

import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.GrowthSharingService;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LXModule_ProvideGrowthSharingServicesFactory implements InterfaceC86007c<GrowthSharingService> {
    private final InterfaceC83974a<OkHttpClient> clientProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<Interceptor> interceptorProvider;

    public LXModule_ProvideGrowthSharingServicesFactory(InterfaceC83974a<Interceptor> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a3) {
        this.interceptorProvider = interfaceC83974a;
        this.clientProvider = interfaceC83974a2;
        this.endpointProvider = interfaceC83974a3;
    }

    public static LXModule_ProvideGrowthSharingServicesFactory create(InterfaceC83974a<Interceptor> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a3) {
        return new LXModule_ProvideGrowthSharingServicesFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static GrowthSharingService provideGrowthSharingServices(Interceptor interceptor, OkHttpClient okHttpClient, EndpointProviderInterface endpointProviderInterface) {
        return (GrowthSharingService) C86010f.m270122e(LXModule.INSTANCE.provideGrowthSharingServices(interceptor, okHttpClient, endpointProviderInterface));
    }

    @Override // xt3.InterfaceC83974a
    public GrowthSharingService get() {
        return provideGrowthSharingServices(this.interceptorProvider.get(), this.clientProvider.get(), this.endpointProvider.get());
    }
}
