package com.expedia.bookings.deeplink;

import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DeepLinkHandlerUtil_Factory implements InterfaceC86007c<DeepLinkHandlerUtil> {
    private final InterfaceC83974a<RootDeepLinkParser> deepLinkParserProvider;
    private final InterfaceC83974a<IDeepLinkRouter> deepLinkRouterProvider;
    private final InterfaceC83974a<FirebaseCrashlyticsLogger> loggerProvider;

    public DeepLinkHandlerUtil_Factory(InterfaceC83974a<IDeepLinkRouter> interfaceC83974a, InterfaceC83974a<RootDeepLinkParser> interfaceC83974a2, InterfaceC83974a<FirebaseCrashlyticsLogger> interfaceC83974a3) {
        this.deepLinkRouterProvider = interfaceC83974a;
        this.deepLinkParserProvider = interfaceC83974a2;
        this.loggerProvider = interfaceC83974a3;
    }

    public static DeepLinkHandlerUtil_Factory create(InterfaceC83974a<IDeepLinkRouter> interfaceC83974a, InterfaceC83974a<RootDeepLinkParser> interfaceC83974a2, InterfaceC83974a<FirebaseCrashlyticsLogger> interfaceC83974a3) {
        return new DeepLinkHandlerUtil_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static DeepLinkHandlerUtil newInstance(IDeepLinkRouter iDeepLinkRouter, RootDeepLinkParser rootDeepLinkParser, FirebaseCrashlyticsLogger firebaseCrashlyticsLogger) {
        return new DeepLinkHandlerUtil(iDeepLinkRouter, rootDeepLinkParser, firebaseCrashlyticsLogger);
    }

    @Override // xt3.InterfaceC83974a
    public DeepLinkHandlerUtil get() {
        return newInstance(this.deepLinkRouterProvider.get(), this.deepLinkParserProvider.get(), this.loggerProvider.get());
    }
}
