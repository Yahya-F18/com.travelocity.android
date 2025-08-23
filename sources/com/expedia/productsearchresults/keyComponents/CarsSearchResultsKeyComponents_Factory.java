package com.expedia.productsearchresults.keyComponents;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class CarsSearchResultsKeyComponents_Factory implements InterfaceC86007c<CarsSearchResultsKeyComponents> {

    public static final class InstanceHolder {
        private static final CarsSearchResultsKeyComponents_Factory INSTANCE = new CarsSearchResultsKeyComponents_Factory();

        private InstanceHolder() {
        }
    }

    public static CarsSearchResultsKeyComponents_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CarsSearchResultsKeyComponents newInstance() {
        return new CarsSearchResultsKeyComponents();
    }

    @Override // xt3.InterfaceC83974a
    public CarsSearchResultsKeyComponents get() {
        return newInstance();
    }
}
