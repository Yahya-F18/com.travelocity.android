package com.expedia.bookings.dagger;

import com.expedia.bookings.deviceRegistry.DeviceRegistryApi;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideDeviceRegistryApiFactory implements InterfaceC86007c<DeviceRegistryApi> {
    private final InterfaceC83974a<OkHttpClient> clientProvider;
    private final InterfaceC83974a<String> endpointProvider;
    private final InterfaceC83974a<Interceptor> interceptorProvider;

    public AppModule_ProvideDeviceRegistryApiFactory(InterfaceC83974a<OkHttpClient> interfaceC83974a, InterfaceC83974a<Interceptor> interfaceC83974a2, InterfaceC83974a<String> interfaceC83974a3) {
        this.clientProvider = interfaceC83974a;
        this.interceptorProvider = interfaceC83974a2;
        this.endpointProvider = interfaceC83974a3;
    }

    public static AppModule_ProvideDeviceRegistryApiFactory create(InterfaceC83974a<OkHttpClient> interfaceC83974a, InterfaceC83974a<Interceptor> interfaceC83974a2, InterfaceC83974a<String> interfaceC83974a3) {
        return new AppModule_ProvideDeviceRegistryApiFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static DeviceRegistryApi provideDeviceRegistryApi(OkHttpClient okHttpClient, Interceptor interceptor, String str) {
        return (DeviceRegistryApi) C86010f.m270122e(AppModule.INSTANCE.provideDeviceRegistryApi(okHttpClient, interceptor, str));
    }

    @Override // xt3.InterfaceC83974a
    public DeviceRegistryApi get() {
        return provideDeviceRegistryApi(this.clientProvider.get(), this.interceptorProvider.get(), this.endpointProvider.get());
    }
}
