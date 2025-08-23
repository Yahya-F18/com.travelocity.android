package com.expedia.flights.sortAndFilter.dagger;

import com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel;
import com.expedia.flights.sortAndFilter.sharedui.FlightsSortAndFilterSharedUIManager;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.sortAndFilter.dagger.FlightsSortAndFilterModule_ProvideFlightsSortAndFilterSharedUIViewModel$flights_releaseFactory */
/* loaded from: classes5.dex */
public final class C15173xed60b142 implements InterfaceC86007c<SortAndFilterSharedUIViewModel> {
    private final InterfaceC83974a<FlightsSortAndFilterSharedUIManager> managerProvider;
    private final FlightsSortAndFilterModule module;

    public C15173xed60b142(FlightsSortAndFilterModule flightsSortAndFilterModule, InterfaceC83974a<FlightsSortAndFilterSharedUIManager> interfaceC83974a) {
        this.module = flightsSortAndFilterModule;
        this.managerProvider = interfaceC83974a;
    }

    public static C15173xed60b142 create(FlightsSortAndFilterModule flightsSortAndFilterModule, InterfaceC83974a<FlightsSortAndFilterSharedUIManager> interfaceC83974a) {
        return new C15173xed60b142(flightsSortAndFilterModule, interfaceC83974a);
    }

    public static SortAndFilterSharedUIViewModel provideFlightsSortAndFilterSharedUIViewModel$flights_release(FlightsSortAndFilterModule flightsSortAndFilterModule, FlightsSortAndFilterSharedUIManager flightsSortAndFilterSharedUIManager) {
        return (SortAndFilterSharedUIViewModel) C86010f.m270122e(flightsSortAndFilterModule.provideFlightsSortAndFilterSharedUIViewModel$flights_release(flightsSortAndFilterSharedUIManager));
    }

    @Override // xt3.InterfaceC83974a
    public SortAndFilterSharedUIViewModel get() {
        return provideFlightsSortAndFilterSharedUIViewModel$flights_release(this.module, this.managerProvider.get());
    }
}
