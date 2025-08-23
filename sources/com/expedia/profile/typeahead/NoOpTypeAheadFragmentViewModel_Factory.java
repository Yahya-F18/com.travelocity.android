package com.expedia.profile.typeahead;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class NoOpTypeAheadFragmentViewModel_Factory implements InterfaceC86007c<NoOpTypeAheadFragmentViewModel> {
    private final InterfaceC83974a<FlightPreferenceSuggestionAdapter> adapterProvider;

    public NoOpTypeAheadFragmentViewModel_Factory(InterfaceC83974a<FlightPreferenceSuggestionAdapter> interfaceC83974a) {
        this.adapterProvider = interfaceC83974a;
    }

    public static NoOpTypeAheadFragmentViewModel_Factory create(InterfaceC83974a<FlightPreferenceSuggestionAdapter> interfaceC83974a) {
        return new NoOpTypeAheadFragmentViewModel_Factory(interfaceC83974a);
    }

    public static NoOpTypeAheadFragmentViewModel newInstance(FlightPreferenceSuggestionAdapter flightPreferenceSuggestionAdapter) {
        return new NoOpTypeAheadFragmentViewModel(flightPreferenceSuggestionAdapter);
    }

    @Override // xt3.InterfaceC83974a
    public NoOpTypeAheadFragmentViewModel get() {
        return newInstance(this.adapterProvider.get());
    }
}
