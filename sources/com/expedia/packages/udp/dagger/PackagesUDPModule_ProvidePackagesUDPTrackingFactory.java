package com.expedia.packages.udp.dagger;

import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.packages.tracking.PackagesPageIdentityProvider;
import com.expedia.packages.udp.tracking.PackagesUDPTracking;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesUDPModule_ProvidePackagesUDPTrackingFactory implements InterfaceC86007c<PackagesUDPTracking> {
    private final InterfaceC83974a<ExtensionProvider> extensionProvider;
    private final PackagesUDPModule module;
    private final InterfaceC83974a<PackagesPageIdentityProvider> packagesPageIdentityProvider;
    private final InterfaceC83974a<ParentViewProvider> parentViewProvider;
    private final InterfaceC83974a<UISPrimeTracking> uisPrimeTrackingProvider;

    public PackagesUDPModule_ProvidePackagesUDPTrackingFactory(PackagesUDPModule packagesUDPModule, InterfaceC83974a<UISPrimeTracking> interfaceC83974a, InterfaceC83974a<ExtensionProvider> interfaceC83974a2, InterfaceC83974a<PackagesPageIdentityProvider> interfaceC83974a3, InterfaceC83974a<ParentViewProvider> interfaceC83974a4) {
        this.module = packagesUDPModule;
        this.uisPrimeTrackingProvider = interfaceC83974a;
        this.extensionProvider = interfaceC83974a2;
        this.packagesPageIdentityProvider = interfaceC83974a3;
        this.parentViewProvider = interfaceC83974a4;
    }

    public static PackagesUDPModule_ProvidePackagesUDPTrackingFactory create(PackagesUDPModule packagesUDPModule, InterfaceC83974a<UISPrimeTracking> interfaceC83974a, InterfaceC83974a<ExtensionProvider> interfaceC83974a2, InterfaceC83974a<PackagesPageIdentityProvider> interfaceC83974a3, InterfaceC83974a<ParentViewProvider> interfaceC83974a4) {
        return new PackagesUDPModule_ProvidePackagesUDPTrackingFactory(packagesUDPModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static PackagesUDPTracking providePackagesUDPTracking(PackagesUDPModule packagesUDPModule, UISPrimeTracking uISPrimeTracking, ExtensionProvider extensionProvider, PackagesPageIdentityProvider packagesPageIdentityProvider, ParentViewProvider parentViewProvider) {
        return (PackagesUDPTracking) C86010f.m270122e(packagesUDPModule.providePackagesUDPTracking(uISPrimeTracking, extensionProvider, packagesPageIdentityProvider, parentViewProvider));
    }

    @Override // xt3.InterfaceC83974a
    public PackagesUDPTracking get() {
        return providePackagesUDPTracking(this.module, this.uisPrimeTrackingProvider.get(), this.extensionProvider.get(), this.packagesPageIdentityProvider.get(), this.parentViewProvider.get());
    }
}
