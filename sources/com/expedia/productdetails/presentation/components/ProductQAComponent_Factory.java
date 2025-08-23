package com.expedia.productdetails.presentation.components;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProductQAComponent_Factory implements InterfaceC86007c<ProductQAComponent> {

    public static final class InstanceHolder {
        private static final ProductQAComponent_Factory INSTANCE = new ProductQAComponent_Factory();

        private InstanceHolder() {
        }
    }

    public static ProductQAComponent_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ProductQAComponent newInstance() {
        return new ProductQAComponent();
    }

    @Override // xt3.InterfaceC83974a
    public ProductQAComponent get() {
        return newInstance();
    }
}
