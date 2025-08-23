package com.expedia.shopping.flights.dagger;

import com.expedia.flights.search.FlightsSearchHandler;
import com.expedia.flights.search.FlightsSearchHandlerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FlightModule_Companion_ProvideFlightSearchHandlerFactory implements InterfaceC86007c<FlightsSearchHandler> {
    private final InterfaceC83974a<FlightsSearchHandlerImpl> implProvider;

    public FlightModule_Companion_ProvideFlightSearchHandlerFactory(InterfaceC83974a<FlightsSearchHandlerImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static FlightModule_Companion_ProvideFlightSearchHandlerFactory create(InterfaceC83974a<FlightsSearchHandlerImpl> interfaceC83974a) {
        return new FlightModule_Companion_ProvideFlightSearchHandlerFactory(interfaceC83974a);
    }

    public static FlightsSearchHandler provideFlightSearchHandler(FlightsSearchHandlerImpl flightsSearchHandlerImpl) {
        return (FlightsSearchHandler) C86010f.m270122e(FlightModule.INSTANCE.provideFlightSearchHandler(flightsSearchHandlerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsSearchHandler get() {
        return provideFlightSearchHandler(this.implProvider.get());
    }
}
