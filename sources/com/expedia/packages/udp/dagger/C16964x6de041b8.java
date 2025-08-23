package com.expedia.packages.udp.dagger;

import com.expedia.packages.common.udp.handler.flight.FlightCardInterInteractionHandler;
import com.expedia.packages.common.udp.handler.flight.FlightCardInterInteractionHandlerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.udp.dagger.PackagesUDPModule_ProvideFlightCardInterInteractionHandlerFactory */
/* loaded from: classes6.dex */
public final class C16964x6de041b8 implements InterfaceC86007c<FlightCardInterInteractionHandler> {
    private final InterfaceC83974a<FlightCardInterInteractionHandlerImpl> implProvider;
    private final PackagesUDPModule module;

    public C16964x6de041b8(PackagesUDPModule packagesUDPModule, InterfaceC83974a<FlightCardInterInteractionHandlerImpl> interfaceC83974a) {
        this.module = packagesUDPModule;
        this.implProvider = interfaceC83974a;
    }

    public static C16964x6de041b8 create(PackagesUDPModule packagesUDPModule, InterfaceC83974a<FlightCardInterInteractionHandlerImpl> interfaceC83974a) {
        return new C16964x6de041b8(packagesUDPModule, interfaceC83974a);
    }

    public static FlightCardInterInteractionHandler provideFlightCardInterInteractionHandler(PackagesUDPModule packagesUDPModule, FlightCardInterInteractionHandlerImpl flightCardInterInteractionHandlerImpl) {
        return (FlightCardInterInteractionHandler) C86010f.m270122e(packagesUDPModule.provideFlightCardInterInteractionHandler(flightCardInterInteractionHandlerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public FlightCardInterInteractionHandler get() {
        return provideFlightCardInterInteractionHandler(this.module, this.implProvider.get());
    }
}
