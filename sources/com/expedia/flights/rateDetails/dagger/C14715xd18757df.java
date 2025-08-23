package com.expedia.flights.rateDetails.dagger;

import com.expedia.flights.rateDetails.ancillary.FlightsAncillaryDataHandler;
import com.expedia.flights.rateDetails.ancillary.FlightsBaggageDataHandlerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.rateDetails.dagger.FlightsRateDetailsCommonModule_ProvideFlightsBaggageDataHandlerFactory */
/* loaded from: classes5.dex */
public final class C14715xd18757df implements InterfaceC86007c<FlightsAncillaryDataHandler> {
    private final InterfaceC83974a<FlightsBaggageDataHandlerImpl> flightsAncillaryDataHandlerImplProvider;
    private final FlightsRateDetailsCommonModule module;

    public C14715xd18757df(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule, InterfaceC83974a<FlightsBaggageDataHandlerImpl> interfaceC83974a) {
        this.module = flightsRateDetailsCommonModule;
        this.flightsAncillaryDataHandlerImplProvider = interfaceC83974a;
    }

    public static C14715xd18757df create(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule, InterfaceC83974a<FlightsBaggageDataHandlerImpl> interfaceC83974a) {
        return new C14715xd18757df(flightsRateDetailsCommonModule, interfaceC83974a);
    }

    public static FlightsAncillaryDataHandler provideFlightsBaggageDataHandler(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule, FlightsBaggageDataHandlerImpl flightsBaggageDataHandlerImpl) {
        return (FlightsAncillaryDataHandler) C86010f.m270122e(flightsRateDetailsCommonModule.provideFlightsBaggageDataHandler(flightsBaggageDataHandlerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsAncillaryDataHandler get() {
        return provideFlightsBaggageDataHandler(this.module, this.flightsAncillaryDataHandlerImplProvider.get());
    }
}
