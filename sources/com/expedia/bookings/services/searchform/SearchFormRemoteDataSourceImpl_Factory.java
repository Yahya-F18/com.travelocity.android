package com.expedia.bookings.services.searchform;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphQLCoroutinesClient;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class SearchFormRemoteDataSourceImpl_Factory implements InterfaceC86007c<SearchFormRemoteDataSourceImpl> {
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<GraphQLCoroutinesClient> queryFetcherProvider;

    public SearchFormRemoteDataSourceImpl_Factory(InterfaceC83974a<GraphQLCoroutinesClient> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        this.queryFetcherProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
    }

    public static SearchFormRemoteDataSourceImpl_Factory create(InterfaceC83974a<GraphQLCoroutinesClient> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        return new SearchFormRemoteDataSourceImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SearchFormRemoteDataSourceImpl newInstance(GraphQLCoroutinesClient graphQLCoroutinesClient, BexApiContextInputProvider bexApiContextInputProvider) {
        return new SearchFormRemoteDataSourceImpl(graphQLCoroutinesClient, bexApiContextInputProvider);
    }

    @Override // xt3.InterfaceC83974a
    public SearchFormRemoteDataSourceImpl get() {
        return newInstance(this.queryFetcherProvider.get(), this.contextInputProvider.get());
    }
}
