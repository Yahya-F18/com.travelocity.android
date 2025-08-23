package com.expedia.productsearchforms.keyComponents;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class CarsSearchFormsKeyComponents_Factory implements InterfaceC86007c<CarsSearchFormsKeyComponents> {

    public static final class InstanceHolder {
        private static final CarsSearchFormsKeyComponents_Factory INSTANCE = new CarsSearchFormsKeyComponents_Factory();

        private InstanceHolder() {
        }
    }

    public static CarsSearchFormsKeyComponents_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CarsSearchFormsKeyComponents newInstance() {
        return new CarsSearchFormsKeyComponents();
    }

    @Override // xt3.InterfaceC83974a
    public CarsSearchFormsKeyComponents get() {
        return newInstance();
    }
}
