package com.expedia.bookings.tripplanning;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TripPlanningFoldersTracking_Factory implements InterfaceC86007c<TripPlanningFoldersTracking> {

    public static final class InstanceHolder {
        private static final TripPlanningFoldersTracking_Factory INSTANCE = new TripPlanningFoldersTracking_Factory();

        private InstanceHolder() {
        }
    }

    public static TripPlanningFoldersTracking_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TripPlanningFoldersTracking newInstance() {
        return new TripPlanningFoldersTracking();
    }

    @Override // xt3.InterfaceC83974a
    public TripPlanningFoldersTracking get() {
        return newInstance();
    }
}
