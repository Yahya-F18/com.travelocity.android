package com.expedia.flights.results.flexSearch.domain;

import com.expedia.bookings.androidcommon.utils.fetchresource.FetchResources;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.search.FlightsSearchHandler;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsFlexSearchUseCaseImpl_Factory implements InterfaceC86007c<FlightsFlexSearchUseCaseImpl> {
    private final InterfaceC83974a<FetchResources> fetchResourcesProvider;
    private final InterfaceC83974a<FlightsSearchHandler> flightsSearchHandlerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public FlightsFlexSearchUseCaseImpl_Factory(InterfaceC83974a<FlightsSearchHandler> interfaceC83974a, InterfaceC83974a<FetchResources> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3) {
        this.flightsSearchHandlerProvider = interfaceC83974a;
        this.fetchResourcesProvider = interfaceC83974a2;
        this.tnLEvaluatorProvider = interfaceC83974a3;
    }

    public static FlightsFlexSearchUseCaseImpl_Factory create(InterfaceC83974a<FlightsSearchHandler> interfaceC83974a, InterfaceC83974a<FetchResources> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3) {
        return new FlightsFlexSearchUseCaseImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static FlightsFlexSearchUseCaseImpl newInstance(FlightsSearchHandler flightsSearchHandler, FetchResources fetchResources, TnLEvaluator tnLEvaluator) {
        return new FlightsFlexSearchUseCaseImpl(flightsSearchHandler, fetchResources, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public FlightsFlexSearchUseCaseImpl get() {
        return newInstance(this.flightsSearchHandlerProvider.get(), this.fetchResourcesProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
