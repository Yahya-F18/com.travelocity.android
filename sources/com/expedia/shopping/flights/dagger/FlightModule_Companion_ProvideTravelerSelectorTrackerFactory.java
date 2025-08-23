package com.expedia.shopping.flights.dagger;

import com.expedia.bookings.androidcommon.travelerselector.analytics.TravelerSelectorTracker;
import com.expedia.flights.tracking.FlightTravelerSelectorTracker;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FlightModule_Companion_ProvideTravelerSelectorTrackerFactory implements InterfaceC86007c<TravelerSelectorTracker> {
    private final InterfaceC83974a<FlightTravelerSelectorTracker> implProvider;

    public FlightModule_Companion_ProvideTravelerSelectorTrackerFactory(InterfaceC83974a<FlightTravelerSelectorTracker> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static FlightModule_Companion_ProvideTravelerSelectorTrackerFactory create(InterfaceC83974a<FlightTravelerSelectorTracker> interfaceC83974a) {
        return new FlightModule_Companion_ProvideTravelerSelectorTrackerFactory(interfaceC83974a);
    }

    public static TravelerSelectorTracker provideTravelerSelectorTracker(FlightTravelerSelectorTracker flightTravelerSelectorTracker) {
        return (TravelerSelectorTracker) C86010f.m270122e(FlightModule.INSTANCE.provideTravelerSelectorTracker(flightTravelerSelectorTracker));
    }

    @Override // xt3.InterfaceC83974a
    public TravelerSelectorTracker get() {
        return provideTravelerSelectorTracker(this.implProvider.get());
    }
}
