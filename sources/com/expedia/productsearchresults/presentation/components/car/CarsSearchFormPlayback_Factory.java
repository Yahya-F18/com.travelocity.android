package com.expedia.productsearchresults.presentation.components.car;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class CarsSearchFormPlayback_Factory implements InterfaceC86007c<CarsSearchFormPlayback> {

    public static final class InstanceHolder {
        private static final CarsSearchFormPlayback_Factory INSTANCE = new CarsSearchFormPlayback_Factory();

        private InstanceHolder() {
        }
    }

    public static CarsSearchFormPlayback_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CarsSearchFormPlayback newInstance() {
        return new CarsSearchFormPlayback();
    }

    @Override // xt3.InterfaceC83974a
    public CarsSearchFormPlayback get() {
        return newInstance();
    }
}
