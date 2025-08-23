package com.expedia.bookings.car.tracking;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CarTracking_Factory implements InterfaceC86007c<CarTracking> {

    public static final class InstanceHolder {
        private static final CarTracking_Factory INSTANCE = new CarTracking_Factory();

        private InstanceHolder() {
        }
    }

    public static CarTracking_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CarTracking newInstance() {
        return new CarTracking();
    }

    @Override // xt3.InterfaceC83974a
    public CarTracking get() {
        return newInstance();
    }
}
