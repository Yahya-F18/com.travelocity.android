package com.expedia.flights.results.oneKeyLoyalty.repository;

import la.C43325c;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsOneKeyLoyaltyNetworkDataSource_Factory implements InterfaceC86007c<FlightsOneKeyLoyaltyNetworkDataSource> {
    private final InterfaceC83974a<C43325c> apolloClientProvider;

    public FlightsOneKeyLoyaltyNetworkDataSource_Factory(InterfaceC83974a<C43325c> interfaceC83974a) {
        this.apolloClientProvider = interfaceC83974a;
    }

    public static FlightsOneKeyLoyaltyNetworkDataSource_Factory create(InterfaceC83974a<C43325c> interfaceC83974a) {
        return new FlightsOneKeyLoyaltyNetworkDataSource_Factory(interfaceC83974a);
    }

    public static FlightsOneKeyLoyaltyNetworkDataSource newInstance(C43325c c43325c) {
        return new FlightsOneKeyLoyaltyNetworkDataSource(c43325c);
    }

    @Override // xt3.InterfaceC83974a
    public FlightsOneKeyLoyaltyNetworkDataSource get() {
        return newInstance(this.apolloClientProvider.get());
    }
}
