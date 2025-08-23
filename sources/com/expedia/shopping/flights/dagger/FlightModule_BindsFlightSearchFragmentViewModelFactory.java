package com.expedia.shopping.flights.dagger;

import androidx.view.AbstractC4086d1;
import com.expedia.shopping.flights.search.p146vm.FlightSearchFragmentViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FlightModule_BindsFlightSearchFragmentViewModelFactory implements InterfaceC86007c<AbstractC4086d1> {
    private final FlightModule module;
    private final InterfaceC83974a<FlightSearchFragmentViewModel> viewModelProvider;

    public FlightModule_BindsFlightSearchFragmentViewModelFactory(FlightModule flightModule, InterfaceC83974a<FlightSearchFragmentViewModel> interfaceC83974a) {
        this.module = flightModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static AbstractC4086d1 bindsFlightSearchFragmentViewModel(FlightModule flightModule, FlightSearchFragmentViewModel flightSearchFragmentViewModel) {
        return (AbstractC4086d1) C86010f.m270122e(flightModule.bindsFlightSearchFragmentViewModel(flightSearchFragmentViewModel));
    }

    public static FlightModule_BindsFlightSearchFragmentViewModelFactory create(FlightModule flightModule, InterfaceC83974a<FlightSearchFragmentViewModel> interfaceC83974a) {
        return new FlightModule_BindsFlightSearchFragmentViewModelFactory(flightModule, interfaceC83974a);
    }

    @Override // xt3.InterfaceC83974a
    public AbstractC4086d1 get() {
        return bindsFlightSearchFragmentViewModel(this.module, this.viewModelProvider.get());
    }
}
