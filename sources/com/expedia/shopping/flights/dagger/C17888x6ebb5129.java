package com.expedia.shopping.flights.dagger;

import com.expedia.flights.network.search.FlightSearchNetworkDataSource;
import la.C43325c;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_ProvideFlightSearchNetworkDataSource$project_travelocityReleaseFactory */
/* loaded from: classes6.dex */
public final class C17888x6ebb5129 implements InterfaceC86007c<FlightSearchNetworkDataSource> {
    private final InterfaceC83974a<C43325c> clientProvider;

    public C17888x6ebb5129(InterfaceC83974a<C43325c> interfaceC83974a) {
        this.clientProvider = interfaceC83974a;
    }

    public static C17888x6ebb5129 create(InterfaceC83974a<C43325c> interfaceC83974a) {
        return new C17888x6ebb5129(interfaceC83974a);
    }

    public static FlightSearchNetworkDataSource provideFlightSearchNetworkDataSource$project_travelocityRelease(C43325c c43325c) {
        return (FlightSearchNetworkDataSource) C86010f.m270122e(FlightModule.INSTANCE.provideFlightSearchNetworkDataSource$project_travelocityRelease(c43325c));
    }

    @Override // xt3.InterfaceC83974a
    public FlightSearchNetworkDataSource get() {
        return provideFlightSearchNetworkDataSource$project_travelocityRelease(this.clientProvider.get());
    }
}
