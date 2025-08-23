package com.expedia.flights.results.dagger;

import com.expedia.flights.results.flexSearch.domain.FlexSearchQueryProvider;
import com.expedia.flights.results.flexSearch.domain.FlightsFlexSearchQueryProviderImpl;
import p026ap.FlightsFlexibleDiscoverySearchQuery;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsResultModule_ProvideFlexSearchQueryProviderFactory implements InterfaceC86007c<FlexSearchQueryProvider<FlightsFlexibleDiscoverySearchQuery>> {
    private final InterfaceC83974a<FlightsFlexSearchQueryProviderImpl> flightsFlexSearchQueryProviderImplProvider;
    private final FlightsResultModule module;

    public FlightsResultModule_ProvideFlexSearchQueryProviderFactory(FlightsResultModule flightsResultModule, InterfaceC83974a<FlightsFlexSearchQueryProviderImpl> interfaceC83974a) {
        this.module = flightsResultModule;
        this.flightsFlexSearchQueryProviderImplProvider = interfaceC83974a;
    }

    public static FlightsResultModule_ProvideFlexSearchQueryProviderFactory create(FlightsResultModule flightsResultModule, InterfaceC83974a<FlightsFlexSearchQueryProviderImpl> interfaceC83974a) {
        return new FlightsResultModule_ProvideFlexSearchQueryProviderFactory(flightsResultModule, interfaceC83974a);
    }

    public static FlexSearchQueryProvider<FlightsFlexibleDiscoverySearchQuery> provideFlexSearchQueryProvider(FlightsResultModule flightsResultModule, FlightsFlexSearchQueryProviderImpl flightsFlexSearchQueryProviderImpl) {
        return (FlexSearchQueryProvider) C86010f.m270122e(flightsResultModule.provideFlexSearchQueryProvider(flightsFlexSearchQueryProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public FlexSearchQueryProvider<FlightsFlexibleDiscoverySearchQuery> get() {
        return provideFlexSearchQueryProvider(this.module, this.flightsFlexSearchQueryProviderImplProvider.get());
    }
}
