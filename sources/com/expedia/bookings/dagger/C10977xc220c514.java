package com.expedia.bookings.dagger;

import com.expedia.bookings.tripplanning.searchhistory.SearchHistoryRemoteDataSource;
import com.expedia.bookings.tripplanning.searchhistory.SearchHistoryRemoteDataSourceImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.NetworkDataSourceModule_ProvideSearchHistoryRemoteDataSourceFactory */
/* loaded from: classes4.dex */
public final class C10977xc220c514 implements InterfaceC86007c<SearchHistoryRemoteDataSource> {
    private final InterfaceC83974a<SearchHistoryRemoteDataSourceImpl> implProvider;

    public C10977xc220c514(InterfaceC83974a<SearchHistoryRemoteDataSourceImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static C10977xc220c514 create(InterfaceC83974a<SearchHistoryRemoteDataSourceImpl> interfaceC83974a) {
        return new C10977xc220c514(interfaceC83974a);
    }

    public static SearchHistoryRemoteDataSource provideSearchHistoryRemoteDataSource(SearchHistoryRemoteDataSourceImpl searchHistoryRemoteDataSourceImpl) {
        return (SearchHistoryRemoteDataSource) C86010f.m270122e(NetworkDataSourceModule.INSTANCE.provideSearchHistoryRemoteDataSource(searchHistoryRemoteDataSourceImpl));
    }

    @Override // xt3.InterfaceC83974a
    public SearchHistoryRemoteDataSource get() {
        return provideSearchHistoryRemoteDataSource(this.implProvider.get());
    }
}
