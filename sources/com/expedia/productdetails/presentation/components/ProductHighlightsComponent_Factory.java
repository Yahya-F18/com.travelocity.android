package com.expedia.productdetails.presentation.components;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProductHighlightsComponent_Factory implements InterfaceC86007c<ProductHighlightsComponent> {

    public static final class InstanceHolder {
        private static final ProductHighlightsComponent_Factory INSTANCE = new ProductHighlightsComponent_Factory();

        private InstanceHolder() {
        }
    }

    public static ProductHighlightsComponent_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ProductHighlightsComponent newInstance() {
        return new ProductHighlightsComponent();
    }

    @Override // xt3.InterfaceC83974a
    public ProductHighlightsComponent get() {
        return newInstance();
    }
}
