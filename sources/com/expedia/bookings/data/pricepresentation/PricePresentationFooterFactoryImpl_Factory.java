package com.expedia.bookings.data.pricepresentation;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PricePresentationFooterFactoryImpl_Factory implements InterfaceC86007c<PricePresentationFooterFactoryImpl> {
    private final InterfaceC83974a<PriceLineTextFactory> priceLineTextFactoryProvider;

    public PricePresentationFooterFactoryImpl_Factory(InterfaceC83974a<PriceLineTextFactory> interfaceC83974a) {
        this.priceLineTextFactoryProvider = interfaceC83974a;
    }

    public static PricePresentationFooterFactoryImpl_Factory create(InterfaceC83974a<PriceLineTextFactory> interfaceC83974a) {
        return new PricePresentationFooterFactoryImpl_Factory(interfaceC83974a);
    }

    public static PricePresentationFooterFactoryImpl newInstance(PriceLineTextFactory priceLineTextFactory) {
        return new PricePresentationFooterFactoryImpl(priceLineTextFactory);
    }

    @Override // xt3.InterfaceC83974a
    public PricePresentationFooterFactoryImpl get() {
        return newInstance(this.priceLineTextFactoryProvider.get());
    }
}
