package com.expedia.flights.shared.dagger;

import com.expedia.flights.sortAndFilter.domain.FlightsUniversalSortAndFilterRepository;
import com.expedia.flights.sortAndFilter.domain.GetFlightsUniversalSortAndFilterUseCase;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.shared.dagger.FlightsLibSharedModule_ProvideGetFlightsUniversalSortAndFilterUseCaseFactory */
/* loaded from: classes5.dex */
public final class C15166x8872f7fb implements InterfaceC86007c<GetFlightsUniversalSortAndFilterUseCase> {
    private final InterfaceC83974a<FlightsUniversalSortAndFilterRepository> flightsUniversalSortAndFilterRepositoryProvider;
    private final FlightsLibSharedModule module;

    public C15166x8872f7fb(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<FlightsUniversalSortAndFilterRepository> interfaceC83974a) {
        this.module = flightsLibSharedModule;
        this.flightsUniversalSortAndFilterRepositoryProvider = interfaceC83974a;
    }

    public static C15166x8872f7fb create(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<FlightsUniversalSortAndFilterRepository> interfaceC83974a) {
        return new C15166x8872f7fb(flightsLibSharedModule, interfaceC83974a);
    }

    public static GetFlightsUniversalSortAndFilterUseCase provideGetFlightsUniversalSortAndFilterUseCase(FlightsLibSharedModule flightsLibSharedModule, FlightsUniversalSortAndFilterRepository flightsUniversalSortAndFilterRepository) {
        return (GetFlightsUniversalSortAndFilterUseCase) C86010f.m270122e(flightsLibSharedModule.provideGetFlightsUniversalSortAndFilterUseCase(flightsUniversalSortAndFilterRepository));
    }

    @Override // xt3.InterfaceC83974a
    public GetFlightsUniversalSortAndFilterUseCase get() {
        return provideGetFlightsUniversalSortAndFilterUseCase(this.module, this.flightsUniversalSortAndFilterRepositoryProvider.get());
    }
}
