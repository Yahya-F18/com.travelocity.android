package com.expedia.bookings.utils.navigation;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class SDUISearchFormRouterImpl_Factory implements InterfaceC86007c<SDUISearchFormRouterImpl> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public SDUISearchFormRouterImpl_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static SDUISearchFormRouterImpl_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new SDUISearchFormRouterImpl_Factory(interfaceC83974a);
    }

    public static SDUISearchFormRouterImpl newInstance(TnLEvaluator tnLEvaluator) {
        return new SDUISearchFormRouterImpl(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public SDUISearchFormRouterImpl get() {
        return newInstance(this.tnLEvaluatorProvider.get());
    }
}
