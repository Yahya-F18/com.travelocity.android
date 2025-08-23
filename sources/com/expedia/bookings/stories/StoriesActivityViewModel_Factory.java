package com.expedia.bookings.stories;

import com.expedia.bookings.androidcommon.stories.StoriesActivityTracking;
import com.expedia.bookings.androidcommon.stories.StoriesCache;
import com.expedia.bookings.androidcommon.videoplayer.PlayerListenerProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class StoriesActivityViewModel_Factory implements InterfaceC86007c<StoriesActivityViewModel> {
    private final InterfaceC83974a<StoriesCache> cacheProvider;
    private final InterfaceC83974a<StoryCTA> ctaProvider;
    private final InterfaceC83974a<PlayerListenerProvider> listenerProvider;
    private final InterfaceC83974a<StoriesRepo> repoProvider;
    private final InterfaceC83974a<StoreSwipeUseCase> storeSwipeUseCaseProvider;
    private final InterfaceC83974a<StoriesActivityTracking> trackingProvider;

    public StoriesActivityViewModel_Factory(InterfaceC83974a<StoriesRepo> interfaceC83974a, InterfaceC83974a<StoryCTA> interfaceC83974a2, InterfaceC83974a<StoriesActivityTracking> interfaceC83974a3, InterfaceC83974a<StoriesCache> interfaceC83974a4, InterfaceC83974a<PlayerListenerProvider> interfaceC83974a5, InterfaceC83974a<StoreSwipeUseCase> interfaceC83974a6) {
        this.repoProvider = interfaceC83974a;
        this.ctaProvider = interfaceC83974a2;
        this.trackingProvider = interfaceC83974a3;
        this.cacheProvider = interfaceC83974a4;
        this.listenerProvider = interfaceC83974a5;
        this.storeSwipeUseCaseProvider = interfaceC83974a6;
    }

    public static StoriesActivityViewModel_Factory create(InterfaceC83974a<StoriesRepo> interfaceC83974a, InterfaceC83974a<StoryCTA> interfaceC83974a2, InterfaceC83974a<StoriesActivityTracking> interfaceC83974a3, InterfaceC83974a<StoriesCache> interfaceC83974a4, InterfaceC83974a<PlayerListenerProvider> interfaceC83974a5, InterfaceC83974a<StoreSwipeUseCase> interfaceC83974a6) {
        return new StoriesActivityViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static StoriesActivityViewModel newInstance(StoriesRepo storiesRepo, StoryCTA storyCTA, StoriesActivityTracking storiesActivityTracking, StoriesCache storiesCache, PlayerListenerProvider playerListenerProvider, StoreSwipeUseCase storeSwipeUseCase) {
        return new StoriesActivityViewModel(storiesRepo, storyCTA, storiesActivityTracking, storiesCache, playerListenerProvider, storeSwipeUseCase);
    }

    @Override // xt3.InterfaceC83974a
    public StoriesActivityViewModel get() {
        return newInstance(this.repoProvider.get(), this.ctaProvider.get(), this.trackingProvider.get(), this.cacheProvider.get(), this.listenerProvider.get(), this.storeSwipeUseCaseProvider.get());
    }
}
