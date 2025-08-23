package com.expedia.bookings.stories;

import com.expedia.analytics.legacy.AppAnalytics;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class StoriesCarouselTrackingImpl_Factory implements InterfaceC86007c<StoriesCarouselTrackingImpl> {
    private final InterfaceC83974a<AppAnalytics> appAnalyticsProvider;

    public StoriesCarouselTrackingImpl_Factory(InterfaceC83974a<AppAnalytics> interfaceC83974a) {
        this.appAnalyticsProvider = interfaceC83974a;
    }

    public static StoriesCarouselTrackingImpl_Factory create(InterfaceC83974a<AppAnalytics> interfaceC83974a) {
        return new StoriesCarouselTrackingImpl_Factory(interfaceC83974a);
    }

    public static StoriesCarouselTrackingImpl newInstance(AppAnalytics appAnalytics) {
        return new StoriesCarouselTrackingImpl(appAnalytics);
    }

    @Override // xt3.InterfaceC83974a
    public StoriesCarouselTrackingImpl get() {
        return newInstance(this.appAnalyticsProvider.get());
    }
}
