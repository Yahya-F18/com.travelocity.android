package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.sponsoredcontent.MesoEventApi;
import com.expedia.bookings.server.EndpointProviderInterface;
import tz2.InterfaceC74584p;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkDataSourceModule_ProvideMesoEventApiFactory implements InterfaceC86007c<MesoEventApi> {
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<InterfaceC74584p> httpClientProvider;

    public NetworkDataSourceModule_ProvideMesoEventApiFactory(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<InterfaceC74584p> interfaceC83974a2) {
        this.endpointProvider = interfaceC83974a;
        this.httpClientProvider = interfaceC83974a2;
    }

    public static NetworkDataSourceModule_ProvideMesoEventApiFactory create(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<InterfaceC74584p> interfaceC83974a2) {
        return new NetworkDataSourceModule_ProvideMesoEventApiFactory(interfaceC83974a, interfaceC83974a2);
    }

    public static MesoEventApi provideMesoEventApi(EndpointProviderInterface endpointProviderInterface, InterfaceC74584p interfaceC74584p) {
        return (MesoEventApi) C86010f.m270122e(NetworkDataSourceModule.INSTANCE.provideMesoEventApi(endpointProviderInterface, interfaceC74584p));
    }

    @Override // xt3.InterfaceC83974a
    public MesoEventApi get() {
        return provideMesoEventApi(this.endpointProvider.get(), this.httpClientProvider.get());
    }
}
