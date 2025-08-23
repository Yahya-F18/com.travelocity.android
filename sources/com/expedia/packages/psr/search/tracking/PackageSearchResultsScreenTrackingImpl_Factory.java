package com.expedia.packages.psr.search.tracking;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.packages.psr.common.tracking.PackageSearchResultsPageLoadOmnitureTracking;
import tz2.InterfaceC74590v;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackageSearchResultsScreenTrackingImpl_Factory implements InterfaceC86007c<PackageSearchResultsScreenTrackingImpl> {
    private final InterfaceC83974a<AppAnalytics> appAnalyticsProvider;
    private final InterfaceC83974a<InterfaceC74590v> clickstreamTrackingProvider;
    private final InterfaceC83974a<ExtensionProvider> extensionProvider;
    private final InterfaceC83974a<UISPrimeData.PageIdentity> pageIdentityProvider;
    private final InterfaceC83974a<PackageSearchResultsPageLoadOmnitureTracking> pageLoadOmnitureTrackingProvider;
    private final InterfaceC83974a<ParentViewProvider> parentViewProvider;
    private final InterfaceC83974a<UISPrimeTracking> uisPrimeTrackingProvider;

    public PackageSearchResultsScreenTrackingImpl_Factory(InterfaceC83974a<AppAnalytics> interfaceC83974a, InterfaceC83974a<ParentViewProvider> interfaceC83974a2, InterfaceC83974a<UISPrimeTracking> interfaceC83974a3, InterfaceC83974a<UISPrimeData.PageIdentity> interfaceC83974a4, InterfaceC83974a<ExtensionProvider> interfaceC83974a5, InterfaceC83974a<PackageSearchResultsPageLoadOmnitureTracking> interfaceC83974a6, InterfaceC83974a<InterfaceC74590v> interfaceC83974a7) {
        this.appAnalyticsProvider = interfaceC83974a;
        this.parentViewProvider = interfaceC83974a2;
        this.uisPrimeTrackingProvider = interfaceC83974a3;
        this.pageIdentityProvider = interfaceC83974a4;
        this.extensionProvider = interfaceC83974a5;
        this.pageLoadOmnitureTrackingProvider = interfaceC83974a6;
        this.clickstreamTrackingProvider = interfaceC83974a7;
    }

    public static PackageSearchResultsScreenTrackingImpl_Factory create(InterfaceC83974a<AppAnalytics> interfaceC83974a, InterfaceC83974a<ParentViewProvider> interfaceC83974a2, InterfaceC83974a<UISPrimeTracking> interfaceC83974a3, InterfaceC83974a<UISPrimeData.PageIdentity> interfaceC83974a4, InterfaceC83974a<ExtensionProvider> interfaceC83974a5, InterfaceC83974a<PackageSearchResultsPageLoadOmnitureTracking> interfaceC83974a6, InterfaceC83974a<InterfaceC74590v> interfaceC83974a7) {
        return new PackageSearchResultsScreenTrackingImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    public static PackageSearchResultsScreenTrackingImpl newInstance(AppAnalytics appAnalytics, ParentViewProvider parentViewProvider, UISPrimeTracking uISPrimeTracking, UISPrimeData.PageIdentity pageIdentity, ExtensionProvider extensionProvider, PackageSearchResultsPageLoadOmnitureTracking packageSearchResultsPageLoadOmnitureTracking, InterfaceC74590v interfaceC74590v) {
        return new PackageSearchResultsScreenTrackingImpl(appAnalytics, parentViewProvider, uISPrimeTracking, pageIdentity, extensionProvider, packageSearchResultsPageLoadOmnitureTracking, interfaceC74590v);
    }

    @Override // xt3.InterfaceC83974a
    public PackageSearchResultsScreenTrackingImpl get() {
        return newInstance(this.appAnalyticsProvider.get(), this.parentViewProvider.get(), this.uisPrimeTrackingProvider.get(), this.pageIdentityProvider.get(), this.extensionProvider.get(), this.pageLoadOmnitureTrackingProvider.get(), this.clickstreamTrackingProvider.get());
    }
}
