package com.expedia.productdetails.presentation.components;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProductOffersComponent_Factory implements InterfaceC86007c<ProductOffersComponent> {

    public static final class InstanceHolder {
        private static final ProductOffersComponent_Factory INSTANCE = new ProductOffersComponent_Factory();

        private InstanceHolder() {
        }
    }

    public static ProductOffersComponent_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ProductOffersComponent newInstance() {
        return new ProductOffersComponent();
    }

    @Override // xt3.InterfaceC83974a
    public ProductOffersComponent get() {
        return newInstance();
    }
}
