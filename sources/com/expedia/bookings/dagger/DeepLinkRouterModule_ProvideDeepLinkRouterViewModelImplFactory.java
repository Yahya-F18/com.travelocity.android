package com.expedia.bookings.dagger;

import androidx.view.AbstractC4086d1;
import com.expedia.p148vm.launch.DeepLinkRouterViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DeepLinkRouterModule_ProvideDeepLinkRouterViewModelImplFactory implements InterfaceC86007c<AbstractC4086d1> {
    private final DeepLinkRouterModule module;
    private final InterfaceC83974a<DeepLinkRouterViewModelImpl> viewModelProvider;

    public DeepLinkRouterModule_ProvideDeepLinkRouterViewModelImplFactory(DeepLinkRouterModule deepLinkRouterModule, InterfaceC83974a<DeepLinkRouterViewModelImpl> interfaceC83974a) {
        this.module = deepLinkRouterModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static DeepLinkRouterModule_ProvideDeepLinkRouterViewModelImplFactory create(DeepLinkRouterModule deepLinkRouterModule, InterfaceC83974a<DeepLinkRouterViewModelImpl> interfaceC83974a) {
        return new DeepLinkRouterModule_ProvideDeepLinkRouterViewModelImplFactory(deepLinkRouterModule, interfaceC83974a);
    }

    public static AbstractC4086d1 provideDeepLinkRouterViewModelImpl(DeepLinkRouterModule deepLinkRouterModule, DeepLinkRouterViewModelImpl deepLinkRouterViewModelImpl) {
        return (AbstractC4086d1) C86010f.m270122e(deepLinkRouterModule.provideDeepLinkRouterViewModelImpl(deepLinkRouterViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public AbstractC4086d1 get() {
        return provideDeepLinkRouterViewModelImpl(this.module, this.viewModelProvider.get());
    }
}
