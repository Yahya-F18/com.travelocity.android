package com.expedia.bookings.abacus;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class ABTestEvaluatorImpl_Factory implements InterfaceC86007c<ABTestEvaluatorImpl> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public ABTestEvaluatorImpl_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static ABTestEvaluatorImpl_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new ABTestEvaluatorImpl_Factory(interfaceC83974a);
    }

    public static ABTestEvaluatorImpl newInstance(TnLEvaluator tnLEvaluator) {
        return new ABTestEvaluatorImpl(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public ABTestEvaluatorImpl get() {
        return newInstance(this.tnLEvaluatorProvider.get());
    }
}
