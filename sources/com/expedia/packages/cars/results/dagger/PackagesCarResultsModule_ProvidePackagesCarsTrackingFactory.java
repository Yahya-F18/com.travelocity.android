package com.expedia.packages.cars.results.dagger;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.cars.analytics.CarsTracking;
import com.expedia.packages.cars.results.tracking.PackagesCarPageIdentityProvider;
import com.expedia.packages.psr.common.tracking.PackageSearchResultsPageLoadOmnitureTracking;
import tz2.InterfaceC74590v;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesCarResultsModule_ProvidePackagesCarsTrackingFactory implements InterfaceC86007c<CarsTracking> {
    private final InterfaceC83974a<AppAnalytics> appAnalyticsProvider;
    private final InterfaceC83974a<InterfaceC74590v> clickstreamTrackingProvider;
    private final InterfaceC83974a<ExtensionProvider> extensionProvider;
    private final PackagesCarResultsModule module;
    private final InterfaceC83974a<PackagesCarPageIdentityProvider> packagesCarsPageIdentityProvider;
    private final InterfaceC83974a<PackageSearchResultsPageLoadOmnitureTracking> pageLoadOmnitureTrackingProvider;
    private final InterfaceC83974a<ParentViewProvider> parentViewProvider;
    private final InterfaceC83974a<UISPrimeTracking> uisPrimeTrackingProvider;

    public PackagesCarResultsModule_ProvidePackagesCarsTrackingFactory(PackagesCarResultsModule packagesCarResultsModule, InterfaceC83974a<AppAnalytics> interfaceC83974a, InterfaceC83974a<UISPrimeTracking> interfaceC83974a2, InterfaceC83974a<ParentViewProvider> interfaceC83974a3, InterfaceC83974a<ExtensionProvider> interfaceC83974a4, InterfaceC83974a<PackagesCarPageIdentityProvider> interfaceC83974a5, InterfaceC83974a<PackageSearchResultsPageLoadOmnitureTracking> interfaceC83974a6, InterfaceC83974a<InterfaceC74590v> interfaceC83974a7) {
        this.module = packagesCarResultsModule;
        this.appAnalyticsProvider = interfaceC83974a;
        this.uisPrimeTrackingProvider = interfaceC83974a2;
        this.parentViewProvider = interfaceC83974a3;
        this.extensionProvider = interfaceC83974a4;
        this.packagesCarsPageIdentityProvider = interfaceC83974a5;
        this.pageLoadOmnitureTrackingProvider = interfaceC83974a6;
        this.clickstreamTrackingProvider = interfaceC83974a7;
    }

    public static PackagesCarResultsModule_ProvidePackagesCarsTrackingFactory create(PackagesCarResultsModule packagesCarResultsModule, InterfaceC83974a<AppAnalytics> interfaceC83974a, InterfaceC83974a<UISPrimeTracking> interfaceC83974a2, InterfaceC83974a<ParentViewProvider> interfaceC83974a3, InterfaceC83974a<ExtensionProvider> interfaceC83974a4, InterfaceC83974a<PackagesCarPageIdentityProvider> interfaceC83974a5, InterfaceC83974a<PackageSearchResultsPageLoadOmnitureTracking> interfaceC83974a6, InterfaceC83974a<InterfaceC74590v> interfaceC83974a7) {
        return new PackagesCarResultsModule_ProvidePackagesCarsTrackingFactory(packagesCarResultsModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    public static CarsTracking providePackagesCarsTracking(PackagesCarResultsModule packagesCarResultsModule, AppAnalytics appAnalytics, UISPrimeTracking uISPrimeTracking, ParentViewProvider parentViewProvider, ExtensionProvider extensionProvider, PackagesCarPageIdentityProvider packagesCarPageIdentityProvider, PackageSearchResultsPageLoadOmnitureTracking packageSearchResultsPageLoadOmnitureTracking, InterfaceC74590v interfaceC74590v) {
        return (CarsTracking) C86010f.m270122e(packagesCarResultsModule.providePackagesCarsTracking(appAnalytics, uISPrimeTracking, parentViewProvider, extensionProvider, packagesCarPageIdentityProvider, packageSearchResultsPageLoadOmnitureTracking, interfaceC74590v));
    }

    @Override // xt3.InterfaceC83974a
    public CarsTracking get() {
        return providePackagesCarsTracking(this.module, this.appAnalyticsProvider.get(), this.uisPrimeTrackingProvider.get(), this.parentViewProvider.get(), this.extensionProvider.get(), this.packagesCarsPageIdentityProvider.get(), this.pageLoadOmnitureTrackingProvider.get(), this.clickstreamTrackingProvider.get());
    }
}
