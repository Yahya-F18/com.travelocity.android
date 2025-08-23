package com.expedia.bookings.dagger;

import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.IHotelServices;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.hotels.utils.HotelExposureInputs;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideIHotelLaunchServicesFactory implements InterfaceC86007c<IHotelServices> {
    private final InterfaceC83974a<OkHttpClient> clientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<HotelExposureInputs> exposureInputUtilProvider;
    private final InterfaceC83974a<Interceptor> interceptorProvider;
    private final HotelModule module;

    public HotelModule_ProvideIHotelLaunchServicesFactory(HotelModule hotelModule, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2, InterfaceC83974a<Interceptor> interfaceC83974a3, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a4, InterfaceC83974a<HotelExposureInputs> interfaceC83974a5) {
        this.module = hotelModule;
        this.endpointProvider = interfaceC83974a;
        this.clientProvider = interfaceC83974a2;
        this.interceptorProvider = interfaceC83974a3;
        this.contextInputProvider = interfaceC83974a4;
        this.exposureInputUtilProvider = interfaceC83974a5;
    }

    public static HotelModule_ProvideIHotelLaunchServicesFactory create(HotelModule hotelModule, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2, InterfaceC83974a<Interceptor> interfaceC83974a3, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a4, InterfaceC83974a<HotelExposureInputs> interfaceC83974a5) {
        return new HotelModule_ProvideIHotelLaunchServicesFactory(hotelModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static IHotelServices provideIHotelLaunchServices(HotelModule hotelModule, EndpointProviderInterface endpointProviderInterface, OkHttpClient okHttpClient, Interceptor interceptor, BexApiContextInputProvider bexApiContextInputProvider, HotelExposureInputs hotelExposureInputs) {
        return (IHotelServices) C86010f.m270122e(hotelModule.provideIHotelLaunchServices(endpointProviderInterface, okHttpClient, interceptor, bexApiContextInputProvider, hotelExposureInputs));
    }

    @Override // xt3.InterfaceC83974a
    public IHotelServices get() {
        return provideIHotelLaunchServices(this.module, this.endpointProvider.get(), this.clientProvider.get(), this.interceptorProvider.get(), this.contextInputProvider.get(), this.exposureInputUtilProvider.get());
    }
}
