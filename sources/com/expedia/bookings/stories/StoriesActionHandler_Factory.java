package com.expedia.bookings.stories;

import com.expedia.bookings.androidcommon.stories.StoriesCarouselTracking;
import com.expedia.bookings.utils.intent.EGIntentFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class StoriesActionHandler_Factory implements InterfaceC86007c<StoriesActionHandler> {
    private final InterfaceC83974a<EGIntentFactory> intentFactoryProvider;
    private final InterfaceC83974a<StoriesCarouselTracking> storiesTrackingProvider;

    public StoriesActionHandler_Factory(InterfaceC83974a<EGIntentFactory> interfaceC83974a, InterfaceC83974a<StoriesCarouselTracking> interfaceC83974a2) {
        this.intentFactoryProvider = interfaceC83974a;
        this.storiesTrackingProvider = interfaceC83974a2;
    }

    public static StoriesActionHandler_Factory create(InterfaceC83974a<EGIntentFactory> interfaceC83974a, InterfaceC83974a<StoriesCarouselTracking> interfaceC83974a2) {
        return new StoriesActionHandler_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static StoriesActionHandler newInstance(EGIntentFactory eGIntentFactory, StoriesCarouselTracking storiesCarouselTracking) {
        return new StoriesActionHandler(eGIntentFactory, storiesCarouselTracking);
    }

    @Override // xt3.InterfaceC83974a
    public StoriesActionHandler get() {
        return newInstance(this.intentFactoryProvider.get(), this.storiesTrackingProvider.get());
    }
}
