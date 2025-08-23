package com.expedia.bookings.data.pricepresentation;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PricePresentationFactoryImpl_Factory implements InterfaceC86007c<PricePresentationFactoryImpl> {
    private final InterfaceC83974a<PricePresentationFooterFactory> footerFactoryProvider;
    private final InterfaceC83974a<PricePresentationSectionFactory> sectionFactoryProvider;

    public PricePresentationFactoryImpl_Factory(InterfaceC83974a<PricePresentationSectionFactory> interfaceC83974a, InterfaceC83974a<PricePresentationFooterFactory> interfaceC83974a2) {
        this.sectionFactoryProvider = interfaceC83974a;
        this.footerFactoryProvider = interfaceC83974a2;
    }

    public static PricePresentationFactoryImpl_Factory create(InterfaceC83974a<PricePresentationSectionFactory> interfaceC83974a, InterfaceC83974a<PricePresentationFooterFactory> interfaceC83974a2) {
        return new PricePresentationFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static PricePresentationFactoryImpl newInstance(PricePresentationSectionFactory pricePresentationSectionFactory, PricePresentationFooterFactory pricePresentationFooterFactory) {
        return new PricePresentationFactoryImpl(pricePresentationSectionFactory, pricePresentationFooterFactory);
    }

    @Override // xt3.InterfaceC83974a
    public PricePresentationFactoryImpl get() {
        return newInstance(this.sectionFactoryProvider.get(), this.footerFactoryProvider.get());
    }
}
