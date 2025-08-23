package com.expedia.bookings.dagger;

import com.expedia.bookings.services.GrowthDecryptIdApi;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkDataSourceModule_GrowthDecryptTripIdApiFactory implements InterfaceC86007c<GrowthDecryptIdApi> {
    private final InterfaceC83974a<String> endpointProvider;
    private final InterfaceC83974a<Interceptor> interceptorProvider;
    private final InterfaceC83974a<OkHttpClient> okHttpClientProvider;

    public NetworkDataSourceModule_GrowthDecryptTripIdApiFactory(InterfaceC83974a<String> interfaceC83974a, InterfaceC83974a<Interceptor> interfaceC83974a2, InterfaceC83974a<OkHttpClient> interfaceC83974a3) {
        this.endpointProvider = interfaceC83974a;
        this.interceptorProvider = interfaceC83974a2;
        this.okHttpClientProvider = interfaceC83974a3;
    }

    public static NetworkDataSourceModule_GrowthDecryptTripIdApiFactory create(InterfaceC83974a<String> interfaceC83974a, InterfaceC83974a<Interceptor> interfaceC83974a2, InterfaceC83974a<OkHttpClient> interfaceC83974a3) {
        return new NetworkDataSourceModule_GrowthDecryptTripIdApiFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static GrowthDecryptIdApi growthDecryptTripIdApi(String str, Interceptor interceptor, OkHttpClient okHttpClient) {
        return (GrowthDecryptIdApi) C86010f.m270122e(NetworkDataSourceModule.INSTANCE.growthDecryptTripIdApi(str, interceptor, okHttpClient));
    }

    @Override // xt3.InterfaceC83974a
    public GrowthDecryptIdApi get() {
        return growthDecryptTripIdApi(this.endpointProvider.get(), this.interceptorProvider.get(), this.okHttpClientProvider.get());
    }
}
