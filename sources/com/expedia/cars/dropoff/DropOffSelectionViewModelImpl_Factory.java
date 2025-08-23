package com.expedia.cars.dropoff;

import androidx.view.C4135s0;
import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.cars.analytics.CarsTracking;
import com.expedia.cars.domain.DropOffSelectionUseCase;
import com.expedia.cars.telemetry.CarsTelemetryLogger;
import java.util.Map;
import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class DropOffSelectionViewModelImpl_Factory implements InterfaceC86007c<DropOffSelectionViewModelImpl> {
    private final InterfaceC83974a<CarsTelemetryLogger> carsTelemetryLoggerProvider;
    private final InterfaceC83974a<CarsTracking> carsTrackingProvider;
    private final InterfaceC83974a<DropOffSelectionUseCase> dropOffSelectionUseCaseProvider;
    private final InterfaceC83974a<Map<Component, Map<String, Object>>> extensionsProvider;
    private final InterfaceC83974a<PageUsableData> pageUsableDataProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;
    private final InterfaceC83974a<C4135s0> savedStateHandleProvider;

    public DropOffSelectionViewModelImpl_Factory(InterfaceC83974a<C4135s0> interfaceC83974a, InterfaceC83974a<DropOffSelectionUseCase> interfaceC83974a2, InterfaceC83974a<CarsTracking> interfaceC83974a3, InterfaceC83974a<Map<Component, Map<String, Object>>> interfaceC83974a4, InterfaceC83974a<PageUsableData> interfaceC83974a5, InterfaceC83974a<CarsTelemetryLogger> interfaceC83974a6, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a7) {
        this.savedStateHandleProvider = interfaceC83974a;
        this.dropOffSelectionUseCaseProvider = interfaceC83974a2;
        this.carsTrackingProvider = interfaceC83974a3;
        this.extensionsProvider = interfaceC83974a4;
        this.pageUsableDataProvider = interfaceC83974a5;
        this.carsTelemetryLoggerProvider = interfaceC83974a6;
        this.rumTrackerProvider = interfaceC83974a7;
    }

    public static DropOffSelectionViewModelImpl_Factory create(InterfaceC83974a<C4135s0> interfaceC83974a, InterfaceC83974a<DropOffSelectionUseCase> interfaceC83974a2, InterfaceC83974a<CarsTracking> interfaceC83974a3, InterfaceC83974a<Map<Component, Map<String, Object>>> interfaceC83974a4, InterfaceC83974a<PageUsableData> interfaceC83974a5, InterfaceC83974a<CarsTelemetryLogger> interfaceC83974a6, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a7) {
        return new DropOffSelectionViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    public static DropOffSelectionViewModelImpl newInstance(C4135s0 c4135s0, DropOffSelectionUseCase dropOffSelectionUseCase, CarsTracking carsTracking, Map<Component, Map<String, Object>> map, PageUsableData pageUsableData, CarsTelemetryLogger carsTelemetryLogger, InterfaceC72640c0 interfaceC72640c0) {
        return new DropOffSelectionViewModelImpl(c4135s0, dropOffSelectionUseCase, carsTracking, map, pageUsableData, carsTelemetryLogger, interfaceC72640c0);
    }

    @Override // xt3.InterfaceC83974a
    public DropOffSelectionViewModelImpl get() {
        return newInstance(this.savedStateHandleProvider.get(), this.dropOffSelectionUseCaseProvider.get(), this.carsTrackingProvider.get(), this.extensionsProvider.get(), this.pageUsableDataProvider.get(), this.carsTelemetryLoggerProvider.get(), this.rumTrackerProvider.get());
    }
}
