package com.expedia.legacy.serviceManager;

import com.expedia.bookings.services.flights.FlightServicesSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightSearchServiceManager_Factory implements InterfaceC86007c<FlightSearchServiceManager> {
    private final InterfaceC83974a<FlightServicesSource> flightServicesProvider;

    public FlightSearchServiceManager_Factory(InterfaceC83974a<FlightServicesSource> interfaceC83974a) {
        this.flightServicesProvider = interfaceC83974a;
    }

    public static FlightSearchServiceManager_Factory create(InterfaceC83974a<FlightServicesSource> interfaceC83974a) {
        return new FlightSearchServiceManager_Factory(interfaceC83974a);
    }

    public static FlightSearchServiceManager newInstance(FlightServicesSource flightServicesSource) {
        return new FlightSearchServiceManager(flightServicesSource);
    }

    @Override // xt3.InterfaceC83974a
    public FlightSearchServiceManager get() {
        return newInstance(this.flightServicesProvider.get());
    }
}
