package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.typeahead.googlesuggestions.repo.GooglePlacesDataSource;
import com.google.android.libraries.places.api.net.PlacesClient;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkDataSourceModule_ProvideGooglePlacesDataSourceFactory implements InterfaceC86007c<GooglePlacesDataSource> {
    private final InterfaceC83974a<PlacesClient> placesClientProvider;

    public NetworkDataSourceModule_ProvideGooglePlacesDataSourceFactory(InterfaceC83974a<PlacesClient> interfaceC83974a) {
        this.placesClientProvider = interfaceC83974a;
    }

    public static NetworkDataSourceModule_ProvideGooglePlacesDataSourceFactory create(InterfaceC83974a<PlacesClient> interfaceC83974a) {
        return new NetworkDataSourceModule_ProvideGooglePlacesDataSourceFactory(interfaceC83974a);
    }

    public static GooglePlacesDataSource provideGooglePlacesDataSource(PlacesClient placesClient) {
        return (GooglePlacesDataSource) C86010f.m270122e(NetworkDataSourceModule.INSTANCE.provideGooglePlacesDataSource(placesClient));
    }

    @Override // xt3.InterfaceC83974a
    public GooglePlacesDataSource get() {
        return provideGooglePlacesDataSource(this.placesClientProvider.get());
    }
}
