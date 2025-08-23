package com.expedia.cars.shared;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CarsDetailSharedStateImpl_Factory implements InterfaceC86007c<CarsDetailSharedStateImpl> {

    public static final class InstanceHolder {
        private static final CarsDetailSharedStateImpl_Factory INSTANCE = new CarsDetailSharedStateImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static CarsDetailSharedStateImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CarsDetailSharedStateImpl newInstance() {
        return new CarsDetailSharedStateImpl();
    }

    @Override // xt3.InterfaceC83974a
    public CarsDetailSharedStateImpl get() {
        return newInstance();
    }
}
