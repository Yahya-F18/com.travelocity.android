package com.expedia.flights.flightsInfoSite.p116di;

import com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteRepository;
import com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteRepositoryImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsInfoSiteModule_FlightsInfoSiteRepositoryFactory implements InterfaceC86007c<FlightsInfoSiteRepository> {
    private final InterfaceC83974a<FlightsInfoSiteRepositoryImpl> flightsInfoSiteRepositoryImplProvider;
    private final FlightsInfoSiteModule module;

    public FlightsInfoSiteModule_FlightsInfoSiteRepositoryFactory(FlightsInfoSiteModule flightsInfoSiteModule, InterfaceC83974a<FlightsInfoSiteRepositoryImpl> interfaceC83974a) {
        this.module = flightsInfoSiteModule;
        this.flightsInfoSiteRepositoryImplProvider = interfaceC83974a;
    }

    public static FlightsInfoSiteModule_FlightsInfoSiteRepositoryFactory create(FlightsInfoSiteModule flightsInfoSiteModule, InterfaceC83974a<FlightsInfoSiteRepositoryImpl> interfaceC83974a) {
        return new FlightsInfoSiteModule_FlightsInfoSiteRepositoryFactory(flightsInfoSiteModule, interfaceC83974a);
    }

    public static FlightsInfoSiteRepository flightsInfoSiteRepository(FlightsInfoSiteModule flightsInfoSiteModule, FlightsInfoSiteRepositoryImpl flightsInfoSiteRepositoryImpl) {
        return (FlightsInfoSiteRepository) C86010f.m270122e(flightsInfoSiteModule.flightsInfoSiteRepository(flightsInfoSiteRepositoryImpl));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsInfoSiteRepository get() {
        return flightsInfoSiteRepository(this.module, this.flightsInfoSiteRepositoryImplProvider.get());
    }
}
