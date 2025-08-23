package com.expedia.flights.network.codeShare.dataSource;

import com.expedia.bookings.services.graphql.GraphqlClient;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CodeShareNetworkDataSourceImpl_Factory implements InterfaceC86007c<CodeShareNetworkDataSourceImpl> {
    private final InterfaceC83974a<GraphqlClient> apolloClientProvider;

    public CodeShareNetworkDataSourceImpl_Factory(InterfaceC83974a<GraphqlClient> interfaceC83974a) {
        this.apolloClientProvider = interfaceC83974a;
    }

    public static CodeShareNetworkDataSourceImpl_Factory create(InterfaceC83974a<GraphqlClient> interfaceC83974a) {
        return new CodeShareNetworkDataSourceImpl_Factory(interfaceC83974a);
    }

    public static CodeShareNetworkDataSourceImpl newInstance(GraphqlClient graphqlClient) {
        return new CodeShareNetworkDataSourceImpl(graphqlClient);
    }

    @Override // xt3.InterfaceC83974a
    public CodeShareNetworkDataSourceImpl get() {
        return newInstance(this.apolloClientProvider.get());
    }
}
