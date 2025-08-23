package com.expedia.bookings.storefront.action;

import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.androidcommon.navigation.DeepLinkIntentFactory;
import com.expedia.bookings.androidcommon.utils.UriProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class StorefrontDeeplinkActionHandlerImpl_Factory implements InterfaceC86007c<StorefrontDeeplinkActionHandlerImpl> {
    private final InterfaceC83974a<DeepLinkIntentFactory> deepLinkIntentFactoryProvider;
    private final InterfaceC83974a<AnalyticsLogger> loggerProvider;
    private final InterfaceC83974a<UriProvider> uriProvider;

    public StorefrontDeeplinkActionHandlerImpl_Factory(InterfaceC83974a<DeepLinkIntentFactory> interfaceC83974a, InterfaceC83974a<UriProvider> interfaceC83974a2, InterfaceC83974a<AnalyticsLogger> interfaceC83974a3) {
        this.deepLinkIntentFactoryProvider = interfaceC83974a;
        this.uriProvider = interfaceC83974a2;
        this.loggerProvider = interfaceC83974a3;
    }

    public static StorefrontDeeplinkActionHandlerImpl_Factory create(InterfaceC83974a<DeepLinkIntentFactory> interfaceC83974a, InterfaceC83974a<UriProvider> interfaceC83974a2, InterfaceC83974a<AnalyticsLogger> interfaceC83974a3) {
        return new StorefrontDeeplinkActionHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static StorefrontDeeplinkActionHandlerImpl newInstance(DeepLinkIntentFactory deepLinkIntentFactory, UriProvider uriProvider, AnalyticsLogger analyticsLogger) {
        return new StorefrontDeeplinkActionHandlerImpl(deepLinkIntentFactory, uriProvider, analyticsLogger);
    }

    @Override // xt3.InterfaceC83974a
    public StorefrontDeeplinkActionHandlerImpl get() {
        return newInstance(this.deepLinkIntentFactoryProvider.get(), this.uriProvider.get(), this.loggerProvider.get());
    }
}
