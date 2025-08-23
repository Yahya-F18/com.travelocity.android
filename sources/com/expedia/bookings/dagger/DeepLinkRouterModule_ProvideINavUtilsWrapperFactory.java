package com.expedia.bookings.dagger;

import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import com.expedia.bookings.utils.navigation.NavUtilsWrapper;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DeepLinkRouterModule_ProvideINavUtilsWrapperFactory implements InterfaceC86007c<INavUtilsWrapper> {
    private final DeepLinkRouterModule module;
    private final InterfaceC83974a<NavUtilsWrapper> wrapperProvider;

    public DeepLinkRouterModule_ProvideINavUtilsWrapperFactory(DeepLinkRouterModule deepLinkRouterModule, InterfaceC83974a<NavUtilsWrapper> interfaceC83974a) {
        this.module = deepLinkRouterModule;
        this.wrapperProvider = interfaceC83974a;
    }

    public static DeepLinkRouterModule_ProvideINavUtilsWrapperFactory create(DeepLinkRouterModule deepLinkRouterModule, InterfaceC83974a<NavUtilsWrapper> interfaceC83974a) {
        return new DeepLinkRouterModule_ProvideINavUtilsWrapperFactory(deepLinkRouterModule, interfaceC83974a);
    }

    public static INavUtilsWrapper provideINavUtilsWrapper(DeepLinkRouterModule deepLinkRouterModule, NavUtilsWrapper navUtilsWrapper) {
        return (INavUtilsWrapper) C86010f.m270122e(deepLinkRouterModule.provideINavUtilsWrapper(navUtilsWrapper));
    }

    @Override // xt3.InterfaceC83974a
    public INavUtilsWrapper get() {
        return provideINavUtilsWrapper(this.module, this.wrapperProvider.get());
    }
}
