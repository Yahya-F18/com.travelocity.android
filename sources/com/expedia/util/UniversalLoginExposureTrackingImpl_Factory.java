package com.expedia.util;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class UniversalLoginExposureTrackingImpl_Factory implements InterfaceC86007c<UniversalLoginExposureTrackingImpl> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<UniversalLoginFeatureFilter> universalLoginFeatureFilterProvider;

    public UniversalLoginExposureTrackingImpl_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<UniversalLoginFeatureFilter> interfaceC83974a2) {
        this.tnLEvaluatorProvider = interfaceC83974a;
        this.universalLoginFeatureFilterProvider = interfaceC83974a2;
    }

    public static UniversalLoginExposureTrackingImpl_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<UniversalLoginFeatureFilter> interfaceC83974a2) {
        return new UniversalLoginExposureTrackingImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static UniversalLoginExposureTrackingImpl newInstance(TnLEvaluator tnLEvaluator, UniversalLoginFeatureFilter universalLoginFeatureFilter) {
        return new UniversalLoginExposureTrackingImpl(tnLEvaluator, universalLoginFeatureFilter);
    }

    @Override // xt3.InterfaceC83974a
    public UniversalLoginExposureTrackingImpl get() {
        return newInstance(this.tnLEvaluatorProvider.get(), this.universalLoginFeatureFilterProvider.get());
    }
}
