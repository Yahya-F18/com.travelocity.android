package com.expedia.flights.flightsInfoSite.domain;

import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.flights.flightsInfoSite.data.FlightsMetaDeeplinkResolveRepository;
import com.expedia.flights.search.utils.FlightSearchFragmentJourneyHelper;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsMetaDeeplinkResolveUseCase_Factory implements InterfaceC86007c<FlightsMetaDeeplinkResolveUseCase> {
    private final InterfaceC83974a<AbstractC84087k0> dispatcherProvider;
    private final InterfaceC83974a<IFetchResources> fetchResourcesProvider;
    private final InterfaceC83974a<FlightSearchFragmentJourneyHelper> flightSearchFragmentJourneyHelperProvider;
    private final InterfaceC83974a<FlightsMetaDeeplinkResolveRepository> flightsMetaDeeplinkResolveRepositoryProvider;

    public FlightsMetaDeeplinkResolveUseCase_Factory(InterfaceC83974a<FlightsMetaDeeplinkResolveRepository> interfaceC83974a, InterfaceC83974a<FlightSearchFragmentJourneyHelper> interfaceC83974a2, InterfaceC83974a<IFetchResources> interfaceC83974a3, InterfaceC83974a<AbstractC84087k0> interfaceC83974a4) {
        this.flightsMetaDeeplinkResolveRepositoryProvider = interfaceC83974a;
        this.flightSearchFragmentJourneyHelperProvider = interfaceC83974a2;
        this.fetchResourcesProvider = interfaceC83974a3;
        this.dispatcherProvider = interfaceC83974a4;
    }

    public static FlightsMetaDeeplinkResolveUseCase_Factory create(InterfaceC83974a<FlightsMetaDeeplinkResolveRepository> interfaceC83974a, InterfaceC83974a<FlightSearchFragmentJourneyHelper> interfaceC83974a2, InterfaceC83974a<IFetchResources> interfaceC83974a3, InterfaceC83974a<AbstractC84087k0> interfaceC83974a4) {
        return new FlightsMetaDeeplinkResolveUseCase_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static FlightsMetaDeeplinkResolveUseCase newInstance(FlightsMetaDeeplinkResolveRepository flightsMetaDeeplinkResolveRepository, FlightSearchFragmentJourneyHelper flightSearchFragmentJourneyHelper, IFetchResources iFetchResources, AbstractC84087k0 abstractC84087k0) {
        return new FlightsMetaDeeplinkResolveUseCase(flightsMetaDeeplinkResolveRepository, flightSearchFragmentJourneyHelper, iFetchResources, abstractC84087k0);
    }

    @Override // xt3.InterfaceC83974a
    public FlightsMetaDeeplinkResolveUseCase get() {
        return newInstance(this.flightsMetaDeeplinkResolveRepositoryProvider.get(), this.flightSearchFragmentJourneyHelperProvider.get(), this.fetchResourcesProvider.get(), this.dispatcherProvider.get());
    }
}
