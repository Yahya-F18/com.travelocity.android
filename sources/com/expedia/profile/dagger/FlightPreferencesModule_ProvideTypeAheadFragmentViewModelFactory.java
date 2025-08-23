package com.expedia.profile.dagger;

import com.expedia.bookings.androidcommon.typeahead.TypeAheadFragmentViewModel;
import com.expedia.profile.typeahead.AirportTypeAheadFragmentViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FlightPreferencesModule_ProvideTypeAheadFragmentViewModelFactory implements InterfaceC86007c<TypeAheadFragmentViewModel> {
    private final InterfaceC83974a<AirportTypeAheadFragmentViewModel> implProvider;
    private final FlightPreferencesModule module;

    public FlightPreferencesModule_ProvideTypeAheadFragmentViewModelFactory(FlightPreferencesModule flightPreferencesModule, InterfaceC83974a<AirportTypeAheadFragmentViewModel> interfaceC83974a) {
        this.module = flightPreferencesModule;
        this.implProvider = interfaceC83974a;
    }

    public static FlightPreferencesModule_ProvideTypeAheadFragmentViewModelFactory create(FlightPreferencesModule flightPreferencesModule, InterfaceC83974a<AirportTypeAheadFragmentViewModel> interfaceC83974a) {
        return new FlightPreferencesModule_ProvideTypeAheadFragmentViewModelFactory(flightPreferencesModule, interfaceC83974a);
    }

    public static TypeAheadFragmentViewModel provideTypeAheadFragmentViewModel(FlightPreferencesModule flightPreferencesModule, AirportTypeAheadFragmentViewModel airportTypeAheadFragmentViewModel) {
        return (TypeAheadFragmentViewModel) C86010f.m270122e(flightPreferencesModule.provideTypeAheadFragmentViewModel(airportTypeAheadFragmentViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public TypeAheadFragmentViewModel get() {
        return provideTypeAheadFragmentViewModel(this.module, this.implProvider.get());
    }
}
