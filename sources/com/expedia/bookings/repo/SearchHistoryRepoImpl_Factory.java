package com.expedia.bookings.repo;

import com.expedia.bookings.services.graphql.IContextInputProvider;
import com.expedia.bookings.tripplanning.searchhistory.SearchHistoryRemoteDataSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SearchHistoryRepoImpl_Factory implements InterfaceC86007c<SearchHistoryRepoImpl> {
    private final InterfaceC83974a<IContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<SearchHistoryRemoteDataSource> remoteDataSourceProvider;

    public SearchHistoryRepoImpl_Factory(InterfaceC83974a<SearchHistoryRemoteDataSource> interfaceC83974a, InterfaceC83974a<IContextInputProvider> interfaceC83974a2) {
        this.remoteDataSourceProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
    }

    public static SearchHistoryRepoImpl_Factory create(InterfaceC83974a<SearchHistoryRemoteDataSource> interfaceC83974a, InterfaceC83974a<IContextInputProvider> interfaceC83974a2) {
        return new SearchHistoryRepoImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SearchHistoryRepoImpl newInstance(SearchHistoryRemoteDataSource searchHistoryRemoteDataSource, IContextInputProvider iContextInputProvider) {
        return new SearchHistoryRepoImpl(searchHistoryRemoteDataSource, iContextInputProvider);
    }

    @Override // xt3.InterfaceC83974a
    public SearchHistoryRepoImpl get() {
        return newInstance(this.remoteDataSourceProvider.get(), this.contextInputProvider.get());
    }
}
