package com.expedia.packages.cars.results.dagger;

import com.expedia.cars.common.ReqResponseLoggingManager;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesCarResultsModule_ProvideReqResponseLoggingManagerFactory implements InterfaceC86007c<ReqResponseLoggingManager> {
    private final PackagesCarResultsModule module;

    public PackagesCarResultsModule_ProvideReqResponseLoggingManagerFactory(PackagesCarResultsModule packagesCarResultsModule) {
        this.module = packagesCarResultsModule;
    }

    public static PackagesCarResultsModule_ProvideReqResponseLoggingManagerFactory create(PackagesCarResultsModule packagesCarResultsModule) {
        return new PackagesCarResultsModule_ProvideReqResponseLoggingManagerFactory(packagesCarResultsModule);
    }

    public static ReqResponseLoggingManager provideReqResponseLoggingManager(PackagesCarResultsModule packagesCarResultsModule) {
        return (ReqResponseLoggingManager) C86010f.m270122e(packagesCarResultsModule.provideReqResponseLoggingManager());
    }

    @Override // xt3.InterfaceC83974a
    public ReqResponseLoggingManager get() {
        return provideReqResponseLoggingManager(this.module);
    }
}
