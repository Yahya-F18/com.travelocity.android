package com.expedia.bookings.data.pricepresentation;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PricePresentationLineItemFactoryImpl_Factory implements InterfaceC86007c<PricePresentationLineItemFactoryImpl> {
    private final InterfaceC83974a<PricePresentationLineItemEntryFactory> lineItemEntryFactoryProvider;

    public PricePresentationLineItemFactoryImpl_Factory(InterfaceC83974a<PricePresentationLineItemEntryFactory> interfaceC83974a) {
        this.lineItemEntryFactoryProvider = interfaceC83974a;
    }

    public static PricePresentationLineItemFactoryImpl_Factory create(InterfaceC83974a<PricePresentationLineItemEntryFactory> interfaceC83974a) {
        return new PricePresentationLineItemFactoryImpl_Factory(interfaceC83974a);
    }

    public static PricePresentationLineItemFactoryImpl newInstance(PricePresentationLineItemEntryFactory pricePresentationLineItemEntryFactory) {
        return new PricePresentationLineItemFactoryImpl(pricePresentationLineItemEntryFactory);
    }

    @Override // xt3.InterfaceC83974a
    public PricePresentationLineItemFactoryImpl get() {
        return newInstance(this.lineItemEntryFactoryProvider.get());
    }
}
