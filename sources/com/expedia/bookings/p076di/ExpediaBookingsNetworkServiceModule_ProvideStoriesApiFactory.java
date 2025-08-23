package com.expedia.bookings.p076di;

import com.expedia.bookings.stories.StoriesApi;
import okhttp3.OkHttpClient;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ExpediaBookingsNetworkServiceModule_ProvideStoriesApiFactory implements InterfaceC86007c<StoriesApi> {
    private final InterfaceC83974a<OkHttpClient> clientProvider;

    public ExpediaBookingsNetworkServiceModule_ProvideStoriesApiFactory(InterfaceC83974a<OkHttpClient> interfaceC83974a) {
        this.clientProvider = interfaceC83974a;
    }

    public static ExpediaBookingsNetworkServiceModule_ProvideStoriesApiFactory create(InterfaceC83974a<OkHttpClient> interfaceC83974a) {
        return new ExpediaBookingsNetworkServiceModule_ProvideStoriesApiFactory(interfaceC83974a);
    }

    public static StoriesApi provideStoriesApi(OkHttpClient okHttpClient) {
        return (StoriesApi) C86010f.m270122e(ExpediaBookingsNetworkServiceModule.INSTANCE.provideStoriesApi(okHttpClient));
    }

    @Override // xt3.InterfaceC83974a
    public StoriesApi get() {
        return provideStoriesApi(this.clientProvider.get());
    }
}
