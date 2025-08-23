package com.expedia.productdetails.presentation.components;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ReviewsOverviewComponent_Factory implements InterfaceC86007c<ReviewsOverviewComponent> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public ReviewsOverviewComponent_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static ReviewsOverviewComponent_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new ReviewsOverviewComponent_Factory(interfaceC83974a);
    }

    public static ReviewsOverviewComponent newInstance(TnLEvaluator tnLEvaluator) {
        return new ReviewsOverviewComponent(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public ReviewsOverviewComponent get() {
        return newInstance(this.tnLEvaluatorProvider.get());
    }
}
