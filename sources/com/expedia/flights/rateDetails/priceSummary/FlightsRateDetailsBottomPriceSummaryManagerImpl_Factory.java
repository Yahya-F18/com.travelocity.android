package com.expedia.flights.rateDetails.priceSummary;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.server.EndpointProviderInterface;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsRateDetailsBottomPriceSummaryManagerImpl_Factory implements InterfaceC86007c<FlightsRateDetailsBottomPriceSummaryManagerImpl> {
    private final InterfaceC83974a<EndpointProviderInterface> endpointProviderInterfaceProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public FlightsRateDetailsBottomPriceSummaryManagerImpl_Factory(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2) {
        this.endpointProviderInterfaceProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
    }

    public static FlightsRateDetailsBottomPriceSummaryManagerImpl_Factory create(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2) {
        return new FlightsRateDetailsBottomPriceSummaryManagerImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static FlightsRateDetailsBottomPriceSummaryManagerImpl newInstance(EndpointProviderInterface endpointProviderInterface, StringSource stringSource) {
        return new FlightsRateDetailsBottomPriceSummaryManagerImpl(endpointProviderInterface, stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public FlightsRateDetailsBottomPriceSummaryManagerImpl get() {
        return newInstance(this.endpointProviderInterfaceProvider.get(), this.stringSourceProvider.get());
    }
}
