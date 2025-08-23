package com.expedia.bookings.engagement.google.dagger;

import com.expedia.bookings.engagement.google.images.GoogleEngageImageDownloader;
import com.expedia.bookings.server.EndpointProviderInterface;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class GoogleEngageModule_ProvideImageDownloaderFactory implements InterfaceC86007c<GoogleEngageImageDownloader> {
    private final InterfaceC83974a<OkHttpClient> clientProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<Retrofit.Builder> retrofitBuilderProvider;

    public GoogleEngageModule_ProvideImageDownloaderFactory(InterfaceC83974a<OkHttpClient> interfaceC83974a, InterfaceC83974a<Retrofit.Builder> interfaceC83974a2, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a3) {
        this.clientProvider = interfaceC83974a;
        this.retrofitBuilderProvider = interfaceC83974a2;
        this.endpointProvider = interfaceC83974a3;
    }

    public static GoogleEngageModule_ProvideImageDownloaderFactory create(InterfaceC83974a<OkHttpClient> interfaceC83974a, InterfaceC83974a<Retrofit.Builder> interfaceC83974a2, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a3) {
        return new GoogleEngageModule_ProvideImageDownloaderFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static GoogleEngageImageDownloader provideImageDownloader(OkHttpClient okHttpClient, Retrofit.Builder builder, EndpointProviderInterface endpointProviderInterface) {
        return (GoogleEngageImageDownloader) C86010f.m270122e(GoogleEngageModule.INSTANCE.provideImageDownloader(okHttpClient, builder, endpointProviderInterface));
    }

    @Override // xt3.InterfaceC83974a
    public GoogleEngageImageDownloader get() {
        return provideImageDownloader(this.clientProvider.get(), this.retrofitBuilderProvider.get(), this.endpointProvider.get());
    }
}
