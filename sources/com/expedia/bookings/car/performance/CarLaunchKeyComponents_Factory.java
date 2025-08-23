package com.expedia.bookings.car.performance;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CarLaunchKeyComponents_Factory implements InterfaceC86007c<CarLaunchKeyComponents> {

    public static final class InstanceHolder {
        private static final CarLaunchKeyComponents_Factory INSTANCE = new CarLaunchKeyComponents_Factory();

        private InstanceHolder() {
        }
    }

    public static CarLaunchKeyComponents_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CarLaunchKeyComponents newInstance() {
        return new CarLaunchKeyComponents();
    }

    @Override // xt3.InterfaceC83974a
    public CarLaunchKeyComponents get() {
        return newInstance();
    }
}
