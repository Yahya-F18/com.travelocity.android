package com.expedia.flights.rateDetails.bag;

import com.expedia.flights.rateDetails.ancillary.tracking.FlightsAncillaryTracking;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class FlightsBagsSelectionFragment_MembersInjector implements InterfaceC53110b<FlightsBagsSelectionFragment> {
    private final InterfaceC83974a<FlightsBaggageAncillaryDataProvider> flightsBaggageAncillaryDataProvider;
    private final InterfaceC83974a<FlightsAncillaryTracking> trackingProvider;

    public FlightsBagsSelectionFragment_MembersInjector(InterfaceC83974a<FlightsAncillaryTracking> interfaceC83974a, InterfaceC83974a<FlightsBaggageAncillaryDataProvider> interfaceC83974a2) {
        this.trackingProvider = interfaceC83974a;
        this.flightsBaggageAncillaryDataProvider = interfaceC83974a2;
    }

    public static InterfaceC53110b<FlightsBagsSelectionFragment> create(InterfaceC83974a<FlightsAncillaryTracking> interfaceC83974a, InterfaceC83974a<FlightsBaggageAncillaryDataProvider> interfaceC83974a2) {
        return new FlightsBagsSelectionFragment_MembersInjector(interfaceC83974a, interfaceC83974a2);
    }

    public static void injectFlightsBaggageAncillaryDataProvider(FlightsBagsSelectionFragment flightsBagsSelectionFragment, FlightsBaggageAncillaryDataProvider flightsBaggageAncillaryDataProvider) {
        flightsBagsSelectionFragment.flightsBaggageAncillaryDataProvider = flightsBaggageAncillaryDataProvider;
    }

    public static void injectTrackingProvider(FlightsBagsSelectionFragment flightsBagsSelectionFragment, FlightsAncillaryTracking flightsAncillaryTracking) {
        flightsBagsSelectionFragment.trackingProvider = flightsAncillaryTracking;
    }

    public void injectMembers(FlightsBagsSelectionFragment flightsBagsSelectionFragment) {
        injectTrackingProvider(flightsBagsSelectionFragment, this.trackingProvider.get());
        injectFlightsBaggageAncillaryDataProvider(flightsBagsSelectionFragment, this.flightsBaggageAncillaryDataProvider.get());
    }
}
