package com.expedia.bookings.tracking;

import android.content.Context;
import com.expedia.account.user.IUserStateManager;
import com.expedia.analytics.legacy.LegacyUISPrimeProvider;
import com.expedia.analytics.legacy.LoggingProvider;
import com.expedia.analytics.legacy.cesc.CESCTrackingUtil;
import com.expedia.analytics.legacy.omnitureData.OmnitureDataFactory;
import com.expedia.bookings.androidcommon.location.LocationProvider;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.p063eg.clickstream.Tracker;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class AppAnalyticsFactoryImpl_Factory implements InterfaceC86007c<AppAnalyticsFactoryImpl> {
    private final InterfaceC83974a<CESCTrackingUtil> cescTrackingUtilProvider;
    private final InterfaceC83974a<Tracker> clickStreamProvider;
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<LocationProvider> locationProvider;
    private final InterfaceC83974a<LoggingProvider> loggingProvider;
    private final InterfaceC83974a<OmnitureDataFactory> omnitureDataFactoryProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<LegacyUISPrimeProvider> uisPrimeProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> userAgentIdProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public AppAnalyticsFactoryImpl_Factory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<CESCTrackingUtil> interfaceC83974a2, InterfaceC83974a<PointOfSaleSource> interfaceC83974a3, InterfaceC83974a<IUserStateManager> interfaceC83974a4, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a5, InterfaceC83974a<LoggingProvider> interfaceC83974a6, InterfaceC83974a<LegacyUISPrimeProvider> interfaceC83974a7, InterfaceC83974a<Tracker> interfaceC83974a8, InterfaceC83974a<OmnitureDataFactory> interfaceC83974a9, InterfaceC83974a<LocationProvider> interfaceC83974a10, InterfaceC83974a<TnLEvaluator> interfaceC83974a11) {
        this.contextProvider = interfaceC83974a;
        this.cescTrackingUtilProvider = interfaceC83974a2;
        this.pointOfSaleSourceProvider = interfaceC83974a3;
        this.userStateManagerProvider = interfaceC83974a4;
        this.userAgentIdProvider = interfaceC83974a5;
        this.loggingProvider = interfaceC83974a6;
        this.uisPrimeProvider = interfaceC83974a7;
        this.clickStreamProvider = interfaceC83974a8;
        this.omnitureDataFactoryProvider = interfaceC83974a9;
        this.locationProvider = interfaceC83974a10;
        this.tnLEvaluatorProvider = interfaceC83974a11;
    }

    public static AppAnalyticsFactoryImpl_Factory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<CESCTrackingUtil> interfaceC83974a2, InterfaceC83974a<PointOfSaleSource> interfaceC83974a3, InterfaceC83974a<IUserStateManager> interfaceC83974a4, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a5, InterfaceC83974a<LoggingProvider> interfaceC83974a6, InterfaceC83974a<LegacyUISPrimeProvider> interfaceC83974a7, InterfaceC83974a<Tracker> interfaceC83974a8, InterfaceC83974a<OmnitureDataFactory> interfaceC83974a9, InterfaceC83974a<LocationProvider> interfaceC83974a10, InterfaceC83974a<TnLEvaluator> interfaceC83974a11) {
        return new AppAnalyticsFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11);
    }

    public static AppAnalyticsFactoryImpl newInstance(Context context, CESCTrackingUtil cESCTrackingUtil, PointOfSaleSource pointOfSaleSource, IUserStateManager iUserStateManager, DeviceUserAgentIdProvider deviceUserAgentIdProvider, LoggingProvider loggingProvider, LegacyUISPrimeProvider legacyUISPrimeProvider, Tracker tracker, OmnitureDataFactory omnitureDataFactory, LocationProvider locationProvider, TnLEvaluator tnLEvaluator) {
        return new AppAnalyticsFactoryImpl(context, cESCTrackingUtil, pointOfSaleSource, iUserStateManager, deviceUserAgentIdProvider, loggingProvider, legacyUISPrimeProvider, tracker, omnitureDataFactory, locationProvider, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public AppAnalyticsFactoryImpl get() {
        return newInstance(this.contextProvider.get(), this.cescTrackingUtilProvider.get(), this.pointOfSaleSourceProvider.get(), this.userStateManagerProvider.get(), this.userAgentIdProvider.get(), this.loggingProvider.get(), this.uisPrimeProvider.get(), this.clickStreamProvider.get(), this.omnitureDataFactoryProvider.get(), this.locationProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
