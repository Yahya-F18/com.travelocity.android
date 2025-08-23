package com.expedia.bookings.dagger;

import com.expedia.bookings.merchandising.MerchandisingCampaignServices;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.graphql.IContextInputProvider;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkDataSourceModule_ProvideGraphQlCampaignServiceFactory implements InterfaceC86007c<MerchandisingCampaignServices> {
    private final InterfaceC83974a<Interceptor> baseInterceptorProvider;
    private final InterfaceC83974a<OkHttpClient> clientProvider;
    private final InterfaceC83974a<IContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProviderInterfaceProvider;
    private final InterfaceC83974a<Interceptor> merchInterceptorProvider;

    public NetworkDataSourceModule_ProvideGraphQlCampaignServiceFactory(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2, InterfaceC83974a<Interceptor> interfaceC83974a3, InterfaceC83974a<Interceptor> interfaceC83974a4, InterfaceC83974a<IContextInputProvider> interfaceC83974a5) {
        this.endpointProviderInterfaceProvider = interfaceC83974a;
        this.clientProvider = interfaceC83974a2;
        this.baseInterceptorProvider = interfaceC83974a3;
        this.merchInterceptorProvider = interfaceC83974a4;
        this.contextInputProvider = interfaceC83974a5;
    }

    public static NetworkDataSourceModule_ProvideGraphQlCampaignServiceFactory create(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2, InterfaceC83974a<Interceptor> interfaceC83974a3, InterfaceC83974a<Interceptor> interfaceC83974a4, InterfaceC83974a<IContextInputProvider> interfaceC83974a5) {
        return new NetworkDataSourceModule_ProvideGraphQlCampaignServiceFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static MerchandisingCampaignServices provideGraphQlCampaignService(EndpointProviderInterface endpointProviderInterface, OkHttpClient okHttpClient, Interceptor interceptor, Interceptor interceptor2, IContextInputProvider iContextInputProvider) {
        return (MerchandisingCampaignServices) C86010f.m270122e(NetworkDataSourceModule.INSTANCE.provideGraphQlCampaignService(endpointProviderInterface, okHttpClient, interceptor, interceptor2, iContextInputProvider));
    }

    @Override // xt3.InterfaceC83974a
    public MerchandisingCampaignServices get() {
        return provideGraphQlCampaignService(this.endpointProviderInterfaceProvider.get(), this.clientProvider.get(), this.baseInterceptorProvider.get(), this.merchInterceptorProvider.get(), this.contextInputProvider.get());
    }
}
