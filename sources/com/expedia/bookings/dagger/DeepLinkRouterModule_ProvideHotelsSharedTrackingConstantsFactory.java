package com.expedia.bookings.dagger;

import com.expedia.hotels.constants.HotelsSharedTrackingConstants;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DeepLinkRouterModule_ProvideHotelsSharedTrackingConstantsFactory implements InterfaceC86007c<HotelsSharedTrackingConstants> {
    private final DeepLinkRouterModule module;

    public DeepLinkRouterModule_ProvideHotelsSharedTrackingConstantsFactory(DeepLinkRouterModule deepLinkRouterModule) {
        this.module = deepLinkRouterModule;
    }

    public static DeepLinkRouterModule_ProvideHotelsSharedTrackingConstantsFactory create(DeepLinkRouterModule deepLinkRouterModule) {
        return new DeepLinkRouterModule_ProvideHotelsSharedTrackingConstantsFactory(deepLinkRouterModule);
    }

    public static HotelsSharedTrackingConstants provideHotelsSharedTrackingConstants(DeepLinkRouterModule deepLinkRouterModule) {
        return (HotelsSharedTrackingConstants) C86010f.m270122e(deepLinkRouterModule.provideHotelsSharedTrackingConstants());
    }

    @Override // xt3.InterfaceC83974a
    public HotelsSharedTrackingConstants get() {
        return provideHotelsSharedTrackingConstants(this.module);
    }
}
