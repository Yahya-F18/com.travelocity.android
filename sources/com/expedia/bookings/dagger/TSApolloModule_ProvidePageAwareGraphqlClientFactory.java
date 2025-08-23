package com.expedia.bookings.dagger;

import com.expedia.bookings.services.graphql.GraphqlClient;
import com.expedia.bookings.services.graphql.PageAwareGraphqlClient;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TSApolloModule_ProvidePageAwareGraphqlClientFactory implements InterfaceC86007c<GraphqlClient> {
    private final InterfaceC83974a<PageAwareGraphqlClient> clientProvider;
    private final TSApolloModule module;

    public TSApolloModule_ProvidePageAwareGraphqlClientFactory(TSApolloModule tSApolloModule, InterfaceC83974a<PageAwareGraphqlClient> interfaceC83974a) {
        this.module = tSApolloModule;
        this.clientProvider = interfaceC83974a;
    }

    public static TSApolloModule_ProvidePageAwareGraphqlClientFactory create(TSApolloModule tSApolloModule, InterfaceC83974a<PageAwareGraphqlClient> interfaceC83974a) {
        return new TSApolloModule_ProvidePageAwareGraphqlClientFactory(tSApolloModule, interfaceC83974a);
    }

    public static GraphqlClient providePageAwareGraphqlClient(TSApolloModule tSApolloModule, PageAwareGraphqlClient pageAwareGraphqlClient) {
        return (GraphqlClient) C86010f.m270122e(tSApolloModule.providePageAwareGraphqlClient(pageAwareGraphqlClient));
    }

    @Override // xt3.InterfaceC83974a
    public GraphqlClient get() {
        return providePageAwareGraphqlClient(this.module, this.clientProvider.get());
    }
}
