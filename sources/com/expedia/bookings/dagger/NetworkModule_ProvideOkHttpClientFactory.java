package com.expedia.bookings.dagger;

import com.expedia.bookings.utils.OKHttpClientFactory;
import okhttp3.OkHttpClient;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkModule_ProvideOkHttpClientFactory implements InterfaceC86007c<OkHttpClient> {
    private final InterfaceC83974a<OKHttpClientFactory> okHttpClientFactoryProvider;

    public NetworkModule_ProvideOkHttpClientFactory(InterfaceC83974a<OKHttpClientFactory> interfaceC83974a) {
        this.okHttpClientFactoryProvider = interfaceC83974a;
    }

    public static NetworkModule_ProvideOkHttpClientFactory create(InterfaceC83974a<OKHttpClientFactory> interfaceC83974a) {
        return new NetworkModule_ProvideOkHttpClientFactory(interfaceC83974a);
    }

    public static OkHttpClient provideOkHttpClient(OKHttpClientFactory oKHttpClientFactory) {
        return (OkHttpClient) C86010f.m270122e(NetworkModule.INSTANCE.provideOkHttpClient(oKHttpClientFactory));
    }

    @Override // xt3.InterfaceC83974a
    public OkHttpClient get() {
        return provideOkHttpClient(this.okHttpClientFactoryProvider.get());
    }
}
