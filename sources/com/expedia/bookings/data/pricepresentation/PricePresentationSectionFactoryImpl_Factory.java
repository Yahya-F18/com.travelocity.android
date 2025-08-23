package com.expedia.bookings.data.pricepresentation;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PricePresentationSectionFactoryImpl_Factory implements InterfaceC86007c<PricePresentationSectionFactoryImpl> {
    private final InterfaceC83974a<PricePresentationLineItemFactory> lineItemFactoryProvider;
    private final InterfaceC83974a<PricePresentationSubSectionFactory> subSectionFactoryProvider;

    public PricePresentationSectionFactoryImpl_Factory(InterfaceC83974a<PricePresentationLineItemFactory> interfaceC83974a, InterfaceC83974a<PricePresentationSubSectionFactory> interfaceC83974a2) {
        this.lineItemFactoryProvider = interfaceC83974a;
        this.subSectionFactoryProvider = interfaceC83974a2;
    }

    public static PricePresentationSectionFactoryImpl_Factory create(InterfaceC83974a<PricePresentationLineItemFactory> interfaceC83974a, InterfaceC83974a<PricePresentationSubSectionFactory> interfaceC83974a2) {
        return new PricePresentationSectionFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static PricePresentationSectionFactoryImpl newInstance(PricePresentationLineItemFactory pricePresentationLineItemFactory, PricePresentationSubSectionFactory pricePresentationSubSectionFactory) {
        return new PricePresentationSectionFactoryImpl(pricePresentationLineItemFactory, pricePresentationSubSectionFactory);
    }

    @Override // xt3.InterfaceC83974a
    public PricePresentationSectionFactoryImpl get() {
        return newInstance(this.lineItemFactoryProvider.get(), this.subSectionFactoryProvider.get());
    }
}
