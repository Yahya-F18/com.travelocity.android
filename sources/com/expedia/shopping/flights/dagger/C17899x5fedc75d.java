package com.expedia.shopping.flights.dagger;

import com.expedia.flights.network.search.builder.FlightsSearchQueryParamsBuilder;
import com.expedia.flights.network.search.builder.SearchQueryParamsBuilder;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_ProvideFlightsSearchQueryParamsBuilderFactory */
/* loaded from: classes6.dex */
public final class C17899x5fedc75d implements InterfaceC86007c<SearchQueryParamsBuilder> {
    private final InterfaceC83974a<FlightsSearchQueryParamsBuilder> implProvider;

    public C17899x5fedc75d(InterfaceC83974a<FlightsSearchQueryParamsBuilder> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static C17899x5fedc75d create(InterfaceC83974a<FlightsSearchQueryParamsBuilder> interfaceC83974a) {
        return new C17899x5fedc75d(interfaceC83974a);
    }

    public static SearchQueryParamsBuilder provideFlightsSearchQueryParamsBuilder(FlightsSearchQueryParamsBuilder flightsSearchQueryParamsBuilder) {
        return (SearchQueryParamsBuilder) C86010f.m270122e(FlightModule.INSTANCE.provideFlightsSearchQueryParamsBuilder(flightsSearchQueryParamsBuilder));
    }

    @Override // xt3.InterfaceC83974a
    public SearchQueryParamsBuilder get() {
        return provideFlightsSearchQueryParamsBuilder(this.implProvider.get());
    }
}
