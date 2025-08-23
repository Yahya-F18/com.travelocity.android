package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.cookiemanagement.EGReadOnlyCookieJar;
import com.expedia.bookings.utils.OKHttpClientFactory;
import okhttp3.OkHttpClient;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkModule_ProvideTelemetryOkHttpClientFactory implements InterfaceC86007c<OkHttpClient> {
    private final InterfaceC83974a<EGReadOnlyCookieJar> cookieJarProvider;
    private final InterfaceC83974a<OKHttpClientFactory> okHttpClientFactoryProvider;

    public NetworkModule_ProvideTelemetryOkHttpClientFactory(InterfaceC83974a<OKHttpClientFactory> interfaceC83974a, InterfaceC83974a<EGReadOnlyCookieJar> interfaceC83974a2) {
        this.okHttpClientFactoryProvider = interfaceC83974a;
        this.cookieJarProvider = interfaceC83974a2;
    }

    public static NetworkModule_ProvideTelemetryOkHttpClientFactory create(InterfaceC83974a<OKHttpClientFactory> interfaceC83974a, InterfaceC83974a<EGReadOnlyCookieJar> interfaceC83974a2) {
        return new NetworkModule_ProvideTelemetryOkHttpClientFactory(interfaceC83974a, interfaceC83974a2);
    }

    public static OkHttpClient provideTelemetryOkHttpClient(OKHttpClientFactory oKHttpClientFactory, EGReadOnlyCookieJar eGReadOnlyCookieJar) {
        return (OkHttpClient) C86010f.m270122e(NetworkModule.INSTANCE.provideTelemetryOkHttpClient(oKHttpClientFactory, eGReadOnlyCookieJar));
    }

    @Override // xt3.InterfaceC83974a
    public OkHttpClient get() {
        return provideTelemetryOkHttpClient(this.okHttpClientFactoryProvider.get(), this.cookieJarProvider.get());
    }
}
