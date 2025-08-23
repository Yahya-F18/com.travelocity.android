package com.expedia.bookings.dagger;

import com.expedia.bookings.deeplink.CopyDuaidDeepLinkHandler;
import com.expedia.bookings.deeplink.CopyDuaidDeepLinkHandlerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DeepLinkRouterModule_ProvidesCopyDuaidDeepLinkHandlerFactory implements InterfaceC86007c<CopyDuaidDeepLinkHandler> {
    private final InterfaceC83974a<CopyDuaidDeepLinkHandlerImpl> implProvider;
    private final DeepLinkRouterModule module;

    public DeepLinkRouterModule_ProvidesCopyDuaidDeepLinkHandlerFactory(DeepLinkRouterModule deepLinkRouterModule, InterfaceC83974a<CopyDuaidDeepLinkHandlerImpl> interfaceC83974a) {
        this.module = deepLinkRouterModule;
        this.implProvider = interfaceC83974a;
    }

    public static DeepLinkRouterModule_ProvidesCopyDuaidDeepLinkHandlerFactory create(DeepLinkRouterModule deepLinkRouterModule, InterfaceC83974a<CopyDuaidDeepLinkHandlerImpl> interfaceC83974a) {
        return new DeepLinkRouterModule_ProvidesCopyDuaidDeepLinkHandlerFactory(deepLinkRouterModule, interfaceC83974a);
    }

    public static CopyDuaidDeepLinkHandler providesCopyDuaidDeepLinkHandler(DeepLinkRouterModule deepLinkRouterModule, CopyDuaidDeepLinkHandlerImpl copyDuaidDeepLinkHandlerImpl) {
        return (CopyDuaidDeepLinkHandler) C86010f.m270122e(deepLinkRouterModule.providesCopyDuaidDeepLinkHandler(copyDuaidDeepLinkHandlerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public CopyDuaidDeepLinkHandler get() {
        return providesCopyDuaidDeepLinkHandler(this.module, this.implProvider.get());
    }
}
