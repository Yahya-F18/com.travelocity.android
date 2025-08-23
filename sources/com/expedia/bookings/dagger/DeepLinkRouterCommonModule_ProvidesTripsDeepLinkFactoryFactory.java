package com.expedia.bookings.dagger;

import com.expedia.bookings.sdui.deeplink.TripsDeepLinkFactory;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DeepLinkRouterCommonModule_ProvidesTripsDeepLinkFactoryFactory implements InterfaceC86007c<TripsDeepLinkFactory> {
    private final DeepLinkRouterCommonModule module;

    public DeepLinkRouterCommonModule_ProvidesTripsDeepLinkFactoryFactory(DeepLinkRouterCommonModule deepLinkRouterCommonModule) {
        this.module = deepLinkRouterCommonModule;
    }

    public static DeepLinkRouterCommonModule_ProvidesTripsDeepLinkFactoryFactory create(DeepLinkRouterCommonModule deepLinkRouterCommonModule) {
        return new DeepLinkRouterCommonModule_ProvidesTripsDeepLinkFactoryFactory(deepLinkRouterCommonModule);
    }

    public static TripsDeepLinkFactory providesTripsDeepLinkFactory(DeepLinkRouterCommonModule deepLinkRouterCommonModule) {
        return (TripsDeepLinkFactory) C86010f.m270122e(deepLinkRouterCommonModule.providesTripsDeepLinkFactory());
    }

    @Override // xt3.InterfaceC83974a
    public TripsDeepLinkFactory get() {
        return providesTripsDeepLinkFactory(this.module);
    }
}
