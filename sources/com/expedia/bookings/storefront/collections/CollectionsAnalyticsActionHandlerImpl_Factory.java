package com.expedia.bookings.storefront.collections;

import com.expedia.analytics.legacy.AppAnalytics;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CollectionsAnalyticsActionHandlerImpl_Factory implements InterfaceC86007c<CollectionsAnalyticsActionHandlerImpl> {
    private final InterfaceC83974a<AppAnalytics> appAnalyticsProvider;

    public CollectionsAnalyticsActionHandlerImpl_Factory(InterfaceC83974a<AppAnalytics> interfaceC83974a) {
        this.appAnalyticsProvider = interfaceC83974a;
    }

    public static CollectionsAnalyticsActionHandlerImpl_Factory create(InterfaceC83974a<AppAnalytics> interfaceC83974a) {
        return new CollectionsAnalyticsActionHandlerImpl_Factory(interfaceC83974a);
    }

    public static CollectionsAnalyticsActionHandlerImpl newInstance(AppAnalytics appAnalytics) {
        return new CollectionsAnalyticsActionHandlerImpl(appAnalytics);
    }

    @Override // xt3.InterfaceC83974a
    public CollectionsAnalyticsActionHandlerImpl get() {
        return newInstance(this.appAnalyticsProvider.get());
    }
}
