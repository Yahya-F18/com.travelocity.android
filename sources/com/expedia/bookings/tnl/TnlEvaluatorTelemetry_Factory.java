package com.expedia.bookings.tnl;

import com.expedia.bookings.services.telemetry.ExternalTelemetryService;
import mr3.InterfaceC53109a;
import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.C86006b;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TnlEvaluatorTelemetry_Factory implements InterfaceC86007c<TnlEvaluatorTelemetry> {
    private final InterfaceC83974a<InterfaceC84103o0> ioScopeProvider;
    private final InterfaceC83974a<TnlSDKInitializationStateHolder> stateHolderProvider;
    private final InterfaceC83974a<ExternalTelemetryService> telemetryProvider;

    public TnlEvaluatorTelemetry_Factory(InterfaceC83974a<ExternalTelemetryService> interfaceC83974a, InterfaceC83974a<TnlSDKInitializationStateHolder> interfaceC83974a2, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a3) {
        this.telemetryProvider = interfaceC83974a;
        this.stateHolderProvider = interfaceC83974a2;
        this.ioScopeProvider = interfaceC83974a3;
    }

    public static TnlEvaluatorTelemetry_Factory create(InterfaceC83974a<ExternalTelemetryService> interfaceC83974a, InterfaceC83974a<TnlSDKInitializationStateHolder> interfaceC83974a2, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a3) {
        return new TnlEvaluatorTelemetry_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TnlEvaluatorTelemetry newInstance(InterfaceC53109a<ExternalTelemetryService> interfaceC53109a, TnlSDKInitializationStateHolder tnlSDKInitializationStateHolder, InterfaceC84103o0 interfaceC84103o0) {
        return new TnlEvaluatorTelemetry(interfaceC53109a, tnlSDKInitializationStateHolder, interfaceC84103o0);
    }

    @Override // xt3.InterfaceC83974a
    public TnlEvaluatorTelemetry get() {
        return newInstance(C86006b.m270108a(this.telemetryProvider), this.stateHolderProvider.get(), this.ioScopeProvider.get());
    }
}
