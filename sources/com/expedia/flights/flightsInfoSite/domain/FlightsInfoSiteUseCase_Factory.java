package com.expedia.flights.flightsInfoSite.domain;

import com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteRepository;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsInfoSiteUseCase_Factory implements InterfaceC86007c<FlightsInfoSiteUseCase> {
    private final InterfaceC83974a<AbstractC84087k0> dispatcherProvider;
    private final InterfaceC83974a<FlightsInfoSiteRepository> flightsInfoSiteRepositoryProvider;

    public FlightsInfoSiteUseCase_Factory(InterfaceC83974a<FlightsInfoSiteRepository> interfaceC83974a, InterfaceC83974a<AbstractC84087k0> interfaceC83974a2) {
        this.flightsInfoSiteRepositoryProvider = interfaceC83974a;
        this.dispatcherProvider = interfaceC83974a2;
    }

    public static FlightsInfoSiteUseCase_Factory create(InterfaceC83974a<FlightsInfoSiteRepository> interfaceC83974a, InterfaceC83974a<AbstractC84087k0> interfaceC83974a2) {
        return new FlightsInfoSiteUseCase_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static FlightsInfoSiteUseCase newInstance(FlightsInfoSiteRepository flightsInfoSiteRepository, AbstractC84087k0 abstractC84087k0) {
        return new FlightsInfoSiteUseCase(flightsInfoSiteRepository, abstractC84087k0);
    }

    @Override // xt3.InterfaceC83974a
    public FlightsInfoSiteUseCase get() {
        return newInstance(this.flightsInfoSiteRepositoryProvider.get(), this.dispatcherProvider.get());
    }
}
