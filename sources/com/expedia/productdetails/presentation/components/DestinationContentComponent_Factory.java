package com.expedia.productdetails.presentation.components;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class DestinationContentComponent_Factory implements InterfaceC86007c<DestinationContentComponent> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public DestinationContentComponent_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static DestinationContentComponent_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new DestinationContentComponent_Factory(interfaceC83974a);
    }

    public static DestinationContentComponent newInstance(TnLEvaluator tnLEvaluator) {
        return new DestinationContentComponent(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public DestinationContentComponent get() {
        return newInstance(this.tnLEvaluatorProvider.get());
    }
}
