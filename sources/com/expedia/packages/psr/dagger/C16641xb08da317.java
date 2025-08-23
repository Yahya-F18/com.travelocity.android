package com.expedia.packages.psr.dagger;

import com.expedia.bookings.androidcommon.travelerselector.analytics.TravelerSelectorTracker;
import com.expedia.flights.tracking.FlightTravelerSelectorTracker;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.psr.dagger.PackagesSearchResultsFragmentModule_ProvideTravelerSelectorTrackerFactory */
/* loaded from: classes6.dex */
public final class C16641xb08da317 implements InterfaceC86007c<TravelerSelectorTracker> {
    private final InterfaceC83974a<FlightTravelerSelectorTracker> implProvider;
    private final PackagesSearchResultsFragmentModule module;

    public C16641xb08da317(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<FlightTravelerSelectorTracker> interfaceC83974a) {
        this.module = packagesSearchResultsFragmentModule;
        this.implProvider = interfaceC83974a;
    }

    public static C16641xb08da317 create(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<FlightTravelerSelectorTracker> interfaceC83974a) {
        return new C16641xb08da317(packagesSearchResultsFragmentModule, interfaceC83974a);
    }

    public static TravelerSelectorTracker provideTravelerSelectorTracker(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, FlightTravelerSelectorTracker flightTravelerSelectorTracker) {
        return (TravelerSelectorTracker) C86010f.m270122e(packagesSearchResultsFragmentModule.provideTravelerSelectorTracker(flightTravelerSelectorTracker));
    }

    @Override // xt3.InterfaceC83974a
    public TravelerSelectorTracker get() {
        return provideTravelerSelectorTracker(this.module, this.implProvider.get());
    }
}
