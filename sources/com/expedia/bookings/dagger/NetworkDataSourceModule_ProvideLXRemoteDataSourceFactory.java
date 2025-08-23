package com.expedia.bookings.dagger;

import com.expedia.bookings.services.Rx3ApolloSource;
import com.expedia.p125lx.common.LXRemoteDataSource;
import la.C43325c;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkDataSourceModule_ProvideLXRemoteDataSourceFactory implements InterfaceC86007c<LXRemoteDataSource> {
    private final InterfaceC83974a<C43325c> apolloClientProvider;
    private final InterfaceC83974a<Rx3ApolloSource> rx3ApolloSourceProvider;

    public NetworkDataSourceModule_ProvideLXRemoteDataSourceFactory(InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<Rx3ApolloSource> interfaceC83974a2) {
        this.apolloClientProvider = interfaceC83974a;
        this.rx3ApolloSourceProvider = interfaceC83974a2;
    }

    public static NetworkDataSourceModule_ProvideLXRemoteDataSourceFactory create(InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<Rx3ApolloSource> interfaceC83974a2) {
        return new NetworkDataSourceModule_ProvideLXRemoteDataSourceFactory(interfaceC83974a, interfaceC83974a2);
    }

    public static LXRemoteDataSource provideLXRemoteDataSource(C43325c c43325c, Rx3ApolloSource rx3ApolloSource) {
        return (LXRemoteDataSource) C86010f.m270122e(NetworkDataSourceModule.INSTANCE.provideLXRemoteDataSource(c43325c, rx3ApolloSource));
    }

    @Override // xt3.InterfaceC83974a
    public LXRemoteDataSource get() {
        return provideLXRemoteDataSource(this.apolloClientProvider.get(), this.rx3ApolloSourceProvider.get());
    }
}
