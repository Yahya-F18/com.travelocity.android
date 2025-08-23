package com.expedia.hotels.searchresults.performance;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class LodgingSRPKeyComponents_Factory implements InterfaceC86007c<LodgingSRPKeyComponents> {
    private final InterfaceC83974a<ProductFlavourFeatureConfig> productFlavourFeatureConfigProvider;

    public LodgingSRPKeyComponents_Factory(InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a) {
        this.productFlavourFeatureConfigProvider = interfaceC83974a;
    }

    public static LodgingSRPKeyComponents_Factory create(InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a) {
        return new LodgingSRPKeyComponents_Factory(interfaceC83974a);
    }

    public static LodgingSRPKeyComponents newInstance(ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        return new LodgingSRPKeyComponents(productFlavourFeatureConfig);
    }

    @Override // xt3.InterfaceC83974a
    public LodgingSRPKeyComponents get() {
        return newInstance(this.productFlavourFeatureConfigProvider.get());
    }
}
