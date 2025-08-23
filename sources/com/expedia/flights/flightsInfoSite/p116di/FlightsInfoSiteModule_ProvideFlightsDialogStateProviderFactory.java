package com.expedia.flights.flightsInfoSite.p116di;

import com.expedia.flights.shared.dialogState.FlightsDialogStateProvider;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsInfoSiteModule_ProvideFlightsDialogStateProviderFactory implements InterfaceC86007c<FlightsDialogStateProvider> {
    private final FlightsInfoSiteModule module;

    public FlightsInfoSiteModule_ProvideFlightsDialogStateProviderFactory(FlightsInfoSiteModule flightsInfoSiteModule) {
        this.module = flightsInfoSiteModule;
    }

    public static FlightsInfoSiteModule_ProvideFlightsDialogStateProviderFactory create(FlightsInfoSiteModule flightsInfoSiteModule) {
        return new FlightsInfoSiteModule_ProvideFlightsDialogStateProviderFactory(flightsInfoSiteModule);
    }

    public static FlightsDialogStateProvider provideFlightsDialogStateProvider(FlightsInfoSiteModule flightsInfoSiteModule) {
        return (FlightsDialogStateProvider) C86010f.m270122e(flightsInfoSiteModule.provideFlightsDialogStateProvider());
    }

    @Override // xt3.InterfaceC83974a
    public FlightsDialogStateProvider get() {
        return provideFlightsDialogStateProvider(this.module);
    }
}
