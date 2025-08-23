package com.expedia.bookings.p076di;

import com.expedia.bookings.stories.StoriesService;
import com.expedia.bookings.stories.StoriesServiceImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ExpediaBookingsNetworkServiceModule_ProvideStoriesServiceFactory implements InterfaceC86007c<StoriesService> {
    private final InterfaceC83974a<StoriesServiceImpl> implProvider;

    public ExpediaBookingsNetworkServiceModule_ProvideStoriesServiceFactory(InterfaceC83974a<StoriesServiceImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static ExpediaBookingsNetworkServiceModule_ProvideStoriesServiceFactory create(InterfaceC83974a<StoriesServiceImpl> interfaceC83974a) {
        return new ExpediaBookingsNetworkServiceModule_ProvideStoriesServiceFactory(interfaceC83974a);
    }

    public static StoriesService provideStoriesService(StoriesServiceImpl storiesServiceImpl) {
        return (StoriesService) C86010f.m270122e(ExpediaBookingsNetworkServiceModule.INSTANCE.provideStoriesService(storiesServiceImpl));
    }

    @Override // xt3.InterfaceC83974a
    public StoriesService get() {
        return provideStoriesService(this.implProvider.get());
    }
}
