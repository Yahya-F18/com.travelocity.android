package com.expedia.shopping.flights.dagger;

import com.expedia.flights.results.trackPricesWidget.tracking.FlightsPriceAlertTracking;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_ProvideFlightsPriceAlertTracking$project_travelocityReleaseFactory */
/* loaded from: classes6.dex */
public final class C17897x8f8d4a1b implements InterfaceC86007c<FlightsPriceAlertTracking> {

    /* compiled from: FlightModule_Companion_ProvideFlightsPriceAlertTracking$project_travelocityReleaseFactory.java */
    /* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_ProvideFlightsPriceAlertTracking$project_travelocityReleaseFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C17897x8f8d4a1b INSTANCE = new C17897x8f8d4a1b();

        private InstanceHolder() {
        }
    }

    public static C17897x8f8d4a1b create() {
        return InstanceHolder.INSTANCE;
    }

    public static FlightsPriceAlertTracking provideFlightsPriceAlertTracking$project_travelocityRelease() {
        return (FlightsPriceAlertTracking) C86010f.m270122e(FlightModule.INSTANCE.provideFlightsPriceAlertTracking$project_travelocityRelease());
    }

    @Override // xt3.InterfaceC83974a
    public FlightsPriceAlertTracking get() {
        return provideFlightsPriceAlertTracking$project_travelocityRelease();
    }
}
