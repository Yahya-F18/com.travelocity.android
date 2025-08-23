package com.expedia.packages.hotels.results;

import com.expedia.hotels.searchresults.tracking.RecentActivitiesAnalyticsHandler;
import com.expedia.hotels.searchresults.tracking.RecentActivitiesAnalyticsHandlerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.hotels.results.PackagesHotelFragmentModule_RecentActivitiesAnalyticsHandlerFactory */
/* loaded from: classes6.dex */
public final class C16528x971beac2 implements InterfaceC86007c<RecentActivitiesAnalyticsHandler> {
    private final InterfaceC83974a<RecentActivitiesAnalyticsHandlerImpl> implProvider;
    private final PackagesHotelFragmentModule module;

    public C16528x971beac2(PackagesHotelFragmentModule packagesHotelFragmentModule, InterfaceC83974a<RecentActivitiesAnalyticsHandlerImpl> interfaceC83974a) {
        this.module = packagesHotelFragmentModule;
        this.implProvider = interfaceC83974a;
    }

    public static C16528x971beac2 create(PackagesHotelFragmentModule packagesHotelFragmentModule, InterfaceC83974a<RecentActivitiesAnalyticsHandlerImpl> interfaceC83974a) {
        return new C16528x971beac2(packagesHotelFragmentModule, interfaceC83974a);
    }

    public static RecentActivitiesAnalyticsHandler recentActivitiesAnalyticsHandler(PackagesHotelFragmentModule packagesHotelFragmentModule, RecentActivitiesAnalyticsHandlerImpl recentActivitiesAnalyticsHandlerImpl) {
        return (RecentActivitiesAnalyticsHandler) C86010f.m270122e(packagesHotelFragmentModule.recentActivitiesAnalyticsHandler(recentActivitiesAnalyticsHandlerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public RecentActivitiesAnalyticsHandler get() {
        return recentActivitiesAnalyticsHandler(this.module, this.implProvider.get());
    }
}
