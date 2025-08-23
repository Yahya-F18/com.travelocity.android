package com.expedia.packages.cars.results.dagger;

import com.expedia.packages.psr.common.tracking.PackageSearchResultsPageLoadOmnitureTracking;
import com.expedia.packages.psr.common.tracking.PackageSearchResultsPageLoadOmnitureTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesCarResultsModule_ProvidePageLoadOmnitureTrackingFactory implements InterfaceC86007c<PackageSearchResultsPageLoadOmnitureTracking> {
    private final InterfaceC83974a<PackageSearchResultsPageLoadOmnitureTrackingImpl> implProvider;
    private final PackagesCarResultsModule module;

    public PackagesCarResultsModule_ProvidePageLoadOmnitureTrackingFactory(PackagesCarResultsModule packagesCarResultsModule, InterfaceC83974a<PackageSearchResultsPageLoadOmnitureTrackingImpl> interfaceC83974a) {
        this.module = packagesCarResultsModule;
        this.implProvider = interfaceC83974a;
    }

    public static PackagesCarResultsModule_ProvidePageLoadOmnitureTrackingFactory create(PackagesCarResultsModule packagesCarResultsModule, InterfaceC83974a<PackageSearchResultsPageLoadOmnitureTrackingImpl> interfaceC83974a) {
        return new PackagesCarResultsModule_ProvidePageLoadOmnitureTrackingFactory(packagesCarResultsModule, interfaceC83974a);
    }

    public static PackageSearchResultsPageLoadOmnitureTracking providePageLoadOmnitureTracking(PackagesCarResultsModule packagesCarResultsModule, PackageSearchResultsPageLoadOmnitureTrackingImpl packageSearchResultsPageLoadOmnitureTrackingImpl) {
        return (PackageSearchResultsPageLoadOmnitureTracking) C86010f.m270122e(packagesCarResultsModule.providePageLoadOmnitureTracking(packageSearchResultsPageLoadOmnitureTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public PackageSearchResultsPageLoadOmnitureTracking get() {
        return providePageLoadOmnitureTracking(this.module, this.implProvider.get());
    }
}
