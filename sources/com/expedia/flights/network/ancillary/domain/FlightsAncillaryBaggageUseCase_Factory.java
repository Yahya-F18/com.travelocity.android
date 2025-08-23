package com.expedia.flights.network.ancillary.domain;

import com.expedia.flights.network.ancillary.FlightsAncillaryDetailsRepository;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsAncillaryBaggageUseCase_Factory implements InterfaceC86007c<FlightsAncillaryBaggageUseCase> {
    private final InterfaceC83974a<FlightsAncillaryDetailsRepository> flightsAncillaryDetailsRepositoryProvider;
    private final InterfaceC83974a<AbstractC84087k0> ioCoroutineDispatcherProvider;

    public FlightsAncillaryBaggageUseCase_Factory(InterfaceC83974a<FlightsAncillaryDetailsRepository> interfaceC83974a, InterfaceC83974a<AbstractC84087k0> interfaceC83974a2) {
        this.flightsAncillaryDetailsRepositoryProvider = interfaceC83974a;
        this.ioCoroutineDispatcherProvider = interfaceC83974a2;
    }

    public static FlightsAncillaryBaggageUseCase_Factory create(InterfaceC83974a<FlightsAncillaryDetailsRepository> interfaceC83974a, InterfaceC83974a<AbstractC84087k0> interfaceC83974a2) {
        return new FlightsAncillaryBaggageUseCase_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static FlightsAncillaryBaggageUseCase newInstance(FlightsAncillaryDetailsRepository flightsAncillaryDetailsRepository, AbstractC84087k0 abstractC84087k0) {
        return new FlightsAncillaryBaggageUseCase(flightsAncillaryDetailsRepository, abstractC84087k0);
    }

    @Override // xt3.InterfaceC83974a
    public FlightsAncillaryBaggageUseCase get() {
        return newInstance(this.flightsAncillaryDetailsRepositoryProvider.get(), this.ioCoroutineDispatcherProvider.get());
    }
}
