package com.expedia.flights.results.trackPricesWidget;

import com.expedia.bookings.services.flights.FlightTrackPricesServiceSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightTrackPricesServiceManager_Factory implements InterfaceC86007c<FlightTrackPricesServiceManager> {
    private final InterfaceC83974a<FlightTrackPricesServiceSource> flightTrackPricesServiceSourceProvider;

    public FlightTrackPricesServiceManager_Factory(InterfaceC83974a<FlightTrackPricesServiceSource> interfaceC83974a) {
        this.flightTrackPricesServiceSourceProvider = interfaceC83974a;
    }

    public static FlightTrackPricesServiceManager_Factory create(InterfaceC83974a<FlightTrackPricesServiceSource> interfaceC83974a) {
        return new FlightTrackPricesServiceManager_Factory(interfaceC83974a);
    }

    public static FlightTrackPricesServiceManager newInstance(FlightTrackPricesServiceSource flightTrackPricesServiceSource) {
        return new FlightTrackPricesServiceManager(flightTrackPricesServiceSource);
    }

    @Override // xt3.InterfaceC83974a
    public FlightTrackPricesServiceManager get() {
        return newInstance(this.flightTrackPricesServiceSourceProvider.get());
    }
}
