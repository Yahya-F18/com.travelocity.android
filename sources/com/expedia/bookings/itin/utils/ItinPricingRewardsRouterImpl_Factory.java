package com.expedia.bookings.itin.utils;

import com.expedia.bookings.itin.utils.navigation.ItinActivityLauncher;
import com.expedia.bookings.itin.utils.navigation.ItinProductFinder;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinPricingRewardsRouterImpl_Factory implements InterfaceC86007c<ItinPricingRewardsRouterImpl> {
    private final InterfaceC83974a<ItinActivityLauncher> itinActivityLauncherProvider;
    private final InterfaceC83974a<ItinProductFinder> productFinderProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;

    public ItinPricingRewardsRouterImpl_Factory(InterfaceC83974a<ItinActivityLauncher> interfaceC83974a, InterfaceC83974a<ItinProductFinder> interfaceC83974a2, InterfaceC83974a<SystemEventLogger> interfaceC83974a3) {
        this.itinActivityLauncherProvider = interfaceC83974a;
        this.productFinderProvider = interfaceC83974a2;
        this.systemEventLoggerProvider = interfaceC83974a3;
    }

    public static ItinPricingRewardsRouterImpl_Factory create(InterfaceC83974a<ItinActivityLauncher> interfaceC83974a, InterfaceC83974a<ItinProductFinder> interfaceC83974a2, InterfaceC83974a<SystemEventLogger> interfaceC83974a3) {
        return new ItinPricingRewardsRouterImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static ItinPricingRewardsRouterImpl newInstance(ItinActivityLauncher itinActivityLauncher, ItinProductFinder itinProductFinder, SystemEventLogger systemEventLogger) {
        return new ItinPricingRewardsRouterImpl(itinActivityLauncher, itinProductFinder, systemEventLogger);
    }

    @Override // xt3.InterfaceC83974a
    public ItinPricingRewardsRouterImpl get() {
        return newInstance(this.itinActivityLauncherProvider.get(), this.productFinderProvider.get(), this.systemEventLoggerProvider.get());
    }
}
