package com.expedia.bookings.p076di;

import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.trips.template.TripsTemplateApi;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.di.ExpediaBookingsNetworkServiceModule_ProvideTripsTemplateApiFactory */
/* loaded from: classes4.dex */
public final class C11167xe2072b95 implements InterfaceC86007c<TripsTemplateApi> {
    private final InterfaceC83974a<OkHttpClient> clientProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<Interceptor> interceptorProvider;

    public C11167xe2072b95(InterfaceC83974a<OkHttpClient> interfaceC83974a, InterfaceC83974a<Interceptor> interfaceC83974a2, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a3) {
        this.clientProvider = interfaceC83974a;
        this.interceptorProvider = interfaceC83974a2;
        this.endpointProvider = interfaceC83974a3;
    }

    public static C11167xe2072b95 create(InterfaceC83974a<OkHttpClient> interfaceC83974a, InterfaceC83974a<Interceptor> interfaceC83974a2, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a3) {
        return new C11167xe2072b95(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TripsTemplateApi provideTripsTemplateApi(OkHttpClient okHttpClient, Interceptor interceptor, EndpointProviderInterface endpointProviderInterface) {
        return (TripsTemplateApi) C86010f.m270122e(ExpediaBookingsNetworkServiceModule.INSTANCE.provideTripsTemplateApi(okHttpClient, interceptor, endpointProviderInterface));
    }

    @Override // xt3.InterfaceC83974a
    public TripsTemplateApi get() {
        return provideTripsTemplateApi(this.clientProvider.get(), this.interceptorProvider.get(), this.endpointProvider.get());
    }
}
