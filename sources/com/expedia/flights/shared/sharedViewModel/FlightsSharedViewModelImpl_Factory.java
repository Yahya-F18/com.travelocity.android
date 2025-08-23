package com.expedia.flights.shared.sharedViewModel;

import com.expedia.flights.details.FlightsDetailsFragmentDataHandler;
import com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler;
import com.expedia.flights.search.FlightsSearchHandler;
import com.expedia.flights.shared.tracking.FlightsPageIdentityProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsSharedViewModelImpl_Factory implements InterfaceC86007c<FlightsSharedViewModelImpl> {
    private final InterfaceC83974a<FlightsDetailsFragmentDataHandler> flightsDetailsFragmentDataHandlerProvider;
    private final InterfaceC83974a<FlightsRateDetailsDataHandler> flightsRateDetailsFragmentDataHandlerProvider;
    private final InterfaceC83974a<FlightsPageIdentityProvider> pageIdentityProvider;
    private final InterfaceC83974a<FlightsSearchHandler> searchHandlerProvider;

    public FlightsSharedViewModelImpl_Factory(InterfaceC83974a<FlightsDetailsFragmentDataHandler> interfaceC83974a, InterfaceC83974a<FlightsRateDetailsDataHandler> interfaceC83974a2, InterfaceC83974a<FlightsSearchHandler> interfaceC83974a3, InterfaceC83974a<FlightsPageIdentityProvider> interfaceC83974a4) {
        this.flightsDetailsFragmentDataHandlerProvider = interfaceC83974a;
        this.flightsRateDetailsFragmentDataHandlerProvider = interfaceC83974a2;
        this.searchHandlerProvider = interfaceC83974a3;
        this.pageIdentityProvider = interfaceC83974a4;
    }

    public static FlightsSharedViewModelImpl_Factory create(InterfaceC83974a<FlightsDetailsFragmentDataHandler> interfaceC83974a, InterfaceC83974a<FlightsRateDetailsDataHandler> interfaceC83974a2, InterfaceC83974a<FlightsSearchHandler> interfaceC83974a3, InterfaceC83974a<FlightsPageIdentityProvider> interfaceC83974a4) {
        return new FlightsSharedViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static FlightsSharedViewModelImpl newInstance(FlightsDetailsFragmentDataHandler flightsDetailsFragmentDataHandler, FlightsRateDetailsDataHandler flightsRateDetailsDataHandler, FlightsSearchHandler flightsSearchHandler, FlightsPageIdentityProvider flightsPageIdentityProvider) {
        return new FlightsSharedViewModelImpl(flightsDetailsFragmentDataHandler, flightsRateDetailsDataHandler, flightsSearchHandler, flightsPageIdentityProvider);
    }

    @Override // xt3.InterfaceC83974a
    public FlightsSharedViewModelImpl get() {
        return newInstance(this.flightsDetailsFragmentDataHandlerProvider.get(), this.flightsRateDetailsFragmentDataHandlerProvider.get(), this.searchHandlerProvider.get(), this.pageIdentityProvider.get());
    }
}
