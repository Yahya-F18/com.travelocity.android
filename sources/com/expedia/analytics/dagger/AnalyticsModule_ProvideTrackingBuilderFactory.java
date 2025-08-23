package com.expedia.analytics.dagger;

import com.expedia.analytics.tracking.helpers.AnalyticsFactory;
import com.expedia.analytics.tracking.helpers.TrackingProviders;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AnalyticsModule_ProvideTrackingBuilderFactory implements InterfaceC86007c<TrackingProviders> {
    private final InterfaceC83974a<AnalyticsFactory> analyticsFactoryProvider;
    private final AnalyticsModule module;

    public AnalyticsModule_ProvideTrackingBuilderFactory(AnalyticsModule analyticsModule, InterfaceC83974a<AnalyticsFactory> interfaceC83974a) {
        this.module = analyticsModule;
        this.analyticsFactoryProvider = interfaceC83974a;
    }

    public static AnalyticsModule_ProvideTrackingBuilderFactory create(AnalyticsModule analyticsModule, InterfaceC83974a<AnalyticsFactory> interfaceC83974a) {
        return new AnalyticsModule_ProvideTrackingBuilderFactory(analyticsModule, interfaceC83974a);
    }

    public static TrackingProviders provideTrackingBuilder(AnalyticsModule analyticsModule, AnalyticsFactory analyticsFactory) {
        return (TrackingProviders) C86010f.m270122e(analyticsModule.provideTrackingBuilder(analyticsFactory));
    }

    @Override // xt3.InterfaceC83974a
    public TrackingProviders get() {
        return provideTrackingBuilder(this.module, this.analyticsFactoryProvider.get());
    }
}
