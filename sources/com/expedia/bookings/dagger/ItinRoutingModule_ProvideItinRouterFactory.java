package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.utils.ItinRouterImpl;
import com.expedia.bookings.itin.utils.navigation.ItinRouter;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinRoutingModule_ProvideItinRouterFactory implements InterfaceC86007c<ItinRouter> {
    private final InterfaceC83974a<ItinRouterImpl> implProvider;
    private final ItinRoutingModule module;

    public ItinRoutingModule_ProvideItinRouterFactory(ItinRoutingModule itinRoutingModule, InterfaceC83974a<ItinRouterImpl> interfaceC83974a) {
        this.module = itinRoutingModule;
        this.implProvider = interfaceC83974a;
    }

    public static ItinRoutingModule_ProvideItinRouterFactory create(ItinRoutingModule itinRoutingModule, InterfaceC83974a<ItinRouterImpl> interfaceC83974a) {
        return new ItinRoutingModule_ProvideItinRouterFactory(itinRoutingModule, interfaceC83974a);
    }

    public static ItinRouter provideItinRouter(ItinRoutingModule itinRoutingModule, ItinRouterImpl itinRouterImpl) {
        return (ItinRouter) C86010f.m270122e(itinRoutingModule.provideItinRouter(itinRouterImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ItinRouter get() {
        return provideItinRouter(this.module, this.implProvider.get());
    }
}
