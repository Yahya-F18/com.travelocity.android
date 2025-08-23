package com.expedia.shopping.flights.dagger;

import com.expedia.legacy.results.flexSearch.tracking.FlightsFlexTracking;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_ProvideFlightTracking$project_travelocityReleaseFactory */
/* loaded from: classes6.dex */
public final class C17891x8c324acb implements InterfaceC86007c<FlightsFlexTracking> {

    /* compiled from: FlightModule_Companion_ProvideFlightTracking$project_travelocityReleaseFactory.java */
    /* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_ProvideFlightTracking$project_travelocityReleaseFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C17891x8c324acb INSTANCE = new C17891x8c324acb();

        private InstanceHolder() {
        }
    }

    public static C17891x8c324acb create() {
        return InstanceHolder.INSTANCE;
    }

    public static FlightsFlexTracking provideFlightTracking$project_travelocityRelease() {
        return (FlightsFlexTracking) C86010f.m270122e(FlightModule.INSTANCE.provideFlightTracking$project_travelocityRelease());
    }

    @Override // xt3.InterfaceC83974a
    public FlightsFlexTracking get() {
        return provideFlightTracking$project_travelocityRelease();
    }
}
