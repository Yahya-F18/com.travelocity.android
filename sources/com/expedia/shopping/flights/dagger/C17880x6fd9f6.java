package com.expedia.shopping.flights.dagger;

import com.expedia.bookings.features.Features;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_GetFeatures$project_travelocityReleaseFactory */
/* loaded from: classes6.dex */
public final class C17880x6fd9f6 implements InterfaceC86007c<Features> {

    /* compiled from: FlightModule_Companion_GetFeatures$project_travelocityReleaseFactory.java */
    /* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_GetFeatures$project_travelocityReleaseFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C17880x6fd9f6 INSTANCE = new C17880x6fd9f6();

        private InstanceHolder() {
        }
    }

    public static C17880x6fd9f6 create() {
        return InstanceHolder.INSTANCE;
    }

    public static Features getFeatures$project_travelocityRelease() {
        return (Features) C86010f.m270122e(FlightModule.INSTANCE.getFeatures$project_travelocityRelease());
    }

    @Override // xt3.InterfaceC83974a
    public Features get() {
        return getFeatures$project_travelocityRelease();
    }
}
