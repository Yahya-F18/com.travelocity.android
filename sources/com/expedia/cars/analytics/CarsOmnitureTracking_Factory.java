package com.expedia.cars.analytics;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CarsOmnitureTracking_Factory implements InterfaceC86007c<CarsOmnitureTracking> {

    public static final class InstanceHolder {
        private static final CarsOmnitureTracking_Factory INSTANCE = new CarsOmnitureTracking_Factory();

        private InstanceHolder() {
        }
    }

    public static CarsOmnitureTracking_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CarsOmnitureTracking newInstance() {
        return new CarsOmnitureTracking();
    }

    @Override // xt3.InterfaceC83974a
    public CarsOmnitureTracking get() {
        return newInstance();
    }
}
