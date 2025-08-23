package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.stories.StoriesCache;
import com.expedia.bookings.androidcommon.stories.StoriesCacheImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideStoriesCacheFactory implements InterfaceC86007c<StoriesCache> {
    private final InterfaceC83974a<StoriesCacheImpl> implProvider;

    public AppModule_ProvideStoriesCacheFactory(InterfaceC83974a<StoriesCacheImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideStoriesCacheFactory create(InterfaceC83974a<StoriesCacheImpl> interfaceC83974a) {
        return new AppModule_ProvideStoriesCacheFactory(interfaceC83974a);
    }

    public static StoriesCache provideStoriesCache(StoriesCacheImpl storiesCacheImpl) {
        return (StoriesCache) C86010f.m270122e(AppModule.INSTANCE.provideStoriesCache(storiesCacheImpl));
    }

    @Override // xt3.InterfaceC83974a
    public StoriesCache get() {
        return provideStoriesCache(this.implProvider.get());
    }
}
