package com.expedia.flights.tracking;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightTravelerSelectorTracker_Factory implements InterfaceC86007c<FlightTravelerSelectorTracker> {

    public static final class InstanceHolder {
        private static final FlightTravelerSelectorTracker_Factory INSTANCE = new FlightTravelerSelectorTracker_Factory();

        private InstanceHolder() {
        }
    }

    public static FlightTravelerSelectorTracker_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static FlightTravelerSelectorTracker newInstance() {
        return new FlightTravelerSelectorTracker();
    }

    @Override // xt3.InterfaceC83974a
    public FlightTravelerSelectorTracker get() {
        return newInstance();
    }
}
