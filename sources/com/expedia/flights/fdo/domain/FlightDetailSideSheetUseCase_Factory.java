package com.expedia.flights.fdo.domain;

import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightDetailSideSheetUseCase_Factory implements InterfaceC86007c<FlightDetailSideSheetUseCase> {
    private final InterfaceC83974a<AbstractC84087k0> dispatcherProvider;
    private final InterfaceC83974a<FlightDetailSideSheetRepository> flightDetailSideSheetRepositoryProvider;

    public FlightDetailSideSheetUseCase_Factory(InterfaceC83974a<FlightDetailSideSheetRepository> interfaceC83974a, InterfaceC83974a<AbstractC84087k0> interfaceC83974a2) {
        this.flightDetailSideSheetRepositoryProvider = interfaceC83974a;
        this.dispatcherProvider = interfaceC83974a2;
    }

    public static FlightDetailSideSheetUseCase_Factory create(InterfaceC83974a<FlightDetailSideSheetRepository> interfaceC83974a, InterfaceC83974a<AbstractC84087k0> interfaceC83974a2) {
        return new FlightDetailSideSheetUseCase_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static FlightDetailSideSheetUseCase newInstance(FlightDetailSideSheetRepository flightDetailSideSheetRepository, AbstractC84087k0 abstractC84087k0) {
        return new FlightDetailSideSheetUseCase(flightDetailSideSheetRepository, abstractC84087k0);
    }

    @Override // xt3.InterfaceC83974a
    public FlightDetailSideSheetUseCase get() {
        return newInstance(this.flightDetailSideSheetRepositoryProvider.get(), this.dispatcherProvider.get());
    }
}
