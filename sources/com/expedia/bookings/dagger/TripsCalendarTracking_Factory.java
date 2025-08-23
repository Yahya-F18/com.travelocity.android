package com.expedia.bookings.dagger;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripsCalendarTracking_Factory implements InterfaceC86007c<TripsCalendarTracking> {

    public static final class InstanceHolder {
        private static final TripsCalendarTracking_Factory INSTANCE = new TripsCalendarTracking_Factory();

        private InstanceHolder() {
        }
    }

    public static TripsCalendarTracking_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TripsCalendarTracking newInstance() {
        return new TripsCalendarTracking();
    }

    @Override // xt3.InterfaceC83974a
    public TripsCalendarTracking get() {
        return newInstance();
    }
}
