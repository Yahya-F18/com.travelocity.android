package com.expedia.packages.udp.dagger;

import com.expedia.packages.common.udp.handler.flight.ChangeFareInteractionHandler;
import com.expedia.packages.common.udp.handler.flight.ChangeFareInteractionHandlerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesUDPModule_ProvideChangeFareInteractionHandlerFactory implements InterfaceC86007c<ChangeFareInteractionHandler> {
    private final InterfaceC83974a<ChangeFareInteractionHandlerImpl> implProvider;
    private final PackagesUDPModule module;

    public PackagesUDPModule_ProvideChangeFareInteractionHandlerFactory(PackagesUDPModule packagesUDPModule, InterfaceC83974a<ChangeFareInteractionHandlerImpl> interfaceC83974a) {
        this.module = packagesUDPModule;
        this.implProvider = interfaceC83974a;
    }

    public static PackagesUDPModule_ProvideChangeFareInteractionHandlerFactory create(PackagesUDPModule packagesUDPModule, InterfaceC83974a<ChangeFareInteractionHandlerImpl> interfaceC83974a) {
        return new PackagesUDPModule_ProvideChangeFareInteractionHandlerFactory(packagesUDPModule, interfaceC83974a);
    }

    public static ChangeFareInteractionHandler provideChangeFareInteractionHandler(PackagesUDPModule packagesUDPModule, ChangeFareInteractionHandlerImpl changeFareInteractionHandlerImpl) {
        return (ChangeFareInteractionHandler) C86010f.m270122e(packagesUDPModule.provideChangeFareInteractionHandler(changeFareInteractionHandlerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ChangeFareInteractionHandler get() {
        return provideChangeFareInteractionHandler(this.module, this.implProvider.get());
    }
}
