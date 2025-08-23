package com.expedia.bookings.data.pricepresentation;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PriceLineTextFactoryImpl_Factory implements InterfaceC86007c<PriceLineTextFactoryImpl> {
    private final InterfaceC83974a<AdditionInformationFactory> additionInformationFactoryProvider;

    public PriceLineTextFactoryImpl_Factory(InterfaceC83974a<AdditionInformationFactory> interfaceC83974a) {
        this.additionInformationFactoryProvider = interfaceC83974a;
    }

    public static PriceLineTextFactoryImpl_Factory create(InterfaceC83974a<AdditionInformationFactory> interfaceC83974a) {
        return new PriceLineTextFactoryImpl_Factory(interfaceC83974a);
    }

    public static PriceLineTextFactoryImpl newInstance(AdditionInformationFactory additionInformationFactory) {
        return new PriceLineTextFactoryImpl(additionInformationFactory);
    }

    @Override // xt3.InterfaceC83974a
    public PriceLineTextFactoryImpl get() {
        return newInstance(this.additionInformationFactoryProvider.get());
    }
}
