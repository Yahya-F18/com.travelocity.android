package com.expedia.flights.shared.dagger;

import com.expedia.flights.results.oneKeyLoyalty.repository.FlightsOneKeyLoyaltyNetworkDataSource;
import la.C43325c;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.shared.dagger.FlightsLibSharedModule_ProvideFlightsOneKeyLoyaltyNetworkDataSourceFactory */
/* loaded from: classes5.dex */
public final class C15160x3dbe85f6 implements InterfaceC86007c<FlightsOneKeyLoyaltyNetworkDataSource> {
    private final InterfaceC83974a<C43325c> clientProvider;
    private final FlightsLibSharedModule module;

    public C15160x3dbe85f6(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<C43325c> interfaceC83974a) {
        this.module = flightsLibSharedModule;
        this.clientProvider = interfaceC83974a;
    }

    public static C15160x3dbe85f6 create(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<C43325c> interfaceC83974a) {
        return new C15160x3dbe85f6(flightsLibSharedModule, interfaceC83974a);
    }

    public static FlightsOneKeyLoyaltyNetworkDataSource provideFlightsOneKeyLoyaltyNetworkDataSource(FlightsLibSharedModule flightsLibSharedModule, C43325c c43325c) {
        return (FlightsOneKeyLoyaltyNetworkDataSource) C86010f.m270122e(flightsLibSharedModule.provideFlightsOneKeyLoyaltyNetworkDataSource(c43325c));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsOneKeyLoyaltyNetworkDataSource get() {
        return provideFlightsOneKeyLoyaltyNetworkDataSource(this.module, this.clientProvider.get());
    }
}
