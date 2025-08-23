package com.expedia.shopping.flights.dagger;

import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.flights.graphql.FlexSearchServicesSource;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.legacy.network.interceptors.FlexOWResponseTimeLoggingInterceptor;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_ProvideFlexSearchServices$project_travelocityReleaseFactory */
/* loaded from: classes6.dex */
public final class C17886x52fa8e83 implements InterfaceC86007c<FlexSearchServicesSource> {
    private final InterfaceC83974a<OkHttpClient> clientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<FlexOWResponseTimeLoggingInterceptor> flexOWResponseTimeLoggingInterceptorProvider;
    private final InterfaceC83974a<Interceptor> interceptorProvider;

    public C17886x52fa8e83(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2, InterfaceC83974a<Interceptor> interfaceC83974a3, InterfaceC83974a<FlexOWResponseTimeLoggingInterceptor> interfaceC83974a4, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a5) {
        this.endpointProvider = interfaceC83974a;
        this.clientProvider = interfaceC83974a2;
        this.interceptorProvider = interfaceC83974a3;
        this.flexOWResponseTimeLoggingInterceptorProvider = interfaceC83974a4;
        this.contextInputProvider = interfaceC83974a5;
    }

    public static C17886x52fa8e83 create(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2, InterfaceC83974a<Interceptor> interfaceC83974a3, InterfaceC83974a<FlexOWResponseTimeLoggingInterceptor> interfaceC83974a4, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a5) {
        return new C17886x52fa8e83(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static FlexSearchServicesSource provideFlexSearchServices$project_travelocityRelease(EndpointProviderInterface endpointProviderInterface, OkHttpClient okHttpClient, Interceptor interceptor, FlexOWResponseTimeLoggingInterceptor flexOWResponseTimeLoggingInterceptor, BexApiContextInputProvider bexApiContextInputProvider) {
        return (FlexSearchServicesSource) C86010f.m270122e(FlightModule.INSTANCE.provideFlexSearchServices$project_travelocityRelease(endpointProviderInterface, okHttpClient, interceptor, flexOWResponseTimeLoggingInterceptor, bexApiContextInputProvider));
    }

    @Override // xt3.InterfaceC83974a
    public FlexSearchServicesSource get() {
        return provideFlexSearchServices$project_travelocityRelease(this.endpointProvider.get(), this.clientProvider.get(), this.interceptorProvider.get(), this.flexOWResponseTimeLoggingInterceptorProvider.get(), this.contextInputProvider.get());
    }
}
