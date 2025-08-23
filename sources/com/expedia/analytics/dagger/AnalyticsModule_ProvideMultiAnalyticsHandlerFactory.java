package com.expedia.analytics.dagger;

import com.expedia.analytics.core.ClickstreamAnalyticsProvider;
import com.expedia.analytics.core.UisPrimeAnalyticsProvider;
import pj0.InterfaceC60322c;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AnalyticsModule_ProvideMultiAnalyticsHandlerFactory implements InterfaceC86007c<InterfaceC60322c> {
    private final InterfaceC83974a<ClickstreamAnalyticsProvider> clickstreamAnalyticsProvider;
    private final AnalyticsModule module;
    private final InterfaceC83974a<UisPrimeAnalyticsProvider> uisPrimeAnalyticsProvider;

    public AnalyticsModule_ProvideMultiAnalyticsHandlerFactory(AnalyticsModule analyticsModule, InterfaceC83974a<ClickstreamAnalyticsProvider> interfaceC83974a, InterfaceC83974a<UisPrimeAnalyticsProvider> interfaceC83974a2) {
        this.module = analyticsModule;
        this.clickstreamAnalyticsProvider = interfaceC83974a;
        this.uisPrimeAnalyticsProvider = interfaceC83974a2;
    }

    public static AnalyticsModule_ProvideMultiAnalyticsHandlerFactory create(AnalyticsModule analyticsModule, InterfaceC83974a<ClickstreamAnalyticsProvider> interfaceC83974a, InterfaceC83974a<UisPrimeAnalyticsProvider> interfaceC83974a2) {
        return new AnalyticsModule_ProvideMultiAnalyticsHandlerFactory(analyticsModule, interfaceC83974a, interfaceC83974a2);
    }

    public static InterfaceC60322c provideMultiAnalyticsHandler(AnalyticsModule analyticsModule, ClickstreamAnalyticsProvider clickstreamAnalyticsProvider, UisPrimeAnalyticsProvider uisPrimeAnalyticsProvider) {
        return (InterfaceC60322c) C86010f.m270122e(analyticsModule.provideMultiAnalyticsHandler(clickstreamAnalyticsProvider, uisPrimeAnalyticsProvider));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC60322c get() {
        return provideMultiAnalyticsHandler(this.module, this.clickstreamAnalyticsProvider.get(), this.uisPrimeAnalyticsProvider.get());
    }
}
