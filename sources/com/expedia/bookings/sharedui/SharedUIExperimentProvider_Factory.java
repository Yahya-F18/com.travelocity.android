package com.expedia.bookings.sharedui;

import com.expedia.bookings.tnl.TnLEvaluator;
import tz2.InterfaceC74589u;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class SharedUIExperimentProvider_Factory implements InterfaceC86007c<SharedUIExperimentProvider> {
    private final InterfaceC83974a<TnLEvaluator> egTnLEvaluatorProvider;
    private final InterfaceC83974a<InterfaceC74589u> telemetryProvider;

    public SharedUIExperimentProvider_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<InterfaceC74589u> interfaceC83974a2) {
        this.egTnLEvaluatorProvider = interfaceC83974a;
        this.telemetryProvider = interfaceC83974a2;
    }

    public static SharedUIExperimentProvider_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<InterfaceC74589u> interfaceC83974a2) {
        return new SharedUIExperimentProvider_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SharedUIExperimentProvider newInstance(TnLEvaluator tnLEvaluator, InterfaceC74589u interfaceC74589u) {
        return new SharedUIExperimentProvider(tnLEvaluator, interfaceC74589u);
    }

    @Override // xt3.InterfaceC83974a
    public SharedUIExperimentProvider get() {
        return newInstance(this.egTnLEvaluatorProvider.get(), this.telemetryProvider.get());
    }
}
