package com.expedia.bookings.tnl;

import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TnLEvaluatorImpl_Factory implements InterfaceC86007c<TnLEvaluatorImpl> {
    private final InterfaceC83974a<TnLSdkAdapter> adapterProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackableProvider;
    private final InterfaceC83974a<TnlEvaluatorTelemetry> telemetryProvider;

    public TnLEvaluatorImpl_Factory(InterfaceC83974a<TnLSdkAdapter> interfaceC83974a, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a2, InterfaceC83974a<TnlEvaluatorTelemetry> interfaceC83974a3) {
        this.adapterProvider = interfaceC83974a;
        this.rumTrackableProvider = interfaceC83974a2;
        this.telemetryProvider = interfaceC83974a3;
    }

    public static TnLEvaluatorImpl_Factory create(InterfaceC83974a<TnLSdkAdapter> interfaceC83974a, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a2, InterfaceC83974a<TnlEvaluatorTelemetry> interfaceC83974a3) {
        return new TnLEvaluatorImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TnLEvaluatorImpl newInstance(TnLSdkAdapter tnLSdkAdapter, InterfaceC72640c0 interfaceC72640c0, TnlEvaluatorTelemetry tnlEvaluatorTelemetry) {
        return new TnLEvaluatorImpl(tnLSdkAdapter, interfaceC72640c0, tnlEvaluatorTelemetry);
    }

    @Override // xt3.InterfaceC83974a
    public TnLEvaluatorImpl get() {
        return newInstance(this.adapterProvider.get(), this.rumTrackableProvider.get(), this.telemetryProvider.get());
    }
}
