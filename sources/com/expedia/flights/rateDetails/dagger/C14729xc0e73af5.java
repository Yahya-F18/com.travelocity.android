package com.expedia.flights.rateDetails.dagger;

import com.expedia.flights.rateDetails.messagingcard.tracking.FlightsMessagingCardTracking;
import com.expedia.flights.rateDetails.tracking.FlightsRateDetailsTracking;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.rateDetails.dagger.FlightsRateDetailsModule_ProvideFlightsMessagingCardTrackingFactory */
/* loaded from: classes5.dex */
public final class C14729xc0e73af5 implements InterfaceC86007c<FlightsMessagingCardTracking> {
    private final InterfaceC83974a<FlightsRateDetailsTracking> flightRateDetailsTrackingProvider;
    private final FlightsRateDetailsModule module;

    public C14729xc0e73af5(FlightsRateDetailsModule flightsRateDetailsModule, InterfaceC83974a<FlightsRateDetailsTracking> interfaceC83974a) {
        this.module = flightsRateDetailsModule;
        this.flightRateDetailsTrackingProvider = interfaceC83974a;
    }

    public static C14729xc0e73af5 create(FlightsRateDetailsModule flightsRateDetailsModule, InterfaceC83974a<FlightsRateDetailsTracking> interfaceC83974a) {
        return new C14729xc0e73af5(flightsRateDetailsModule, interfaceC83974a);
    }

    public static FlightsMessagingCardTracking provideFlightsMessagingCardTracking(FlightsRateDetailsModule flightsRateDetailsModule, FlightsRateDetailsTracking flightsRateDetailsTracking) {
        return (FlightsMessagingCardTracking) C86010f.m270122e(flightsRateDetailsModule.provideFlightsMessagingCardTracking(flightsRateDetailsTracking));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsMessagingCardTracking get() {
        return provideFlightsMessagingCardTracking(this.module, this.flightRateDetailsTrackingProvider.get());
    }
}
