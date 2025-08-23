package com.expedia.flights.postAncillaryBooking.dagger;

import com.expedia.flights.rateDetails.ancillary.FlightsAncillaryDataHandler;
import com.expedia.flights.rateDetails.ancillary.FlightsSeatDataHandlerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.postAncillaryBooking.dagger.PostAncillaryMerchModule_ProvideFlightsAncillaryDataHandlerFactory */
/* loaded from: classes5.dex */
public final class C14601xaa392f94 implements InterfaceC86007c<FlightsAncillaryDataHandler> {
    private final InterfaceC83974a<FlightsSeatDataHandlerImpl> flightsAncillaryDataHandlerImplProvider;
    private final PostAncillaryMerchModule module;

    public C14601xaa392f94(PostAncillaryMerchModule postAncillaryMerchModule, InterfaceC83974a<FlightsSeatDataHandlerImpl> interfaceC83974a) {
        this.module = postAncillaryMerchModule;
        this.flightsAncillaryDataHandlerImplProvider = interfaceC83974a;
    }

    public static C14601xaa392f94 create(PostAncillaryMerchModule postAncillaryMerchModule, InterfaceC83974a<FlightsSeatDataHandlerImpl> interfaceC83974a) {
        return new C14601xaa392f94(postAncillaryMerchModule, interfaceC83974a);
    }

    public static FlightsAncillaryDataHandler provideFlightsAncillaryDataHandler(PostAncillaryMerchModule postAncillaryMerchModule, FlightsSeatDataHandlerImpl flightsSeatDataHandlerImpl) {
        return (FlightsAncillaryDataHandler) C86010f.m270122e(postAncillaryMerchModule.provideFlightsAncillaryDataHandler(flightsSeatDataHandlerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsAncillaryDataHandler get() {
        return provideFlightsAncillaryDataHandler(this.module, this.flightsAncillaryDataHandlerImplProvider.get());
    }
}
