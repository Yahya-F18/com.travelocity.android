package com.expedia.bookings.dagger;

import com.expedia.p148vm.launch.DeepLinkRouterViewModel;
import com.expedia.p148vm.launch.DeepLinkRouterViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DeepLinkRouterModule_ProvideDeepLinkRouterViewModelFactory implements InterfaceC86007c<DeepLinkRouterViewModel> {
    private final DeepLinkRouterModule module;
    private final InterfaceC83974a<DeepLinkRouterViewModelImpl> viewModelProvider;

    public DeepLinkRouterModule_ProvideDeepLinkRouterViewModelFactory(DeepLinkRouterModule deepLinkRouterModule, InterfaceC83974a<DeepLinkRouterViewModelImpl> interfaceC83974a) {
        this.module = deepLinkRouterModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static DeepLinkRouterModule_ProvideDeepLinkRouterViewModelFactory create(DeepLinkRouterModule deepLinkRouterModule, InterfaceC83974a<DeepLinkRouterViewModelImpl> interfaceC83974a) {
        return new DeepLinkRouterModule_ProvideDeepLinkRouterViewModelFactory(deepLinkRouterModule, interfaceC83974a);
    }

    public static DeepLinkRouterViewModel provideDeepLinkRouterViewModel(DeepLinkRouterModule deepLinkRouterModule, DeepLinkRouterViewModelImpl deepLinkRouterViewModelImpl) {
        return (DeepLinkRouterViewModel) C86010f.m270122e(deepLinkRouterModule.provideDeepLinkRouterViewModel(deepLinkRouterViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public DeepLinkRouterViewModel get() {
        return provideDeepLinkRouterViewModel(this.module, this.viewModelProvider.get());
    }
}
