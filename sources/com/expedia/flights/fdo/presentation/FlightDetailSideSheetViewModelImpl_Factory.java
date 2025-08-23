package com.expedia.flights.fdo.presentation;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.flights.fdo.domain.FlightDetailPrefetchUseCase;
import com.expedia.flights.fdo.domain.FlightDetailSideSheetUseCase;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightDetailSideSheetViewModelImpl_Factory implements InterfaceC86007c<FlightDetailSideSheetViewModelImpl> {
    private final InterfaceC83974a<FlightDetailPrefetchUseCase> flightDetailPrefetchUseCaseProvider;
    private final InterfaceC83974a<FlightDetailSideSheetUseCase> flightDetailSideSheetUseCaseProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public FlightDetailSideSheetViewModelImpl_Factory(InterfaceC83974a<FlightDetailSideSheetUseCase> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<FlightDetailPrefetchUseCase> interfaceC83974a3) {
        this.flightDetailSideSheetUseCaseProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
        this.flightDetailPrefetchUseCaseProvider = interfaceC83974a3;
    }

    public static FlightDetailSideSheetViewModelImpl_Factory create(InterfaceC83974a<FlightDetailSideSheetUseCase> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<FlightDetailPrefetchUseCase> interfaceC83974a3) {
        return new FlightDetailSideSheetViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static FlightDetailSideSheetViewModelImpl newInstance(FlightDetailSideSheetUseCase flightDetailSideSheetUseCase, StringSource stringSource, FlightDetailPrefetchUseCase flightDetailPrefetchUseCase) {
        return new FlightDetailSideSheetViewModelImpl(flightDetailSideSheetUseCase, stringSource, flightDetailPrefetchUseCase);
    }

    @Override // xt3.InterfaceC83974a
    public FlightDetailSideSheetViewModelImpl get() {
        return newInstance(this.flightDetailSideSheetUseCaseProvider.get(), this.stringSourceProvider.get(), this.flightDetailPrefetchUseCaseProvider.get());
    }
}
