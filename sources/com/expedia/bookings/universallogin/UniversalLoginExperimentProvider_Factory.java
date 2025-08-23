package com.expedia.bookings.universallogin;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class UniversalLoginExperimentProvider_Factory implements InterfaceC86007c<UniversalLoginExperimentProvider> {
    private final InterfaceC83974a<TnLEvaluator> egTnLEvaluatorProvider;

    public UniversalLoginExperimentProvider_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.egTnLEvaluatorProvider = interfaceC83974a;
    }

    public static UniversalLoginExperimentProvider_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new UniversalLoginExperimentProvider_Factory(interfaceC83974a);
    }

    public static UniversalLoginExperimentProvider newInstance(TnLEvaluator tnLEvaluator) {
        return new UniversalLoginExperimentProvider(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public UniversalLoginExperimentProvider get() {
        return newInstance(this.egTnLEvaluatorProvider.get());
    }
}
