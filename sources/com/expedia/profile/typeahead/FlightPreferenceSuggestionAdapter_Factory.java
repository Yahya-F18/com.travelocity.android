package com.expedia.profile.typeahead;

import com.expedia.bookings.androidcommon.search.suggestion.FlightSuggestionVMProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FlightPreferenceSuggestionAdapter_Factory implements InterfaceC86007c<FlightPreferenceSuggestionAdapter> {
    private final InterfaceC83974a<FlightPreferenceAdapterViewModel> adapterViewModelProvider;
    private final InterfaceC83974a<FlightSuggestionVMProvider> viewModelProvider;

    public FlightPreferenceSuggestionAdapter_Factory(InterfaceC83974a<FlightPreferenceAdapterViewModel> interfaceC83974a, InterfaceC83974a<FlightSuggestionVMProvider> interfaceC83974a2) {
        this.adapterViewModelProvider = interfaceC83974a;
        this.viewModelProvider = interfaceC83974a2;
    }

    public static FlightPreferenceSuggestionAdapter_Factory create(InterfaceC83974a<FlightPreferenceAdapterViewModel> interfaceC83974a, InterfaceC83974a<FlightSuggestionVMProvider> interfaceC83974a2) {
        return new FlightPreferenceSuggestionAdapter_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static FlightPreferenceSuggestionAdapter newInstance(FlightPreferenceAdapterViewModel flightPreferenceAdapterViewModel, FlightSuggestionVMProvider flightSuggestionVMProvider) {
        return new FlightPreferenceSuggestionAdapter(flightPreferenceAdapterViewModel, flightSuggestionVMProvider);
    }

    @Override // xt3.InterfaceC83974a
    public FlightPreferenceSuggestionAdapter get() {
        return newInstance(this.adapterViewModelProvider.get(), this.viewModelProvider.get());
    }
}
