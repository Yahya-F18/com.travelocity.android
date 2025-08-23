package com.expedia.flights.flightsInfoSite.domain;

import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsInfoSiteChangeFlightsHelper_Factory implements InterfaceC86007c<FlightsInfoSiteChangeFlightsHelper> {
    private final InterfaceC83974a<FlightsSharedViewModel> flightsSharedViewModelProvider;

    public FlightsInfoSiteChangeFlightsHelper_Factory(InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a) {
        this.flightsSharedViewModelProvider = interfaceC83974a;
    }

    public static FlightsInfoSiteChangeFlightsHelper_Factory create(InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a) {
        return new FlightsInfoSiteChangeFlightsHelper_Factory(interfaceC83974a);
    }

    public static FlightsInfoSiteChangeFlightsHelper newInstance(FlightsSharedViewModel flightsSharedViewModel) {
        return new FlightsInfoSiteChangeFlightsHelper(flightsSharedViewModel);
    }

    @Override // xt3.InterfaceC83974a
    public FlightsInfoSiteChangeFlightsHelper get() {
        return newInstance(this.flightsSharedViewModelProvider.get());
    }
}
