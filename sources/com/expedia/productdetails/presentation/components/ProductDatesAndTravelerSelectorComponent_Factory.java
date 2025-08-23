package com.expedia.productdetails.presentation.components;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProductDatesAndTravelerSelectorComponent_Factory implements InterfaceC86007c<ProductDatesAndTravelerSelectorComponent> {
    private final InterfaceC83974a<ProductFlavourFeatureConfig> featureConfigProvider;

    public ProductDatesAndTravelerSelectorComponent_Factory(InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a) {
        this.featureConfigProvider = interfaceC83974a;
    }

    public static ProductDatesAndTravelerSelectorComponent_Factory create(InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a) {
        return new ProductDatesAndTravelerSelectorComponent_Factory(interfaceC83974a);
    }

    public static ProductDatesAndTravelerSelectorComponent newInstance(ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        return new ProductDatesAndTravelerSelectorComponent(productFlavourFeatureConfig);
    }

    @Override // xt3.InterfaceC83974a
    public ProductDatesAndTravelerSelectorComponent get() {
        return newInstance(this.featureConfigProvider.get());
    }
}
