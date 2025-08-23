package com.expedia.packages.error.dagger;

import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.packages.error.tracking.PackagesErrorTracking;
import com.expedia.packages.tracking.PackagesPageIdentityProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesErrorModule_ProvidePackagesErrorTrackingImplFactory implements InterfaceC86007c<PackagesErrorTracking> {
    private final InterfaceC83974a<ExtensionProvider> extensionProvider;
    private final PackagesErrorModule module;
    private final InterfaceC83974a<PackagesPageIdentityProvider> packagesPageIdentityProvider;
    private final InterfaceC83974a<ParentViewProvider> parentViewProvider;
    private final InterfaceC83974a<UISPrimeTracking> uisPrimeTrackingProvider;

    public PackagesErrorModule_ProvidePackagesErrorTrackingImplFactory(PackagesErrorModule packagesErrorModule, InterfaceC83974a<UISPrimeTracking> interfaceC83974a, InterfaceC83974a<ExtensionProvider> interfaceC83974a2, InterfaceC83974a<PackagesPageIdentityProvider> interfaceC83974a3, InterfaceC83974a<ParentViewProvider> interfaceC83974a4) {
        this.module = packagesErrorModule;
        this.uisPrimeTrackingProvider = interfaceC83974a;
        this.extensionProvider = interfaceC83974a2;
        this.packagesPageIdentityProvider = interfaceC83974a3;
        this.parentViewProvider = interfaceC83974a4;
    }

    public static PackagesErrorModule_ProvidePackagesErrorTrackingImplFactory create(PackagesErrorModule packagesErrorModule, InterfaceC83974a<UISPrimeTracking> interfaceC83974a, InterfaceC83974a<ExtensionProvider> interfaceC83974a2, InterfaceC83974a<PackagesPageIdentityProvider> interfaceC83974a3, InterfaceC83974a<ParentViewProvider> interfaceC83974a4) {
        return new PackagesErrorModule_ProvidePackagesErrorTrackingImplFactory(packagesErrorModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static PackagesErrorTracking providePackagesErrorTrackingImpl(PackagesErrorModule packagesErrorModule, UISPrimeTracking uISPrimeTracking, ExtensionProvider extensionProvider, PackagesPageIdentityProvider packagesPageIdentityProvider, ParentViewProvider parentViewProvider) {
        return (PackagesErrorTracking) C86010f.m270122e(packagesErrorModule.providePackagesErrorTrackingImpl(uISPrimeTracking, extensionProvider, packagesPageIdentityProvider, parentViewProvider));
    }

    @Override // xt3.InterfaceC83974a
    public PackagesErrorTracking get() {
        return providePackagesErrorTrackingImpl(this.module, this.uisPrimeTrackingProvider.get(), this.extensionProvider.get(), this.packagesPageIdentityProvider.get(), this.parentViewProvider.get());
    }
}
