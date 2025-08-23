package com.expedia.shopping.flights.dagger;

import androidx.view.AbstractC4086d1;
import com.expedia.flights.search.hydration.presentation.viewmodel.FlightSearchCacheHydrationViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FlightModule_BindsFlightSearchCacheHydrationViewModelFactory implements InterfaceC86007c<AbstractC4086d1> {
    private final FlightModule module;
    private final InterfaceC83974a<FlightSearchCacheHydrationViewModel> viewModelProvider;

    public FlightModule_BindsFlightSearchCacheHydrationViewModelFactory(FlightModule flightModule, InterfaceC83974a<FlightSearchCacheHydrationViewModel> interfaceC83974a) {
        this.module = flightModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static AbstractC4086d1 bindsFlightSearchCacheHydrationViewModel(FlightModule flightModule, FlightSearchCacheHydrationViewModel flightSearchCacheHydrationViewModel) {
        return (AbstractC4086d1) C86010f.m270122e(flightModule.bindsFlightSearchCacheHydrationViewModel(flightSearchCacheHydrationViewModel));
    }

    public static FlightModule_BindsFlightSearchCacheHydrationViewModelFactory create(FlightModule flightModule, InterfaceC83974a<FlightSearchCacheHydrationViewModel> interfaceC83974a) {
        return new FlightModule_BindsFlightSearchCacheHydrationViewModelFactory(flightModule, interfaceC83974a);
    }

    @Override // xt3.InterfaceC83974a
    public AbstractC4086d1 get() {
        return bindsFlightSearchCacheHydrationViewModel(this.module, this.viewModelProvider.get());
    }
}
