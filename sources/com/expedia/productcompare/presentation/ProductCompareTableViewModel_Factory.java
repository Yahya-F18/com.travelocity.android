package com.expedia.productcompare.presentation;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProductCompareTableViewModel_Factory implements InterfaceC86007c<ProductCompareTableViewModel> {

    public static final class InstanceHolder {
        private static final ProductCompareTableViewModel_Factory INSTANCE = new ProductCompareTableViewModel_Factory();

        private InstanceHolder() {
        }
    }

    public static ProductCompareTableViewModel_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ProductCompareTableViewModel newInstance() {
        return new ProductCompareTableViewModel();
    }

    @Override // xt3.InterfaceC83974a
    public ProductCompareTableViewModel get() {
        return newInstance();
    }
}
