package com.expedia.bookings.dagger;

import com.expedia.bookings.abacus.ABTestEvaluatorImpl;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TnlModule_ProvideABTestEvaluatorFactory implements InterfaceC86007c<ABTestEvaluator> {
    private final InterfaceC83974a<ABTestEvaluatorImpl> implProvider;

    public TnlModule_ProvideABTestEvaluatorFactory(InterfaceC83974a<ABTestEvaluatorImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static TnlModule_ProvideABTestEvaluatorFactory create(InterfaceC83974a<ABTestEvaluatorImpl> interfaceC83974a) {
        return new TnlModule_ProvideABTestEvaluatorFactory(interfaceC83974a);
    }

    public static ABTestEvaluator provideABTestEvaluator(ABTestEvaluatorImpl aBTestEvaluatorImpl) {
        return (ABTestEvaluator) C86010f.m270122e(TnlModule.INSTANCE.provideABTestEvaluator(aBTestEvaluatorImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ABTestEvaluator get() {
        return provideABTestEvaluator(this.implProvider.get());
    }
}
