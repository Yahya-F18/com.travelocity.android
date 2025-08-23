package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.utils.ItinRouterImpl;
import com.expedia.bookings.itin.utils.navigation.ItinRouter;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinScreenModule_ProvideItinRouterFactory implements InterfaceC86007c<ItinRouter> {
    private final InterfaceC83974a<ItinRouterImpl> implProvider;
    private final ItinScreenModule module;

    public ItinScreenModule_ProvideItinRouterFactory(ItinScreenModule itinScreenModule, InterfaceC83974a<ItinRouterImpl> interfaceC83974a) {
        this.module = itinScreenModule;
        this.implProvider = interfaceC83974a;
    }

    public static ItinScreenModule_ProvideItinRouterFactory create(ItinScreenModule itinScreenModule, InterfaceC83974a<ItinRouterImpl> interfaceC83974a) {
        return new ItinScreenModule_ProvideItinRouterFactory(itinScreenModule, interfaceC83974a);
    }

    public static ItinRouter provideItinRouter(ItinScreenModule itinScreenModule, ItinRouterImpl itinRouterImpl) {
        return (ItinRouter) C86010f.m270122e(itinScreenModule.provideItinRouter(itinRouterImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ItinRouter get() {
        return provideItinRouter(this.module, this.implProvider.get());
    }
}
