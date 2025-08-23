package com.expedia.cars.data.dropoff;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class DropOffMapper_Factory implements InterfaceC86007c<DropOffMapper> {

    public static final class InstanceHolder {
        private static final DropOffMapper_Factory INSTANCE = new DropOffMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static DropOffMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DropOffMapper newInstance() {
        return new DropOffMapper();
    }

    @Override // xt3.InterfaceC83974a
    public DropOffMapper get() {
        return newInstance();
    }
}
