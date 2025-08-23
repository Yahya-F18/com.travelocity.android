package com.expedia.bookings.launch.tripplanning;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripPlanningTracking_Factory implements InterfaceC86007c<TripPlanningTracking> {

    public static final class InstanceHolder {
        private static final TripPlanningTracking_Factory INSTANCE = new TripPlanningTracking_Factory();

        private InstanceHolder() {
        }
    }

    public static TripPlanningTracking_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TripPlanningTracking newInstance() {
        return new TripPlanningTracking();
    }

    @Override // xt3.InterfaceC83974a
    public TripPlanningTracking get() {
        return newInstance();
    }
}
