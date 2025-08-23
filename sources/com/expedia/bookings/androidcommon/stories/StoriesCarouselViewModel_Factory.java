package com.expedia.bookings.androidcommon.stories;

import com.expedia.bookings.androidcommon.videoplayer.PlayerListenerProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class StoriesCarouselViewModel_Factory implements InterfaceC86007c<StoriesCarouselViewModel> {
    private final InterfaceC83974a<PlayerListenerProvider> listenerProvider;

    public StoriesCarouselViewModel_Factory(InterfaceC83974a<PlayerListenerProvider> interfaceC83974a) {
        this.listenerProvider = interfaceC83974a;
    }

    public static StoriesCarouselViewModel_Factory create(InterfaceC83974a<PlayerListenerProvider> interfaceC83974a) {
        return new StoriesCarouselViewModel_Factory(interfaceC83974a);
    }

    public static StoriesCarouselViewModel newInstance(PlayerListenerProvider playerListenerProvider) {
        return new StoriesCarouselViewModel(playerListenerProvider);
    }

    @Override // xt3.InterfaceC83974a
    public StoriesCarouselViewModel get() {
        return newInstance(this.listenerProvider.get());
    }
}
