package com.expedia.bookings.activity;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class SatelliteRemoteFeatureResolver_Factory implements InterfaceC86007c<SatelliteRemoteFeatureResolver> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public SatelliteRemoteFeatureResolver_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static SatelliteRemoteFeatureResolver_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new SatelliteRemoteFeatureResolver_Factory(interfaceC83974a);
    }

    public static SatelliteRemoteFeatureResolver newInstance(TnLEvaluator tnLEvaluator) {
        return new SatelliteRemoteFeatureResolver(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public SatelliteRemoteFeatureResolver get() {
        return newInstance(this.tnLEvaluatorProvider.get());
    }
}
