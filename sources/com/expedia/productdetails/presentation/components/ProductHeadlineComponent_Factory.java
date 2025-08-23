package com.expedia.productdetails.presentation.components;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProductHeadlineComponent_Factory implements InterfaceC86007c<ProductHeadlineComponent> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public ProductHeadlineComponent_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static ProductHeadlineComponent_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new ProductHeadlineComponent_Factory(interfaceC83974a);
    }

    public static ProductHeadlineComponent newInstance(TnLEvaluator tnLEvaluator) {
        return new ProductHeadlineComponent(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public ProductHeadlineComponent get() {
        return newInstance(this.tnLEvaluatorProvider.get());
    }
}
