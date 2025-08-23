package com.expedia.flights.flightsInfoSite.data;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphQLCoroutinesClient;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsInfoSiteRepositoryImpl_Factory implements InterfaceC86007c<FlightsInfoSiteRepositoryImpl> {
    private final InterfaceC83974a<BexApiContextInputProvider> contextProvider;
    private final InterfaceC83974a<GraphQLCoroutinesClient> graphqlClientProvider;

    public FlightsInfoSiteRepositoryImpl_Factory(InterfaceC83974a<GraphQLCoroutinesClient> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        this.graphqlClientProvider = interfaceC83974a;
        this.contextProvider = interfaceC83974a2;
    }

    public static FlightsInfoSiteRepositoryImpl_Factory create(InterfaceC83974a<GraphQLCoroutinesClient> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        return new FlightsInfoSiteRepositoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static FlightsInfoSiteRepositoryImpl newInstance(GraphQLCoroutinesClient graphQLCoroutinesClient, BexApiContextInputProvider bexApiContextInputProvider) {
        return new FlightsInfoSiteRepositoryImpl(graphQLCoroutinesClient, bexApiContextInputProvider);
    }

    @Override // xt3.InterfaceC83974a
    public FlightsInfoSiteRepositoryImpl get() {
        return newInstance(this.graphqlClientProvider.get(), this.contextProvider.get());
    }
}
