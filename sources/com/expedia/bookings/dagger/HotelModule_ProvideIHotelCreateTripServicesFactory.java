package com.expedia.bookings.dagger;

import com.expedia.analytics.legacy.UISPrimeMergeInterceptor;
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
public final class HotelModule_ProvideIHotelCreateTripServicesFactory implements InterfaceC86007c<IHotelServices> {
    private final InterfaceC83974a<OkHttpClient> clientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<HotelExposureInputs> exposureInputUtilProvider;
    private final InterfaceC83974a<Interceptor> interceptorProvider;
    private final HotelModule module;
    private final InterfaceC83974a<UISPrimeMergeInterceptor> uisPrimeMergeTraceIdInterceptorProvider;

    public HotelModule_ProvideIHotelCreateTripServicesFactory(HotelModule hotelModule, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2, InterfaceC83974a<Interceptor> interfaceC83974a3, InterfaceC83974a<UISPrimeMergeInterceptor> interfaceC83974a4, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a5, InterfaceC83974a<HotelExposureInputs> interfaceC83974a6) {
        this.module = hotelModule;
        this.endpointProvider = interfaceC83974a;
        this.clientProvider = interfaceC83974a2;
        this.interceptorProvider = interfaceC83974a3;
        this.uisPrimeMergeTraceIdInterceptorProvider = interfaceC83974a4;
        this.contextInputProvider = interfaceC83974a5;
        this.exposureInputUtilProvider = interfaceC83974a6;
    }

    public static HotelModule_ProvideIHotelCreateTripServicesFactory create(HotelModule hotelModule, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2, InterfaceC83974a<Interceptor> interfaceC83974a3, InterfaceC83974a<UISPrimeMergeInterceptor> interfaceC83974a4, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a5, InterfaceC83974a<HotelExposureInputs> interfaceC83974a6) {
        return new HotelModule_ProvideIHotelCreateTripServicesFactory(hotelModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static IHotelServices provideIHotelCreateTripServices(HotelModule hotelModule, EndpointProviderInterface endpointProviderInterface, OkHttpClient okHttpClient, Interceptor interceptor, UISPrimeMergeInterceptor uISPrimeMergeInterceptor, BexApiContextInputProvider bexApiContextInputProvider, HotelExposureInputs hotelExposureInputs) {
        return (IHotelServices) C86010f.m270122e(hotelModule.provideIHotelCreateTripServices(endpointProviderInterface, okHttpClient, interceptor, uISPrimeMergeInterceptor, bexApiContextInputProvider, hotelExposureInputs));
    }

    @Override // xt3.InterfaceC83974a
    public IHotelServices get() {
        return provideIHotelCreateTripServices(this.module, this.endpointProvider.get(), this.clientProvider.get(), this.interceptorProvider.get(), this.uisPrimeMergeTraceIdInterceptorProvider.get(), this.contextInputProvider.get(), this.exposureInputUtilProvider.get());
    }
}
