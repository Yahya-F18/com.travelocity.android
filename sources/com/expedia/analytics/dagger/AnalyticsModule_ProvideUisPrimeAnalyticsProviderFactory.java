package com.expedia.analytics.dagger;

import com.expedia.analytics.core.UisPrimeAnalyticsProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeService;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AnalyticsModule_ProvideUisPrimeAnalyticsProviderFactory implements InterfaceC86007c<UisPrimeAnalyticsProvider> {
    private final AnalyticsModule module;
    private final InterfaceC83974a<UISPrimeService> uisPrimeServiceProvider;

    public AnalyticsModule_ProvideUisPrimeAnalyticsProviderFactory(AnalyticsModule analyticsModule, InterfaceC83974a<UISPrimeService> interfaceC83974a) {
        this.module = analyticsModule;
        this.uisPrimeServiceProvider = interfaceC83974a;
    }

    public static AnalyticsModule_ProvideUisPrimeAnalyticsProviderFactory create(AnalyticsModule analyticsModule, InterfaceC83974a<UISPrimeService> interfaceC83974a) {
        return new AnalyticsModule_ProvideUisPrimeAnalyticsProviderFactory(analyticsModule, interfaceC83974a);
    }

    public static UisPrimeAnalyticsProvider provideUisPrimeAnalyticsProvider(AnalyticsModule analyticsModule, UISPrimeService uISPrimeService) {
        return (UisPrimeAnalyticsProvider) C86010f.m270122e(analyticsModule.provideUisPrimeAnalyticsProvider(uISPrimeService));
    }

    @Override // xt3.InterfaceC83974a
    public UisPrimeAnalyticsProvider get() {
        return provideUisPrimeAnalyticsProvider(this.module, this.uisPrimeServiceProvider.get());
    }
}
