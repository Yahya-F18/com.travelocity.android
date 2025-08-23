package com.expedia.bookings.data.pricepresentation;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PackagePricePresentationFooterFactoryImpl_Factory implements InterfaceC86007c<PackagePricePresentationFooterFactoryImpl> {
    private final InterfaceC83974a<PackagePriceLineTextFactory> priceLineTextFactoryProvider;

    public PackagePricePresentationFooterFactoryImpl_Factory(InterfaceC83974a<PackagePriceLineTextFactory> interfaceC83974a) {
        this.priceLineTextFactoryProvider = interfaceC83974a;
    }

    public static PackagePricePresentationFooterFactoryImpl_Factory create(InterfaceC83974a<PackagePriceLineTextFactory> interfaceC83974a) {
        return new PackagePricePresentationFooterFactoryImpl_Factory(interfaceC83974a);
    }

    public static PackagePricePresentationFooterFactoryImpl newInstance(PackagePriceLineTextFactory packagePriceLineTextFactory) {
        return new PackagePricePresentationFooterFactoryImpl(packagePriceLineTextFactory);
    }

    @Override // xt3.InterfaceC83974a
    public PackagePricePresentationFooterFactoryImpl get() {
        return newInstance(this.priceLineTextFactoryProvider.get());
    }
}
