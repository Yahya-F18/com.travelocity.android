package com.expedia.shopping.flights.dagger;

import com.expedia.shopping.flights.search.tracking.FlightsSearchClickStreamTracking;
import com.p063eg.clickstream.Tracker;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_GetFlightsSearchClickStreamTracking$project_travelocityReleaseFactory */
/* loaded from: classes6.dex */
public final class C17883xe89de6d implements InterfaceC86007c<FlightsSearchClickStreamTracking> {
    private final InterfaceC83974a<Tracker> clickStreamTrackerProvider;

    public C17883xe89de6d(InterfaceC83974a<Tracker> interfaceC83974a) {
        this.clickStreamTrackerProvider = interfaceC83974a;
    }

    public static C17883xe89de6d create(InterfaceC83974a<Tracker> interfaceC83974a) {
        return new C17883xe89de6d(interfaceC83974a);
    }

    public static FlightsSearchClickStreamTracking getFlightsSearchClickStreamTracking$project_travelocityRelease(Tracker tracker) {
        return (FlightsSearchClickStreamTracking) C86010f.m270122e(FlightModule.INSTANCE.getFlightsSearchClickStreamTracking$project_travelocityRelease(tracker));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsSearchClickStreamTracking get() {
        return getFlightsSearchClickStreamTracking$project_travelocityRelease(this.clickStreamTrackerProvider.get());
    }
}
