package com.expedia.bookings.dagger;

import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.shopping.repository.suggestions.datasource.network.GooglePlacesService;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkDataSourceModule_ProvideGooglePlacesServiceFactory implements InterfaceC86007c<GooglePlacesService> {
    private final InterfaceC83974a<Retrofit.Builder> builderProvider;
    private final InterfaceC83974a<OkHttpClient> clientProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;

    public NetworkDataSourceModule_ProvideGooglePlacesServiceFactory(InterfaceC83974a<Retrofit.Builder> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<OkHttpClient> interfaceC83974a3) {
        this.builderProvider = interfaceC83974a;
        this.endpointProvider = interfaceC83974a2;
        this.clientProvider = interfaceC83974a3;
    }

    public static NetworkDataSourceModule_ProvideGooglePlacesServiceFactory create(InterfaceC83974a<Retrofit.Builder> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<OkHttpClient> interfaceC83974a3) {
        return new NetworkDataSourceModule_ProvideGooglePlacesServiceFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static GooglePlacesService provideGooglePlacesService(Retrofit.Builder builder, EndpointProviderInterface endpointProviderInterface, OkHttpClient okHttpClient) {
        return (GooglePlacesService) C86010f.m270122e(NetworkDataSourceModule.INSTANCE.provideGooglePlacesService(builder, endpointProviderInterface, okHttpClient));
    }

    @Override // xt3.InterfaceC83974a
    public GooglePlacesService get() {
        return provideGooglePlacesService(this.builderProvider.get(), this.endpointProvider.get(), this.clientProvider.get());
    }
}
