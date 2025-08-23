package com.expedia.productdetails.presentation.components;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProductHighlightedBenefitsComponent_Factory implements InterfaceC86007c<ProductHighlightedBenefitsComponent> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public ProductHighlightedBenefitsComponent_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static ProductHighlightedBenefitsComponent_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new ProductHighlightedBenefitsComponent_Factory(interfaceC83974a);
    }

    public static ProductHighlightedBenefitsComponent newInstance(TnLEvaluator tnLEvaluator) {
        return new ProductHighlightedBenefitsComponent(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public ProductHighlightedBenefitsComponent get() {
        return newInstance(this.tnLEvaluatorProvider.get());
    }
}
