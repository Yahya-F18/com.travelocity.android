package com.expedia.productdetails.presentation.components;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProductReviewsOverviewComponent_Factory implements InterfaceC86007c<ProductReviewsOverviewComponent> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public ProductReviewsOverviewComponent_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static ProductReviewsOverviewComponent_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new ProductReviewsOverviewComponent_Factory(interfaceC83974a);
    }

    public static ProductReviewsOverviewComponent newInstance(TnLEvaluator tnLEvaluator) {
        return new ProductReviewsOverviewComponent(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public ProductReviewsOverviewComponent get() {
        return newInstance(this.tnLEvaluatorProvider.get());
    }
}
