package com.expedia.bookings.itin.confirmation.productdescription;

import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ProductTitleViewModelFactory_Factory implements InterfaceC86007c<ProductTitleViewModelFactory> {
    private final InterfaceC83974a<IFetchResources> fetchResourcesProvider;
    private final InterfaceC83974a<ProductTitleProvider> productTitleProvider;

    public ProductTitleViewModelFactory_Factory(InterfaceC83974a<IFetchResources> interfaceC83974a, InterfaceC83974a<ProductTitleProvider> interfaceC83974a2) {
        this.fetchResourcesProvider = interfaceC83974a;
        this.productTitleProvider = interfaceC83974a2;
    }

    public static ProductTitleViewModelFactory_Factory create(InterfaceC83974a<IFetchResources> interfaceC83974a, InterfaceC83974a<ProductTitleProvider> interfaceC83974a2) {
        return new ProductTitleViewModelFactory_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static ProductTitleViewModelFactory newInstance(IFetchResources iFetchResources, ProductTitleProvider productTitleProvider) {
        return new ProductTitleViewModelFactory(iFetchResources, productTitleProvider);
    }

    @Override // xt3.InterfaceC83974a
    public ProductTitleViewModelFactory get() {
        return newInstance(this.fetchResourcesProvider.get(), this.productTitleProvider.get());
    }
}
