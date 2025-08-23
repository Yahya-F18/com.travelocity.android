package com.expedia.bookings.loyalty.onboarding.onboardinglogger;

import com.expedia.bookings.data.pos.PointOfSaleProvider;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.tnl.TnLExperimentCache;
import com.expedia.bookings.utils.BrandNameProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class OnboardingSplunkLogger_Factory implements InterfaceC86007c<OnboardingSplunkLogger> {
    private final InterfaceC83974a<BrandNameProvider> brandNameProvider;
    private final InterfaceC83974a<PointOfSaleProvider> posProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<TnLExperimentCache> tnLExperimentCacheProvider;

    public OnboardingSplunkLogger_Factory(InterfaceC83974a<SystemEventLogger> interfaceC83974a, InterfaceC83974a<PointOfSaleProvider> interfaceC83974a2, InterfaceC83974a<BrandNameProvider> interfaceC83974a3, InterfaceC83974a<TnLExperimentCache> interfaceC83974a4) {
        this.systemEventLoggerProvider = interfaceC83974a;
        this.posProvider = interfaceC83974a2;
        this.brandNameProvider = interfaceC83974a3;
        this.tnLExperimentCacheProvider = interfaceC83974a4;
    }

    public static OnboardingSplunkLogger_Factory create(InterfaceC83974a<SystemEventLogger> interfaceC83974a, InterfaceC83974a<PointOfSaleProvider> interfaceC83974a2, InterfaceC83974a<BrandNameProvider> interfaceC83974a3, InterfaceC83974a<TnLExperimentCache> interfaceC83974a4) {
        return new OnboardingSplunkLogger_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static OnboardingSplunkLogger newInstance(SystemEventLogger systemEventLogger, PointOfSaleProvider pointOfSaleProvider, BrandNameProvider brandNameProvider, TnLExperimentCache tnLExperimentCache) {
        return new OnboardingSplunkLogger(systemEventLogger, pointOfSaleProvider, brandNameProvider, tnLExperimentCache);
    }

    @Override // xt3.InterfaceC83974a
    public OnboardingSplunkLogger get() {
        return newInstance(this.systemEventLoggerProvider.get(), this.posProvider.get(), this.brandNameProvider.get(), this.tnLExperimentCacheProvider.get());
    }
}
