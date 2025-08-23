package com.expedia.shopping.flights.dagger;

import androidx.view.AbstractC4086d1;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FlightModule_BindsFlightDetailSideSheetFSRViewModelFactory implements InterfaceC86007c<AbstractC4086d1> {
    private final FlightModule module;
    private final InterfaceC83974a<FlightDetailSideSheetViewModelImpl> viewModelProvider;

    public FlightModule_BindsFlightDetailSideSheetFSRViewModelFactory(FlightModule flightModule, InterfaceC83974a<FlightDetailSideSheetViewModelImpl> interfaceC83974a) {
        this.module = flightModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static AbstractC4086d1 bindsFlightDetailSideSheetFSRViewModel(FlightModule flightModule, FlightDetailSideSheetViewModelImpl flightDetailSideSheetViewModelImpl) {
        return (AbstractC4086d1) C86010f.m270122e(flightModule.bindsFlightDetailSideSheetFSRViewModel(flightDetailSideSheetViewModelImpl));
    }

    public static FlightModule_BindsFlightDetailSideSheetFSRViewModelFactory create(FlightModule flightModule, InterfaceC83974a<FlightDetailSideSheetViewModelImpl> interfaceC83974a) {
        return new FlightModule_BindsFlightDetailSideSheetFSRViewModelFactory(flightModule, interfaceC83974a);
    }

    @Override // xt3.InterfaceC83974a
    public AbstractC4086d1 get() {
        return bindsFlightDetailSideSheetFSRViewModel(this.module, this.viewModelProvider.get());
    }
}
