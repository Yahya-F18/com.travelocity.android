package com.expedia.bookings.services.appUpgrade;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphQLCoroutinesClient;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class AppUpgradeRemoteDataSourceImpl_Factory implements InterfaceC86007c<AppUpgradeRemoteDataSourceImpl> {
    private final InterfaceC83974a<GraphQLCoroutinesClient> clientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextProvider;

    public AppUpgradeRemoteDataSourceImpl_Factory(InterfaceC83974a<GraphQLCoroutinesClient> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        this.clientProvider = interfaceC83974a;
        this.contextProvider = interfaceC83974a2;
    }

    public static AppUpgradeRemoteDataSourceImpl_Factory create(InterfaceC83974a<GraphQLCoroutinesClient> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        return new AppUpgradeRemoteDataSourceImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static AppUpgradeRemoteDataSourceImpl newInstance(GraphQLCoroutinesClient graphQLCoroutinesClient, BexApiContextInputProvider bexApiContextInputProvider) {
        return new AppUpgradeRemoteDataSourceImpl(graphQLCoroutinesClient, bexApiContextInputProvider);
    }

    @Override // xt3.InterfaceC83974a
    public AppUpgradeRemoteDataSourceImpl get() {
        return newInstance(this.clientProvider.get(), this.contextProvider.get());
    }
}
