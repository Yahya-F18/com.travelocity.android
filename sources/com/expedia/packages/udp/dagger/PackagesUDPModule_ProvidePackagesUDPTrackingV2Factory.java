package com.expedia.packages.udp.dagger;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.packages.psr.common.tracking.PackageSearchResultsPageLoadOmnitureTracking;
import com.expedia.packages.tracking.PackagesPageIdentityProvider;
import com.expedia.packages.udp.tracking.PackagesUDPTrackingV2;
import tz2.InterfaceC74590v;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesUDPModule_ProvidePackagesUDPTrackingV2Factory implements InterfaceC86007c<PackagesUDPTrackingV2> {
    private final InterfaceC83974a<AppAnalytics> appAnalyticsProvider;
    private final InterfaceC83974a<InterfaceC74590v> clickstreamTrackingProvider;
    private final InterfaceC83974a<ExtensionProvider> extensionProvider;
    private final PackagesUDPModule module;
    private final InterfaceC83974a<PackagesPageIdentityProvider> packagesPageIdentityProvider;
    private final InterfaceC83974a<PackageSearchResultsPageLoadOmnitureTracking> pageLoadOmnitureTrackingProvider;
    private final InterfaceC83974a<ParentViewProvider> parentViewProvider;
    private final InterfaceC83974a<UISPrimeTracking> uisPrimeTrackingProvider;

    public PackagesUDPModule_ProvidePackagesUDPTrackingV2Factory(PackagesUDPModule packagesUDPModule, InterfaceC83974a<AppAnalytics> interfaceC83974a, InterfaceC83974a<UISPrimeTracking> interfaceC83974a2, InterfaceC83974a<ExtensionProvider> interfaceC83974a3, InterfaceC83974a<PackagesPageIdentityProvider> interfaceC83974a4, InterfaceC83974a<ParentViewProvider> interfaceC83974a5, InterfaceC83974a<PackageSearchResultsPageLoadOmnitureTracking> interfaceC83974a6, InterfaceC83974a<InterfaceC74590v> interfaceC83974a7) {
        this.module = packagesUDPModule;
        this.appAnalyticsProvider = interfaceC83974a;
        this.uisPrimeTrackingProvider = interfaceC83974a2;
        this.extensionProvider = interfaceC83974a3;
        this.packagesPageIdentityProvider = interfaceC83974a4;
        this.parentViewProvider = interfaceC83974a5;
        this.pageLoadOmnitureTrackingProvider = interfaceC83974a6;
        this.clickstreamTrackingProvider = interfaceC83974a7;
    }

    public static PackagesUDPModule_ProvidePackagesUDPTrackingV2Factory create(PackagesUDPModule packagesUDPModule, InterfaceC83974a<AppAnalytics> interfaceC83974a, InterfaceC83974a<UISPrimeTracking> interfaceC83974a2, InterfaceC83974a<ExtensionProvider> interfaceC83974a3, InterfaceC83974a<PackagesPageIdentityProvider> interfaceC83974a4, InterfaceC83974a<ParentViewProvider> interfaceC83974a5, InterfaceC83974a<PackageSearchResultsPageLoadOmnitureTracking> interfaceC83974a6, InterfaceC83974a<InterfaceC74590v> interfaceC83974a7) {
        return new PackagesUDPModule_ProvidePackagesUDPTrackingV2Factory(packagesUDPModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    public static PackagesUDPTrackingV2 providePackagesUDPTrackingV2(PackagesUDPModule packagesUDPModule, AppAnalytics appAnalytics, UISPrimeTracking uISPrimeTracking, ExtensionProvider extensionProvider, PackagesPageIdentityProvider packagesPageIdentityProvider, ParentViewProvider parentViewProvider, PackageSearchResultsPageLoadOmnitureTracking packageSearchResultsPageLoadOmnitureTracking, InterfaceC74590v interfaceC74590v) {
        return (PackagesUDPTrackingV2) C86010f.m270122e(packagesUDPModule.providePackagesUDPTrackingV2(appAnalytics, uISPrimeTracking, extensionProvider, packagesPageIdentityProvider, parentViewProvider, packageSearchResultsPageLoadOmnitureTracking, interfaceC74590v));
    }

    @Override // xt3.InterfaceC83974a
    public PackagesUDPTrackingV2 get() {
        return providePackagesUDPTrackingV2(this.module, this.appAnalyticsProvider.get(), this.uisPrimeTrackingProvider.get(), this.extensionProvider.get(), this.packagesPageIdentityProvider.get(), this.parentViewProvider.get(), this.pageLoadOmnitureTrackingProvider.get(), this.clickstreamTrackingProvider.get());
    }
}
