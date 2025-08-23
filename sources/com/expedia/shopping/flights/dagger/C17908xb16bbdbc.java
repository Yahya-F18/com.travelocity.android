package com.expedia.shopping.flights.dagger;

import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.flights.FlightRichContentService;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_ProvideRichContentService$project_travelocityReleaseFactory */
/* loaded from: classes6.dex */
public final class C17908xb16bbdbc implements InterfaceC86007c<FlightRichContentService> {
    private final InterfaceC83974a<OkHttpClient> clientProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<Interceptor> interceptorProvider;

    public C17908xb16bbdbc(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2, InterfaceC83974a<Interceptor> interfaceC83974a3) {
        this.endpointProvider = interfaceC83974a;
        this.clientProvider = interfaceC83974a2;
        this.interceptorProvider = interfaceC83974a3;
    }

    public static C17908xb16bbdbc create(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2, InterfaceC83974a<Interceptor> interfaceC83974a3) {
        return new C17908xb16bbdbc(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static FlightRichContentService provideRichContentService$project_travelocityRelease(EndpointProviderInterface endpointProviderInterface, OkHttpClient okHttpClient, Interceptor interceptor) {
        return (FlightRichContentService) C86010f.m270122e(FlightModule.INSTANCE.provideRichContentService$project_travelocityRelease(endpointProviderInterface, okHttpClient, interceptor));
    }

    @Override // xt3.InterfaceC83974a
    public FlightRichContentService get() {
        return provideRichContentService$project_travelocityRelease(this.endpointProvider.get(), this.clientProvider.get(), this.interceptorProvider.get());
    }
}
