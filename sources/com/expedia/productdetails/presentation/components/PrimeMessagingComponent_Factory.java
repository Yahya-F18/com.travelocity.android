package com.expedia.productdetails.presentation.components;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PrimeMessagingComponent_Factory implements InterfaceC86007c<PrimeMessagingComponent> {
    private final InterfaceC83974a<ProductFlavourFeatureConfig> productFlavourFeatureConfigProvider;

    public PrimeMessagingComponent_Factory(InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a) {
        this.productFlavourFeatureConfigProvider = interfaceC83974a;
    }

    public static PrimeMessagingComponent_Factory create(InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a) {
        return new PrimeMessagingComponent_Factory(interfaceC83974a);
    }

    public static PrimeMessagingComponent newInstance(ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        return new PrimeMessagingComponent(productFlavourFeatureConfig);
    }

    @Override // xt3.InterfaceC83974a
    public PrimeMessagingComponent get() {
        return newInstance(this.productFlavourFeatureConfigProvider.get());
    }
}
