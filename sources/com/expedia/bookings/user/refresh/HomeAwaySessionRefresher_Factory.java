package com.expedia.bookings.user.refresh;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.services.homeawaysessionrefresh.HomeAwaySessionRefreshService;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HomeAwaySessionRefresher_Factory implements InterfaceC86007c<HomeAwaySessionRefresher> {
    private final InterfaceC83974a<ProductFlavourFeatureConfig> featureConfigProvider;
    private final InterfaceC83974a<HomeAwaySessionRefreshService> homeAwaySessionRefreshServiceProvider;
    private final InterfaceC83974a<SystemEventLogger> loggerProvider;

    public HomeAwaySessionRefresher_Factory(InterfaceC83974a<HomeAwaySessionRefreshService> interfaceC83974a, InterfaceC83974a<SystemEventLogger> interfaceC83974a2, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a3) {
        this.homeAwaySessionRefreshServiceProvider = interfaceC83974a;
        this.loggerProvider = interfaceC83974a2;
        this.featureConfigProvider = interfaceC83974a3;
    }

    public static HomeAwaySessionRefresher_Factory create(InterfaceC83974a<HomeAwaySessionRefreshService> interfaceC83974a, InterfaceC83974a<SystemEventLogger> interfaceC83974a2, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a3) {
        return new HomeAwaySessionRefresher_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static HomeAwaySessionRefresher newInstance(HomeAwaySessionRefreshService homeAwaySessionRefreshService, SystemEventLogger systemEventLogger, ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        return new HomeAwaySessionRefresher(homeAwaySessionRefreshService, systemEventLogger, productFlavourFeatureConfig);
    }

    @Override // xt3.InterfaceC83974a
    public HomeAwaySessionRefresher get() {
        return newInstance(this.homeAwaySessionRefreshServiceProvider.get(), this.loggerProvider.get(), this.featureConfigProvider.get());
    }
}
