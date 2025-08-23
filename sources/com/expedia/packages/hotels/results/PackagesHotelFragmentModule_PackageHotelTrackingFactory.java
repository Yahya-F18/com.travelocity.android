package com.expedia.packages.hotels.results;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.hotels.searchresults.tracking.PackagesHotelTracking;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesHotelFragmentModule_PackageHotelTrackingFactory implements InterfaceC86007c<PackagesHotelTracking> {
    private final InterfaceC83974a<ExtensionProvider> extensionProvider;
    private final PackagesHotelFragmentModule module;
    private final InterfaceC83974a<UISPrimeData.PageIdentity> pageIdentityProvider;
    private final InterfaceC83974a<ParentViewProvider> parentViewProvider;
    private final InterfaceC83974a<UISPrimeTracking> uisPrimeTrackingProvider;

    public PackagesHotelFragmentModule_PackageHotelTrackingFactory(PackagesHotelFragmentModule packagesHotelFragmentModule, InterfaceC83974a<ParentViewProvider> interfaceC83974a, InterfaceC83974a<UISPrimeTracking> interfaceC83974a2, InterfaceC83974a<UISPrimeData.PageIdentity> interfaceC83974a3, InterfaceC83974a<ExtensionProvider> interfaceC83974a4) {
        this.module = packagesHotelFragmentModule;
        this.parentViewProvider = interfaceC83974a;
        this.uisPrimeTrackingProvider = interfaceC83974a2;
        this.pageIdentityProvider = interfaceC83974a3;
        this.extensionProvider = interfaceC83974a4;
    }

    public static PackagesHotelFragmentModule_PackageHotelTrackingFactory create(PackagesHotelFragmentModule packagesHotelFragmentModule, InterfaceC83974a<ParentViewProvider> interfaceC83974a, InterfaceC83974a<UISPrimeTracking> interfaceC83974a2, InterfaceC83974a<UISPrimeData.PageIdentity> interfaceC83974a3, InterfaceC83974a<ExtensionProvider> interfaceC83974a4) {
        return new PackagesHotelFragmentModule_PackageHotelTrackingFactory(packagesHotelFragmentModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static PackagesHotelTracking packageHotelTracking(PackagesHotelFragmentModule packagesHotelFragmentModule, ParentViewProvider parentViewProvider, UISPrimeTracking uISPrimeTracking, UISPrimeData.PageIdentity pageIdentity, ExtensionProvider extensionProvider) {
        return (PackagesHotelTracking) C86010f.m270122e(packagesHotelFragmentModule.packageHotelTracking(parentViewProvider, uISPrimeTracking, pageIdentity, extensionProvider));
    }

    @Override // xt3.InterfaceC83974a
    public PackagesHotelTracking get() {
        return packageHotelTracking(this.module, this.parentViewProvider.get(), this.uisPrimeTrackingProvider.get(), this.pageIdentityProvider.get(), this.extensionProvider.get());
    }
}
