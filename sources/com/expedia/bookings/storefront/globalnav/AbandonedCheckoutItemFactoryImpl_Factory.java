package com.expedia.bookings.storefront.globalnav;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class AbandonedCheckoutItemFactoryImpl_Factory implements InterfaceC86007c<AbandonedCheckoutItemFactoryImpl> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public AbandonedCheckoutItemFactoryImpl_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static AbandonedCheckoutItemFactoryImpl_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new AbandonedCheckoutItemFactoryImpl_Factory(interfaceC83974a);
    }

    public static AbandonedCheckoutItemFactoryImpl newInstance(TnLEvaluator tnLEvaluator) {
        return new AbandonedCheckoutItemFactoryImpl(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public AbandonedCheckoutItemFactoryImpl get() {
        return newInstance(this.tnLEvaluatorProvider.get());
    }
}
