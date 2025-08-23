package com.expedia.bookings.car.tracking;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CarCalendarTracking_Factory implements InterfaceC86007c<CarCalendarTracking> {

    public static final class InstanceHolder {
        private static final CarCalendarTracking_Factory INSTANCE = new CarCalendarTracking_Factory();

        private InstanceHolder() {
        }
    }

    public static CarCalendarTracking_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CarCalendarTracking newInstance() {
        return new CarCalendarTracking();
    }

    @Override // xt3.InterfaceC83974a
    public CarCalendarTracking get() {
        return newInstance();
    }
}
