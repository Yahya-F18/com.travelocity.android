package com.expedia.packages.udp.dagger;

import com.expedia.packages.psr.common.tracking.PackageSearchResultsPageLoadOmnitureTracking;
import com.expedia.packages.psr.common.tracking.PackageSearchResultsPageLoadOmnitureTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesUDPModule_ProvidePageLoadOmnitureTrackingFactory implements InterfaceC86007c<PackageSearchResultsPageLoadOmnitureTracking> {
    private final InterfaceC83974a<PackageSearchResultsPageLoadOmnitureTrackingImpl> implProvider;
    private final PackagesUDPModule module;

    public PackagesUDPModule_ProvidePageLoadOmnitureTrackingFactory(PackagesUDPModule packagesUDPModule, InterfaceC83974a<PackageSearchResultsPageLoadOmnitureTrackingImpl> interfaceC83974a) {
        this.module = packagesUDPModule;
        this.implProvider = interfaceC83974a;
    }

    public static PackagesUDPModule_ProvidePageLoadOmnitureTrackingFactory create(PackagesUDPModule packagesUDPModule, InterfaceC83974a<PackageSearchResultsPageLoadOmnitureTrackingImpl> interfaceC83974a) {
        return new PackagesUDPModule_ProvidePageLoadOmnitureTrackingFactory(packagesUDPModule, interfaceC83974a);
    }

    public static PackageSearchResultsPageLoadOmnitureTracking providePageLoadOmnitureTracking(PackagesUDPModule packagesUDPModule, PackageSearchResultsPageLoadOmnitureTrackingImpl packageSearchResultsPageLoadOmnitureTrackingImpl) {
        return (PackageSearchResultsPageLoadOmnitureTracking) C86010f.m270122e(packagesUDPModule.providePageLoadOmnitureTracking(packageSearchResultsPageLoadOmnitureTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public PackageSearchResultsPageLoadOmnitureTracking get() {
        return providePageLoadOmnitureTracking(this.module, this.implProvider.get());
    }
}
