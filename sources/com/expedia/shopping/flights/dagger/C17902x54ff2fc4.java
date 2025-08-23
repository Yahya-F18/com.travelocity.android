package com.expedia.shopping.flights.dagger;

import com.expedia.shopping.flights.tracking.FlightsTracking;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_ProvideFlightsV2Tracking$project_travelocityReleaseFactory */
/* loaded from: classes6.dex */
public final class C17902x54ff2fc4 implements InterfaceC86007c<FlightsTracking> {

    /* compiled from: FlightModule_Companion_ProvideFlightsV2Tracking$project_travelocityReleaseFactory.java */
    /* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_ProvideFlightsV2Tracking$project_travelocityReleaseFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C17902x54ff2fc4 INSTANCE = new C17902x54ff2fc4();

        private InstanceHolder() {
        }
    }

    public static C17902x54ff2fc4 create() {
        return InstanceHolder.INSTANCE;
    }

    public static FlightsTracking provideFlightsV2Tracking$project_travelocityRelease() {
        return (FlightsTracking) C86010f.m270122e(FlightModule.INSTANCE.provideFlightsV2Tracking$project_travelocityRelease());
    }

    @Override // xt3.InterfaceC83974a
    public FlightsTracking get() {
        return provideFlightsV2Tracking$project_travelocityRelease();
    }
}
