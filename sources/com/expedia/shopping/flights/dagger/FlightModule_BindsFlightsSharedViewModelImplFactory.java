package com.expedia.shopping.flights.dagger;

import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FlightModule_BindsFlightsSharedViewModelImplFactory implements InterfaceC86007c<FlightsSharedViewModel> {
    private final InterfaceC83974a<FlightsSharedViewModelImpl> flightsSharedViewModelImplProvider;
    private final FlightModule module;

    public FlightModule_BindsFlightsSharedViewModelImplFactory(FlightModule flightModule, InterfaceC83974a<FlightsSharedViewModelImpl> interfaceC83974a) {
        this.module = flightModule;
        this.flightsSharedViewModelImplProvider = interfaceC83974a;
    }

    public static FlightsSharedViewModel bindsFlightsSharedViewModelImpl(FlightModule flightModule, FlightsSharedViewModelImpl flightsSharedViewModelImpl) {
        return (FlightsSharedViewModel) C86010f.m270122e(flightModule.bindsFlightsSharedViewModelImpl(flightsSharedViewModelImpl));
    }

    public static FlightModule_BindsFlightsSharedViewModelImplFactory create(FlightModule flightModule, InterfaceC83974a<FlightsSharedViewModelImpl> interfaceC83974a) {
        return new FlightModule_BindsFlightsSharedViewModelImplFactory(flightModule, interfaceC83974a);
    }

    @Override // xt3.InterfaceC83974a
    public FlightsSharedViewModel get() {
        return bindsFlightsSharedViewModelImpl(this.module, this.flightsSharedViewModelImplProvider.get());
    }
}
