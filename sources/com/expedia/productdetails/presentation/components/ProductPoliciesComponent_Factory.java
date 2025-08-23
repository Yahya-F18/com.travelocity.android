package com.expedia.productdetails.presentation.components;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProductPoliciesComponent_Factory implements InterfaceC86007c<ProductPoliciesComponent> {

    public static final class InstanceHolder {
        private static final ProductPoliciesComponent_Factory INSTANCE = new ProductPoliciesComponent_Factory();

        private InstanceHolder() {
        }
    }

    public static ProductPoliciesComponent_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ProductPoliciesComponent newInstance() {
        return new ProductPoliciesComponent();
    }

    @Override // xt3.InterfaceC83974a
    public ProductPoliciesComponent get() {
        return newInstance();
    }
}
