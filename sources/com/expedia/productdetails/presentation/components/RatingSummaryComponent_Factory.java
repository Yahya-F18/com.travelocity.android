package com.expedia.productdetails.presentation.components;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class RatingSummaryComponent_Factory implements InterfaceC86007c<RatingSummaryComponent> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public RatingSummaryComponent_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static RatingSummaryComponent_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new RatingSummaryComponent_Factory(interfaceC83974a);
    }

    public static RatingSummaryComponent newInstance(TnLEvaluator tnLEvaluator) {
        return new RatingSummaryComponent(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public RatingSummaryComponent get() {
        return newInstance(this.tnLEvaluatorProvider.get());
    }
}
