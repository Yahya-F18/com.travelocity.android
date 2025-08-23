package com.expedia.productsearchresults.presentation;

import com.expedia.productsearchresults.presentation.ProductSearchResultsViewModel_HiltModules;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.productsearchresults.presentation.ProductSearchResultsViewModel_HiltModules_KeyModule_ProvideFactory */
/* loaded from: classes6.dex */
public final class C17440x129cdf18 implements InterfaceC86007c<Boolean> {

    /* renamed from: com.expedia.productsearchresults.presentation.ProductSearchResultsViewModel_HiltModules_KeyModule_ProvideFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C17440x129cdf18 INSTANCE = new C17440x129cdf18();

        private InstanceHolder() {
        }
    }

    public static C17440x129cdf18 create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return ProductSearchResultsViewModel_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
