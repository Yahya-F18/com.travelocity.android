package com.expedia.bookings.itin.common;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinModifyReservationSystemEvent_Factory implements InterfaceC86007c<ItinModifyReservationSystemEvent> {

    public static final class InstanceHolder {
        private static final ItinModifyReservationSystemEvent_Factory INSTANCE = new ItinModifyReservationSystemEvent_Factory();

        private InstanceHolder() {
        }
    }

    public static ItinModifyReservationSystemEvent_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ItinModifyReservationSystemEvent newInstance() {
        return new ItinModifyReservationSystemEvent();
    }

    @Override // xt3.InterfaceC83974a
    public ItinModifyReservationSystemEvent get() {
        return newInstance();
    }
}
