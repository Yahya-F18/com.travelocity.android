package com.expedia.packages.udp.dagger;

import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.flights.results.sponsoredContent.tracking.InterstitialAdTracking;
import com.expedia.packages.tracking.PackagesPageIdentityProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesUDPModule_ProvideInterstitialAdTrackingFactory implements InterfaceC86007c<InterstitialAdTracking> {
    private final InterfaceC83974a<ExtensionProvider> extensionProvider;
    private final PackagesUDPModule module;
    private final InterfaceC83974a<PackagesPageIdentityProvider> packagesPageIdentityProvider;
    private final InterfaceC83974a<ParentViewProvider> parentViewProvider;
    private final InterfaceC83974a<UISPrimeTracking> uisPrimeTrackingProvider;

    public PackagesUDPModule_ProvideInterstitialAdTrackingFactory(PackagesUDPModule packagesUDPModule, InterfaceC83974a<UISPrimeTracking> interfaceC83974a, InterfaceC83974a<PackagesPageIdentityProvider> interfaceC83974a2, InterfaceC83974a<ParentViewProvider> interfaceC83974a3, InterfaceC83974a<ExtensionProvider> interfaceC83974a4) {
        this.module = packagesUDPModule;
        this.uisPrimeTrackingProvider = interfaceC83974a;
        this.packagesPageIdentityProvider = interfaceC83974a2;
        this.parentViewProvider = interfaceC83974a3;
        this.extensionProvider = interfaceC83974a4;
    }

    public static PackagesUDPModule_ProvideInterstitialAdTrackingFactory create(PackagesUDPModule packagesUDPModule, InterfaceC83974a<UISPrimeTracking> interfaceC83974a, InterfaceC83974a<PackagesPageIdentityProvider> interfaceC83974a2, InterfaceC83974a<ParentViewProvider> interfaceC83974a3, InterfaceC83974a<ExtensionProvider> interfaceC83974a4) {
        return new PackagesUDPModule_ProvideInterstitialAdTrackingFactory(packagesUDPModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static InterstitialAdTracking provideInterstitialAdTracking(PackagesUDPModule packagesUDPModule, UISPrimeTracking uISPrimeTracking, PackagesPageIdentityProvider packagesPageIdentityProvider, ParentViewProvider parentViewProvider, ExtensionProvider extensionProvider) {
        return (InterstitialAdTracking) C86010f.m270122e(packagesUDPModule.provideInterstitialAdTracking(uISPrimeTracking, packagesPageIdentityProvider, parentViewProvider, extensionProvider));
    }

    @Override // xt3.InterfaceC83974a
    public InterstitialAdTracking get() {
        return provideInterstitialAdTracking(this.module, this.uisPrimeTrackingProvider.get(), this.packagesPageIdentityProvider.get(), this.parentViewProvider.get(), this.extensionProvider.get());
    }
}
