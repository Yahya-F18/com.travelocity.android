package com.expedia.packages.common.udp.handler.flight;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FlightCardInterInteractionHandlerImpl_Factory implements InterfaceC86007c<FlightCardInterInteractionHandlerImpl> {
    private final InterfaceC83974a<ChangeFareInteractionHandler> changeFareInteractionHandlerProvider;
    private final InterfaceC83974a<ChangeFlightInteractionHandler> changeFlightInteractionHandlerProvider;
    private final InterfaceC83974a<FlightDetailInteractionHandler> flightDetailInteractionHandlerProvider;

    public FlightCardInterInteractionHandlerImpl_Factory(InterfaceC83974a<ChangeFlightInteractionHandler> interfaceC83974a, InterfaceC83974a<ChangeFareInteractionHandler> interfaceC83974a2, InterfaceC83974a<FlightDetailInteractionHandler> interfaceC83974a3) {
        this.changeFlightInteractionHandlerProvider = interfaceC83974a;
        this.changeFareInteractionHandlerProvider = interfaceC83974a2;
        this.flightDetailInteractionHandlerProvider = interfaceC83974a3;
    }

    public static FlightCardInterInteractionHandlerImpl_Factory create(InterfaceC83974a<ChangeFlightInteractionHandler> interfaceC83974a, InterfaceC83974a<ChangeFareInteractionHandler> interfaceC83974a2, InterfaceC83974a<FlightDetailInteractionHandler> interfaceC83974a3) {
        return new FlightCardInterInteractionHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static FlightCardInterInteractionHandlerImpl newInstance(ChangeFlightInteractionHandler changeFlightInteractionHandler, ChangeFareInteractionHandler changeFareInteractionHandler, FlightDetailInteractionHandler flightDetailInteractionHandler) {
        return new FlightCardInterInteractionHandlerImpl(changeFlightInteractionHandler, changeFareInteractionHandler, flightDetailInteractionHandler);
    }

    @Override // xt3.InterfaceC83974a
    public FlightCardInterInteractionHandlerImpl get() {
        return newInstance(this.changeFlightInteractionHandlerProvider.get(), this.changeFareInteractionHandlerProvider.get(), this.flightDetailInteractionHandlerProvider.get());
    }
}
