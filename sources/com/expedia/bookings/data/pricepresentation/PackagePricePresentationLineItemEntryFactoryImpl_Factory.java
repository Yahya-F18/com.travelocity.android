package com.expedia.bookings.data.pricepresentation;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PackagePricePresentationLineItemEntryFactoryImpl_Factory implements InterfaceC86007c<PackagePricePresentationLineItemEntryFactoryImpl> {
    private final InterfaceC83974a<PackagePriceLineTextFactory> priceLineTextFactoryProvider;

    public PackagePricePresentationLineItemEntryFactoryImpl_Factory(InterfaceC83974a<PackagePriceLineTextFactory> interfaceC83974a) {
        this.priceLineTextFactoryProvider = interfaceC83974a;
    }

    public static PackagePricePresentationLineItemEntryFactoryImpl_Factory create(InterfaceC83974a<PackagePriceLineTextFactory> interfaceC83974a) {
        return new PackagePricePresentationLineItemEntryFactoryImpl_Factory(interfaceC83974a);
    }

    public static PackagePricePresentationLineItemEntryFactoryImpl newInstance(PackagePriceLineTextFactory packagePriceLineTextFactory) {
        return new PackagePricePresentationLineItemEntryFactoryImpl(packagePriceLineTextFactory);
    }

    @Override // xt3.InterfaceC83974a
    public PackagePricePresentationLineItemEntryFactoryImpl get() {
        return newInstance(this.priceLineTextFactoryProvider.get());
    }
}
