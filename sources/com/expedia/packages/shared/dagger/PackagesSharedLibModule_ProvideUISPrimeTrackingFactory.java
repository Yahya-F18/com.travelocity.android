package com.expedia.packages.shared.dagger;

import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesSharedLibModule_ProvideUISPrimeTrackingFactory implements InterfaceC86007c<UISPrimeTracking> {
    private final InterfaceC83974a<UISPrimeTrackingImpl> implProvider;
    private final PackagesSharedLibModule module;

    public PackagesSharedLibModule_ProvideUISPrimeTrackingFactory(PackagesSharedLibModule packagesSharedLibModule, InterfaceC83974a<UISPrimeTrackingImpl> interfaceC83974a) {
        this.module = packagesSharedLibModule;
        this.implProvider = interfaceC83974a;
    }

    public static PackagesSharedLibModule_ProvideUISPrimeTrackingFactory create(PackagesSharedLibModule packagesSharedLibModule, InterfaceC83974a<UISPrimeTrackingImpl> interfaceC83974a) {
        return new PackagesSharedLibModule_ProvideUISPrimeTrackingFactory(packagesSharedLibModule, interfaceC83974a);
    }

    public static UISPrimeTracking provideUISPrimeTracking(PackagesSharedLibModule packagesSharedLibModule, UISPrimeTrackingImpl uISPrimeTrackingImpl) {
        return (UISPrimeTracking) C86010f.m270122e(packagesSharedLibModule.provideUISPrimeTracking(uISPrimeTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public UISPrimeTracking get() {
        return provideUISPrimeTracking(this.module, this.implProvider.get());
    }
}
