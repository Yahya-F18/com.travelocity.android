package com.expedia.flights.sortAndFilter.data;

import la.C43325c;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ApolloFlightsUniversalSortAndFilterRepository_Factory implements InterfaceC86007c<ApolloFlightsUniversalSortAndFilterRepository> {
    private final InterfaceC83974a<C43325c> apolloClientProvider;

    public ApolloFlightsUniversalSortAndFilterRepository_Factory(InterfaceC83974a<C43325c> interfaceC83974a) {
        this.apolloClientProvider = interfaceC83974a;
    }

    public static ApolloFlightsUniversalSortAndFilterRepository_Factory create(InterfaceC83974a<C43325c> interfaceC83974a) {
        return new ApolloFlightsUniversalSortAndFilterRepository_Factory(interfaceC83974a);
    }

    public static ApolloFlightsUniversalSortAndFilterRepository newInstance(C43325c c43325c) {
        return new ApolloFlightsUniversalSortAndFilterRepository(c43325c);
    }

    @Override // xt3.InterfaceC83974a
    public ApolloFlightsUniversalSortAndFilterRepository get() {
        return newInstance(this.apolloClientProvider.get());
    }
}
