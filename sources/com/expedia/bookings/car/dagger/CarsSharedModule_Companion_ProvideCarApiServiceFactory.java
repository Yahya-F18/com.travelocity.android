package com.expedia.bookings.car.dagger;

import com.expedia.cars.network.carapi.service.CarApiService;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CarsSharedModule_Companion_ProvideCarApiServiceFactory implements InterfaceC86007c<CarApiService> {
    private final InterfaceC83974a<Interceptor> interceptorProvider;
    private final InterfaceC83974a<OkHttpClient> okHttpClientProvider;

    public CarsSharedModule_Companion_ProvideCarApiServiceFactory(InterfaceC83974a<Interceptor> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2) {
        this.interceptorProvider = interfaceC83974a;
        this.okHttpClientProvider = interfaceC83974a2;
    }

    public static CarsSharedModule_Companion_ProvideCarApiServiceFactory create(InterfaceC83974a<Interceptor> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2) {
        return new CarsSharedModule_Companion_ProvideCarApiServiceFactory(interfaceC83974a, interfaceC83974a2);
    }

    public static CarApiService provideCarApiService(Interceptor interceptor, OkHttpClient okHttpClient) {
        return (CarApiService) C86010f.m270122e(CarsSharedModule.INSTANCE.provideCarApiService(interceptor, okHttpClient));
    }

    @Override // xt3.InterfaceC83974a
    public CarApiService get() {
        return provideCarApiService(this.interceptorProvider.get(), this.okHttpClientProvider.get());
    }
}
