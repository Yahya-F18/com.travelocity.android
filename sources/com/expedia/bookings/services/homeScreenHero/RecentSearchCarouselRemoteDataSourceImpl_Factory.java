package com.expedia.bookings.services.homeScreenHero;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphQLCoroutinesClient;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class RecentSearchCarouselRemoteDataSourceImpl_Factory implements InterfaceC86007c<RecentSearchCarouselRemoteDataSourceImpl> {
    private final InterfaceC83974a<GraphQLCoroutinesClient> clientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;

    public RecentSearchCarouselRemoteDataSourceImpl_Factory(InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a, InterfaceC83974a<GraphQLCoroutinesClient> interfaceC83974a2) {
        this.contextInputProvider = interfaceC83974a;
        this.clientProvider = interfaceC83974a2;
    }

    public static RecentSearchCarouselRemoteDataSourceImpl_Factory create(InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a, InterfaceC83974a<GraphQLCoroutinesClient> interfaceC83974a2) {
        return new RecentSearchCarouselRemoteDataSourceImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static RecentSearchCarouselRemoteDataSourceImpl newInstance(BexApiContextInputProvider bexApiContextInputProvider, GraphQLCoroutinesClient graphQLCoroutinesClient) {
        return new RecentSearchCarouselRemoteDataSourceImpl(bexApiContextInputProvider, graphQLCoroutinesClient);
    }

    @Override // xt3.InterfaceC83974a
    public RecentSearchCarouselRemoteDataSourceImpl get() {
        return newInstance(this.contextInputProvider.get(), this.clientProvider.get());
    }
}
