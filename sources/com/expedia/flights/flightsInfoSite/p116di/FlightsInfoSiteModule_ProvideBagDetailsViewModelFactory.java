package com.expedia.flights.flightsInfoSite.p116di;

import androidx.view.AbstractC4086d1;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;
import z32.C86724f;

/* loaded from: classes5.dex */
public final class FlightsInfoSiteModule_ProvideBagDetailsViewModelFactory implements InterfaceC86007c<AbstractC4086d1> {
    private final InterfaceC83974a<C86724f> bagDetailsViewModelImplProvider;
    private final FlightsInfoSiteModule module;

    public FlightsInfoSiteModule_ProvideBagDetailsViewModelFactory(FlightsInfoSiteModule flightsInfoSiteModule, InterfaceC83974a<C86724f> interfaceC83974a) {
        this.module = flightsInfoSiteModule;
        this.bagDetailsViewModelImplProvider = interfaceC83974a;
    }

    public static FlightsInfoSiteModule_ProvideBagDetailsViewModelFactory create(FlightsInfoSiteModule flightsInfoSiteModule, InterfaceC83974a<C86724f> interfaceC83974a) {
        return new FlightsInfoSiteModule_ProvideBagDetailsViewModelFactory(flightsInfoSiteModule, interfaceC83974a);
    }

    public static AbstractC4086d1 provideBagDetailsViewModel(FlightsInfoSiteModule flightsInfoSiteModule, C86724f c86724f) {
        return (AbstractC4086d1) C86010f.m270122e(flightsInfoSiteModule.provideBagDetailsViewModel(c86724f));
    }

    @Override // xt3.InterfaceC83974a
    public AbstractC4086d1 get() {
        return provideBagDetailsViewModel(this.module, this.bagDetailsViewModelImplProvider.get());
    }
}
