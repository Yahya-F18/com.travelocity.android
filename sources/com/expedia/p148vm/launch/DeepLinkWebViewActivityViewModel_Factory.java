package com.expedia.p148vm.launch;

import com.expedia.bookings.deeplink.DeepLinkLogger;
import com.expedia.bookings.deeplink.HomeDeepLink;
import com.expedia.bookings.deeplink.IDeepLinkRouter;
import com.expedia.bookings.deeplink.UniversalDeepLinkParser;
import com.expedia.bookings.tracking.DeepLinkTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class DeepLinkWebViewActivityViewModel_Factory implements InterfaceC86007c<DeepLinkWebViewActivityViewModel> {
    private final InterfaceC83974a<DeepLinkLogger> deepLinkLoggerProvider;
    private final InterfaceC83974a<IDeepLinkRouter> deepLinkRouterProvider;
    private final InterfaceC83974a<DeepLinkTracking> deepLinkTrackingProvider;
    private final InterfaceC83974a<HomeDeepLink> homeDeepLinkProvider;
    private final InterfaceC83974a<UniversalDeepLinkParser> universalDeepLinkParserProvider;

    public DeepLinkWebViewActivityViewModel_Factory(InterfaceC83974a<UniversalDeepLinkParser> interfaceC83974a, InterfaceC83974a<IDeepLinkRouter> interfaceC83974a2, InterfaceC83974a<DeepLinkLogger> interfaceC83974a3, InterfaceC83974a<DeepLinkTracking> interfaceC83974a4, InterfaceC83974a<HomeDeepLink> interfaceC83974a5) {
        this.universalDeepLinkParserProvider = interfaceC83974a;
        this.deepLinkRouterProvider = interfaceC83974a2;
        this.deepLinkLoggerProvider = interfaceC83974a3;
        this.deepLinkTrackingProvider = interfaceC83974a4;
        this.homeDeepLinkProvider = interfaceC83974a5;
    }

    public static DeepLinkWebViewActivityViewModel_Factory create(InterfaceC83974a<UniversalDeepLinkParser> interfaceC83974a, InterfaceC83974a<IDeepLinkRouter> interfaceC83974a2, InterfaceC83974a<DeepLinkLogger> interfaceC83974a3, InterfaceC83974a<DeepLinkTracking> interfaceC83974a4, InterfaceC83974a<HomeDeepLink> interfaceC83974a5) {
        return new DeepLinkWebViewActivityViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static DeepLinkWebViewActivityViewModel newInstance(UniversalDeepLinkParser universalDeepLinkParser, IDeepLinkRouter iDeepLinkRouter, DeepLinkLogger deepLinkLogger, DeepLinkTracking deepLinkTracking, HomeDeepLink homeDeepLink) {
        return new DeepLinkWebViewActivityViewModel(universalDeepLinkParser, iDeepLinkRouter, deepLinkLogger, deepLinkTracking, homeDeepLink);
    }

    @Override // xt3.InterfaceC83974a
    public DeepLinkWebViewActivityViewModel get() {
        return newInstance(this.universalDeepLinkParserProvider.get(), this.deepLinkRouterProvider.get(), this.deepLinkLoggerProvider.get(), this.deepLinkTrackingProvider.get(), this.homeDeepLinkProvider.get());
    }
}
