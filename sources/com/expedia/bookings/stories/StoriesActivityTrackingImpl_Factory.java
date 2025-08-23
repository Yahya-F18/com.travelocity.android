package com.expedia.bookings.stories;

import com.expedia.analytics.legacy.AppAnalytics;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class StoriesActivityTrackingImpl_Factory implements InterfaceC86007c<StoriesActivityTrackingImpl> {
    private final InterfaceC83974a<AppAnalytics> appAnalyticsProvider;
    private final InterfaceC83974a<StoriesImpressionProvider> impressionProvider;
    private final InterfaceC83974a<StoryCTA> storyCTAProvider;

    public StoriesActivityTrackingImpl_Factory(InterfaceC83974a<AppAnalytics> interfaceC83974a, InterfaceC83974a<StoriesImpressionProvider> interfaceC83974a2, InterfaceC83974a<StoryCTA> interfaceC83974a3) {
        this.appAnalyticsProvider = interfaceC83974a;
        this.impressionProvider = interfaceC83974a2;
        this.storyCTAProvider = interfaceC83974a3;
    }

    public static StoriesActivityTrackingImpl_Factory create(InterfaceC83974a<AppAnalytics> interfaceC83974a, InterfaceC83974a<StoriesImpressionProvider> interfaceC83974a2, InterfaceC83974a<StoryCTA> interfaceC83974a3) {
        return new StoriesActivityTrackingImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static StoriesActivityTrackingImpl newInstance(AppAnalytics appAnalytics, StoriesImpressionProvider storiesImpressionProvider, StoryCTA storyCTA) {
        return new StoriesActivityTrackingImpl(appAnalytics, storiesImpressionProvider, storyCTA);
    }

    @Override // xt3.InterfaceC83974a
    public StoriesActivityTrackingImpl get() {
        return newInstance(this.appAnalyticsProvider.get(), this.impressionProvider.get(), this.storyCTAProvider.get());
    }
}
