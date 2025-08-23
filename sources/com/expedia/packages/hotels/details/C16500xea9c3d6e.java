package com.expedia.packages.hotels.details;

import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.flights.results.sponsoredContent.tracking.InterstitialAdTracking;
import com.expedia.packages.tracking.PackagesPageIdentityProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.hotels.details.PackagesHotelDetailFragmentModule_ProvideInterstitialAdTrackingFactory */
/* loaded from: classes6.dex */
public final class C16500xea9c3d6e implements InterfaceC86007c<InterstitialAdTracking> {
    private final InterfaceC83974a<ExtensionProvider> extensionProvider;
    private final PackagesHotelDetailFragmentModule module;
    private final InterfaceC83974a<PackagesPageIdentityProvider> packagesPageIdentityProvider;
    private final InterfaceC83974a<ParentViewProvider> parentViewProvider;
    private final InterfaceC83974a<UISPrimeTracking> uisPrimeTrackingProvider;

    public C16500xea9c3d6e(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, InterfaceC83974a<UISPrimeTracking> interfaceC83974a, InterfaceC83974a<PackagesPageIdentityProvider> interfaceC83974a2, InterfaceC83974a<ParentViewProvider> interfaceC83974a3, InterfaceC83974a<ExtensionProvider> interfaceC83974a4) {
        this.module = packagesHotelDetailFragmentModule;
        this.uisPrimeTrackingProvider = interfaceC83974a;
        this.packagesPageIdentityProvider = interfaceC83974a2;
        this.parentViewProvider = interfaceC83974a3;
        this.extensionProvider = interfaceC83974a4;
    }

    public static C16500xea9c3d6e create(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, InterfaceC83974a<UISPrimeTracking> interfaceC83974a, InterfaceC83974a<PackagesPageIdentityProvider> interfaceC83974a2, InterfaceC83974a<ParentViewProvider> interfaceC83974a3, InterfaceC83974a<ExtensionProvider> interfaceC83974a4) {
        return new C16500xea9c3d6e(packagesHotelDetailFragmentModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static InterstitialAdTracking provideInterstitialAdTracking(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, UISPrimeTracking uISPrimeTracking, PackagesPageIdentityProvider packagesPageIdentityProvider, ParentViewProvider parentViewProvider, ExtensionProvider extensionProvider) {
        return (InterstitialAdTracking) C86010f.m270122e(packagesHotelDetailFragmentModule.provideInterstitialAdTracking(uISPrimeTracking, packagesPageIdentityProvider, parentViewProvider, extensionProvider));
    }

    @Override // xt3.InterfaceC83974a
    public InterstitialAdTracking get() {
        return provideInterstitialAdTracking(this.module, this.uisPrimeTrackingProvider.get(), this.packagesPageIdentityProvider.get(), this.parentViewProvider.get(), this.extensionProvider.get());
    }
}
