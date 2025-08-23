package com.expedia.productdetails.presentation.components;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProductAmenitiesComponent_Factory implements InterfaceC86007c<ProductAmenitiesComponent> {

    public static final class InstanceHolder {
        private static final ProductAmenitiesComponent_Factory INSTANCE = new ProductAmenitiesComponent_Factory();

        private InstanceHolder() {
        }
    }

    public static ProductAmenitiesComponent_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ProductAmenitiesComponent newInstance() {
        return new ProductAmenitiesComponent();
    }

    @Override // xt3.InterfaceC83974a
    public ProductAmenitiesComponent get() {
        return newInstance();
    }
}
