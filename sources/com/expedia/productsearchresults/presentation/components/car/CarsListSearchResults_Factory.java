package com.expedia.productsearchresults.presentation.components.car;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class CarsListSearchResults_Factory implements InterfaceC86007c<CarsListSearchResults> {

    public static final class InstanceHolder {
        private static final CarsListSearchResults_Factory INSTANCE = new CarsListSearchResults_Factory();

        private InstanceHolder() {
        }
    }

    public static CarsListSearchResults_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CarsListSearchResults newInstance() {
        return new CarsListSearchResults();
    }

    @Override // xt3.InterfaceC83974a
    public CarsListSearchResults get() {
        return newInstance();
    }
}
