package com.expedia.flights.flightsInfoSite.p116di;

import com.expedia.flights.flightsInfoSite.domain.FlightsInfoSiteChangeFlightsHelper;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.flightsInfoSite.di.FlightsInfoSiteModule_ProvideFlightsInfoSiteChangeFlightsHelperFactory */
/* loaded from: classes5.dex */
public final class C14477x9c18eb1b implements InterfaceC86007c<FlightsInfoSiteChangeFlightsHelper> {
    private final InterfaceC83974a<FlightsSharedViewModel> flightsSharedViewModelProvider;
    private final FlightsInfoSiteModule module;

    public C14477x9c18eb1b(FlightsInfoSiteModule flightsInfoSiteModule, InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a) {
        this.module = flightsInfoSiteModule;
        this.flightsSharedViewModelProvider = interfaceC83974a;
    }

    public static C14477x9c18eb1b create(FlightsInfoSiteModule flightsInfoSiteModule, InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a) {
        return new C14477x9c18eb1b(flightsInfoSiteModule, interfaceC83974a);
    }

    public static FlightsInfoSiteChangeFlightsHelper provideFlightsInfoSiteChangeFlightsHelper(FlightsInfoSiteModule flightsInfoSiteModule, FlightsSharedViewModel flightsSharedViewModel) {
        return (FlightsInfoSiteChangeFlightsHelper) C86010f.m270122e(flightsInfoSiteModule.provideFlightsInfoSiteChangeFlightsHelper(flightsSharedViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsInfoSiteChangeFlightsHelper get() {
        return provideFlightsInfoSiteChangeFlightsHelper(this.module, this.flightsSharedViewModelProvider.get());
    }
}
