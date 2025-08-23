package com.expedia.flights.flightsInfoSite.p116di;

import w32.C78818j;
import xt3.InterfaceC83974a;
import y32.InterfaceC84761b;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsInfoSiteModule_ProvideBagDetailsRepositoryFactory implements InterfaceC86007c<InterfaceC84761b> {
    private final InterfaceC83974a<C78818j> bagsDetailsRepositoryImplProvider;
    private final FlightsInfoSiteModule module;

    public FlightsInfoSiteModule_ProvideBagDetailsRepositoryFactory(FlightsInfoSiteModule flightsInfoSiteModule, InterfaceC83974a<C78818j> interfaceC83974a) {
        this.module = flightsInfoSiteModule;
        this.bagsDetailsRepositoryImplProvider = interfaceC83974a;
    }

    public static FlightsInfoSiteModule_ProvideBagDetailsRepositoryFactory create(FlightsInfoSiteModule flightsInfoSiteModule, InterfaceC83974a<C78818j> interfaceC83974a) {
        return new FlightsInfoSiteModule_ProvideBagDetailsRepositoryFactory(flightsInfoSiteModule, interfaceC83974a);
    }

    public static InterfaceC84761b provideBagDetailsRepository(FlightsInfoSiteModule flightsInfoSiteModule, C78818j c78818j) {
        return (InterfaceC84761b) C86010f.m270122e(flightsInfoSiteModule.provideBagDetailsRepository(c78818j));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC84761b get() {
        return provideBagDetailsRepository(this.module, this.bagsDetailsRepositoryImplProvider.get());
    }
}
