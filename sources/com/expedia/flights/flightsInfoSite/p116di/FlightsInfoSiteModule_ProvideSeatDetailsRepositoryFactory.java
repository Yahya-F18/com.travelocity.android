package com.expedia.flights.flightsInfoSite.p116di;

import c42.C7504d;
import e42.InterfaceC23942a;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsInfoSiteModule_ProvideSeatDetailsRepositoryFactory implements InterfaceC86007c<InterfaceC23942a> {
    private final FlightsInfoSiteModule module;
    private final InterfaceC83974a<C7504d> seatDetailsRepositoryImplProvider;

    public FlightsInfoSiteModule_ProvideSeatDetailsRepositoryFactory(FlightsInfoSiteModule flightsInfoSiteModule, InterfaceC83974a<C7504d> interfaceC83974a) {
        this.module = flightsInfoSiteModule;
        this.seatDetailsRepositoryImplProvider = interfaceC83974a;
    }

    public static FlightsInfoSiteModule_ProvideSeatDetailsRepositoryFactory create(FlightsInfoSiteModule flightsInfoSiteModule, InterfaceC83974a<C7504d> interfaceC83974a) {
        return new FlightsInfoSiteModule_ProvideSeatDetailsRepositoryFactory(flightsInfoSiteModule, interfaceC83974a);
    }

    public static InterfaceC23942a provideSeatDetailsRepository(FlightsInfoSiteModule flightsInfoSiteModule, C7504d c7504d) {
        return (InterfaceC23942a) C86010f.m270122e(flightsInfoSiteModule.provideSeatDetailsRepository(c7504d));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC23942a get() {
        return provideSeatDetailsRepository(this.module, this.seatDetailsRepositoryImplProvider.get());
    }
}
