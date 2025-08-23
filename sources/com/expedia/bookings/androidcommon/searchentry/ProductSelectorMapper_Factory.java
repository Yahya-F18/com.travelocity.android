package com.expedia.bookings.androidcommon.searchentry;

import com.expedia.bookings.androidcommon.utils.ResourceFinder;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class ProductSelectorMapper_Factory implements InterfaceC86007c<ProductSelectorMapper> {
    private final InterfaceC83974a<ProductSelectorActionFactory> productSelectorActionFactoryProvider;
    private final InterfaceC83974a<ProductSelectorHelper> productSelectorHelperProvider;
    private final InterfaceC83974a<ResourceFinder> resourceFinderProvider;

    public ProductSelectorMapper_Factory(InterfaceC83974a<ResourceFinder> interfaceC83974a, InterfaceC83974a<ProductSelectorActionFactory> interfaceC83974a2, InterfaceC83974a<ProductSelectorHelper> interfaceC83974a3) {
        this.resourceFinderProvider = interfaceC83974a;
        this.productSelectorActionFactoryProvider = interfaceC83974a2;
        this.productSelectorHelperProvider = interfaceC83974a3;
    }

    public static ProductSelectorMapper_Factory create(InterfaceC83974a<ResourceFinder> interfaceC83974a, InterfaceC83974a<ProductSelectorActionFactory> interfaceC83974a2, InterfaceC83974a<ProductSelectorHelper> interfaceC83974a3) {
        return new ProductSelectorMapper_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static ProductSelectorMapper newInstance(ResourceFinder resourceFinder, ProductSelectorActionFactory productSelectorActionFactory, ProductSelectorHelper productSelectorHelper) {
        return new ProductSelectorMapper(resourceFinder, productSelectorActionFactory, productSelectorHelper);
    }

    @Override // xt3.InterfaceC83974a
    public ProductSelectorMapper get() {
        return newInstance(this.resourceFinderProvider.get(), this.productSelectorActionFactoryProvider.get(), this.productSelectorHelperProvider.get());
    }
}
