package com.expedia.bookings.dagger;

import android.content.Context;
import com.google.android.libraries.places.api.net.PlacesClient;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkDataSourceModule_PlacesClientFactory implements InterfaceC86007c<PlacesClient> {
    private final InterfaceC83974a<Context> contextProvider;

    public NetworkDataSourceModule_PlacesClientFactory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static NetworkDataSourceModule_PlacesClientFactory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new NetworkDataSourceModule_PlacesClientFactory(interfaceC83974a);
    }

    public static PlacesClient placesClient(Context context) {
        return (PlacesClient) C86010f.m270122e(NetworkDataSourceModule.INSTANCE.placesClient(context));
    }

    @Override // xt3.InterfaceC83974a
    public PlacesClient get() {
        return placesClient(this.contextProvider.get());
    }
}
