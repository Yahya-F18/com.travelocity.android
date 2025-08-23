package com.expedia.packages.psr.dagger;

import com.expedia.packages.psr.common.tracking.telemetry.PSRTelemetryLogger;
import com.expedia.packages.psr.common.tracking.telemetry.PSRTelemetryLoggerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.psr.dagger.PackagesSearchResultsFragmentModule_ProvidePackageSearchResultsTelemetryLogger$packages_releaseFactory */
/* loaded from: classes6.dex */
public final class C16634x4d46dbd3 implements InterfaceC86007c<PSRTelemetryLogger> {
    private final InterfaceC83974a<PSRTelemetryLoggerImpl> implProvider;
    private final PackagesSearchResultsFragmentModule module;

    public C16634x4d46dbd3(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<PSRTelemetryLoggerImpl> interfaceC83974a) {
        this.module = packagesSearchResultsFragmentModule;
        this.implProvider = interfaceC83974a;
    }

    public static C16634x4d46dbd3 create(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<PSRTelemetryLoggerImpl> interfaceC83974a) {
        return new C16634x4d46dbd3(packagesSearchResultsFragmentModule, interfaceC83974a);
    }

    public static PSRTelemetryLogger providePackageSearchResultsTelemetryLogger$packages_release(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, PSRTelemetryLoggerImpl pSRTelemetryLoggerImpl) {
        return (PSRTelemetryLogger) C86010f.m270122e(packagesSearchResultsFragmentModule.providePackageSearchResultsTelemetryLogger$packages_release(pSRTelemetryLoggerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public PSRTelemetryLogger get() {
        return providePackageSearchResultsTelemetryLogger$packages_release(this.module, this.implProvider.get());
    }
}
