package com.expedia.cars.network.dropoffselection;

import com.expedia.bookings.services.graphql.GraphqlClient;
import com.expedia.cars.common.ReqResponseLoggingManager;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CarDropOffSearchNetworkSourceImpl_Factory implements InterfaceC86007c<CarDropOffSearchNetworkSourceImpl> {
    private final InterfaceC83974a<GraphqlClient> apolloClientProvider;
    private final InterfaceC83974a<ReqResponseLoggingManager> requestResponseLoggingManagerProvider;

    public CarDropOffSearchNetworkSourceImpl_Factory(InterfaceC83974a<GraphqlClient> interfaceC83974a, InterfaceC83974a<ReqResponseLoggingManager> interfaceC83974a2) {
        this.apolloClientProvider = interfaceC83974a;
        this.requestResponseLoggingManagerProvider = interfaceC83974a2;
    }

    public static CarDropOffSearchNetworkSourceImpl_Factory create(InterfaceC83974a<GraphqlClient> interfaceC83974a, InterfaceC83974a<ReqResponseLoggingManager> interfaceC83974a2) {
        return new CarDropOffSearchNetworkSourceImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static CarDropOffSearchNetworkSourceImpl newInstance(GraphqlClient graphqlClient, ReqResponseLoggingManager reqResponseLoggingManager) {
        return new CarDropOffSearchNetworkSourceImpl(graphqlClient, reqResponseLoggingManager);
    }

    @Override // xt3.InterfaceC83974a
    public CarDropOffSearchNetworkSourceImpl get() {
        return newInstance(this.apolloClientProvider.get(), this.requestResponseLoggingManagerProvider.get());
    }
}
