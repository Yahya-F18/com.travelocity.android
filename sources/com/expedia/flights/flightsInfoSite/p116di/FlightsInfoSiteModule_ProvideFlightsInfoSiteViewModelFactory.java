package com.expedia.flights.flightsInfoSite.p116di;

import androidx.view.AbstractC4086d1;
import com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsInfoSiteModule_ProvideFlightsInfoSiteViewModelFactory implements InterfaceC86007c<AbstractC4086d1> {
    private final InterfaceC83974a<FlightsInfoSiteViewModelImpl> implProvider;
    private final FlightsInfoSiteModule module;

    public FlightsInfoSiteModule_ProvideFlightsInfoSiteViewModelFactory(FlightsInfoSiteModule flightsInfoSiteModule, InterfaceC83974a<FlightsInfoSiteViewModelImpl> interfaceC83974a) {
        this.module = flightsInfoSiteModule;
        this.implProvider = interfaceC83974a;
    }

    public static FlightsInfoSiteModule_ProvideFlightsInfoSiteViewModelFactory create(FlightsInfoSiteModule flightsInfoSiteModule, InterfaceC83974a<FlightsInfoSiteViewModelImpl> interfaceC83974a) {
        return new FlightsInfoSiteModule_ProvideFlightsInfoSiteViewModelFactory(flightsInfoSiteModule, interfaceC83974a);
    }

    public static AbstractC4086d1 provideFlightsInfoSiteViewModel(FlightsInfoSiteModule flightsInfoSiteModule, FlightsInfoSiteViewModelImpl flightsInfoSiteViewModelImpl) {
        return (AbstractC4086d1) C86010f.m270122e(flightsInfoSiteModule.provideFlightsInfoSiteViewModel(flightsInfoSiteViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public AbstractC4086d1 get() {
        return provideFlightsInfoSiteViewModel(this.module, this.implProvider.get());
    }
}
