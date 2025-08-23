package com.expedia.bookings.storefront.categoricalrecommendations;

import com.expedia.analytics.legacy.AppAnalytics;
import r02.InterfaceC63523d;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CategoricalRecommendationsAnalyticsActionHandlerImpl_Factory implements InterfaceC86007c<CategoricalRecommendationsAnalyticsActionHandlerImpl> {
    private final InterfaceC83974a<AppAnalytics> appAnalyticsProvider;
    private final InterfaceC83974a<InterfaceC63523d> eventMapperProvider;

    public CategoricalRecommendationsAnalyticsActionHandlerImpl_Factory(InterfaceC83974a<AppAnalytics> interfaceC83974a, InterfaceC83974a<InterfaceC63523d> interfaceC83974a2) {
        this.appAnalyticsProvider = interfaceC83974a;
        this.eventMapperProvider = interfaceC83974a2;
    }

    public static CategoricalRecommendationsAnalyticsActionHandlerImpl_Factory create(InterfaceC83974a<AppAnalytics> interfaceC83974a, InterfaceC83974a<InterfaceC63523d> interfaceC83974a2) {
        return new CategoricalRecommendationsAnalyticsActionHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static CategoricalRecommendationsAnalyticsActionHandlerImpl newInstance(AppAnalytics appAnalytics, InterfaceC63523d interfaceC63523d) {
        return new CategoricalRecommendationsAnalyticsActionHandlerImpl(appAnalytics, interfaceC63523d);
    }

    @Override // xt3.InterfaceC83974a
    public CategoricalRecommendationsAnalyticsActionHandlerImpl get() {
        return newInstance(this.appAnalyticsProvider.get(), this.eventMapperProvider.get());
    }
}
