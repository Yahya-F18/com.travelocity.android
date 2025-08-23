package com.expedia.bookings.data.pricepresentation;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PackagePricePresentationSectionFactoryImpl_Factory implements InterfaceC86007c<PackagePricePresentationSectionFactoryImpl> {
    private final InterfaceC83974a<PackagePricePresentationLineItemFactory> lineItemFactoryProvider;
    private final InterfaceC83974a<PackagePricePresentationSubSectionFactory> subSectionFactoryProvider;

    public PackagePricePresentationSectionFactoryImpl_Factory(InterfaceC83974a<PackagePricePresentationLineItemFactory> interfaceC83974a, InterfaceC83974a<PackagePricePresentationSubSectionFactory> interfaceC83974a2) {
        this.lineItemFactoryProvider = interfaceC83974a;
        this.subSectionFactoryProvider = interfaceC83974a2;
    }

    public static PackagePricePresentationSectionFactoryImpl_Factory create(InterfaceC83974a<PackagePricePresentationLineItemFactory> interfaceC83974a, InterfaceC83974a<PackagePricePresentationSubSectionFactory> interfaceC83974a2) {
        return new PackagePricePresentationSectionFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static PackagePricePresentationSectionFactoryImpl newInstance(PackagePricePresentationLineItemFactory packagePricePresentationLineItemFactory, PackagePricePresentationSubSectionFactory packagePricePresentationSubSectionFactory) {
        return new PackagePricePresentationSectionFactoryImpl(packagePricePresentationLineItemFactory, packagePricePresentationSubSectionFactory);
    }

    @Override // xt3.InterfaceC83974a
    public PackagePricePresentationSectionFactoryImpl get() {
        return newInstance(this.lineItemFactoryProvider.get(), this.subSectionFactoryProvider.get());
    }
}
