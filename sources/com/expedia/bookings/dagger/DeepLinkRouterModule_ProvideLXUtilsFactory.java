package com.expedia.bookings.dagger;

import com.expedia.p125lx.common.LXUtils;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DeepLinkRouterModule_ProvideLXUtilsFactory implements InterfaceC86007c<LXUtils> {
    private final DeepLinkRouterModule module;

    public DeepLinkRouterModule_ProvideLXUtilsFactory(DeepLinkRouterModule deepLinkRouterModule) {
        this.module = deepLinkRouterModule;
    }

    public static DeepLinkRouterModule_ProvideLXUtilsFactory create(DeepLinkRouterModule deepLinkRouterModule) {
        return new DeepLinkRouterModule_ProvideLXUtilsFactory(deepLinkRouterModule);
    }

    public static LXUtils provideLXUtils(DeepLinkRouterModule deepLinkRouterModule) {
        return (LXUtils) C86010f.m270122e(deepLinkRouterModule.provideLXUtils());
    }

    @Override // xt3.InterfaceC83974a
    public LXUtils get() {
        return provideLXUtils(this.module);
    }
}
