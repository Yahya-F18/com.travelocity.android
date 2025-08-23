package com.expedia.bookings.creditcard.utils;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class OKCCApplicationNavigationTypeEvaluator_Factory implements InterfaceC86007c<OKCCApplicationNavigationTypeEvaluator> {
    private final InterfaceC83974a<TnLEvaluator> tnlEvaluatorProvider;

    public OKCCApplicationNavigationTypeEvaluator_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnlEvaluatorProvider = interfaceC83974a;
    }

    public static OKCCApplicationNavigationTypeEvaluator_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new OKCCApplicationNavigationTypeEvaluator_Factory(interfaceC83974a);
    }

    public static OKCCApplicationNavigationTypeEvaluator newInstance(TnLEvaluator tnLEvaluator) {
        return new OKCCApplicationNavigationTypeEvaluator(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public OKCCApplicationNavigationTypeEvaluator get() {
        return newInstance(this.tnlEvaluatorProvider.get());
    }
}
