package com.expedia.shopping.flights.dagger;

import com.expedia.shopping.flights.search.tracking.FlightSearchTrackingDataBuilder;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_ProvideFlightTrackingBuilder$project_travelocityReleaseFactory */
/* loaded from: classes6.dex */
public final class C17892xf5559462 implements InterfaceC86007c<FlightSearchTrackingDataBuilder> {

    /* compiled from: FlightModule_Companion_ProvideFlightTrackingBuilder$project_travelocityReleaseFactory.java */
    /* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_ProvideFlightTrackingBuilder$project_travelocityReleaseFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C17892xf5559462 INSTANCE = new C17892xf5559462();

        private InstanceHolder() {
        }
    }

    public static C17892xf5559462 create() {
        return InstanceHolder.INSTANCE;
    }

    public static FlightSearchTrackingDataBuilder provideFlightTrackingBuilder$project_travelocityRelease() {
        return (FlightSearchTrackingDataBuilder) C86010f.m270122e(FlightModule.INSTANCE.provideFlightTrackingBuilder$project_travelocityRelease());
    }

    @Override // xt3.InterfaceC83974a
    public FlightSearchTrackingDataBuilder get() {
        return provideFlightTrackingBuilder$project_travelocityRelease();
    }
}
