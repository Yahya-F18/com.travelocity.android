package com.expedia.bookings.dagger;

import com.expedia.bookings.aerofoil.AerofoilApi;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.utils.OKHttpClientFactory;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkDataSourceModule_ProvideAerofoilApiFactory implements InterfaceC86007c<AerofoilApi> {
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<OKHttpClientFactory> okHttpClientFactoryProvider;

    public NetworkDataSourceModule_ProvideAerofoilApiFactory(InterfaceC83974a<OKHttpClientFactory> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2) {
        this.okHttpClientFactoryProvider = interfaceC83974a;
        this.endpointProvider = interfaceC83974a2;
    }

    public static NetworkDataSourceModule_ProvideAerofoilApiFactory create(InterfaceC83974a<OKHttpClientFactory> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2) {
        return new NetworkDataSourceModule_ProvideAerofoilApiFactory(interfaceC83974a, interfaceC83974a2);
    }

    public static AerofoilApi provideAerofoilApi(OKHttpClientFactory oKHttpClientFactory, EndpointProviderInterface endpointProviderInterface) {
        return (AerofoilApi) C86010f.m270122e(NetworkDataSourceModule.INSTANCE.provideAerofoilApi(oKHttpClientFactory, endpointProviderInterface));
    }

    @Override // xt3.InterfaceC83974a
    public AerofoilApi get() {
        return provideAerofoilApi(this.okHttpClientFactoryProvider.get(), this.endpointProvider.get());
    }
}
