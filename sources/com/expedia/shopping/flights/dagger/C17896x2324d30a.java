package com.expedia.shopping.flights.dagger;

import com.expedia.flights.shared.tracking.FlightsPageLoadOmnitureTracking;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_ProvideFlightsPageLoadOmnitureTracking$project_travelocityReleaseFactory */
/* loaded from: classes6.dex */
public final class C17896x2324d30a implements InterfaceC86007c<FlightsPageLoadOmnitureTracking> {

    /* compiled from: FlightModule_Companion_ProvideFlightsPageLoadOmnitureTracking$project_travelocityReleaseFactory.java */
    /* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_ProvideFlightsPageLoadOmnitureTracking$project_travelocityReleaseFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C17896x2324d30a INSTANCE = new C17896x2324d30a();

        private InstanceHolder() {
        }
    }

    public static C17896x2324d30a create() {
        return InstanceHolder.INSTANCE;
    }

    /* renamed from: provideFlightsPageLoadOmnitureTracking$project_travelocityRelease */
    public static FlightsPageLoadOmnitureTracking m45292x78c07b36() {
        return (FlightsPageLoadOmnitureTracking) C86010f.m270122e(FlightModule.INSTANCE.m45284x78c07b36());
    }

    @Override // xt3.InterfaceC83974a
    public FlightsPageLoadOmnitureTracking get() {
        return m45292x78c07b36();
    }
}
