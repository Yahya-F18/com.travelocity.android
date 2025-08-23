package com.expedia.bookings.dagger;

import com.expedia.bookings.services.graphql.GraphqlClient;
import com.expedia.bookings.services.graphql.GraphqlClientImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkModule_ProvideGraphqlClientFactory implements InterfaceC86007c<GraphqlClient> {
    private final InterfaceC83974a<GraphqlClientImpl> implProvider;

    public NetworkModule_ProvideGraphqlClientFactory(InterfaceC83974a<GraphqlClientImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static NetworkModule_ProvideGraphqlClientFactory create(InterfaceC83974a<GraphqlClientImpl> interfaceC83974a) {
        return new NetworkModule_ProvideGraphqlClientFactory(interfaceC83974a);
    }

    public static GraphqlClient provideGraphqlClient(GraphqlClientImpl graphqlClientImpl) {
        return (GraphqlClient) C86010f.m270122e(NetworkModule.INSTANCE.provideGraphqlClient(graphqlClientImpl));
    }

    @Override // xt3.InterfaceC83974a
    public GraphqlClient get() {
        return provideGraphqlClient(this.implProvider.get());
    }
}
