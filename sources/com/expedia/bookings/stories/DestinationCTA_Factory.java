package com.expedia.bookings.stories;

import com.expedia.destination.DestinationDeeplinkRouter;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class DestinationCTA_Factory implements InterfaceC86007c<DestinationCTA> {
    private final InterfaceC83974a<DestinationDeeplinkRouter> destinationRouterProvider;

    public DestinationCTA_Factory(InterfaceC83974a<DestinationDeeplinkRouter> interfaceC83974a) {
        this.destinationRouterProvider = interfaceC83974a;
    }

    public static DestinationCTA_Factory create(InterfaceC83974a<DestinationDeeplinkRouter> interfaceC83974a) {
        return new DestinationCTA_Factory(interfaceC83974a);
    }

    public static DestinationCTA newInstance(DestinationDeeplinkRouter destinationDeeplinkRouter) {
        return new DestinationCTA(destinationDeeplinkRouter);
    }

    @Override // xt3.InterfaceC83974a
    public DestinationCTA get() {
        return newInstance(this.destinationRouterProvider.get());
    }
}
