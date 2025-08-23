package com.expedia.analytics.dagger;

import com.expedia.analytics.tracking.helpers.AnalyticsFactory;
import com.expedia.analytics.tracking.uisPrime.UISPrimeService;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AnalyticsModule_ProvideAnalyticsFactoryFactory implements InterfaceC86007c<AnalyticsFactory> {
    private final AnalyticsModule module;
    private final InterfaceC83974a<UISPrimeService> uisPrimeServiceProvider;

    public AnalyticsModule_ProvideAnalyticsFactoryFactory(AnalyticsModule analyticsModule, InterfaceC83974a<UISPrimeService> interfaceC83974a) {
        this.module = analyticsModule;
        this.uisPrimeServiceProvider = interfaceC83974a;
    }

    public static AnalyticsModule_ProvideAnalyticsFactoryFactory create(AnalyticsModule analyticsModule, InterfaceC83974a<UISPrimeService> interfaceC83974a) {
        return new AnalyticsModule_ProvideAnalyticsFactoryFactory(analyticsModule, interfaceC83974a);
    }

    public static AnalyticsFactory provideAnalyticsFactory(AnalyticsModule analyticsModule, UISPrimeService uISPrimeService) {
        return (AnalyticsFactory) C86010f.m270122e(analyticsModule.provideAnalyticsFactory(uISPrimeService));
    }

    @Override // xt3.InterfaceC83974a
    public AnalyticsFactory get() {
        return provideAnalyticsFactory(this.module, this.uisPrimeServiceProvider.get());
    }
}
