package com.expedia.flights.postAncillaryBooking.dagger;

import com.expedia.flights.rateDetails.ancillary.FlightsAncillaryDataHandler;
import com.expedia.flights.rateDetails.ancillary.FlightsBaggageDataHandlerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class PostAncillaryMerchModule_ProvideFlightsBaggageDataHandlerFactory implements InterfaceC86007c<FlightsAncillaryDataHandler> {
    private final InterfaceC83974a<FlightsBaggageDataHandlerImpl> flightsAncillaryDataHandlerImplProvider;
    private final PostAncillaryMerchModule module;

    public PostAncillaryMerchModule_ProvideFlightsBaggageDataHandlerFactory(PostAncillaryMerchModule postAncillaryMerchModule, InterfaceC83974a<FlightsBaggageDataHandlerImpl> interfaceC83974a) {
        this.module = postAncillaryMerchModule;
        this.flightsAncillaryDataHandlerImplProvider = interfaceC83974a;
    }

    public static PostAncillaryMerchModule_ProvideFlightsBaggageDataHandlerFactory create(PostAncillaryMerchModule postAncillaryMerchModule, InterfaceC83974a<FlightsBaggageDataHandlerImpl> interfaceC83974a) {
        return new PostAncillaryMerchModule_ProvideFlightsBaggageDataHandlerFactory(postAncillaryMerchModule, interfaceC83974a);
    }

    public static FlightsAncillaryDataHandler provideFlightsBaggageDataHandler(PostAncillaryMerchModule postAncillaryMerchModule, FlightsBaggageDataHandlerImpl flightsBaggageDataHandlerImpl) {
        return (FlightsAncillaryDataHandler) C86010f.m270122e(postAncillaryMerchModule.provideFlightsBaggageDataHandler(flightsBaggageDataHandlerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsAncillaryDataHandler get() {
        return provideFlightsBaggageDataHandler(this.module, this.flightsAncillaryDataHandlerImplProvider.get());
    }
}
