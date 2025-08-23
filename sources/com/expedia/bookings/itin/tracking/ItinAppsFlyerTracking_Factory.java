package com.expedia.bookings.itin.tracking;

import com.expedia.account.user.IUserStateManager;
import com.expedia.analytics.appsflyer.AppsFlyerEventTracking;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.egTrueValue.EGTrueValueService;
import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinAppsFlyerTracking_Factory implements InterfaceC86007c<ItinAppsFlyerTracking> {
    private final InterfaceC83974a<AppsFlyerEventTracking> appsFlyerEventTrackingProvider;
    private final InterfaceC83974a<InterfaceC84103o0> coroutineScopeProvider;
    private final InterfaceC83974a<EGTrueValueService> egTrueValueServiceProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public ItinAppsFlyerTracking_Factory(InterfaceC83974a<AppsFlyerEventTracking> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2, InterfaceC83974a<EGTrueValueService> interfaceC83974a3, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a4, InterfaceC83974a<IUserStateManager> interfaceC83974a5) {
        this.appsFlyerEventTrackingProvider = interfaceC83974a;
        this.pointOfSaleSourceProvider = interfaceC83974a2;
        this.egTrueValueServiceProvider = interfaceC83974a3;
        this.coroutineScopeProvider = interfaceC83974a4;
        this.userStateManagerProvider = interfaceC83974a5;
    }

    public static ItinAppsFlyerTracking_Factory create(InterfaceC83974a<AppsFlyerEventTracking> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2, InterfaceC83974a<EGTrueValueService> interfaceC83974a3, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a4, InterfaceC83974a<IUserStateManager> interfaceC83974a5) {
        return new ItinAppsFlyerTracking_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static ItinAppsFlyerTracking newInstance(AppsFlyerEventTracking appsFlyerEventTracking, PointOfSaleSource pointOfSaleSource, EGTrueValueService eGTrueValueService, InterfaceC84103o0 interfaceC84103o0, IUserStateManager iUserStateManager) {
        return new ItinAppsFlyerTracking(appsFlyerEventTracking, pointOfSaleSource, eGTrueValueService, interfaceC84103o0, iUserStateManager);
    }

    @Override // xt3.InterfaceC83974a
    public ItinAppsFlyerTracking get() {
        return newInstance(this.appsFlyerEventTrackingProvider.get(), this.pointOfSaleSourceProvider.get(), this.egTrueValueServiceProvider.get(), this.coroutineScopeProvider.get(), this.userStateManagerProvider.get());
    }
}
