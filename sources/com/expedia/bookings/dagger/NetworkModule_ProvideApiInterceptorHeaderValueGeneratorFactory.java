package com.expedia.bookings.dagger;

import com.expedia.bookings.platformfeatures.user.ApiInterceptorHeaderValueGenerator;
import com.expedia.bookings.utils.ApiInterceptorHeaderValueGeneratorImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkModule_ProvideApiInterceptorHeaderValueGeneratorFactory implements InterfaceC86007c<ApiInterceptorHeaderValueGenerator> {
    private final InterfaceC83974a<ApiInterceptorHeaderValueGeneratorImpl> implProvider;

    public NetworkModule_ProvideApiInterceptorHeaderValueGeneratorFactory(InterfaceC83974a<ApiInterceptorHeaderValueGeneratorImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static NetworkModule_ProvideApiInterceptorHeaderValueGeneratorFactory create(InterfaceC83974a<ApiInterceptorHeaderValueGeneratorImpl> interfaceC83974a) {
        return new NetworkModule_ProvideApiInterceptorHeaderValueGeneratorFactory(interfaceC83974a);
    }

    public static ApiInterceptorHeaderValueGenerator provideApiInterceptorHeaderValueGenerator(ApiInterceptorHeaderValueGeneratorImpl apiInterceptorHeaderValueGeneratorImpl) {
        return (ApiInterceptorHeaderValueGenerator) C86010f.m270122e(NetworkModule.INSTANCE.provideApiInterceptorHeaderValueGenerator(apiInterceptorHeaderValueGeneratorImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ApiInterceptorHeaderValueGenerator get() {
        return provideApiInterceptorHeaderValueGenerator(this.implProvider.get());
    }
}
