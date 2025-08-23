package com.expedia.productsearchforms.presentation;

import com.expedia.keyComponents.KeyComponentsProvider;
import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProductSearchFormViewModel_Factory implements InterfaceC86007c<ProductSearchFormViewModel> {
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;
    private final InterfaceC83974a<KeyComponentsProvider> searchFormKeyComponentsProvider;

    public ProductSearchFormViewModel_Factory(InterfaceC83974a<KeyComponentsProvider> interfaceC83974a, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a2) {
        this.searchFormKeyComponentsProvider = interfaceC83974a;
        this.rumTrackerProvider = interfaceC83974a2;
    }

    public static ProductSearchFormViewModel_Factory create(InterfaceC83974a<KeyComponentsProvider> interfaceC83974a, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a2) {
        return new ProductSearchFormViewModel_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static ProductSearchFormViewModel newInstance(KeyComponentsProvider keyComponentsProvider, InterfaceC72640c0 interfaceC72640c0) {
        return new ProductSearchFormViewModel(keyComponentsProvider, interfaceC72640c0);
    }

    @Override // xt3.InterfaceC83974a
    public ProductSearchFormViewModel get() {
        return newInstance(this.searchFormKeyComponentsProvider.get(), this.rumTrackerProvider.get());
    }
}
