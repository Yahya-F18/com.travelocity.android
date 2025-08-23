package com.expedia.flights.rateDetails.dagger;

import com.expedia.flights.details.tracking.FlightsDetailsViewTracking;
import com.expedia.flights.rateDetails.tracking.FlightsRateDetailsTracking;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.rateDetails.dagger.FlightsRateDetailsModule_ProvideFlightsDetailsViewTrackingFactory */
/* loaded from: classes5.dex */
public final class C14728xfcee7442 implements InterfaceC86007c<FlightsDetailsViewTracking> {
    private final InterfaceC83974a<FlightsRateDetailsTracking> flightRateDetailsTrackingProvider;
    private final FlightsRateDetailsModule module;

    public C14728xfcee7442(FlightsRateDetailsModule flightsRateDetailsModule, InterfaceC83974a<FlightsRateDetailsTracking> interfaceC83974a) {
        this.module = flightsRateDetailsModule;
        this.flightRateDetailsTrackingProvider = interfaceC83974a;
    }

    public static C14728xfcee7442 create(FlightsRateDetailsModule flightsRateDetailsModule, InterfaceC83974a<FlightsRateDetailsTracking> interfaceC83974a) {
        return new C14728xfcee7442(flightsRateDetailsModule, interfaceC83974a);
    }

    public static FlightsDetailsViewTracking provideFlightsDetailsViewTracking(FlightsRateDetailsModule flightsRateDetailsModule, FlightsRateDetailsTracking flightsRateDetailsTracking) {
        return (FlightsDetailsViewTracking) C86010f.m270122e(flightsRateDetailsModule.provideFlightsDetailsViewTracking(flightsRateDetailsTracking));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsDetailsViewTracking get() {
        return provideFlightsDetailsViewTracking(this.module, this.flightRateDetailsTrackingProvider.get());
    }
}
