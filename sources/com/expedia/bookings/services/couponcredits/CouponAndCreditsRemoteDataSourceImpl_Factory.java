package com.expedia.bookings.services.couponcredits;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphQLCoroutinesClient;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CouponAndCreditsRemoteDataSourceImpl_Factory implements InterfaceC86007c<CouponAndCreditsRemoteDataSourceImpl> {
    private final InterfaceC83974a<GraphQLCoroutinesClient> clientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextProvider;

    public CouponAndCreditsRemoteDataSourceImpl_Factory(InterfaceC83974a<GraphQLCoroutinesClient> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        this.clientProvider = interfaceC83974a;
        this.contextProvider = interfaceC83974a2;
    }

    public static CouponAndCreditsRemoteDataSourceImpl_Factory create(InterfaceC83974a<GraphQLCoroutinesClient> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        return new CouponAndCreditsRemoteDataSourceImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static CouponAndCreditsRemoteDataSourceImpl newInstance(GraphQLCoroutinesClient graphQLCoroutinesClient, BexApiContextInputProvider bexApiContextInputProvider) {
        return new CouponAndCreditsRemoteDataSourceImpl(graphQLCoroutinesClient, bexApiContextInputProvider);
    }

    @Override // xt3.InterfaceC83974a
    public CouponAndCreditsRemoteDataSourceImpl get() {
        return newInstance(this.clientProvider.get(), this.contextProvider.get());
    }
}
