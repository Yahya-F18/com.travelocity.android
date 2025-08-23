package com.expedia.bookings.p076di;

import com.expedia.bookings.services.AbacusApi;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ExpediaBookingsNetworkServiceModule_ProvideAbacusApiFactory implements InterfaceC86007c<AbacusApi> {
    private final InterfaceC83974a<OkHttpClient> clientProvider;
    private final InterfaceC83974a<String> endpointProvider;
    private final InterfaceC83974a<Interceptor> interceptorProvider;

    public ExpediaBookingsNetworkServiceModule_ProvideAbacusApiFactory(InterfaceC83974a<OkHttpClient> interfaceC83974a, InterfaceC83974a<Interceptor> interfaceC83974a2, InterfaceC83974a<String> interfaceC83974a3) {
        this.clientProvider = interfaceC83974a;
        this.interceptorProvider = interfaceC83974a2;
        this.endpointProvider = interfaceC83974a3;
    }

    public static ExpediaBookingsNetworkServiceModule_ProvideAbacusApiFactory create(InterfaceC83974a<OkHttpClient> interfaceC83974a, InterfaceC83974a<Interceptor> interfaceC83974a2, InterfaceC83974a<String> interfaceC83974a3) {
        return new ExpediaBookingsNetworkServiceModule_ProvideAbacusApiFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static AbacusApi provideAbacusApi(OkHttpClient okHttpClient, Interceptor interceptor, String str) {
        return (AbacusApi) C86010f.m270122e(ExpediaBookingsNetworkServiceModule.INSTANCE.provideAbacusApi(okHttpClient, interceptor, str));
    }

    @Override // xt3.InterfaceC83974a
    public AbacusApi get() {
        return provideAbacusApi(this.clientProvider.get(), this.interceptorProvider.get(), this.endpointProvider.get());
    }
}
