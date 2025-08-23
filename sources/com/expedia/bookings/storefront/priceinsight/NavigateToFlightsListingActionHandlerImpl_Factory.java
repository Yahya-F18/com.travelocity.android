package com.expedia.bookings.storefront.priceinsight;

import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.androidcommon.navigation.DeepLinkIntentFactory;
import com.expedia.bookings.androidcommon.utils.UriProvider;
import com.expedia.flights.results.priceInsights.tracking.PriceInsightHSTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class NavigateToFlightsListingActionHandlerImpl_Factory implements InterfaceC86007c<NavigateToFlightsListingActionHandlerImpl> {
    private final InterfaceC83974a<DeepLinkIntentFactory> deepLinkIntentFactoryProvider;
    private final InterfaceC83974a<AnalyticsLogger> loggerProvider;
    private final InterfaceC83974a<PriceInsightHSTracking> priceInsightHSTrackingProvider;
    private final InterfaceC83974a<UriProvider> uriProvider;

    public NavigateToFlightsListingActionHandlerImpl_Factory(InterfaceC83974a<UriProvider> interfaceC83974a, InterfaceC83974a<DeepLinkIntentFactory> interfaceC83974a2, InterfaceC83974a<AnalyticsLogger> interfaceC83974a3, InterfaceC83974a<PriceInsightHSTracking> interfaceC83974a4) {
        this.uriProvider = interfaceC83974a;
        this.deepLinkIntentFactoryProvider = interfaceC83974a2;
        this.loggerProvider = interfaceC83974a3;
        this.priceInsightHSTrackingProvider = interfaceC83974a4;
    }

    public static NavigateToFlightsListingActionHandlerImpl_Factory create(InterfaceC83974a<UriProvider> interfaceC83974a, InterfaceC83974a<DeepLinkIntentFactory> interfaceC83974a2, InterfaceC83974a<AnalyticsLogger> interfaceC83974a3, InterfaceC83974a<PriceInsightHSTracking> interfaceC83974a4) {
        return new NavigateToFlightsListingActionHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static NavigateToFlightsListingActionHandlerImpl newInstance(UriProvider uriProvider, DeepLinkIntentFactory deepLinkIntentFactory, AnalyticsLogger analyticsLogger, PriceInsightHSTracking priceInsightHSTracking) {
        return new NavigateToFlightsListingActionHandlerImpl(uriProvider, deepLinkIntentFactory, analyticsLogger, priceInsightHSTracking);
    }

    @Override // xt3.InterfaceC83974a
    public NavigateToFlightsListingActionHandlerImpl get() {
        return newInstance(this.uriProvider.get(), this.deepLinkIntentFactoryProvider.get(), this.loggerProvider.get(), this.priceInsightHSTrackingProvider.get());
    }
}
