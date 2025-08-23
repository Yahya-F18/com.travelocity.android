package com.expedia.bookings.dagger;

import com.expedia.bookings.data.sdui.trips.RecentSearchesQueryParser;
import com.expedia.bookings.services.trips.RecentSearchNetworkDataSourceImpl;
import com.expedia.bookings.services.trips.RecentSearchRepo;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvideRecentSearchRepoFactory implements InterfaceC86007c<RecentSearchRepo> {
    private final InterfaceC83974a<RecentSearchesQueryParser> parserProvider;
    private final InterfaceC83974a<RecentSearchNetworkDataSourceImpl> remoteDataSourceProvider;

    public RepoModule_ProvideRecentSearchRepoFactory(InterfaceC83974a<RecentSearchNetworkDataSourceImpl> interfaceC83974a, InterfaceC83974a<RecentSearchesQueryParser> interfaceC83974a2) {
        this.remoteDataSourceProvider = interfaceC83974a;
        this.parserProvider = interfaceC83974a2;
    }

    public static RepoModule_ProvideRecentSearchRepoFactory create(InterfaceC83974a<RecentSearchNetworkDataSourceImpl> interfaceC83974a, InterfaceC83974a<RecentSearchesQueryParser> interfaceC83974a2) {
        return new RepoModule_ProvideRecentSearchRepoFactory(interfaceC83974a, interfaceC83974a2);
    }

    public static RecentSearchRepo provideRecentSearchRepo(RecentSearchNetworkDataSourceImpl recentSearchNetworkDataSourceImpl, RecentSearchesQueryParser recentSearchesQueryParser) {
        return (RecentSearchRepo) C86010f.m270122e(RepoModule.INSTANCE.provideRecentSearchRepo(recentSearchNetworkDataSourceImpl, recentSearchesQueryParser));
    }

    @Override // xt3.InterfaceC83974a
    public RecentSearchRepo get() {
        return provideRecentSearchRepo(this.remoteDataSourceProvider.get(), this.parserProvider.get());
    }
}
