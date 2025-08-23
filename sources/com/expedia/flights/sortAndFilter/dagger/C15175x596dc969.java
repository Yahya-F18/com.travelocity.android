package com.expedia.flights.sortAndFilter.dagger;

import com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.sortAndFilter.dagger.FlightsSortAndFilterModule_ProvideFlightsSortAndFilterViewModel$flights_releaseFactory */
/* loaded from: classes5.dex */
public final class C15175x596dc969 implements InterfaceC86007c<FilterViewModel> {
    private final FlightsSortAndFilterModule module;

    public C15175x596dc969(FlightsSortAndFilterModule flightsSortAndFilterModule) {
        this.module = flightsSortAndFilterModule;
    }

    public static C15175x596dc969 create(FlightsSortAndFilterModule flightsSortAndFilterModule) {
        return new C15175x596dc969(flightsSortAndFilterModule);
    }

    public static FilterViewModel provideFlightsSortAndFilterViewModel$flights_release(FlightsSortAndFilterModule flightsSortAndFilterModule) {
        return (FilterViewModel) C86010f.m270122e(flightsSortAndFilterModule.provideFlightsSortAndFilterViewModel$flights_release());
    }

    @Override // xt3.InterfaceC83974a
    public FilterViewModel get() {
        return provideFlightsSortAndFilterViewModel$flights_release(this.module);
    }
}
