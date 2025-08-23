package com.expedia.shopping.flights.dagger;

import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModel;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FlightModule_BindsFlightDetailSideSheetFSRViewModelImplFactory implements InterfaceC86007c<FlightDetailSideSheetViewModel> {
    private final InterfaceC83974a<FlightDetailSideSheetViewModelImpl> flightDetailSideSheetFSRViewModelImplProvider;
    private final FlightModule module;

    public FlightModule_BindsFlightDetailSideSheetFSRViewModelImplFactory(FlightModule flightModule, InterfaceC83974a<FlightDetailSideSheetViewModelImpl> interfaceC83974a) {
        this.module = flightModule;
        this.flightDetailSideSheetFSRViewModelImplProvider = interfaceC83974a;
    }

    public static FlightDetailSideSheetViewModel bindsFlightDetailSideSheetFSRViewModelImpl(FlightModule flightModule, FlightDetailSideSheetViewModelImpl flightDetailSideSheetViewModelImpl) {
        return (FlightDetailSideSheetViewModel) C86010f.m270122e(flightModule.bindsFlightDetailSideSheetFSRViewModelImpl(flightDetailSideSheetViewModelImpl));
    }

    public static FlightModule_BindsFlightDetailSideSheetFSRViewModelImplFactory create(FlightModule flightModule, InterfaceC83974a<FlightDetailSideSheetViewModelImpl> interfaceC83974a) {
        return new FlightModule_BindsFlightDetailSideSheetFSRViewModelImplFactory(flightModule, interfaceC83974a);
    }

    @Override // xt3.InterfaceC83974a
    public FlightDetailSideSheetViewModel get() {
        return bindsFlightDetailSideSheetFSRViewModelImpl(this.module, this.flightDetailSideSheetFSRViewModelImplProvider.get());
    }
}
