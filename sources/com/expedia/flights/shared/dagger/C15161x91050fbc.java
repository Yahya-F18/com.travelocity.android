package com.expedia.flights.shared.dagger;

import com.expedia.flights.shared.tracking.FlightsPageLoadOmnitureTracking;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.shared.dagger.FlightsLibSharedModule_ProvideFlightsPageLoadOmnitureTracking$flights_releaseFactory */
/* loaded from: classes5.dex */
public final class C15161x91050fbc implements InterfaceC86007c<FlightsPageLoadOmnitureTracking> {
    private final FlightsLibSharedModule module;

    public C15161x91050fbc(FlightsLibSharedModule flightsLibSharedModule) {
        this.module = flightsLibSharedModule;
    }

    public static C15161x91050fbc create(FlightsLibSharedModule flightsLibSharedModule) {
        return new C15161x91050fbc(flightsLibSharedModule);
    }

    public static FlightsPageLoadOmnitureTracking provideFlightsPageLoadOmnitureTracking$flights_release(FlightsLibSharedModule flightsLibSharedModule) {
        return (FlightsPageLoadOmnitureTracking) C86010f.m270122e(flightsLibSharedModule.provideFlightsPageLoadOmnitureTracking$flights_release());
    }

    @Override // xt3.InterfaceC83974a
    public FlightsPageLoadOmnitureTracking get() {
        return provideFlightsPageLoadOmnitureTracking$flights_release(this.module);
    }
}
