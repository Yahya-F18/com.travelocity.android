package com.expedia.flights.sortAndFilter.dagger;

import com.expedia.bookings.androidcommon.filters.viewmodel.FilterSearchSuggestionViewModel;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.sortAndFilter.dagger.FlightsSortAndFilterModule_ProvideFilterSearchSuggestionViewModelFactory */
/* loaded from: classes5.dex */
public final class C15172x73f303e6 implements InterfaceC86007c<FilterSearchSuggestionViewModel> {
    private final FlightsSortAndFilterModule module;

    public C15172x73f303e6(FlightsSortAndFilterModule flightsSortAndFilterModule) {
        this.module = flightsSortAndFilterModule;
    }

    public static C15172x73f303e6 create(FlightsSortAndFilterModule flightsSortAndFilterModule) {
        return new C15172x73f303e6(flightsSortAndFilterModule);
    }

    public static FilterSearchSuggestionViewModel provideFilterSearchSuggestionViewModel(FlightsSortAndFilterModule flightsSortAndFilterModule) {
        return (FilterSearchSuggestionViewModel) C86010f.m270122e(flightsSortAndFilterModule.provideFilterSearchSuggestionViewModel());
    }

    @Override // xt3.InterfaceC83974a
    public FilterSearchSuggestionViewModel get() {
        return provideFilterSearchSuggestionViewModel(this.module);
    }
}
