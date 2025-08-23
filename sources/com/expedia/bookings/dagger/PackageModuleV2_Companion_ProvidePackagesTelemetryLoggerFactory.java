package com.expedia.bookings.dagger;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.packages.logger.telemetry.PackagesTelemetryLogger;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PackageModuleV2_Companion_ProvidePackagesTelemetryLoggerFactory implements InterfaceC86007c<PackagesTelemetryLogger> {
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;

    public PackageModuleV2_Companion_ProvidePackagesTelemetryLoggerFactory(InterfaceC83974a<SystemEventLogger> interfaceC83974a) {
        this.systemEventLoggerProvider = interfaceC83974a;
    }

    public static PackageModuleV2_Companion_ProvidePackagesTelemetryLoggerFactory create(InterfaceC83974a<SystemEventLogger> interfaceC83974a) {
        return new PackageModuleV2_Companion_ProvidePackagesTelemetryLoggerFactory(interfaceC83974a);
    }

    public static PackagesTelemetryLogger providePackagesTelemetryLogger(SystemEventLogger systemEventLogger) {
        return (PackagesTelemetryLogger) C86010f.m270122e(PackageModuleV2.INSTANCE.providePackagesTelemetryLogger(systemEventLogger));
    }

    @Override // xt3.InterfaceC83974a
    public PackagesTelemetryLogger get() {
        return providePackagesTelemetryLogger(this.systemEventLoggerProvider.get());
    }
}
