package com.expedia.packages.hotels.results;

import com.expedia.bookings.androidcommon.travelerselector.analytics.TravelerSelectorTracker;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.hotels.results.PackagesHotelFragmentModule_ProvideTravelerSelectorTrackerFactory */
/* loaded from: classes6.dex */
public final class C16527xb5762f9d implements InterfaceC86007c<TravelerSelectorTracker> {
    private final PackagesHotelFragmentModule module;

    public C16527xb5762f9d(PackagesHotelFragmentModule packagesHotelFragmentModule) {
        this.module = packagesHotelFragmentModule;
    }

    public static C16527xb5762f9d create(PackagesHotelFragmentModule packagesHotelFragmentModule) {
        return new C16527xb5762f9d(packagesHotelFragmentModule);
    }

    public static TravelerSelectorTracker provideTravelerSelectorTracker(PackagesHotelFragmentModule packagesHotelFragmentModule) {
        return (TravelerSelectorTracker) C86010f.m270122e(packagesHotelFragmentModule.provideTravelerSelectorTracker());
    }

    @Override // xt3.InterfaceC83974a
    public TravelerSelectorTracker get() {
        return provideTravelerSelectorTracker(this.module);
    }
}
