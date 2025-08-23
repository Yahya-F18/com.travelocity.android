package com.expedia.productsearchforms.presentation;

import com.expedia.productsearchforms.presentation.ProductSearchFormViewModel_HiltModules;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProductSearchFormViewModel_HiltModules_KeyModule_ProvideFactory implements InterfaceC86007c<Boolean> {

    public static final class InstanceHolder {
        private static final ProductSearchFormViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE = new ProductSearchFormViewModel_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }

    public static ProductSearchFormViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return ProductSearchFormViewModel_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
