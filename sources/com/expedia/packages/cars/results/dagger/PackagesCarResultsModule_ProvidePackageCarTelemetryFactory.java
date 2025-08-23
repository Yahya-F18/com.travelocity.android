package com.expedia.packages.cars.results.dagger;

import com.expedia.cars.telemetry.CarsTelemetryLogger;
import com.expedia.cars.telemetry.CarsTelemetryLoggerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesCarResultsModule_ProvidePackageCarTelemetryFactory implements InterfaceC86007c<CarsTelemetryLogger> {
    private final InterfaceC83974a<CarsTelemetryLoggerImpl> implProvider;
    private final PackagesCarResultsModule module;

    public PackagesCarResultsModule_ProvidePackageCarTelemetryFactory(PackagesCarResultsModule packagesCarResultsModule, InterfaceC83974a<CarsTelemetryLoggerImpl> interfaceC83974a) {
        this.module = packagesCarResultsModule;
        this.implProvider = interfaceC83974a;
    }

    public static PackagesCarResultsModule_ProvidePackageCarTelemetryFactory create(PackagesCarResultsModule packagesCarResultsModule, InterfaceC83974a<CarsTelemetryLoggerImpl> interfaceC83974a) {
        return new PackagesCarResultsModule_ProvidePackageCarTelemetryFactory(packagesCarResultsModule, interfaceC83974a);
    }

    public static CarsTelemetryLogger providePackageCarTelemetry(PackagesCarResultsModule packagesCarResultsModule, CarsTelemetryLoggerImpl carsTelemetryLoggerImpl) {
        return (CarsTelemetryLogger) C86010f.m270122e(packagesCarResultsModule.providePackageCarTelemetry(carsTelemetryLoggerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public CarsTelemetryLogger get() {
        return providePackageCarTelemetry(this.module, this.implProvider.get());
    }
}
