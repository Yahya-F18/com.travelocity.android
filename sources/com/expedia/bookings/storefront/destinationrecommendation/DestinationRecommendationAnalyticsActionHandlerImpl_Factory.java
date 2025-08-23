package com.expedia.bookings.storefront.destinationrecommendation;

import com.expedia.analytics.legacy.AppAnalytics;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class DestinationRecommendationAnalyticsActionHandlerImpl_Factory implements InterfaceC86007c<DestinationRecommendationAnalyticsActionHandlerImpl> {
    private final InterfaceC83974a<AppAnalytics> appAnalyticsProvider;

    public DestinationRecommendationAnalyticsActionHandlerImpl_Factory(InterfaceC83974a<AppAnalytics> interfaceC83974a) {
        this.appAnalyticsProvider = interfaceC83974a;
    }

    public static DestinationRecommendationAnalyticsActionHandlerImpl_Factory create(InterfaceC83974a<AppAnalytics> interfaceC83974a) {
        return new DestinationRecommendationAnalyticsActionHandlerImpl_Factory(interfaceC83974a);
    }

    public static DestinationRecommendationAnalyticsActionHandlerImpl newInstance(AppAnalytics appAnalytics) {
        return new DestinationRecommendationAnalyticsActionHandlerImpl(appAnalytics);
    }

    @Override // xt3.InterfaceC83974a
    public DestinationRecommendationAnalyticsActionHandlerImpl get() {
        return newInstance(this.appAnalyticsProvider.get());
    }
}
