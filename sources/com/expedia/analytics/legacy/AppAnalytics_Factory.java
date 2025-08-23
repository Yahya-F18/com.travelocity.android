package com.expedia.analytics.legacy;

import com.expedia.analytics.legacy.omnitureData.OmnitureDataFactory;
import com.p063eg.clickstream.Tracker;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AppAnalytics_Factory implements InterfaceC86007c<AppAnalytics> {
    private final InterfaceC83974a<Tracker> clickStreamTrackerProvider;
    private final InterfaceC83974a<LoggingProvider> loggingProvider;
    private final InterfaceC83974a<OmnitureDataFactory> omnitureDataFactoryProvider;
    private final InterfaceC83974a<LegacyUISPrimeProvider> uisPrimeProvider;

    public AppAnalytics_Factory(InterfaceC83974a<LoggingProvider> interfaceC83974a, InterfaceC83974a<LegacyUISPrimeProvider> interfaceC83974a2, InterfaceC83974a<Tracker> interfaceC83974a3, InterfaceC83974a<OmnitureDataFactory> interfaceC83974a4) {
        this.loggingProvider = interfaceC83974a;
        this.uisPrimeProvider = interfaceC83974a2;
        this.clickStreamTrackerProvider = interfaceC83974a3;
        this.omnitureDataFactoryProvider = interfaceC83974a4;
    }

    public static AppAnalytics_Factory create(InterfaceC83974a<LoggingProvider> interfaceC83974a, InterfaceC83974a<LegacyUISPrimeProvider> interfaceC83974a2, InterfaceC83974a<Tracker> interfaceC83974a3, InterfaceC83974a<OmnitureDataFactory> interfaceC83974a4) {
        return new AppAnalytics_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static AppAnalytics newInstance(LoggingProvider loggingProvider, LegacyUISPrimeProvider legacyUISPrimeProvider, Tracker tracker, OmnitureDataFactory omnitureDataFactory) {
        return new AppAnalytics(loggingProvider, legacyUISPrimeProvider, tracker, omnitureDataFactory);
    }

    @Override // xt3.InterfaceC83974a
    public AppAnalytics get() {
        return newInstance(this.loggingProvider.get(), this.uisPrimeProvider.get(), this.clickStreamTrackerProvider.get(), this.omnitureDataFactoryProvider.get());
    }
}
