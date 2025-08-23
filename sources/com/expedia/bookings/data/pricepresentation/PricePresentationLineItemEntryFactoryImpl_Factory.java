package com.expedia.bookings.data.pricepresentation;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PricePresentationLineItemEntryFactoryImpl_Factory implements InterfaceC86007c<PricePresentationLineItemEntryFactoryImpl> {
    private final InterfaceC83974a<PriceLineTextFactory> priceLineTextFactoryProvider;

    public PricePresentationLineItemEntryFactoryImpl_Factory(InterfaceC83974a<PriceLineTextFactory> interfaceC83974a) {
        this.priceLineTextFactoryProvider = interfaceC83974a;
    }

    public static PricePresentationLineItemEntryFactoryImpl_Factory create(InterfaceC83974a<PriceLineTextFactory> interfaceC83974a) {
        return new PricePresentationLineItemEntryFactoryImpl_Factory(interfaceC83974a);
    }

    public static PricePresentationLineItemEntryFactoryImpl newInstance(PriceLineTextFactory priceLineTextFactory) {
        return new PricePresentationLineItemEntryFactoryImpl(priceLineTextFactory);
    }

    @Override // xt3.InterfaceC83974a
    public PricePresentationLineItemEntryFactoryImpl get() {
        return newInstance(this.priceLineTextFactoryProvider.get());
    }
}
