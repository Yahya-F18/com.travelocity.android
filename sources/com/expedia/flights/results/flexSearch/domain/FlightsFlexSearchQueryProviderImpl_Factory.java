package com.expedia.flights.results.flexSearch.domain;

import com.expedia.flights.search.FlightsSearchHandler;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsFlexSearchQueryProviderImpl_Factory implements InterfaceC86007c<FlightsFlexSearchQueryProviderImpl> {
    private final InterfaceC83974a<FlightsSearchHandler> flightsSearchHandlerProvider;

    public FlightsFlexSearchQueryProviderImpl_Factory(InterfaceC83974a<FlightsSearchHandler> interfaceC83974a) {
        this.flightsSearchHandlerProvider = interfaceC83974a;
    }

    public static FlightsFlexSearchQueryProviderImpl_Factory create(InterfaceC83974a<FlightsSearchHandler> interfaceC83974a) {
        return new FlightsFlexSearchQueryProviderImpl_Factory(interfaceC83974a);
    }

    public static FlightsFlexSearchQueryProviderImpl newInstance(FlightsSearchHandler flightsSearchHandler) {
        return new FlightsFlexSearchQueryProviderImpl(flightsSearchHandler);
    }

    @Override // xt3.InterfaceC83974a
    public FlightsFlexSearchQueryProviderImpl get() {
        return newInstance(this.flightsSearchHandlerProvider.get());
    }
}
