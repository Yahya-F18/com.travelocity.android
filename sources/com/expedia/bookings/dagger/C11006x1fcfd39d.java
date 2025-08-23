package com.expedia.bookings.dagger;

import com.expedia.packages.psr.common.tracking.telemetry.PSRTelemetryLogger;
import com.expedia.packages.psr.common.tracking.telemetry.PSRTelemetryLoggerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.PackageModuleV2_Companion_ProvidePackageSearchResultsTelemetryLogger$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C11006x1fcfd39d implements InterfaceC86007c<PSRTelemetryLogger> {
    private final InterfaceC83974a<PSRTelemetryLoggerImpl> implProvider;

    public C11006x1fcfd39d(InterfaceC83974a<PSRTelemetryLoggerImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static C11006x1fcfd39d create(InterfaceC83974a<PSRTelemetryLoggerImpl> interfaceC83974a) {
        return new C11006x1fcfd39d(interfaceC83974a);
    }

    /* renamed from: providePackageSearchResultsTelemetryLogger$project_travelocityRelease */
    public static PSRTelemetryLogger m40812x80e529d1(PSRTelemetryLoggerImpl pSRTelemetryLoggerImpl) {
        return (PSRTelemetryLogger) C86010f.m270122e(PackageModuleV2.INSTANCE.m40804x80e529d1(pSRTelemetryLoggerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public PSRTelemetryLogger get() {
        return m40812x80e529d1(this.implProvider.get());
    }
}
