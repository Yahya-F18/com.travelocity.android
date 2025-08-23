package com.expedia.packages.udp.dagger;

import com.expedia.packages.psr.common.tracking.telemetry.PSRTelemetryLogger;
import com.expedia.packages.psr.common.tracking.telemetry.PSRTelemetryLoggerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.udp.dagger.PackagesUDPModule_ProvidePackageSearchResultsTelemetryLogger$packages_releaseFactory */
/* loaded from: classes6.dex */
public final class C16970xe6399650 implements InterfaceC86007c<PSRTelemetryLogger> {
    private final InterfaceC83974a<PSRTelemetryLoggerImpl> implProvider;
    private final PackagesUDPModule module;

    public C16970xe6399650(PackagesUDPModule packagesUDPModule, InterfaceC83974a<PSRTelemetryLoggerImpl> interfaceC83974a) {
        this.module = packagesUDPModule;
        this.implProvider = interfaceC83974a;
    }

    public static C16970xe6399650 create(PackagesUDPModule packagesUDPModule, InterfaceC83974a<PSRTelemetryLoggerImpl> interfaceC83974a) {
        return new C16970xe6399650(packagesUDPModule, interfaceC83974a);
    }

    public static PSRTelemetryLogger providePackageSearchResultsTelemetryLogger$packages_release(PackagesUDPModule packagesUDPModule, PSRTelemetryLoggerImpl pSRTelemetryLoggerImpl) {
        return (PSRTelemetryLogger) C86010f.m270122e(packagesUDPModule.providePackageSearchResultsTelemetryLogger$packages_release(pSRTelemetryLoggerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public PSRTelemetryLogger get() {
        return providePackageSearchResultsTelemetryLogger$packages_release(this.module, this.implProvider.get());
    }
}
