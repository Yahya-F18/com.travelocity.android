package com.expedia.analytics.legacy.cesc;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class MatchHandlerImpl_Factory implements InterfaceC86007c<MatchHandlerImpl> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public MatchHandlerImpl_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static MatchHandlerImpl_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new MatchHandlerImpl_Factory(interfaceC83974a);
    }

    public static MatchHandlerImpl newInstance(TnLEvaluator tnLEvaluator) {
        return new MatchHandlerImpl(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public MatchHandlerImpl get() {
        return newInstance(this.tnLEvaluatorProvider.get());
    }
}
