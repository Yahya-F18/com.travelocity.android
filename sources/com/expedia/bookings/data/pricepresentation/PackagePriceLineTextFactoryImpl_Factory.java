package com.expedia.bookings.data.pricepresentation;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PackagePriceLineTextFactoryImpl_Factory implements InterfaceC86007c<PackagePriceLineTextFactoryImpl> {
    private final InterfaceC83974a<AdditionInformationFactory> additionInformationFactoryProvider;
    private final InterfaceC83974a<AdditionalInformationDialogFactory> additionalInformationDialogFactoryProvider;

    public PackagePriceLineTextFactoryImpl_Factory(InterfaceC83974a<AdditionInformationFactory> interfaceC83974a, InterfaceC83974a<AdditionalInformationDialogFactory> interfaceC83974a2) {
        this.additionInformationFactoryProvider = interfaceC83974a;
        this.additionalInformationDialogFactoryProvider = interfaceC83974a2;
    }

    public static PackagePriceLineTextFactoryImpl_Factory create(InterfaceC83974a<AdditionInformationFactory> interfaceC83974a, InterfaceC83974a<AdditionalInformationDialogFactory> interfaceC83974a2) {
        return new PackagePriceLineTextFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static PackagePriceLineTextFactoryImpl newInstance(AdditionInformationFactory additionInformationFactory, AdditionalInformationDialogFactory additionalInformationDialogFactory) {
        return new PackagePriceLineTextFactoryImpl(additionInformationFactory, additionalInformationDialogFactory);
    }

    @Override // xt3.InterfaceC83974a
    public PackagePriceLineTextFactoryImpl get() {
        return newInstance(this.additionInformationFactoryProvider.get(), this.additionalInformationDialogFactoryProvider.get());
    }
}
