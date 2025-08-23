package com.expedia.hotels.searchresults.tracking;

import com.expedia.analytics.legacy.AppAnalytics;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class RecentActivitiesAnalyticsHandlerImpl_Factory implements InterfaceC86007c<RecentActivitiesAnalyticsHandlerImpl> {
    private final InterfaceC83974a<AppAnalytics> appAnalyticsProvider;

    public RecentActivitiesAnalyticsHandlerImpl_Factory(InterfaceC83974a<AppAnalytics> interfaceC83974a) {
        this.appAnalyticsProvider = interfaceC83974a;
    }

    public static RecentActivitiesAnalyticsHandlerImpl_Factory create(InterfaceC83974a<AppAnalytics> interfaceC83974a) {
        return new RecentActivitiesAnalyticsHandlerImpl_Factory(interfaceC83974a);
    }

    public static RecentActivitiesAnalyticsHandlerImpl newInstance(AppAnalytics appAnalytics) {
        return new RecentActivitiesAnalyticsHandlerImpl(appAnalytics);
    }

    @Override // xt3.InterfaceC83974a
    public RecentActivitiesAnalyticsHandlerImpl get() {
        return newInstance(this.appAnalyticsProvider.get());
    }
}
