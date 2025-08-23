package com.expedia.packages.psr.dagger;

import com.expedia.packages.psr.common.tracking.PackageSearchResultsPageLoadOmnitureTracking;
import com.expedia.packages.psr.common.tracking.PackageSearchResultsPageLoadOmnitureTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.psr.dagger.PackagesSearchResultsFragmentModule_ProvidePageLoadOmnitureTrackingFactory */
/* loaded from: classes6.dex */
public final class C16640x88e85e12 implements InterfaceC86007c<PackageSearchResultsPageLoadOmnitureTracking> {
    private final InterfaceC83974a<PackageSearchResultsPageLoadOmnitureTrackingImpl> implProvider;
    private final PackagesSearchResultsFragmentModule module;

    public C16640x88e85e12(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<PackageSearchResultsPageLoadOmnitureTrackingImpl> interfaceC83974a) {
        this.module = packagesSearchResultsFragmentModule;
        this.implProvider = interfaceC83974a;
    }

    public static C16640x88e85e12 create(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<PackageSearchResultsPageLoadOmnitureTrackingImpl> interfaceC83974a) {
        return new C16640x88e85e12(packagesSearchResultsFragmentModule, interfaceC83974a);
    }

    public static PackageSearchResultsPageLoadOmnitureTracking providePageLoadOmnitureTracking(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, PackageSearchResultsPageLoadOmnitureTrackingImpl packageSearchResultsPageLoadOmnitureTrackingImpl) {
        return (PackageSearchResultsPageLoadOmnitureTracking) C86010f.m270122e(packagesSearchResultsFragmentModule.providePageLoadOmnitureTracking(packageSearchResultsPageLoadOmnitureTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public PackageSearchResultsPageLoadOmnitureTracking get() {
        return providePageLoadOmnitureTracking(this.module, this.implProvider.get());
    }
}
