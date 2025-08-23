package com.expedia.cars.common;

import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.cars.telemetry.CarsTelemetryLogger;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ReqResponseLoggingManagerImpl_Factory implements InterfaceC86007c<ReqResponseLoggingManagerImpl> {
    private final InterfaceC83974a<CarsTelemetryLogger> telemetryLoggerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public ReqResponseLoggingManagerImpl_Factory(InterfaceC83974a<CarsTelemetryLogger> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        this.telemetryLoggerProvider = interfaceC83974a;
        this.tnLEvaluatorProvider = interfaceC83974a2;
    }

    public static ReqResponseLoggingManagerImpl_Factory create(InterfaceC83974a<CarsTelemetryLogger> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        return new ReqResponseLoggingManagerImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static ReqResponseLoggingManagerImpl newInstance(CarsTelemetryLogger carsTelemetryLogger, TnLEvaluator tnLEvaluator) {
        return new ReqResponseLoggingManagerImpl(carsTelemetryLogger, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public ReqResponseLoggingManagerImpl get() {
        return newInstance(this.telemetryLoggerProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
