package com.expedia.flights.tracking;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightCalendarTracking_Factory implements InterfaceC86007c<FlightCalendarTracking> {

    public static final class InstanceHolder {
        private static final FlightCalendarTracking_Factory INSTANCE = new FlightCalendarTracking_Factory();

        private InstanceHolder() {
        }
    }

    public static FlightCalendarTracking_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static FlightCalendarTracking newInstance() {
        return new FlightCalendarTracking();
    }

    @Override // xt3.InterfaceC83974a
    public FlightCalendarTracking get() {
        return newInstance();
    }
}
