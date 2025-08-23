package com.expedia.profile.profilebase;

import com.expedia.profile.common.UniversalProfileDefaultRouteHandler;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FormViewModel_Factory implements InterfaceC86007c<FormViewModel> {
    private final InterfaceC83974a<UniversalProfileDefaultRouteHandler> defaultRouteHandlerProvider;
    private final InterfaceC83974a<AbstractC84087k0> mainCoroutineDispatcherProvider;

    public FormViewModel_Factory(InterfaceC83974a<AbstractC84087k0> interfaceC83974a, InterfaceC83974a<UniversalProfileDefaultRouteHandler> interfaceC83974a2) {
        this.mainCoroutineDispatcherProvider = interfaceC83974a;
        this.defaultRouteHandlerProvider = interfaceC83974a2;
    }

    public static FormViewModel_Factory create(InterfaceC83974a<AbstractC84087k0> interfaceC83974a, InterfaceC83974a<UniversalProfileDefaultRouteHandler> interfaceC83974a2) {
        return new FormViewModel_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static FormViewModel newInstance(AbstractC84087k0 abstractC84087k0, UniversalProfileDefaultRouteHandler universalProfileDefaultRouteHandler) {
        return new FormViewModel(abstractC84087k0, universalProfileDefaultRouteHandler);
    }

    @Override // xt3.InterfaceC83974a
    public FormViewModel get() {
        return newInstance(this.mainCoroutineDispatcherProvider.get(), this.defaultRouteHandlerProvider.get());
    }
}
