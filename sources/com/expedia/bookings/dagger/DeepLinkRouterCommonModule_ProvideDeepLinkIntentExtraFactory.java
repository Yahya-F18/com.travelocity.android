package com.expedia.bookings.dagger;

import com.expedia.bookings.deeplink.DeepLinkIntentExtra;
import com.expedia.bookings.deeplink.DeepLinkIntentExtraImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DeepLinkRouterCommonModule_ProvideDeepLinkIntentExtraFactory implements InterfaceC86007c<DeepLinkIntentExtra> {
    private final InterfaceC83974a<DeepLinkIntentExtraImpl> implProvider;
    private final DeepLinkRouterCommonModule module;

    public DeepLinkRouterCommonModule_ProvideDeepLinkIntentExtraFactory(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<DeepLinkIntentExtraImpl> interfaceC83974a) {
        this.module = deepLinkRouterCommonModule;
        this.implProvider = interfaceC83974a;
    }

    public static DeepLinkRouterCommonModule_ProvideDeepLinkIntentExtraFactory create(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<DeepLinkIntentExtraImpl> interfaceC83974a) {
        return new DeepLinkRouterCommonModule_ProvideDeepLinkIntentExtraFactory(deepLinkRouterCommonModule, interfaceC83974a);
    }

    public static DeepLinkIntentExtra provideDeepLinkIntentExtra(DeepLinkRouterCommonModule deepLinkRouterCommonModule, DeepLinkIntentExtraImpl deepLinkIntentExtraImpl) {
        return (DeepLinkIntentExtra) C86010f.m270122e(deepLinkRouterCommonModule.provideDeepLinkIntentExtra(deepLinkIntentExtraImpl));
    }

    @Override // xt3.InterfaceC83974a
    public DeepLinkIntentExtra get() {
        return provideDeepLinkIntentExtra(this.module, this.implProvider.get());
    }
}
