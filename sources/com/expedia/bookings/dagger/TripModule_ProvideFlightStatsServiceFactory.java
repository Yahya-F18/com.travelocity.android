package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.IFlightStatsService;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripModule_ProvideFlightStatsServiceFactory implements InterfaceC86007c<IFlightStatsService> {
    private final InterfaceC83974a<OkHttpClient> clientProvider;
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<Interceptor> interceptorProvider;
    private final TripModule module;

    public TripModule_ProvideFlightStatsServiceFactory(TripModule tripModule, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2, InterfaceC83974a<Interceptor> interfaceC83974a3, InterfaceC83974a<Context> interfaceC83974a4) {
        this.module = tripModule;
        this.endpointProvider = interfaceC83974a;
        this.clientProvider = interfaceC83974a2;
        this.interceptorProvider = interfaceC83974a3;
        this.contextProvider = interfaceC83974a4;
    }

    public static TripModule_ProvideFlightStatsServiceFactory create(TripModule tripModule, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2, InterfaceC83974a<Interceptor> interfaceC83974a3, InterfaceC83974a<Context> interfaceC83974a4) {
        return new TripModule_ProvideFlightStatsServiceFactory(tripModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static IFlightStatsService provideFlightStatsService(TripModule tripModule, EndpointProviderInterface endpointProviderInterface, OkHttpClient okHttpClient, Interceptor interceptor, Context context) {
        return (IFlightStatsService) C86010f.m270122e(tripModule.provideFlightStatsService(endpointProviderInterface, okHttpClient, interceptor, context));
    }

    @Override // xt3.InterfaceC83974a
    public IFlightStatsService get() {
        return provideFlightStatsService(this.module, this.endpointProvider.get(), this.clientProvider.get(), this.interceptorProvider.get(), this.contextProvider.get());
    }
}
