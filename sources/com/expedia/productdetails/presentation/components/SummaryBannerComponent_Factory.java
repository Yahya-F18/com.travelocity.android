package com.expedia.productdetails.presentation.components;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SummaryBannerComponent_Factory implements InterfaceC86007c<SummaryBannerComponent> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public SummaryBannerComponent_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static SummaryBannerComponent_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new SummaryBannerComponent_Factory(interfaceC83974a);
    }

    public static SummaryBannerComponent newInstance(TnLEvaluator tnLEvaluator) {
        return new SummaryBannerComponent(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public SummaryBannerComponent get() {
        return newInstance(this.tnLEvaluatorProvider.get());
    }
}
