package com.expedia.packages.udp.dagger;

import com.expedia.packages.common.udp.handler.flight.FlightDetailInteractionHandler;
import com.expedia.packages.common.udp.handler.flight.FlightDetailInteractionHandlerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesUDPModule_ProvideFlightDetailInteractionHandlerFactory implements InterfaceC86007c<FlightDetailInteractionHandler> {
    private final InterfaceC83974a<FlightDetailInteractionHandlerImpl> implProvider;
    private final PackagesUDPModule module;

    public PackagesUDPModule_ProvideFlightDetailInteractionHandlerFactory(PackagesUDPModule packagesUDPModule, InterfaceC83974a<FlightDetailInteractionHandlerImpl> interfaceC83974a) {
        this.module = packagesUDPModule;
        this.implProvider = interfaceC83974a;
    }

    public static PackagesUDPModule_ProvideFlightDetailInteractionHandlerFactory create(PackagesUDPModule packagesUDPModule, InterfaceC83974a<FlightDetailInteractionHandlerImpl> interfaceC83974a) {
        return new PackagesUDPModule_ProvideFlightDetailInteractionHandlerFactory(packagesUDPModule, interfaceC83974a);
    }

    public static FlightDetailInteractionHandler provideFlightDetailInteractionHandler(PackagesUDPModule packagesUDPModule, FlightDetailInteractionHandlerImpl flightDetailInteractionHandlerImpl) {
        return (FlightDetailInteractionHandler) C86010f.m270122e(packagesUDPModule.provideFlightDetailInteractionHandler(flightDetailInteractionHandlerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public FlightDetailInteractionHandler get() {
        return provideFlightDetailInteractionHandler(this.module, this.implProvider.get());
    }
}
