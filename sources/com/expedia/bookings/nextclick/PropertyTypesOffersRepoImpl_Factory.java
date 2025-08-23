package com.expedia.bookings.nextclick;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphqlClient;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PropertyTypesOffersRepoImpl_Factory implements InterfaceC86007c<PropertyTypesOffersRepoImpl> {
    private final InterfaceC83974a<GraphqlClient> apolloClientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;

    public PropertyTypesOffersRepoImpl_Factory(InterfaceC83974a<GraphqlClient> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        this.apolloClientProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
    }

    public static PropertyTypesOffersRepoImpl_Factory create(InterfaceC83974a<GraphqlClient> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        return new PropertyTypesOffersRepoImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static PropertyTypesOffersRepoImpl newInstance(GraphqlClient graphqlClient, BexApiContextInputProvider bexApiContextInputProvider) {
        return new PropertyTypesOffersRepoImpl(graphqlClient, bexApiContextInputProvider);
    }

    @Override // xt3.InterfaceC83974a
    public PropertyTypesOffersRepoImpl get() {
        return newInstance(this.apolloClientProvider.get(), this.contextInputProvider.get());
    }
}
