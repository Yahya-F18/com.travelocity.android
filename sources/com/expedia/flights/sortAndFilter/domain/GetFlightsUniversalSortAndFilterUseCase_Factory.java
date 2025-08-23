package com.expedia.flights.sortAndFilter.domain;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class GetFlightsUniversalSortAndFilterUseCase_Factory implements InterfaceC86007c<GetFlightsUniversalSortAndFilterUseCase> {
    private final InterfaceC83974a<FlightsUniversalSortAndFilterRepository> flightsUniversalSortAndFilterRepositoryProvider;

    public GetFlightsUniversalSortAndFilterUseCase_Factory(InterfaceC83974a<FlightsUniversalSortAndFilterRepository> interfaceC83974a) {
        this.flightsUniversalSortAndFilterRepositoryProvider = interfaceC83974a;
    }

    public static GetFlightsUniversalSortAndFilterUseCase_Factory create(InterfaceC83974a<FlightsUniversalSortAndFilterRepository> interfaceC83974a) {
        return new GetFlightsUniversalSortAndFilterUseCase_Factory(interfaceC83974a);
    }

    public static GetFlightsUniversalSortAndFilterUseCase newInstance(FlightsUniversalSortAndFilterRepository flightsUniversalSortAndFilterRepository) {
        return new GetFlightsUniversalSortAndFilterUseCase(flightsUniversalSortAndFilterRepository);
    }

    @Override // xt3.InterfaceC83974a
    public GetFlightsUniversalSortAndFilterUseCase get() {
        return newInstance(this.flightsUniversalSortAndFilterRepositoryProvider.get());
    }
}
