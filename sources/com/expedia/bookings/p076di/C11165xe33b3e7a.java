package com.expedia.bookings.p076di;

import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.crash.CrashReportingApi;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.di.ExpediaBookingsNetworkServiceModule_ProvideCrashReportingApiFactory */
/* loaded from: classes4.dex */
public final class C11165xe33b3e7a implements InterfaceC86007c<CrashReportingApi> {
    private final InterfaceC83974a<OkHttpClient> clientProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<Interceptor> interceptorProvider;

    public C11165xe33b3e7a(InterfaceC83974a<OkHttpClient> interfaceC83974a, InterfaceC83974a<Interceptor> interfaceC83974a2, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a3) {
        this.clientProvider = interfaceC83974a;
        this.interceptorProvider = interfaceC83974a2;
        this.endpointProvider = interfaceC83974a3;
    }

    public static C11165xe33b3e7a create(InterfaceC83974a<OkHttpClient> interfaceC83974a, InterfaceC83974a<Interceptor> interfaceC83974a2, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a3) {
        return new C11165xe33b3e7a(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static CrashReportingApi provideCrashReportingApi(OkHttpClient okHttpClient, Interceptor interceptor, EndpointProviderInterface endpointProviderInterface) {
        return (CrashReportingApi) C86010f.m270122e(ExpediaBookingsNetworkServiceModule.INSTANCE.provideCrashReportingApi(okHttpClient, interceptor, endpointProviderInterface));
    }

    @Override // xt3.InterfaceC83974a
    public CrashReportingApi get() {
        return provideCrashReportingApi(this.clientProvider.get(), this.interceptorProvider.get(), this.endpointProvider.get());
    }
}
