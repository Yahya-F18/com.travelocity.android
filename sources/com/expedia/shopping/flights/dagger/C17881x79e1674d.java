package com.expedia.shopping.flights.dagger;

import com.expedia.flights.search.FlightMultiDestSearchMapper;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_GetFlightMultiDestSearchMapper$project_travelocityReleaseFactory */
/* loaded from: classes6.dex */
public final class C17881x79e1674d implements InterfaceC86007c<FlightMultiDestSearchMapper> {

    /* compiled from: FlightModule_Companion_GetFlightMultiDestSearchMapper$project_travelocityReleaseFactory.java */
    /* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_GetFlightMultiDestSearchMapper$project_travelocityReleaseFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C17881x79e1674d INSTANCE = new C17881x79e1674d();

        private InstanceHolder() {
        }
    }

    public static C17881x79e1674d create() {
        return InstanceHolder.INSTANCE;
    }

    public static FlightMultiDestSearchMapper getFlightMultiDestSearchMapper$project_travelocityRelease() {
        return (FlightMultiDestSearchMapper) C86010f.m270122e(FlightModule.INSTANCE.getFlightMultiDestSearchMapper$project_travelocityRelease());
    }

    @Override // xt3.InterfaceC83974a
    public FlightMultiDestSearchMapper get() {
        return getFlightMultiDestSearchMapper$project_travelocityRelease();
    }
}
