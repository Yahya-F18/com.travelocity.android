package com.expedia.flights.shared.dagger;

import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.flights.results.trackPricesWidget.FlightTrackPricesServiceManager;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsLibSharedModule_ProvideFlightTrackServicesManagerFactory implements InterfaceC86007c<FlightTrackPricesServiceManager> {
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<Interceptor> interceptorProvider;
    private final FlightsLibSharedModule module;
    private final InterfaceC83974a<OkHttpClient> okHttpClientProvider;

    public FlightsLibSharedModule_ProvideFlightTrackServicesManagerFactory(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<OkHttpClient> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<Interceptor> interfaceC83974a3) {
        this.module = flightsLibSharedModule;
        this.okHttpClientProvider = interfaceC83974a;
        this.endpointProvider = interfaceC83974a2;
        this.interceptorProvider = interfaceC83974a3;
    }

    public static FlightsLibSharedModule_ProvideFlightTrackServicesManagerFactory create(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<OkHttpClient> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<Interceptor> interfaceC83974a3) {
        return new FlightsLibSharedModule_ProvideFlightTrackServicesManagerFactory(flightsLibSharedModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static FlightTrackPricesServiceManager provideFlightTrackServicesManager(FlightsLibSharedModule flightsLibSharedModule, OkHttpClient okHttpClient, EndpointProviderInterface endpointProviderInterface, Interceptor interceptor) {
        return (FlightTrackPricesServiceManager) C86010f.m270122e(flightsLibSharedModule.provideFlightTrackServicesManager(okHttpClient, endpointProviderInterface, interceptor));
    }

    @Override // xt3.InterfaceC83974a
    public FlightTrackPricesServiceManager get() {
        return provideFlightTrackServicesManager(this.module, this.okHttpClientProvider.get(), this.endpointProvider.get(), this.interceptorProvider.get());
    }
}
