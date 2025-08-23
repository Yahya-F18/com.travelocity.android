package com.expedia.bookings.services.onekey;

import com.expedia.bookings.services.graphql.GraphQLCoroutinesClient;
import com.expedia.bookings.services.graphql.IContextInputProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class OneKeyLoyaltyC2CRepoImpl_Factory implements InterfaceC86007c<OneKeyLoyaltyC2CRepoImpl> {
    private final InterfaceC83974a<GraphQLCoroutinesClient> clientProvider;
    private final InterfaceC83974a<IContextInputProvider> contextInputProvider;

    public OneKeyLoyaltyC2CRepoImpl_Factory(InterfaceC83974a<GraphQLCoroutinesClient> interfaceC83974a, InterfaceC83974a<IContextInputProvider> interfaceC83974a2) {
        this.clientProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
    }

    public static OneKeyLoyaltyC2CRepoImpl_Factory create(InterfaceC83974a<GraphQLCoroutinesClient> interfaceC83974a, InterfaceC83974a<IContextInputProvider> interfaceC83974a2) {
        return new OneKeyLoyaltyC2CRepoImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static OneKeyLoyaltyC2CRepoImpl newInstance(GraphQLCoroutinesClient graphQLCoroutinesClient, IContextInputProvider iContextInputProvider) {
        return new OneKeyLoyaltyC2CRepoImpl(graphQLCoroutinesClient, iContextInputProvider);
    }

    @Override // xt3.InterfaceC83974a
    public OneKeyLoyaltyC2CRepoImpl get() {
        return newInstance(this.clientProvider.get(), this.contextInputProvider.get());
    }
}
