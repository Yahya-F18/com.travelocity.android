package com.expedia.flights.rateDetails.dagger;

import com.expedia.flights.rateDetails.ancillary.FlightsAncillaryDataHandler;
import com.expedia.flights.rateDetails.ancillary.FlightsSeatDataHandlerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.rateDetails.dagger.FlightsRateDetailsCommonModule_ProvideFlightsAncillaryDataHandlerFactory */
/* loaded from: classes5.dex */
public final class C14714xeb900794 implements InterfaceC86007c<FlightsAncillaryDataHandler> {
    private final InterfaceC83974a<FlightsSeatDataHandlerImpl> flightsAncillaryDataHandlerImplProvider;
    private final FlightsRateDetailsCommonModule module;

    public C14714xeb900794(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule, InterfaceC83974a<FlightsSeatDataHandlerImpl> interfaceC83974a) {
        this.module = flightsRateDetailsCommonModule;
        this.flightsAncillaryDataHandlerImplProvider = interfaceC83974a;
    }

    public static C14714xeb900794 create(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule, InterfaceC83974a<FlightsSeatDataHandlerImpl> interfaceC83974a) {
        return new C14714xeb900794(flightsRateDetailsCommonModule, interfaceC83974a);
    }

    public static FlightsAncillaryDataHandler provideFlightsAncillaryDataHandler(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule, FlightsSeatDataHandlerImpl flightsSeatDataHandlerImpl) {
        return (FlightsAncillaryDataHandler) C86010f.m270122e(flightsRateDetailsCommonModule.provideFlightsAncillaryDataHandler(flightsSeatDataHandlerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsAncillaryDataHandler get() {
        return provideFlightsAncillaryDataHandler(this.module, this.flightsAncillaryDataHandlerImplProvider.get());
    }
}
