package com.expedia.productdetails.presentation.components;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProductSpacesComponent_Factory implements InterfaceC86007c<ProductSpacesComponent> {

    public static final class InstanceHolder {
        private static final ProductSpacesComponent_Factory INSTANCE = new ProductSpacesComponent_Factory();

        private InstanceHolder() {
        }
    }

    public static ProductSpacesComponent_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ProductSpacesComponent newInstance() {
        return new ProductSpacesComponent();
    }

    @Override // xt3.InterfaceC83974a
    public ProductSpacesComponent get() {
        return newInstance();
    }
}
