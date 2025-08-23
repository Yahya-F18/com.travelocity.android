package com.expedia.productdetails.presentation.components;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ReviewListComponent_Factory implements InterfaceC86007c<ReviewListComponent> {
    private final InterfaceC83974a<ProductFlavourFeatureConfig> productFlavourFeatureConfigProvider;

    public ReviewListComponent_Factory(InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a) {
        this.productFlavourFeatureConfigProvider = interfaceC83974a;
    }

    public static ReviewListComponent_Factory create(InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a) {
        return new ReviewListComponent_Factory(interfaceC83974a);
    }

    public static ReviewListComponent newInstance(ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        return new ReviewListComponent(productFlavourFeatureConfig);
    }

    @Override // xt3.InterfaceC83974a
    public ReviewListComponent get() {
        return newInstance(this.productFlavourFeatureConfigProvider.get());
    }
}
