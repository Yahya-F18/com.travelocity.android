package com.expedia.bookings.shaketoreport;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class AccelerometerHelper_Factory implements InterfaceC86007c<AccelerometerHelper> {

    public static final class InstanceHolder {
        private static final AccelerometerHelper_Factory INSTANCE = new AccelerometerHelper_Factory();

        private InstanceHolder() {
        }
    }

    public static AccelerometerHelper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AccelerometerHelper newInstance() {
        return new AccelerometerHelper();
    }

    @Override // xt3.InterfaceC83974a
    public AccelerometerHelper get() {
        return newInstance();
    }
}
