package com.expedia.cars.shared;

import androidx.view.C4135s0;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.cars.telemetry.CarsTelemetryLogger;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CarResultsActivityViewModel_Factory implements InterfaceC86007c<CarResultsActivityViewModel> {
    private final InterfaceC83974a<CarsTelemetryLogger> carsTelemetryLoggerProvider;
    private final InterfaceC83974a<C4135s0> savedStateHandleProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public CarResultsActivityViewModel_Factory(InterfaceC83974a<C4135s0> interfaceC83974a, InterfaceC83974a<CarsTelemetryLogger> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3) {
        this.savedStateHandleProvider = interfaceC83974a;
        this.carsTelemetryLoggerProvider = interfaceC83974a2;
        this.tnLEvaluatorProvider = interfaceC83974a3;
    }

    public static CarResultsActivityViewModel_Factory create(InterfaceC83974a<C4135s0> interfaceC83974a, InterfaceC83974a<CarsTelemetryLogger> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3) {
        return new CarResultsActivityViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static CarResultsActivityViewModel newInstance(C4135s0 c4135s0, CarsTelemetryLogger carsTelemetryLogger, TnLEvaluator tnLEvaluator) {
        return new CarResultsActivityViewModel(c4135s0, carsTelemetryLogger, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public CarResultsActivityViewModel get() {
        return newInstance(this.savedStateHandleProvider.get(), this.carsTelemetryLoggerProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
