package com.expedia.packages.psr.dagger;

import com.expedia.packages.psr.common.tracking.BasePackagesTracking;
import com.expedia.packages.psr.common.tracking.BasePackagesTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.psr.dagger.PackagesSearchResultsFragmentModule_ProvidePackagesSearchResultsTrackingImpl$packages_releaseFactory */
/* loaded from: classes6.dex */
public final class C16639x45607d6a implements InterfaceC86007c<BasePackagesTracking> {
    private final InterfaceC83974a<BasePackagesTrackingImpl> implProvider;
    private final PackagesSearchResultsFragmentModule module;

    public C16639x45607d6a(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<BasePackagesTrackingImpl> interfaceC83974a) {
        this.module = packagesSearchResultsFragmentModule;
        this.implProvider = interfaceC83974a;
    }

    public static C16639x45607d6a create(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<BasePackagesTrackingImpl> interfaceC83974a) {
        return new C16639x45607d6a(packagesSearchResultsFragmentModule, interfaceC83974a);
    }

    public static BasePackagesTracking providePackagesSearchResultsTrackingImpl$packages_release(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, BasePackagesTrackingImpl basePackagesTrackingImpl) {
        return (BasePackagesTracking) C86010f.m270122e(packagesSearchResultsFragmentModule.providePackagesSearchResultsTrackingImpl$packages_release(basePackagesTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public BasePackagesTracking get() {
        return providePackagesSearchResultsTrackingImpl$packages_release(this.module, this.implProvider.get());
    }
}
