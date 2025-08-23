package com.expedia.flights.results.flexSearch.dagger;

import com.expedia.flights.results.flexSearch.domain.FlexSearchQueryProvider;
import com.expedia.flights.results.flexSearch.domain.FlightsFlexSearchQueryProviderImpl;
import p026ap.FlightsFlexibleDiscoverySearchQuery;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlexSearchModule_ProvideFlexSearchQueryProviderFactory implements InterfaceC86007c<FlexSearchQueryProvider<FlightsFlexibleDiscoverySearchQuery>> {
    private final InterfaceC83974a<FlightsFlexSearchQueryProviderImpl> flightsFlexSearchQueryProviderImplProvider;
    private final FlexSearchModule module;

    public FlexSearchModule_ProvideFlexSearchQueryProviderFactory(FlexSearchModule flexSearchModule, InterfaceC83974a<FlightsFlexSearchQueryProviderImpl> interfaceC83974a) {
        this.module = flexSearchModule;
        this.flightsFlexSearchQueryProviderImplProvider = interfaceC83974a;
    }

    public static FlexSearchModule_ProvideFlexSearchQueryProviderFactory create(FlexSearchModule flexSearchModule, InterfaceC83974a<FlightsFlexSearchQueryProviderImpl> interfaceC83974a) {
        return new FlexSearchModule_ProvideFlexSearchQueryProviderFactory(flexSearchModule, interfaceC83974a);
    }

    public static FlexSearchQueryProvider<FlightsFlexibleDiscoverySearchQuery> provideFlexSearchQueryProvider(FlexSearchModule flexSearchModule, FlightsFlexSearchQueryProviderImpl flightsFlexSearchQueryProviderImpl) {
        return (FlexSearchQueryProvider) C86010f.m270122e(flexSearchModule.provideFlexSearchQueryProvider(flightsFlexSearchQueryProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public FlexSearchQueryProvider<FlightsFlexibleDiscoverySearchQuery> get() {
        return provideFlexSearchQueryProvider(this.module, this.flightsFlexSearchQueryProviderImplProvider.get());
    }
}
