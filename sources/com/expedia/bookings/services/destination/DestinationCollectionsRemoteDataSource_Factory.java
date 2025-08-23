package com.expedia.bookings.services.destination;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphQLCoroutinesClient;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class DestinationCollectionsRemoteDataSource_Factory implements InterfaceC86007c<DestinationCollectionsRemoteDataSource> {
    private final InterfaceC83974a<GraphQLCoroutinesClient> clientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;

    public DestinationCollectionsRemoteDataSource_Factory(InterfaceC83974a<GraphQLCoroutinesClient> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        this.clientProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
    }

    public static DestinationCollectionsRemoteDataSource_Factory create(InterfaceC83974a<GraphQLCoroutinesClient> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        return new DestinationCollectionsRemoteDataSource_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static DestinationCollectionsRemoteDataSource newInstance(GraphQLCoroutinesClient graphQLCoroutinesClient, BexApiContextInputProvider bexApiContextInputProvider) {
        return new DestinationCollectionsRemoteDataSource(graphQLCoroutinesClient, bexApiContextInputProvider);
    }

    @Override // xt3.InterfaceC83974a
    public DestinationCollectionsRemoteDataSource get() {
        return newInstance(this.clientProvider.get(), this.contextInputProvider.get());
    }
}
