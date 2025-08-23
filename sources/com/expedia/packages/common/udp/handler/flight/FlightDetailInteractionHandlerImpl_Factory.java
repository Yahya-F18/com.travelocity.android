package com.expedia.packages.common.udp.handler.flight;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FlightDetailInteractionHandlerImpl_Factory implements InterfaceC86007c<FlightDetailInteractionHandlerImpl> {

    public static final class InstanceHolder {
        private static final FlightDetailInteractionHandlerImpl_Factory INSTANCE = new FlightDetailInteractionHandlerImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static FlightDetailInteractionHandlerImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static FlightDetailInteractionHandlerImpl newInstance() {
        return new FlightDetailInteractionHandlerImpl();
    }

    @Override // xt3.InterfaceC83974a
    public FlightDetailInteractionHandlerImpl get() {
        return newInstance();
    }
}
