package com.expedia.productdetails.presentation.components;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PriceSummaryDividerComponent_Factory implements InterfaceC86007c<PriceSummaryDividerComponent> {
    private final InterfaceC83974a<ProductFlavourFeatureConfig> featureConfigProvider;
    private final InterfaceC83974a<TnLEvaluator> tnlEvaluatorProvider;

    public PriceSummaryDividerComponent_Factory(InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        this.featureConfigProvider = interfaceC83974a;
        this.tnlEvaluatorProvider = interfaceC83974a2;
    }

    public static PriceSummaryDividerComponent_Factory create(InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        return new PriceSummaryDividerComponent_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static PriceSummaryDividerComponent newInstance(ProductFlavourFeatureConfig productFlavourFeatureConfig, TnLEvaluator tnLEvaluator) {
        return new PriceSummaryDividerComponent(productFlavourFeatureConfig, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public PriceSummaryDividerComponent get() {
        return newInstance(this.featureConfigProvider.get(), this.tnlEvaluatorProvider.get());
    }
}
