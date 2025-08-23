package com.expedia.productdetails.presentation.components;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SpacesOverviewComponent_Factory implements InterfaceC86007c<SpacesOverviewComponent> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public SpacesOverviewComponent_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static SpacesOverviewComponent_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new SpacesOverviewComponent_Factory(interfaceC83974a);
    }

    public static SpacesOverviewComponent newInstance(TnLEvaluator tnLEvaluator) {
        return new SpacesOverviewComponent(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public SpacesOverviewComponent get() {
        return newInstance(this.tnLEvaluatorProvider.get());
    }
}
