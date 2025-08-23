package com.expedia.bookings.services.searchform;

import com.expedia.bookings.data.sdui.search.factory.SDUILodgingSearchFormFactory;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class SearchFormRepoImpl_Factory implements InterfaceC86007c<SearchFormRepoImpl> {
    private final InterfaceC83974a<AbstractC84087k0> dispatcherProvider;
    private final InterfaceC83974a<SearchFormRemoteDataSource> remoteDataSourceProvider;
    private final InterfaceC83974a<SDUILodgingSearchFormFactory> searchFormFactoryProvider;

    public SearchFormRepoImpl_Factory(InterfaceC83974a<SearchFormRemoteDataSource> interfaceC83974a, InterfaceC83974a<SDUILodgingSearchFormFactory> interfaceC83974a2, InterfaceC83974a<AbstractC84087k0> interfaceC83974a3) {
        this.remoteDataSourceProvider = interfaceC83974a;
        this.searchFormFactoryProvider = interfaceC83974a2;
        this.dispatcherProvider = interfaceC83974a3;
    }

    public static SearchFormRepoImpl_Factory create(InterfaceC83974a<SearchFormRemoteDataSource> interfaceC83974a, InterfaceC83974a<SDUILodgingSearchFormFactory> interfaceC83974a2, InterfaceC83974a<AbstractC84087k0> interfaceC83974a3) {
        return new SearchFormRepoImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static SearchFormRepoImpl newInstance(SearchFormRemoteDataSource searchFormRemoteDataSource, SDUILodgingSearchFormFactory sDUILodgingSearchFormFactory, AbstractC84087k0 abstractC84087k0) {
        return new SearchFormRepoImpl(searchFormRemoteDataSource, sDUILodgingSearchFormFactory, abstractC84087k0);
    }

    @Override // xt3.InterfaceC83974a
    public SearchFormRepoImpl get() {
        return newInstance(this.remoteDataSourceProvider.get(), this.searchFormFactoryProvider.get(), this.dispatcherProvider.get());
    }
}
