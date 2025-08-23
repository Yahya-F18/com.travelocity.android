package com.expedia.flights.sortAndFilter.presentation;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.flights.search.FlightsSearchHandler;
import com.expedia.flights.sortAndFilter.domain.GetFlightsUniversalSortAndFilterUseCase;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsUniversalSortAndFilterViewModel_Factory implements InterfaceC86007c<FlightsUniversalSortAndFilterViewModel> {
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<FlightsSearchHandler> flightsSearchHandlerProvider;
    private final InterfaceC83974a<GetFlightsUniversalSortAndFilterUseCase> getFlightsUniversalSortAndFilterUseCaseProvider;

    public FlightsUniversalSortAndFilterViewModel_Factory(InterfaceC83974a<GetFlightsUniversalSortAndFilterUseCase> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<FlightsSearchHandler> interfaceC83974a3) {
        this.getFlightsUniversalSortAndFilterUseCaseProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
        this.flightsSearchHandlerProvider = interfaceC83974a3;
    }

    public static FlightsUniversalSortAndFilterViewModel_Factory create(InterfaceC83974a<GetFlightsUniversalSortAndFilterUseCase> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<FlightsSearchHandler> interfaceC83974a3) {
        return new FlightsUniversalSortAndFilterViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static FlightsUniversalSortAndFilterViewModel newInstance(GetFlightsUniversalSortAndFilterUseCase getFlightsUniversalSortAndFilterUseCase, BexApiContextInputProvider bexApiContextInputProvider, FlightsSearchHandler flightsSearchHandler) {
        return new FlightsUniversalSortAndFilterViewModel(getFlightsUniversalSortAndFilterUseCase, bexApiContextInputProvider, flightsSearchHandler);
    }

    @Override // xt3.InterfaceC83974a
    public FlightsUniversalSortAndFilterViewModel get() {
        return newInstance(this.getFlightsUniversalSortAndFilterUseCaseProvider.get(), this.contextInputProvider.get(), this.flightsSearchHandlerProvider.get());
    }
}
