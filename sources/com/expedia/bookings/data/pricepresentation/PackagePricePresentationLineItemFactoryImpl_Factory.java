package com.expedia.bookings.data.pricepresentation;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PackagePricePresentationLineItemFactoryImpl_Factory implements InterfaceC86007c<PackagePricePresentationLineItemFactoryImpl> {
    private final InterfaceC83974a<PackagePricePresentationLineItemEntryFactory> lineItemEntryFactoryProvider;

    public PackagePricePresentationLineItemFactoryImpl_Factory(InterfaceC83974a<PackagePricePresentationLineItemEntryFactory> interfaceC83974a) {
        this.lineItemEntryFactoryProvider = interfaceC83974a;
    }

    public static PackagePricePresentationLineItemFactoryImpl_Factory create(InterfaceC83974a<PackagePricePresentationLineItemEntryFactory> interfaceC83974a) {
        return new PackagePricePresentationLineItemFactoryImpl_Factory(interfaceC83974a);
    }

    public static PackagePricePresentationLineItemFactoryImpl newInstance(PackagePricePresentationLineItemEntryFactory packagePricePresentationLineItemEntryFactory) {
        return new PackagePricePresentationLineItemFactoryImpl(packagePricePresentationLineItemEntryFactory);
    }

    @Override // xt3.InterfaceC83974a
    public PackagePricePresentationLineItemFactoryImpl get() {
        return newInstance(this.lineItemEntryFactoryProvider.get());
    }
}
