package com.expedia.flights.flightsInfoSite.data;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphqlClient;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsMetaDeeplinkResolveRepositoryImpl_Factory implements InterfaceC86007c<FlightsMetaDeeplinkResolveRepositoryImpl> {
    private final InterfaceC83974a<BexApiContextInputProvider> contextProvider;
    private final InterfaceC83974a<GraphqlClient> graphqlClientProvider;

    public FlightsMetaDeeplinkResolveRepositoryImpl_Factory(InterfaceC83974a<GraphqlClient> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        this.graphqlClientProvider = interfaceC83974a;
        this.contextProvider = interfaceC83974a2;
    }

    public static FlightsMetaDeeplinkResolveRepositoryImpl_Factory create(InterfaceC83974a<GraphqlClient> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        return new FlightsMetaDeeplinkResolveRepositoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static FlightsMetaDeeplinkResolveRepositoryImpl newInstance(GraphqlClient graphqlClient, BexApiContextInputProvider bexApiContextInputProvider) {
        return new FlightsMetaDeeplinkResolveRepositoryImpl(graphqlClient, bexApiContextInputProvider);
    }

    @Override // xt3.InterfaceC83974a
    public FlightsMetaDeeplinkResolveRepositoryImpl get() {
        return newInstance(this.graphqlClientProvider.get(), this.contextProvider.get());
    }
}
