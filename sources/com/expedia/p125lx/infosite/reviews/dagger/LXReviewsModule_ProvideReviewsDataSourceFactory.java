package com.expedia.p125lx.infosite.reviews.dagger;

import com.expedia.bookings.services.Rx3ApolloSource;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.p125lx.infosite.reviews.services.LXReviewsNetworkDataSource;
import la.C43325c;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class LXReviewsModule_ProvideReviewsDataSourceFactory implements InterfaceC86007c<LXReviewsNetworkDataSource> {
    private final InterfaceC83974a<C43325c> clientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final LXReviewsModule module;
    private final InterfaceC83974a<Rx3ApolloSource> rx3ApolloSourceProvider;

    public LXReviewsModule_ProvideReviewsDataSourceFactory(LXReviewsModule lXReviewsModule, InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<Rx3ApolloSource> interfaceC83974a3) {
        this.module = lXReviewsModule;
        this.clientProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
        this.rx3ApolloSourceProvider = interfaceC83974a3;
    }

    public static LXReviewsModule_ProvideReviewsDataSourceFactory create(LXReviewsModule lXReviewsModule, InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<Rx3ApolloSource> interfaceC83974a3) {
        return new LXReviewsModule_ProvideReviewsDataSourceFactory(lXReviewsModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static LXReviewsNetworkDataSource provideReviewsDataSource(LXReviewsModule lXReviewsModule, C43325c c43325c, BexApiContextInputProvider bexApiContextInputProvider, Rx3ApolloSource rx3ApolloSource) {
        return (LXReviewsNetworkDataSource) C86010f.m270122e(lXReviewsModule.provideReviewsDataSource(c43325c, bexApiContextInputProvider, rx3ApolloSource));
    }

    @Override // xt3.InterfaceC83974a
    public LXReviewsNetworkDataSource get() {
        return provideReviewsDataSource(this.module, this.clientProvider.get(), this.contextInputProvider.get(), this.rx3ApolloSourceProvider.get());
    }
}
