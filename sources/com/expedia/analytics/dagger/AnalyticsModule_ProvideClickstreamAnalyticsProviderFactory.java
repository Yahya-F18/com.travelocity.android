package com.expedia.analytics.dagger;

import com.expedia.analytics.core.ClickstreamAnalyticsProvider;
import com.p063eg.clickstream.Tracker;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AnalyticsModule_ProvideClickstreamAnalyticsProviderFactory implements InterfaceC86007c<ClickstreamAnalyticsProvider> {
    private final InterfaceC83974a<Tracker> clickstreamTrackerProvider;
    private final AnalyticsModule module;

    public AnalyticsModule_ProvideClickstreamAnalyticsProviderFactory(AnalyticsModule analyticsModule, InterfaceC83974a<Tracker> interfaceC83974a) {
        this.module = analyticsModule;
        this.clickstreamTrackerProvider = interfaceC83974a;
    }

    public static AnalyticsModule_ProvideClickstreamAnalyticsProviderFactory create(AnalyticsModule analyticsModule, InterfaceC83974a<Tracker> interfaceC83974a) {
        return new AnalyticsModule_ProvideClickstreamAnalyticsProviderFactory(analyticsModule, interfaceC83974a);
    }

    public static ClickstreamAnalyticsProvider provideClickstreamAnalyticsProvider(AnalyticsModule analyticsModule, Tracker tracker) {
        return (ClickstreamAnalyticsProvider) C86010f.m270122e(analyticsModule.provideClickstreamAnalyticsProvider(tracker));
    }

    @Override // xt3.InterfaceC83974a
    public ClickstreamAnalyticsProvider get() {
        return provideClickstreamAnalyticsProvider(this.module, this.clickstreamTrackerProvider.get());
    }
}
