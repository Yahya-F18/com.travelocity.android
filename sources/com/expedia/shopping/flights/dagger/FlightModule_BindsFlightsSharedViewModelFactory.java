package com.expedia.shopping.flights.dagger;

import androidx.view.AbstractC4086d1;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FlightModule_BindsFlightsSharedViewModelFactory implements InterfaceC86007c<AbstractC4086d1> {
    private final FlightModule module;
    private final InterfaceC83974a<FlightsSharedViewModelImpl> viewModelProvider;

    public FlightModule_BindsFlightsSharedViewModelFactory(FlightModule flightModule, InterfaceC83974a<FlightsSharedViewModelImpl> interfaceC83974a) {
        this.module = flightModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static AbstractC4086d1 bindsFlightsSharedViewModel(FlightModule flightModule, FlightsSharedViewModelImpl flightsSharedViewModelImpl) {
        return (AbstractC4086d1) C86010f.m270122e(flightModule.bindsFlightsSharedViewModel(flightsSharedViewModelImpl));
    }

    public static FlightModule_BindsFlightsSharedViewModelFactory create(FlightModule flightModule, InterfaceC83974a<FlightsSharedViewModelImpl> interfaceC83974a) {
        return new FlightModule_BindsFlightsSharedViewModelFactory(flightModule, interfaceC83974a);
    }

    @Override // xt3.InterfaceC83974a
    public AbstractC4086d1 get() {
        return bindsFlightsSharedViewModel(this.module, this.viewModelProvider.get());
    }
}
