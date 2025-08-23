package com.expedia.bookings.data.pricepresentation;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PricePresentationSubSectionFactoryImpl_Factory implements InterfaceC86007c<PricePresentationSubSectionFactoryImpl> {
    private final InterfaceC83974a<PricePresentationLineItemFactory> lineItemFactoryProvider;

    public PricePresentationSubSectionFactoryImpl_Factory(InterfaceC83974a<PricePresentationLineItemFactory> interfaceC83974a) {
        this.lineItemFactoryProvider = interfaceC83974a;
    }

    public static PricePresentationSubSectionFactoryImpl_Factory create(InterfaceC83974a<PricePresentationLineItemFactory> interfaceC83974a) {
        return new PricePresentationSubSectionFactoryImpl_Factory(interfaceC83974a);
    }

    public static PricePresentationSubSectionFactoryImpl newInstance(PricePresentationLineItemFactory pricePresentationLineItemFactory) {
        return new PricePresentationSubSectionFactoryImpl(pricePresentationLineItemFactory);
    }

    @Override // xt3.InterfaceC83974a
    public PricePresentationSubSectionFactoryImpl get() {
        return newInstance(this.lineItemFactoryProvider.get());
    }
}
