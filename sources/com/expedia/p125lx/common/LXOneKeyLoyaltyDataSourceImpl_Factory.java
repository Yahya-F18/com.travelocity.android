package com.expedia.p125lx.common;

import com.expedia.bookings.services.Rx3ApolloSource;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import la.C43325c;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes2.dex */
public final class LXOneKeyLoyaltyDataSourceImpl_Factory implements InterfaceC86007c<LXOneKeyLoyaltyDataSourceImpl> {
    private final InterfaceC83974a<C43325c> apolloClientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<Rx3ApolloSource> rx3ApolloSourceProvider;

    public LXOneKeyLoyaltyDataSourceImpl_Factory(InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<Rx3ApolloSource> interfaceC83974a2, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a3) {
        this.apolloClientProvider = interfaceC83974a;
        this.rx3ApolloSourceProvider = interfaceC83974a2;
        this.contextInputProvider = interfaceC83974a3;
    }

    public static LXOneKeyLoyaltyDataSourceImpl_Factory create(InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<Rx3ApolloSource> interfaceC83974a2, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a3) {
        return new LXOneKeyLoyaltyDataSourceImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static LXOneKeyLoyaltyDataSourceImpl newInstance(C43325c c43325c, Rx3ApolloSource rx3ApolloSource, BexApiContextInputProvider bexApiContextInputProvider) {
        return new LXOneKeyLoyaltyDataSourceImpl(c43325c, rx3ApolloSource, bexApiContextInputProvider);
    }

    @Override // xt3.InterfaceC83974a
    public LXOneKeyLoyaltyDataSourceImpl get() {
        return newInstance(this.apolloClientProvider.get(), this.rx3ApolloSourceProvider.get(), this.contextInputProvider.get());
    }
}
