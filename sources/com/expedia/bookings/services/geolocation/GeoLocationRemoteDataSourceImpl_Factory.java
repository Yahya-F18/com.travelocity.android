package com.expedia.bookings.services.geolocation;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphQLCoroutinesClient;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class GeoLocationRemoteDataSourceImpl_Factory implements InterfaceC86007c<GeoLocationRemoteDataSourceImpl> {
    private final InterfaceC83974a<GraphQLCoroutinesClient> clientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;

    public GeoLocationRemoteDataSourceImpl_Factory(InterfaceC83974a<GraphQLCoroutinesClient> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        this.clientProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
    }

    public static GeoLocationRemoteDataSourceImpl_Factory create(InterfaceC83974a<GraphQLCoroutinesClient> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        return new GeoLocationRemoteDataSourceImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static GeoLocationRemoteDataSourceImpl newInstance(GraphQLCoroutinesClient graphQLCoroutinesClient, BexApiContextInputProvider bexApiContextInputProvider) {
        return new GeoLocationRemoteDataSourceImpl(graphQLCoroutinesClient, bexApiContextInputProvider);
    }

    @Override // xt3.InterfaceC83974a
    public GeoLocationRemoteDataSourceImpl get() {
        return newInstance(this.clientProvider.get(), this.contextInputProvider.get());
    }
}
