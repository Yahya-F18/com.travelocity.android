package com.expedia.flights.results.dagger;

import com.expedia.flights.shared.tracking.FlightsPageNameProviderImpl;
import com.expedia.flights.shared.tracking.PageNameProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.results.dagger.FlightsResultModule_ProvideResultsPageNameProvider$flights_releaseFactory */
/* loaded from: classes5.dex */
public final class C14887x205afa30 implements InterfaceC86007c<PageNameProvider> {
    private final InterfaceC83974a<FlightsPageNameProviderImpl> implProvider;
    private final FlightsResultModule module;

    public C14887x205afa30(FlightsResultModule flightsResultModule, InterfaceC83974a<FlightsPageNameProviderImpl> interfaceC83974a) {
        this.module = flightsResultModule;
        this.implProvider = interfaceC83974a;
    }

    public static C14887x205afa30 create(FlightsResultModule flightsResultModule, InterfaceC83974a<FlightsPageNameProviderImpl> interfaceC83974a) {
        return new C14887x205afa30(flightsResultModule, interfaceC83974a);
    }

    public static PageNameProvider provideResultsPageNameProvider$flights_release(FlightsResultModule flightsResultModule, FlightsPageNameProviderImpl flightsPageNameProviderImpl) {
        return (PageNameProvider) C86010f.m270122e(flightsResultModule.provideResultsPageNameProvider$flights_release(flightsPageNameProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public PageNameProvider get() {
        return provideResultsPageNameProvider$flights_release(this.module, this.implProvider.get());
    }
}
