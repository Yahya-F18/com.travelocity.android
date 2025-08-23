package com.expedia.bookings.tracking;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TripsCustomerNotificationTracking_Factory implements InterfaceC86007c<TripsCustomerNotificationTracking> {

    public static final class InstanceHolder {
        private static final TripsCustomerNotificationTracking_Factory INSTANCE = new TripsCustomerNotificationTracking_Factory();

        private InstanceHolder() {
        }
    }

    public static TripsCustomerNotificationTracking_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TripsCustomerNotificationTracking newInstance() {
        return new TripsCustomerNotificationTracking();
    }

    @Override // xt3.InterfaceC83974a
    public TripsCustomerNotificationTracking get() {
        return newInstance();
    }
}
