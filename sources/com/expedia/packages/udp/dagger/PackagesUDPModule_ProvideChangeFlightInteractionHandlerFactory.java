package com.expedia.packages.udp.dagger;

import com.expedia.packages.common.udp.handler.flight.ChangeFlightInteractionHandler;
import com.expedia.packages.common.udp.handler.flight.ChangeFlightInteractionHandlerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesUDPModule_ProvideChangeFlightInteractionHandlerFactory implements InterfaceC86007c<ChangeFlightInteractionHandler> {
    private final InterfaceC83974a<ChangeFlightInteractionHandlerImpl> implProvider;
    private final PackagesUDPModule module;

    public PackagesUDPModule_ProvideChangeFlightInteractionHandlerFactory(PackagesUDPModule packagesUDPModule, InterfaceC83974a<ChangeFlightInteractionHandlerImpl> interfaceC83974a) {
        this.module = packagesUDPModule;
        this.implProvider = interfaceC83974a;
    }

    public static PackagesUDPModule_ProvideChangeFlightInteractionHandlerFactory create(PackagesUDPModule packagesUDPModule, InterfaceC83974a<ChangeFlightInteractionHandlerImpl> interfaceC83974a) {
        return new PackagesUDPModule_ProvideChangeFlightInteractionHandlerFactory(packagesUDPModule, interfaceC83974a);
    }

    public static ChangeFlightInteractionHandler provideChangeFlightInteractionHandler(PackagesUDPModule packagesUDPModule, ChangeFlightInteractionHandlerImpl changeFlightInteractionHandlerImpl) {
        return (ChangeFlightInteractionHandler) C86010f.m270122e(packagesUDPModule.provideChangeFlightInteractionHandler(changeFlightInteractionHandlerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ChangeFlightInteractionHandler get() {
        return provideChangeFlightInteractionHandler(this.module, this.implProvider.get());
    }
}
