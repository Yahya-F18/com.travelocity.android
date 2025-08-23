package com.expedia.bookings.launch.trip;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripLaunchTracking_Factory implements InterfaceC86007c<TripLaunchTracking> {

    public static final class InstanceHolder {
        private static final TripLaunchTracking_Factory INSTANCE = new TripLaunchTracking_Factory();

        private InstanceHolder() {
        }
    }

    public static TripLaunchTracking_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TripLaunchTracking newInstance() {
        return new TripLaunchTracking();
    }

    @Override // xt3.InterfaceC83974a
    public TripLaunchTracking get() {
        return newInstance();
    }
}
