package com.expedia.bookings.dagger;

import com.expedia.hotels.searchresults.tracking.RecentActivitiesAnalyticsHandler;
import com.expedia.hotels.searchresults.tracking.RecentActivitiesAnalyticsHandlerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideRecentActivitiesAnalyticsHandlerFactory implements InterfaceC86007c<RecentActivitiesAnalyticsHandler> {
    private final InterfaceC83974a<RecentActivitiesAnalyticsHandlerImpl> implProvider;
    private final HotelModule module;

    public HotelModule_ProvideRecentActivitiesAnalyticsHandlerFactory(HotelModule hotelModule, InterfaceC83974a<RecentActivitiesAnalyticsHandlerImpl> interfaceC83974a) {
        this.module = hotelModule;
        this.implProvider = interfaceC83974a;
    }

    public static HotelModule_ProvideRecentActivitiesAnalyticsHandlerFactory create(HotelModule hotelModule, InterfaceC83974a<RecentActivitiesAnalyticsHandlerImpl> interfaceC83974a) {
        return new HotelModule_ProvideRecentActivitiesAnalyticsHandlerFactory(hotelModule, interfaceC83974a);
    }

    public static RecentActivitiesAnalyticsHandler provideRecentActivitiesAnalyticsHandler(HotelModule hotelModule, RecentActivitiesAnalyticsHandlerImpl recentActivitiesAnalyticsHandlerImpl) {
        return (RecentActivitiesAnalyticsHandler) C86010f.m270122e(hotelModule.provideRecentActivitiesAnalyticsHandler(recentActivitiesAnalyticsHandlerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public RecentActivitiesAnalyticsHandler get() {
        return provideRecentActivitiesAnalyticsHandler(this.module, this.implProvider.get());
    }
}
