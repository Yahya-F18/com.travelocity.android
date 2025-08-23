package com.expedia.bookings.storefront.recommendations;

import com.expedia.analytics.legacy.AppAnalytics;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class OffersRecommendationAnalyticsActionHandlerImpl_Factory implements InterfaceC86007c<OffersRecommendationAnalyticsActionHandlerImpl> {
    private final InterfaceC83974a<AppAnalytics> appAnalyticsProvider;

    public OffersRecommendationAnalyticsActionHandlerImpl_Factory(InterfaceC83974a<AppAnalytics> interfaceC83974a) {
        this.appAnalyticsProvider = interfaceC83974a;
    }

    public static OffersRecommendationAnalyticsActionHandlerImpl_Factory create(InterfaceC83974a<AppAnalytics> interfaceC83974a) {
        return new OffersRecommendationAnalyticsActionHandlerImpl_Factory(interfaceC83974a);
    }

    public static OffersRecommendationAnalyticsActionHandlerImpl newInstance(AppAnalytics appAnalytics) {
        return new OffersRecommendationAnalyticsActionHandlerImpl(appAnalytics);
    }

    @Override // xt3.InterfaceC83974a
    public OffersRecommendationAnalyticsActionHandlerImpl get() {
        return newInstance(this.appAnalyticsProvider.get());
    }
}
