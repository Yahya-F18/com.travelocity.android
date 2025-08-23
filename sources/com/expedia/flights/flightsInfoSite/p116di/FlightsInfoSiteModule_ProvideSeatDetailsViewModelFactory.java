package com.expedia.flights.flightsInfoSite.p116di;

import androidx.view.AbstractC4086d1;
import f42.C26355h0;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsInfoSiteModule_ProvideSeatDetailsViewModelFactory implements InterfaceC86007c<AbstractC4086d1> {
    private final InterfaceC83974a<C26355h0> implProvider;
    private final FlightsInfoSiteModule module;

    public FlightsInfoSiteModule_ProvideSeatDetailsViewModelFactory(FlightsInfoSiteModule flightsInfoSiteModule, InterfaceC83974a<C26355h0> interfaceC83974a) {
        this.module = flightsInfoSiteModule;
        this.implProvider = interfaceC83974a;
    }

    public static FlightsInfoSiteModule_ProvideSeatDetailsViewModelFactory create(FlightsInfoSiteModule flightsInfoSiteModule, InterfaceC83974a<C26355h0> interfaceC83974a) {
        return new FlightsInfoSiteModule_ProvideSeatDetailsViewModelFactory(flightsInfoSiteModule, interfaceC83974a);
    }

    public static AbstractC4086d1 provideSeatDetailsViewModel(FlightsInfoSiteModule flightsInfoSiteModule, C26355h0 c26355h0) {
        return (AbstractC4086d1) C86010f.m270122e(flightsInfoSiteModule.provideSeatDetailsViewModel(c26355h0));
    }

    @Override // xt3.InterfaceC83974a
    public AbstractC4086d1 get() {
        return provideSeatDetailsViewModel(this.module, this.implProvider.get());
    }
}
