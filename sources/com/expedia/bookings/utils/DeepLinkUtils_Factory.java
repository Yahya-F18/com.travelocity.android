package com.expedia.bookings.utils;

import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.tracking.SimpleEventLogger;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class DeepLinkUtils_Factory implements InterfaceC86007c<DeepLinkUtils> {
    private final InterfaceC83974a<DeepLinkAnalytics> deepLinkAnalyticsProvider;
    private final InterfaceC83974a<SEOCIDProvider> seocidProvider;
    private final InterfaceC83974a<SimpleEventLogger> simpleEventLoggerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public DeepLinkUtils_Factory(InterfaceC83974a<SEOCIDProvider> interfaceC83974a, InterfaceC83974a<DeepLinkAnalytics> interfaceC83974a2, InterfaceC83974a<SimpleEventLogger> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4) {
        this.seocidProvider = interfaceC83974a;
        this.deepLinkAnalyticsProvider = interfaceC83974a2;
        this.simpleEventLoggerProvider = interfaceC83974a3;
        this.tnLEvaluatorProvider = interfaceC83974a4;
    }

    public static DeepLinkUtils_Factory create(InterfaceC83974a<SEOCIDProvider> interfaceC83974a, InterfaceC83974a<DeepLinkAnalytics> interfaceC83974a2, InterfaceC83974a<SimpleEventLogger> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4) {
        return new DeepLinkUtils_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static DeepLinkUtils newInstance(SEOCIDProvider sEOCIDProvider, DeepLinkAnalytics deepLinkAnalytics, SimpleEventLogger simpleEventLogger, TnLEvaluator tnLEvaluator) {
        return new DeepLinkUtils(sEOCIDProvider, deepLinkAnalytics, simpleEventLogger, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public DeepLinkUtils get() {
        return newInstance(this.seocidProvider.get(), this.deepLinkAnalyticsProvider.get(), this.simpleEventLoggerProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
