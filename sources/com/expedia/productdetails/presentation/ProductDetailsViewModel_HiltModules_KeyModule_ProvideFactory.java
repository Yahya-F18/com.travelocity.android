package com.expedia.productdetails.presentation;

import com.expedia.productdetails.presentation.ProductDetailsViewModel_HiltModules;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProductDetailsViewModel_HiltModules_KeyModule_ProvideFactory implements InterfaceC86007c<Boolean> {

    public static final class InstanceHolder {
        private static final ProductDetailsViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE = new ProductDetailsViewModel_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }

    public static ProductDetailsViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return ProductDetailsViewModel_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
