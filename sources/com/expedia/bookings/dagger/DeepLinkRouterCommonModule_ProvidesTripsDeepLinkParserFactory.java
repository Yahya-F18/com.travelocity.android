package com.expedia.bookings.dagger;

import com.expedia.bookings.deeplink.DeepLinkParser;
import com.expedia.bookings.sdui.deeplink.TripsDeepLinkParser;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DeepLinkRouterCommonModule_ProvidesTripsDeepLinkParserFactory implements InterfaceC86007c<DeepLinkParser> {
    private final InterfaceC83974a<TripsDeepLinkParser> implProvider;
    private final DeepLinkRouterCommonModule module;

    public DeepLinkRouterCommonModule_ProvidesTripsDeepLinkParserFactory(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<TripsDeepLinkParser> interfaceC83974a) {
        this.module = deepLinkRouterCommonModule;
        this.implProvider = interfaceC83974a;
    }

    public static DeepLinkRouterCommonModule_ProvidesTripsDeepLinkParserFactory create(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<TripsDeepLinkParser> interfaceC83974a) {
        return new DeepLinkRouterCommonModule_ProvidesTripsDeepLinkParserFactory(deepLinkRouterCommonModule, interfaceC83974a);
    }

    public static DeepLinkParser providesTripsDeepLinkParser(DeepLinkRouterCommonModule deepLinkRouterCommonModule, TripsDeepLinkParser tripsDeepLinkParser) {
        return (DeepLinkParser) C86010f.m270122e(deepLinkRouterCommonModule.providesTripsDeepLinkParser(tripsDeepLinkParser));
    }

    @Override // xt3.InterfaceC83974a
    public DeepLinkParser get() {
        return providesTripsDeepLinkParser(this.module, this.implProvider.get());
    }
}
