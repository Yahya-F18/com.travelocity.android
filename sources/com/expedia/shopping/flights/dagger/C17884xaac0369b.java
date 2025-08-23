package com.expedia.shopping.flights.dagger;

import com.expedia.shopping.flights.search.tracking.FlightsSearchTracking;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_GetFlightsSearchTracking$project_travelocityReleaseFactory */
/* loaded from: classes6.dex */
public final class C17884xaac0369b implements InterfaceC86007c<FlightsSearchTracking> {

    /* compiled from: FlightModule_Companion_GetFlightsSearchTracking$project_travelocityReleaseFactory.java */
    /* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_GetFlightsSearchTracking$project_travelocityReleaseFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C17884xaac0369b INSTANCE = new C17884xaac0369b();

        private InstanceHolder() {
        }
    }

    public static C17884xaac0369b create() {
        return InstanceHolder.INSTANCE;
    }

    public static FlightsSearchTracking getFlightsSearchTracking$project_travelocityRelease() {
        return (FlightsSearchTracking) C86010f.m270122e(FlightModule.INSTANCE.getFlightsSearchTracking$project_travelocityRelease());
    }

    @Override // xt3.InterfaceC83974a
    public FlightsSearchTracking get() {
        return getFlightsSearchTracking$project_travelocityRelease();
    }
}
