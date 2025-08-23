package com.expedia.flights.flightsInfoSite.p116di;

import uz2.C76871l;
import uz2.InterfaceC76870k;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsInfoSiteModule_ProvideSharedUIRemoteDataSourceFactory implements InterfaceC86007c<InterfaceC76870k> {
    private final InterfaceC83974a<C76871l> dataSourceProvider;
    private final FlightsInfoSiteModule module;

    public FlightsInfoSiteModule_ProvideSharedUIRemoteDataSourceFactory(FlightsInfoSiteModule flightsInfoSiteModule, InterfaceC83974a<C76871l> interfaceC83974a) {
        this.module = flightsInfoSiteModule;
        this.dataSourceProvider = interfaceC83974a;
    }

    public static FlightsInfoSiteModule_ProvideSharedUIRemoteDataSourceFactory create(FlightsInfoSiteModule flightsInfoSiteModule, InterfaceC83974a<C76871l> interfaceC83974a) {
        return new FlightsInfoSiteModule_ProvideSharedUIRemoteDataSourceFactory(flightsInfoSiteModule, interfaceC83974a);
    }

    public static InterfaceC76870k provideSharedUIRemoteDataSource(FlightsInfoSiteModule flightsInfoSiteModule, C76871l c76871l) {
        return (InterfaceC76870k) C86010f.m270122e(flightsInfoSiteModule.provideSharedUIRemoteDataSource(c76871l));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC76870k get() {
        return provideSharedUIRemoteDataSource(this.module, this.dataSourceProvider.get());
    }
}
