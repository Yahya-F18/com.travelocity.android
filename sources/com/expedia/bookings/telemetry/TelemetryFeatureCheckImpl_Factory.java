package com.expedia.bookings.telemetry;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TelemetryFeatureCheckImpl_Factory implements InterfaceC86007c<TelemetryFeatureCheckImpl> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public TelemetryFeatureCheckImpl_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static TelemetryFeatureCheckImpl_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new TelemetryFeatureCheckImpl_Factory(interfaceC83974a);
    }

    public static TelemetryFeatureCheckImpl newInstance(TnLEvaluator tnLEvaluator) {
        return new TelemetryFeatureCheckImpl(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public TelemetryFeatureCheckImpl get() {
        return newInstance(this.tnLEvaluatorProvider.get());
    }
}
