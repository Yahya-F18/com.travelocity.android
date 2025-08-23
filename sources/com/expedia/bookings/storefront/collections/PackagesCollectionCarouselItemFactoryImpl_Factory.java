package com.expedia.bookings.storefront.collections;

import com.expedia.bookings.utils.BrandNameProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class PackagesCollectionCarouselItemFactoryImpl_Factory implements InterfaceC86007c<PackagesCollectionCarouselItemFactoryImpl> {
    private final InterfaceC83974a<BrandNameProvider> brandNameProvider;

    public PackagesCollectionCarouselItemFactoryImpl_Factory(InterfaceC83974a<BrandNameProvider> interfaceC83974a) {
        this.brandNameProvider = interfaceC83974a;
    }

    public static PackagesCollectionCarouselItemFactoryImpl_Factory create(InterfaceC83974a<BrandNameProvider> interfaceC83974a) {
        return new PackagesCollectionCarouselItemFactoryImpl_Factory(interfaceC83974a);
    }

    public static PackagesCollectionCarouselItemFactoryImpl newInstance(BrandNameProvider brandNameProvider) {
        return new PackagesCollectionCarouselItemFactoryImpl(brandNameProvider);
    }

    @Override // xt3.InterfaceC83974a
    public PackagesCollectionCarouselItemFactoryImpl get() {
        return newInstance(this.brandNameProvider.get());
    }
}
