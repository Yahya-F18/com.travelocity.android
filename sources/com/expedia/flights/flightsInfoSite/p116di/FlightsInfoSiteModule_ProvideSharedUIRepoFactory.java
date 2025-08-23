package com.expedia.flights.flightsInfoSite.p116di;

import uz2.C76874o;
import uz2.InterfaceC76873n;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsInfoSiteModule_ProvideSharedUIRepoFactory implements InterfaceC86007c<InterfaceC76873n> {
    private final FlightsInfoSiteModule module;
    private final InterfaceC83974a<C76874o> repoProvider;

    public FlightsInfoSiteModule_ProvideSharedUIRepoFactory(FlightsInfoSiteModule flightsInfoSiteModule, InterfaceC83974a<C76874o> interfaceC83974a) {
        this.module = flightsInfoSiteModule;
        this.repoProvider = interfaceC83974a;
    }

    public static FlightsInfoSiteModule_ProvideSharedUIRepoFactory create(FlightsInfoSiteModule flightsInfoSiteModule, InterfaceC83974a<C76874o> interfaceC83974a) {
        return new FlightsInfoSiteModule_ProvideSharedUIRepoFactory(flightsInfoSiteModule, interfaceC83974a);
    }

    public static InterfaceC76873n provideSharedUIRepo(FlightsInfoSiteModule flightsInfoSiteModule, C76874o c76874o) {
        return (InterfaceC76873n) C86010f.m270122e(flightsInfoSiteModule.provideSharedUIRepo(c76874o));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC76873n get() {
        return provideSharedUIRepo(this.module, this.repoProvider.get());
    }
}
