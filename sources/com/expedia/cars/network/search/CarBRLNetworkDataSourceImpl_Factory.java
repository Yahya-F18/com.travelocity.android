package com.expedia.cars.network.search;

import com.expedia.bookings.services.graphql.GraphqlClient;
import com.expedia.cars.common.ReqResponseLoggingManager;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CarBRLNetworkDataSourceImpl_Factory implements InterfaceC86007c<CarBRLNetworkDataSourceImpl> {
    private final InterfaceC83974a<GraphqlClient> apolloClientProvider;
    private final InterfaceC83974a<ReqResponseLoggingManager> reqResponseLoggingManagerProvider;

    public CarBRLNetworkDataSourceImpl_Factory(InterfaceC83974a<GraphqlClient> interfaceC83974a, InterfaceC83974a<ReqResponseLoggingManager> interfaceC83974a2) {
        this.apolloClientProvider = interfaceC83974a;
        this.reqResponseLoggingManagerProvider = interfaceC83974a2;
    }

    public static CarBRLNetworkDataSourceImpl_Factory create(InterfaceC83974a<GraphqlClient> interfaceC83974a, InterfaceC83974a<ReqResponseLoggingManager> interfaceC83974a2) {
        return new CarBRLNetworkDataSourceImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static CarBRLNetworkDataSourceImpl newInstance(GraphqlClient graphqlClient, ReqResponseLoggingManager reqResponseLoggingManager) {
        return new CarBRLNetworkDataSourceImpl(graphqlClient, reqResponseLoggingManager);
    }

    @Override // xt3.InterfaceC83974a
    public CarBRLNetworkDataSourceImpl get() {
        return newInstance(this.apolloClientProvider.get(), this.reqResponseLoggingManagerProvider.get());
    }
}
