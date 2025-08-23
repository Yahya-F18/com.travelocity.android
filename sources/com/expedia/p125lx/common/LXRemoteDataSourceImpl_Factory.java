package com.expedia.p125lx.common;

import com.expedia.bookings.services.Rx3ApolloSource;
import la.C43325c;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes2.dex */
public final class LXRemoteDataSourceImpl_Factory implements InterfaceC86007c<LXRemoteDataSourceImpl> {
    private final InterfaceC83974a<C43325c> apolloClientProvider;
    private final InterfaceC83974a<Rx3ApolloSource> rx3ApolloSourceProvider;

    public LXRemoteDataSourceImpl_Factory(InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<Rx3ApolloSource> interfaceC83974a2) {
        this.apolloClientProvider = interfaceC83974a;
        this.rx3ApolloSourceProvider = interfaceC83974a2;
    }

    public static LXRemoteDataSourceImpl_Factory create(InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<Rx3ApolloSource> interfaceC83974a2) {
        return new LXRemoteDataSourceImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static LXRemoteDataSourceImpl newInstance(C43325c c43325c, Rx3ApolloSource rx3ApolloSource) {
        return new LXRemoteDataSourceImpl(c43325c, rx3ApolloSource);
    }

    @Override // xt3.InterfaceC83974a
    public LXRemoteDataSourceImpl get() {
        return newInstance(this.apolloClientProvider.get(), this.rx3ApolloSourceProvider.get());
    }
}
