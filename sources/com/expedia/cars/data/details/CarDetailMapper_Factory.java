package com.expedia.cars.data.details;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CarDetailMapper_Factory implements InterfaceC86007c<CarDetailMapper> {

    public static final class InstanceHolder {
        private static final CarDetailMapper_Factory INSTANCE = new CarDetailMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static CarDetailMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CarDetailMapper newInstance() {
        return new CarDetailMapper();
    }

    @Override // xt3.InterfaceC83974a
    public CarDetailMapper get() {
        return newInstance();
    }
}
