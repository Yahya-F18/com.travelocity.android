package com.expedia.flights.shared.dagger;

import com.expedia.flights.results.trackPricesWidget.tracking.FlightsPriceAlertTracking;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.shared.dagger.FlightsLibSharedModule_ProvideFlightsPriceAlertTracking$flights_releaseFactory */
/* loaded from: classes5.dex */
public final class C15162xe50550cb implements InterfaceC86007c<FlightsPriceAlertTracking> {
    private final FlightsLibSharedModule module;

    public C15162xe50550cb(FlightsLibSharedModule flightsLibSharedModule) {
        this.module = flightsLibSharedModule;
    }

    public static C15162xe50550cb create(FlightsLibSharedModule flightsLibSharedModule) {
        return new C15162xe50550cb(flightsLibSharedModule);
    }

    public static FlightsPriceAlertTracking provideFlightsPriceAlertTracking$flights_release(FlightsLibSharedModule flightsLibSharedModule) {
        return (FlightsPriceAlertTracking) C86010f.m270122e(flightsLibSharedModule.provideFlightsPriceAlertTracking$flights_release());
    }

    @Override // xt3.InterfaceC83974a
    public FlightsPriceAlertTracking get() {
        return provideFlightsPriceAlertTracking$flights_release(this.module);
    }
}
