package com.expedia.flights.network.ancillary;

import com.expedia.bookings.services.graphql.GraphqlClient;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsAncillaryDetailsNetworkDataSource_Factory implements InterfaceC86007c<FlightsAncillaryDetailsNetworkDataSource> {
    private final InterfaceC83974a<GraphqlClient> apolloClientProvider;

    public FlightsAncillaryDetailsNetworkDataSource_Factory(InterfaceC83974a<GraphqlClient> interfaceC83974a) {
        this.apolloClientProvider = interfaceC83974a;
    }

    public static FlightsAncillaryDetailsNetworkDataSource_Factory create(InterfaceC83974a<GraphqlClient> interfaceC83974a) {
        return new FlightsAncillaryDetailsNetworkDataSource_Factory(interfaceC83974a);
    }

    public static FlightsAncillaryDetailsNetworkDataSource newInstance(GraphqlClient graphqlClient) {
        return new FlightsAncillaryDetailsNetworkDataSource(graphqlClient);
    }

    @Override // xt3.InterfaceC83974a
    public FlightsAncillaryDetailsNetworkDataSource get() {
        return newInstance(this.apolloClientProvider.get());
    }
}
