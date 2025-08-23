package com.expedia.bookings.utils;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ContactExpediaFragmentInjector_Factory implements InterfaceC86007c<ContactExpediaFragmentInjector> {
    private final InterfaceC83974a<ProductFlavourFeatureConfig> featureConfigurationProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;

    public ContactExpediaFragmentInjector_Factory(InterfaceC83974a<PointOfSaleSource> interfaceC83974a, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a2) {
        this.pointOfSaleSourceProvider = interfaceC83974a;
        this.featureConfigurationProvider = interfaceC83974a2;
    }

    public static ContactExpediaFragmentInjector_Factory create(InterfaceC83974a<PointOfSaleSource> interfaceC83974a, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a2) {
        return new ContactExpediaFragmentInjector_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static ContactExpediaFragmentInjector newInstance(PointOfSaleSource pointOfSaleSource, ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        return new ContactExpediaFragmentInjector(pointOfSaleSource, productFlavourFeatureConfig);
    }

    @Override // xt3.InterfaceC83974a
    public ContactExpediaFragmentInjector get() {
        return newInstance(this.pointOfSaleSourceProvider.get(), this.featureConfigurationProvider.get());
    }
}
