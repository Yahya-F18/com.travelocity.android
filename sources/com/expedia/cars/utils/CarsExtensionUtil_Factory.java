package com.expedia.cars.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CarsExtensionUtil_Factory implements InterfaceC86007c<CarsExtensionUtil> {

    public static final class InstanceHolder {
        private static final CarsExtensionUtil_Factory INSTANCE = new CarsExtensionUtil_Factory();

        private InstanceHolder() {
        }
    }

    public static CarsExtensionUtil_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CarsExtensionUtil newInstance() {
        return new CarsExtensionUtil();
    }

    @Override // xt3.InterfaceC83974a
    public CarsExtensionUtil get() {
        return newInstance();
    }
}
