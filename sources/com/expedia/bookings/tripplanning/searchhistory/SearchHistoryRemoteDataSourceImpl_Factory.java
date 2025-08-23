package com.expedia.bookings.tripplanning.searchhistory;

import com.expedia.bookings.services.Rx3ApolloSource;
import la.C43325c;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class SearchHistoryRemoteDataSourceImpl_Factory implements InterfaceC86007c<SearchHistoryRemoteDataSourceImpl> {
    private final InterfaceC83974a<C43325c> apolloClientProvider;
    private final InterfaceC83974a<Rx3ApolloSource> rxApolloSourceProvider;

    public SearchHistoryRemoteDataSourceImpl_Factory(InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<Rx3ApolloSource> interfaceC83974a2) {
        this.apolloClientProvider = interfaceC83974a;
        this.rxApolloSourceProvider = interfaceC83974a2;
    }

    public static SearchHistoryRemoteDataSourceImpl_Factory create(InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<Rx3ApolloSource> interfaceC83974a2) {
        return new SearchHistoryRemoteDataSourceImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SearchHistoryRemoteDataSourceImpl newInstance(C43325c c43325c, Rx3ApolloSource rx3ApolloSource) {
        return new SearchHistoryRemoteDataSourceImpl(c43325c, rx3ApolloSource);
    }

    @Override // xt3.InterfaceC83974a
    public SearchHistoryRemoteDataSourceImpl get() {
        return newInstance(this.apolloClientProvider.get(), this.rxApolloSourceProvider.get());
    }
}
