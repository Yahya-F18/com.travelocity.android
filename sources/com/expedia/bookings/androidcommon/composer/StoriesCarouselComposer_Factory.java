package com.expedia.bookings.androidcommon.composer;

import com.expedia.bookings.androidcommon.stories.StoriesCache;
import com.expedia.bookings.androidcommon.stories.StoriesCarouselViewModel;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class StoriesCarouselComposer_Factory implements InterfaceC86007c<StoriesCarouselComposer> {
    private final InterfaceC83974a<StoriesCache> cacheProvider;
    private final InterfaceC83974a<StoriesCarouselViewModel> viewModelProvider;

    public StoriesCarouselComposer_Factory(InterfaceC83974a<StoriesCache> interfaceC83974a, InterfaceC83974a<StoriesCarouselViewModel> interfaceC83974a2) {
        this.cacheProvider = interfaceC83974a;
        this.viewModelProvider = interfaceC83974a2;
    }

    public static StoriesCarouselComposer_Factory create(InterfaceC83974a<StoriesCache> interfaceC83974a, InterfaceC83974a<StoriesCarouselViewModel> interfaceC83974a2) {
        return new StoriesCarouselComposer_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static StoriesCarouselComposer newInstance(StoriesCache storiesCache, InterfaceC83974a<StoriesCarouselViewModel> interfaceC83974a) {
        return new StoriesCarouselComposer(storiesCache, interfaceC83974a);
    }

    @Override // xt3.InterfaceC83974a
    public StoriesCarouselComposer get() {
        return newInstance(this.cacheProvider.get(), this.viewModelProvider);
    }
}
