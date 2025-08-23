package com.expedia.flights.network.search;

import com.expedia.bookings.services.graphql.GraphqlClient;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsBRLNetworkDataSource_Factory implements InterfaceC86007c<FlightsBRLNetworkDataSource> {
    private final InterfaceC83974a<GraphqlClient> apolloClientProvider;

    public FlightsBRLNetworkDataSource_Factory(InterfaceC83974a<GraphqlClient> interfaceC83974a) {
        this.apolloClientProvider = interfaceC83974a;
    }

    public static FlightsBRLNetworkDataSource_Factory create(InterfaceC83974a<GraphqlClient> interfaceC83974a) {
        return new FlightsBRLNetworkDataSource_Factory(interfaceC83974a);
    }

    public static FlightsBRLNetworkDataSource newInstance(GraphqlClient graphqlClient) {
        return new FlightsBRLNetworkDataSource(graphqlClient);
    }

    @Override // xt3.InterfaceC83974a
    public FlightsBRLNetworkDataSource get() {
        return newInstance(this.apolloClientProvider.get());
    }
}
