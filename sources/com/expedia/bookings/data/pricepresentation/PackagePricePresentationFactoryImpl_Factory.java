package com.expedia.bookings.data.pricepresentation;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PackagePricePresentationFactoryImpl_Factory implements InterfaceC86007c<PackagePricePresentationFactoryImpl> {
    private final InterfaceC83974a<PackagePricePresentationFooterFactory> footerFactoryProvider;
    private final InterfaceC83974a<PackagePricePresentationReassuranceCardFactory> reassuranceCardFactoryProvider;
    private final InterfaceC83974a<PackagePricePresentationSectionFactory> sectionFactoryProvider;

    public PackagePricePresentationFactoryImpl_Factory(InterfaceC83974a<PackagePricePresentationSectionFactory> interfaceC83974a, InterfaceC83974a<PackagePricePresentationFooterFactory> interfaceC83974a2, InterfaceC83974a<PackagePricePresentationReassuranceCardFactory> interfaceC83974a3) {
        this.sectionFactoryProvider = interfaceC83974a;
        this.footerFactoryProvider = interfaceC83974a2;
        this.reassuranceCardFactoryProvider = interfaceC83974a3;
    }

    public static PackagePricePresentationFactoryImpl_Factory create(InterfaceC83974a<PackagePricePresentationSectionFactory> interfaceC83974a, InterfaceC83974a<PackagePricePresentationFooterFactory> interfaceC83974a2, InterfaceC83974a<PackagePricePresentationReassuranceCardFactory> interfaceC83974a3) {
        return new PackagePricePresentationFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static PackagePricePresentationFactoryImpl newInstance(PackagePricePresentationSectionFactory packagePricePresentationSectionFactory, PackagePricePresentationFooterFactory packagePricePresentationFooterFactory, PackagePricePresentationReassuranceCardFactory packagePricePresentationReassuranceCardFactory) {
        return new PackagePricePresentationFactoryImpl(packagePricePresentationSectionFactory, packagePricePresentationFooterFactory, packagePricePresentationReassuranceCardFactory);
    }

    @Override // xt3.InterfaceC83974a
    public PackagePricePresentationFactoryImpl get() {
        return newInstance(this.sectionFactoryProvider.get(), this.footerFactoryProvider.get(), this.reassuranceCardFactoryProvider.get());
    }
}
