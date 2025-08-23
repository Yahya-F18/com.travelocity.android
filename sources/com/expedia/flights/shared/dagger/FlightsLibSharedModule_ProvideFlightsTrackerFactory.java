package com.expedia.flights.shared.dagger;

import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsLibSharedModule_ProvideFlightsTrackerFactory implements InterfaceC86007c<UISPrimeTracking> {
    private final InterfaceC83974a<UISPrimeTrackingImpl> implProvider;
    private final FlightsLibSharedModule module;

    public FlightsLibSharedModule_ProvideFlightsTrackerFactory(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<UISPrimeTrackingImpl> interfaceC83974a) {
        this.module = flightsLibSharedModule;
        this.implProvider = interfaceC83974a;
    }

    public static FlightsLibSharedModule_ProvideFlightsTrackerFactory create(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<UISPrimeTrackingImpl> interfaceC83974a) {
        return new FlightsLibSharedModule_ProvideFlightsTrackerFactory(flightsLibSharedModule, interfaceC83974a);
    }

    public static UISPrimeTracking provideFlightsTracker(FlightsLibSharedModule flightsLibSharedModule, UISPrimeTrackingImpl uISPrimeTrackingImpl) {
        return (UISPrimeTracking) C86010f.m270122e(flightsLibSharedModule.provideFlightsTracker(uISPrimeTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public UISPrimeTracking get() {
        return provideFlightsTracker(this.module, this.implProvider.get());
    }
}
