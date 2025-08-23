package com.expedia.shopping.flights.search.p146vm;

import com.expedia.shopping.flights.search.FlightSearchFragmentDependencySource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SuggestionFragmentViewModel_Factory implements InterfaceC86007c<SuggestionFragmentViewModel> {
    private final InterfaceC83974a<FlightSearchFragmentDependencySource> dependencySourceProvider;

    public SuggestionFragmentViewModel_Factory(InterfaceC83974a<FlightSearchFragmentDependencySource> interfaceC83974a) {
        this.dependencySourceProvider = interfaceC83974a;
    }

    public static SuggestionFragmentViewModel_Factory create(InterfaceC83974a<FlightSearchFragmentDependencySource> interfaceC83974a) {
        return new SuggestionFragmentViewModel_Factory(interfaceC83974a);
    }

    public static SuggestionFragmentViewModel newInstance(FlightSearchFragmentDependencySource flightSearchFragmentDependencySource) {
        return new SuggestionFragmentViewModel(flightSearchFragmentDependencySource);
    }

    @Override // xt3.InterfaceC83974a
    public SuggestionFragmentViewModel get() {
        return newInstance(this.dependencySourceProvider.get());
    }
}
