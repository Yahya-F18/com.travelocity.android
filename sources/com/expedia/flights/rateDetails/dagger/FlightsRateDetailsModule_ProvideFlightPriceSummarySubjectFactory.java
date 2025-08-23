package com.expedia.flights.rateDetails.dagger;

import p415lq.FlightsPriceSummary;
import vt3.C78332b;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsRateDetailsModule_ProvideFlightPriceSummarySubjectFactory implements InterfaceC86007c<C78332b<FlightsPriceSummary>> {
    private final FlightsRateDetailsModule module;

    public FlightsRateDetailsModule_ProvideFlightPriceSummarySubjectFactory(FlightsRateDetailsModule flightsRateDetailsModule) {
        this.module = flightsRateDetailsModule;
    }

    public static FlightsRateDetailsModule_ProvideFlightPriceSummarySubjectFactory create(FlightsRateDetailsModule flightsRateDetailsModule) {
        return new FlightsRateDetailsModule_ProvideFlightPriceSummarySubjectFactory(flightsRateDetailsModule);
    }

    public static C78332b<FlightsPriceSummary> provideFlightPriceSummarySubject(FlightsRateDetailsModule flightsRateDetailsModule) {
        return (C78332b) C86010f.m270122e(flightsRateDetailsModule.provideFlightPriceSummarySubject());
    }

    @Override // xt3.InterfaceC83974a
    public C78332b<FlightsPriceSummary> get() {
        return provideFlightPriceSummarySubject(this.module);
    }
}
