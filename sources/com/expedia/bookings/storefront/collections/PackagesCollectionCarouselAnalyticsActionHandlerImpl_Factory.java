package com.expedia.bookings.storefront.collections;

import com.expedia.analytics.legacy.AppAnalytics;
import r02.InterfaceC63523d;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class PackagesCollectionCarouselAnalyticsActionHandlerImpl_Factory implements InterfaceC86007c<PackagesCollectionCarouselAnalyticsActionHandlerImpl> {
    private final InterfaceC83974a<AppAnalytics> appAnalyticsProvider;
    private final InterfaceC83974a<InterfaceC63523d> eventMapperProvider;

    public PackagesCollectionCarouselAnalyticsActionHandlerImpl_Factory(InterfaceC83974a<AppAnalytics> interfaceC83974a, InterfaceC83974a<InterfaceC63523d> interfaceC83974a2) {
        this.appAnalyticsProvider = interfaceC83974a;
        this.eventMapperProvider = interfaceC83974a2;
    }

    public static PackagesCollectionCarouselAnalyticsActionHandlerImpl_Factory create(InterfaceC83974a<AppAnalytics> interfaceC83974a, InterfaceC83974a<InterfaceC63523d> interfaceC83974a2) {
        return new PackagesCollectionCarouselAnalyticsActionHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static PackagesCollectionCarouselAnalyticsActionHandlerImpl newInstance(AppAnalytics appAnalytics, InterfaceC63523d interfaceC63523d) {
        return new PackagesCollectionCarouselAnalyticsActionHandlerImpl(appAnalytics, interfaceC63523d);
    }

    @Override // xt3.InterfaceC83974a
    public PackagesCollectionCarouselAnalyticsActionHandlerImpl get() {
        return newInstance(this.appAnalyticsProvider.get(), this.eventMapperProvider.get());
    }
}
