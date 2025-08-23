package com.expedia.bookings.dagger;

import com.expedia.bookings.services.graphql.GraphQLCoroutinesClient;
import com.expedia.bookings.services.graphql.GraphQLCoroutinesClientImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkModule_ProvideGraphQLCoroutinesClientFactory implements InterfaceC86007c<GraphQLCoroutinesClient> {
    private final InterfaceC83974a<GraphQLCoroutinesClientImpl> implProvider;

    public NetworkModule_ProvideGraphQLCoroutinesClientFactory(InterfaceC83974a<GraphQLCoroutinesClientImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static NetworkModule_ProvideGraphQLCoroutinesClientFactory create(InterfaceC83974a<GraphQLCoroutinesClientImpl> interfaceC83974a) {
        return new NetworkModule_ProvideGraphQLCoroutinesClientFactory(interfaceC83974a);
    }

    public static GraphQLCoroutinesClient provideGraphQLCoroutinesClient(GraphQLCoroutinesClientImpl graphQLCoroutinesClientImpl) {
        return (GraphQLCoroutinesClient) C86010f.m270122e(NetworkModule.INSTANCE.provideGraphQLCoroutinesClient(graphQLCoroutinesClientImpl));
    }

    @Override // xt3.InterfaceC83974a
    public GraphQLCoroutinesClient get() {
        return provideGraphQLCoroutinesClient(this.implProvider.get());
    }
}
