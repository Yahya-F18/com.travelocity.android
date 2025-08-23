package com.expedia.flights.flightsInfoSite.p116di;

import com.expedia.flights.flightsInfoSite.data.FlightsMetaDeeplinkResolveRepository;
import com.expedia.flights.flightsInfoSite.data.FlightsMetaDeeplinkResolveRepositoryImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.flightsInfoSite.di.FlightsInfoSiteModule_ProvideFlightsMetaDeeplinkResolveRepositoryFactory */
/* loaded from: classes5.dex */
public final class C14478x12b107dc implements InterfaceC86007c<FlightsMetaDeeplinkResolveRepository> {
    private final InterfaceC83974a<FlightsMetaDeeplinkResolveRepositoryImpl> flightsMetaDeeplinkResolveRepositoryImplProvider;
    private final FlightsInfoSiteModule module;

    public C14478x12b107dc(FlightsInfoSiteModule flightsInfoSiteModule, InterfaceC83974a<FlightsMetaDeeplinkResolveRepositoryImpl> interfaceC83974a) {
        this.module = flightsInfoSiteModule;
        this.flightsMetaDeeplinkResolveRepositoryImplProvider = interfaceC83974a;
    }

    public static C14478x12b107dc create(FlightsInfoSiteModule flightsInfoSiteModule, InterfaceC83974a<FlightsMetaDeeplinkResolveRepositoryImpl> interfaceC83974a) {
        return new C14478x12b107dc(flightsInfoSiteModule, interfaceC83974a);
    }

    public static FlightsMetaDeeplinkResolveRepository provideFlightsMetaDeeplinkResolveRepository(FlightsInfoSiteModule flightsInfoSiteModule, FlightsMetaDeeplinkResolveRepositoryImpl flightsMetaDeeplinkResolveRepositoryImpl) {
        return (FlightsMetaDeeplinkResolveRepository) C86010f.m270122e(flightsInfoSiteModule.provideFlightsMetaDeeplinkResolveRepository(flightsMetaDeeplinkResolveRepositoryImpl));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsMetaDeeplinkResolveRepository get() {
        return provideFlightsMetaDeeplinkResolveRepository(this.module, this.flightsMetaDeeplinkResolveRepositoryImplProvider.get());
    }
}
