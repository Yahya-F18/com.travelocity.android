package com.expedia.bookings.services.abandonedCheckout;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphQLCoroutinesClient;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class AbandonedCheckoutDataSourceImpl_Factory implements InterfaceC86007c<AbandonedCheckoutDataSourceImpl> {
    private final InterfaceC83974a<GraphQLCoroutinesClient> clientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;

    public AbandonedCheckoutDataSourceImpl_Factory(InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a, InterfaceC83974a<GraphQLCoroutinesClient> interfaceC83974a2) {
        this.contextInputProvider = interfaceC83974a;
        this.clientProvider = interfaceC83974a2;
    }

    public static AbandonedCheckoutDataSourceImpl_Factory create(InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a, InterfaceC83974a<GraphQLCoroutinesClient> interfaceC83974a2) {
        return new AbandonedCheckoutDataSourceImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static AbandonedCheckoutDataSourceImpl newInstance(BexApiContextInputProvider bexApiContextInputProvider, GraphQLCoroutinesClient graphQLCoroutinesClient) {
        return new AbandonedCheckoutDataSourceImpl(bexApiContextInputProvider, graphQLCoroutinesClient);
    }

    @Override // xt3.InterfaceC83974a
    public AbandonedCheckoutDataSourceImpl get() {
        return newInstance(this.contextInputProvider.get(), this.clientProvider.get());
    }
}
