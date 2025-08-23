package com.expedia.bookings.androidcommon.action.handler;

import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.androidcommon.navigation.DeepLinkIntentFactory;
import com.expedia.bookings.androidcommon.utils.UriProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class DeepLinkEGActionHandler_Factory implements InterfaceC86007c<DeepLinkEGActionHandler> {
    private final InterfaceC83974a<DeepLinkIntentFactory> deepLinkIntentFactoryProvider;
    private final InterfaceC83974a<AnalyticsLogger> loggerProvider;
    private final InterfaceC83974a<UriProvider> uriProvider;

    public DeepLinkEGActionHandler_Factory(InterfaceC83974a<DeepLinkIntentFactory> interfaceC83974a, InterfaceC83974a<UriProvider> interfaceC83974a2, InterfaceC83974a<AnalyticsLogger> interfaceC83974a3) {
        this.deepLinkIntentFactoryProvider = interfaceC83974a;
        this.uriProvider = interfaceC83974a2;
        this.loggerProvider = interfaceC83974a3;
    }

    public static DeepLinkEGActionHandler_Factory create(InterfaceC83974a<DeepLinkIntentFactory> interfaceC83974a, InterfaceC83974a<UriProvider> interfaceC83974a2, InterfaceC83974a<AnalyticsLogger> interfaceC83974a3) {
        return new DeepLinkEGActionHandler_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static DeepLinkEGActionHandler newInstance(DeepLinkIntentFactory deepLinkIntentFactory, UriProvider uriProvider, AnalyticsLogger analyticsLogger) {
        return new DeepLinkEGActionHandler(deepLinkIntentFactory, uriProvider, analyticsLogger);
    }

    @Override // xt3.InterfaceC83974a
    public DeepLinkEGActionHandler get() {
        return newInstance(this.deepLinkIntentFactoryProvider.get(), this.uriProvider.get(), this.loggerProvider.get());
    }
}
