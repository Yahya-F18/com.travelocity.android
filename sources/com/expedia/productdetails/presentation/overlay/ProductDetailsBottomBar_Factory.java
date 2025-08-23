package com.expedia.productdetails.presentation.overlay;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProductDetailsBottomBar_Factory implements InterfaceC86007c<ProductDetailsBottomBar> {

    public static final class InstanceHolder {
        private static final ProductDetailsBottomBar_Factory INSTANCE = new ProductDetailsBottomBar_Factory();

        private InstanceHolder() {
        }
    }

    public static ProductDetailsBottomBar_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ProductDetailsBottomBar newInstance() {
        return new ProductDetailsBottomBar();
    }

    @Override // xt3.InterfaceC83974a
    public ProductDetailsBottomBar get() {
        return newInstance();
    }
}
