package com.expedia.cars.detail;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphqlClient;
import com.expedia.cars.common.ReqResponseLoggingManager;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CarsPrepareCheckoutMutationNetworkSource_Factory implements InterfaceC86007c<CarsPrepareCheckoutMutationNetworkSource> {
    private final InterfaceC83974a<GraphqlClient> clientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<ReqResponseLoggingManager> requestResponseLoggingManagerProvider;

    public CarsPrepareCheckoutMutationNetworkSource_Factory(InterfaceC83974a<GraphqlClient> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<ReqResponseLoggingManager> interfaceC83974a3) {
        this.clientProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
        this.requestResponseLoggingManagerProvider = interfaceC83974a3;
    }

    public static CarsPrepareCheckoutMutationNetworkSource_Factory create(InterfaceC83974a<GraphqlClient> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<ReqResponseLoggingManager> interfaceC83974a3) {
        return new CarsPrepareCheckoutMutationNetworkSource_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static CarsPrepareCheckoutMutationNetworkSource newInstance(GraphqlClient graphqlClient, BexApiContextInputProvider bexApiContextInputProvider, ReqResponseLoggingManager reqResponseLoggingManager) {
        return new CarsPrepareCheckoutMutationNetworkSource(graphqlClient, bexApiContextInputProvider, reqResponseLoggingManager);
    }

    @Override // xt3.InterfaceC83974a
    public CarsPrepareCheckoutMutationNetworkSource get() {
        return newInstance(this.clientProvider.get(), this.contextInputProvider.get(), this.requestResponseLoggingManagerProvider.get());
    }
}
