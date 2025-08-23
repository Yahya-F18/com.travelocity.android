package com.expedia.bookings.services.trips;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphQLCoroutinesClient;
import com.expedia.bookings.services.graphql.GraphqlClient;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TripsRemoteDataSourceImpl_Factory implements InterfaceC86007c<TripsRemoteDataSourceImpl> {
    private final InterfaceC83974a<GraphqlClient> apolloClientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<GraphQLCoroutinesClient> coroutineApolloClientProvider;

    public TripsRemoteDataSourceImpl_Factory(InterfaceC83974a<GraphqlClient> interfaceC83974a, InterfaceC83974a<GraphQLCoroutinesClient> interfaceC83974a2, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a3) {
        this.apolloClientProvider = interfaceC83974a;
        this.coroutineApolloClientProvider = interfaceC83974a2;
        this.contextInputProvider = interfaceC83974a3;
    }

    public static TripsRemoteDataSourceImpl_Factory create(InterfaceC83974a<GraphqlClient> interfaceC83974a, InterfaceC83974a<GraphQLCoroutinesClient> interfaceC83974a2, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a3) {
        return new TripsRemoteDataSourceImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TripsRemoteDataSourceImpl newInstance(GraphqlClient graphqlClient, GraphQLCoroutinesClient graphQLCoroutinesClient, BexApiContextInputProvider bexApiContextInputProvider) {
        return new TripsRemoteDataSourceImpl(graphqlClient, graphQLCoroutinesClient, bexApiContextInputProvider);
    }

    @Override // xt3.InterfaceC83974a
    public TripsRemoteDataSourceImpl get() {
        return newInstance(this.apolloClientProvider.get(), this.coroutineApolloClientProvider.get(), this.contextInputProvider.get());
    }
}
