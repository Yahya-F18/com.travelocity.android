package com.expedia.bookings.data.pricepresentation;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PackagePricePresentationSubSectionFactoryImpl_Factory implements InterfaceC86007c<PackagePricePresentationSubSectionFactoryImpl> {
    private final InterfaceC83974a<PackagePricePresentationLineItemFactory> lineItemFactoryProvider;

    public PackagePricePresentationSubSectionFactoryImpl_Factory(InterfaceC83974a<PackagePricePresentationLineItemFactory> interfaceC83974a) {
        this.lineItemFactoryProvider = interfaceC83974a;
    }

    public static PackagePricePresentationSubSectionFactoryImpl_Factory create(InterfaceC83974a<PackagePricePresentationLineItemFactory> interfaceC83974a) {
        return new PackagePricePresentationSubSectionFactoryImpl_Factory(interfaceC83974a);
    }

    public static PackagePricePresentationSubSectionFactoryImpl newInstance(PackagePricePresentationLineItemFactory packagePricePresentationLineItemFactory) {
        return new PackagePricePresentationSubSectionFactoryImpl(packagePricePresentationLineItemFactory);
    }

    @Override // xt3.InterfaceC83974a
    public PackagePricePresentationSubSectionFactoryImpl get() {
        return newInstance(this.lineItemFactoryProvider.get());
    }
}
