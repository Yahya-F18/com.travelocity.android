package com.expedia.productdetails.presentation.components;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SpaSpotlightComponent_Factory implements InterfaceC86007c<SpaSpotlightComponent> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public SpaSpotlightComponent_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static SpaSpotlightComponent_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new SpaSpotlightComponent_Factory(interfaceC83974a);
    }

    public static SpaSpotlightComponent newInstance(TnLEvaluator tnLEvaluator) {
        return new SpaSpotlightComponent(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public SpaSpotlightComponent get() {
        return newInstance(this.tnLEvaluatorProvider.get());
    }
}
