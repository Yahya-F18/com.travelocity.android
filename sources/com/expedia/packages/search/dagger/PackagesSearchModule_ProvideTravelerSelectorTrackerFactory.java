package com.expedia.packages.search.dagger;

import com.expedia.bookings.androidcommon.travelerselector.analytics.TravelerSelectorTracker;
import com.expedia.legacy.tracking.PackageTravelerSelectorTracker;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesSearchModule_ProvideTravelerSelectorTrackerFactory implements InterfaceC86007c<TravelerSelectorTracker> {
    private final InterfaceC83974a<PackageTravelerSelectorTracker> implProvider;
    private final PackagesSearchModule module;

    public PackagesSearchModule_ProvideTravelerSelectorTrackerFactory(PackagesSearchModule packagesSearchModule, InterfaceC83974a<PackageTravelerSelectorTracker> interfaceC83974a) {
        this.module = packagesSearchModule;
        this.implProvider = interfaceC83974a;
    }

    public static PackagesSearchModule_ProvideTravelerSelectorTrackerFactory create(PackagesSearchModule packagesSearchModule, InterfaceC83974a<PackageTravelerSelectorTracker> interfaceC83974a) {
        return new PackagesSearchModule_ProvideTravelerSelectorTrackerFactory(packagesSearchModule, interfaceC83974a);
    }

    public static TravelerSelectorTracker provideTravelerSelectorTracker(PackagesSearchModule packagesSearchModule, PackageTravelerSelectorTracker packageTravelerSelectorTracker) {
        return (TravelerSelectorTracker) C86010f.m270122e(packagesSearchModule.provideTravelerSelectorTracker(packageTravelerSelectorTracker));
    }

    @Override // xt3.InterfaceC83974a
    public TravelerSelectorTracker get() {
        return provideTravelerSelectorTracker(this.module, this.implProvider.get());
    }
}
