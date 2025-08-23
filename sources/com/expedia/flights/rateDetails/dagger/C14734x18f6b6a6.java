package com.expedia.flights.rateDetails.dagger;

import com.expedia.flights.rateDetails.tracking.FlightRateDetailsStepIndicatorTracking;
import com.expedia.flights.rateDetails.tracking.FlightRateDetailsStepIndicatorTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.rateDetails.dagger.FlightsRateDetailsModule_ProvideFlightsStepIndicatorTrackingFactory */
/* loaded from: classes5.dex */
public final class C14734x18f6b6a6 implements InterfaceC86007c<FlightRateDetailsStepIndicatorTracking> {
    private final InterfaceC83974a<FlightRateDetailsStepIndicatorTrackingImpl> implProvider;
    private final FlightsRateDetailsModule module;

    public C14734x18f6b6a6(FlightsRateDetailsModule flightsRateDetailsModule, InterfaceC83974a<FlightRateDetailsStepIndicatorTrackingImpl> interfaceC83974a) {
        this.module = flightsRateDetailsModule;
        this.implProvider = interfaceC83974a;
    }

    public static C14734x18f6b6a6 create(FlightsRateDetailsModule flightsRateDetailsModule, InterfaceC83974a<FlightRateDetailsStepIndicatorTrackingImpl> interfaceC83974a) {
        return new C14734x18f6b6a6(flightsRateDetailsModule, interfaceC83974a);
    }

    public static FlightRateDetailsStepIndicatorTracking provideFlightsStepIndicatorTracking(FlightsRateDetailsModule flightsRateDetailsModule, FlightRateDetailsStepIndicatorTrackingImpl flightRateDetailsStepIndicatorTrackingImpl) {
        return (FlightRateDetailsStepIndicatorTracking) C86010f.m270122e(flightsRateDetailsModule.provideFlightsStepIndicatorTracking(flightRateDetailsStepIndicatorTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public FlightRateDetailsStepIndicatorTracking get() {
        return provideFlightsStepIndicatorTracking(this.module, this.implProvider.get());
    }
}
