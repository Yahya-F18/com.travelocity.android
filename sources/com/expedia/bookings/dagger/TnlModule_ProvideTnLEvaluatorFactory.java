package com.expedia.bookings.dagger;

import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.tnl.TnLEvaluatorImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TnlModule_ProvideTnLEvaluatorFactory implements InterfaceC86007c<TnLEvaluator> {
    private final InterfaceC83974a<TnLEvaluatorImpl> implProvider;

    public TnlModule_ProvideTnLEvaluatorFactory(InterfaceC83974a<TnLEvaluatorImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static TnlModule_ProvideTnLEvaluatorFactory create(InterfaceC83974a<TnLEvaluatorImpl> interfaceC83974a) {
        return new TnlModule_ProvideTnLEvaluatorFactory(interfaceC83974a);
    }

    public static TnLEvaluator provideTnLEvaluator(TnLEvaluatorImpl tnLEvaluatorImpl) {
        return (TnLEvaluator) C86010f.m270122e(TnlModule.INSTANCE.provideTnLEvaluator(tnLEvaluatorImpl));
    }

    @Override // xt3.InterfaceC83974a
    public TnLEvaluator get() {
        return provideTnLEvaluator(this.implProvider.get());
    }
}
