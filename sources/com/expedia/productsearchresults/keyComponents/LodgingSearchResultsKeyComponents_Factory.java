package com.expedia.productsearchresults.keyComponents;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class LodgingSearchResultsKeyComponents_Factory implements InterfaceC86007c<LodgingSearchResultsKeyComponents> {
    private final InterfaceC83974a<ProductFlavourFeatureConfig> productFlavourFeatureConfigProvider;

    public LodgingSearchResultsKeyComponents_Factory(InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a) {
        this.productFlavourFeatureConfigProvider = interfaceC83974a;
    }

    public static LodgingSearchResultsKeyComponents_Factory create(InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a) {
        return new LodgingSearchResultsKeyComponents_Factory(interfaceC83974a);
    }

    public static LodgingSearchResultsKeyComponents newInstance(ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        return new LodgingSearchResultsKeyComponents(productFlavourFeatureConfig);
    }

    @Override // xt3.InterfaceC83974a
    public LodgingSearchResultsKeyComponents get() {
        return newInstance(this.productFlavourFeatureConfigProvider.get());
    }
}
